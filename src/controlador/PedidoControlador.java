package controlador;

import conexion.Conexion;
import modelo.Cliente;
import modelo.Mueble;
import modelo.Pedido;
import modelo.DetallePedido;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.sql.Date;
import java.util.ArrayList;

public class PedidoControlador {
    
    public ArrayList<Cliente> listarClientesActivos()
        throws SQLException {

    ArrayList<Cliente> lista = new ArrayList<>();

    String sql = "SELECT idCliente, nombre FROM Cliente "
            + "WHERE activo = TRUE ORDER BY nombre ASC";

    try (Connection con = Conexion.conectar()) {

        if (con == null) {
            throw new SQLException("No se pudo conectar a la BD");
        }

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Cliente cliente = new Cliente();

                cliente.setIdCliente(rs.getInt("idCliente"));
                cliente.setNombre(rs.getString("nombre"));

                lista.add(cliente);
            }
        }
    }

    return lista;
    }
    
    public ArrayList<Mueble> listarMueblesActivos()
        throws SQLException {

    ArrayList<Mueble> lista = new ArrayList<>();

    String sql = "SELECT idMueble, nombre, categoria, precio "
            + "FROM Mueble WHERE activo = TRUE "
            + "ORDER BY nombre ASC";

    try (Connection con = Conexion.conectar()) {

        if (con == null) {
            throw new SQLException("No se pudo conectar a la BD");
        }

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Mueble mueble = new Mueble();

                mueble.setIdMueble(rs.getInt("idMueble"));
                mueble.setNombre(rs.getString("nombre"));
                mueble.setCategoria(rs.getString("categoria"));
                mueble.setPrecio(rs.getDouble("precio"));

                lista.add(mueble);
            }
        }
    }

    return lista;
    }
    
    
    public boolean registrarPedido(Pedido pedido) throws SQLException {

    if (pedido.getIdCliente() <= 0
            || pedido.getDetalles().isEmpty()
            || pedido.getFecha() == null
            || pedido.getFechaEntrega() == null) {

        throw new IllegalArgumentException(
                "El pedido tiene datos incompletos.");
    }

    if (pedido.getFechaEntrega().isBefore(
            pedido.getFecha().toLocalDate())) {

        throw new IllegalArgumentException(
                "La fecha de entrega no puede ser anterior al pedido.");
    }

    String sqlPedido = "INSERT INTO Pedido "
            + "(fecha, fechaEntrega, estado, observaciones, idCliente) "
            + "VALUES (?, ?, ?, ?, ?)";

    String sqlDetalle = "INSERT INTO DetallePedido "
            + "(cantidad, precioUnitario, especificaciones, idPedido, idMueble) "
            + "VALUES (?, ?, ?, ?, ?)";

    try (Connection con = Conexion.conectar()) {

        if (con == null) {
            throw new SQLException("No se pudo conectar a la BD");
        }
        

        con.setAutoCommit(false);

        try {

            int idPedido;

            // PRIMER INSERT: registrar el pedido

            try (PreparedStatement ps = con.prepareStatement(
                    sqlPedido, Statement.RETURN_GENERATED_KEYS)) {

                ps.setTimestamp(1,
                        Timestamp.valueOf(pedido.getFecha()));

                ps.setDate(2,
                        Date.valueOf(pedido.getFechaEntrega()));

                ps.setString(3, pedido.getEstado());
                ps.setString(4, pedido.getObservaciones());
                ps.setInt(5, pedido.getIdCliente());

                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {

                    if (rs.next()) {

                        idPedido = rs.getInt(1);

                    } else {

                        throw new SQLException(
                                "No se pudo obtener el ID del pedido.");
                    }
                }
            }

            // SEGUNDO INSERT: registrar todos los detalles

            try (PreparedStatement ps =
                    con.prepareStatement(sqlDetalle)) {

                for (DetallePedido detalle : pedido.getDetalles()) {

                    ps.setInt(1, detalle.getCantidad());
                    ps.setBigDecimal(2, detalle.getPrecioUnitario());
                    ps.setString(3, detalle.getEspecificaciones());
                    ps.setInt(4, idPedido);

                    ps.setInt(5,
                            detalle.getMueble().getIdMueble());

                    ps.executeUpdate();
                }
            }
            
            String sqlOrden = "INSERT INTO OrdenProduccion "
        + "(estado, progreso, idPedido) "
        + "VALUES ('PENDIENTE', 0, ?)";

            try (PreparedStatement ps = con.prepareStatement(sqlOrden)) {

                ps.setInt(1, idPedido);

                ps.executeUpdate();
            }

            con.commit();

            pedido.setIdPedido(idPedido);

            return true;

        } catch (SQLException | RuntimeException e) {

            con.rollback();

            throw e;
            }
        }
    }
    
}
