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
    public ArrayList<Pedido> listarPedidos() throws SQLException {

    ArrayList<Pedido> lista = new ArrayList<>();

    String sql = "SELECT p.*, c.nombre AS cliente "
            + "FROM Pedido p "
            + "JOIN Cliente c ON p.idCliente = c.idCliente "
            + "ORDER BY p.idPedido DESC";

    try (Connection con = Conexion.conectar()) {

        if (con == null) {
            throw new SQLException("No se pudo conectar a la BD");
        }

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Pedido pedido = new Pedido();

                pedido.setIdPedido(rs.getInt("idPedido"));
                pedido.setIdCliente(rs.getInt("idCliente"));
                pedido.setNombreCliente(rs.getString("cliente"));
                pedido.setEstado(rs.getString("estado"));
                pedido.setObservaciones(rs.getString("observaciones"));

                Timestamp fecha = rs.getTimestamp("fecha");
                Date entrega = rs.getDate("fechaEntrega");

                if (fecha != null) {
                    pedido.setFecha(fecha.toLocalDateTime());
                }

                if (entrega != null) {
                    pedido.setFechaEntrega(entrega.toLocalDate());
                }

                lista.add(pedido);
            }
        }

        for (Pedido pedido : lista) {

            pedido.setDetalles(
                    listarDetalles(con, pedido.getIdPedido())
            );
        }
    }

    return lista;
    }
    
    private ArrayList<DetallePedido> listarDetalles(
        Connection con, int idPedido) throws SQLException {

    ArrayList<DetallePedido> lista = new ArrayList<>();

    String sql = "SELECT d.*, m.nombre, m.categoria "
            + "FROM DetallePedido d "
            + "JOIN Mueble m ON d.idMueble = m.idMueble "
            + "WHERE d.idPedido = ? "
            + "ORDER BY d.idDetalle ASC";

    try (PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, idPedido);

        try (ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Mueble mueble = new Mueble();

                mueble.setIdMueble(rs.getInt("idMueble"));
                mueble.setNombre(rs.getString("nombre"));
                mueble.setCategoria(rs.getString("categoria"));
                mueble.setPrecio(rs.getDouble("precioUnitario"));

                DetallePedido detalle = new DetallePedido();

                detalle.setIdDetalle(rs.getInt("idDetalle"));
                detalle.setIdPedido(rs.getInt("idPedido"));
                detalle.setCantidad(rs.getInt("cantidad"));

                detalle.setPrecioUnitario(
                        rs.getBigDecimal("precioUnitario"));

                detalle.setEspecificaciones(
                        rs.getString("especificaciones"));

                detalle.setMueble(mueble);

                lista.add(detalle);
            }
        }
    }

    return lista;
    }
    
    
    public boolean cancelarPedido(int idPedido) throws SQLException {

    String sqlPedido = "UPDATE Pedido SET estado = 'CANCELADO' "
            + "WHERE idPedido = ? "
            + "AND estado NOT IN ('ENTREGADO', 'CANCELADO')";

    String sqlOrden = "UPDATE OrdenProduccion "
            + "SET estado = 'CANCELADA' "
            + "WHERE idPedido = ?";

    try (Connection con = Conexion.conectar()) {

        if (con == null) {
            throw new SQLException("No se pudo conectar a la BD");
        }

        con.setAutoCommit(false);

        try {

            try (PreparedStatement ps =
                    con.prepareStatement(sqlPedido)) {

                ps.setInt(1, idPedido);

                if (ps.executeUpdate() == 0) {

                    throw new IllegalArgumentException(
                            "El pedido no puede cancelarse.");
                }
            }

            try (PreparedStatement ps =
                    con.prepareStatement(sqlOrden)) {

                ps.setInt(1, idPedido);
                ps.executeUpdate();
            }

            con.commit();

            return true;

        } catch (SQLException | RuntimeException e) {

            con.rollback();
            throw e;
            }
        }
    }
    
    public boolean actualizarPedido(Pedido pedido) throws SQLException {

    if (pedido.getIdPedido() <= 0
            || pedido.getIdCliente() <= 0
            || pedido.getDetalles().isEmpty()
            || pedido.getFechaEntrega() == null) {

        throw new IllegalArgumentException(
                "El pedido tiene datos incompletos.");
    }

    String sqlConsulta = "SELECT estado, fecha FROM Pedido "
            + "WHERE idPedido = ? FOR UPDATE";

    String sqlPedido = "UPDATE Pedido SET "
            + "idCliente = ?, fechaEntrega = ?, observaciones = ? "
            + "WHERE idPedido = ?";

    String sqlEliminar = "DELETE FROM DetallePedido "
            + "WHERE idPedido = ?";

    String sqlDetalle = "INSERT INTO DetallePedido "
            + "(cantidad, precioUnitario, especificaciones, "
            + "idPedido, idMueble) VALUES (?, ?, ?, ?, ?)";

    try (Connection con = Conexion.conectar()) {

        if (con == null) {
            throw new SQLException("No se pudo conectar a la BD");
        }

        con.setAutoCommit(false);

        try {

            // Comprobar que el pedido sigue pendiente.

            try (PreparedStatement ps =
                    con.prepareStatement(sqlConsulta)) {

                ps.setInt(1, pedido.getIdPedido());

                try (ResultSet rs = ps.executeQuery()) {

                    if (!rs.next()
                            || !"PENDIENTE".equals(rs.getString("estado"))) {

                        throw new IllegalArgumentException(
                                "Solo se pueden editar pedidos pendientes.");
                    }

                    Timestamp fecha = rs.getTimestamp("fecha");

                    if (fecha != null && pedido.getFechaEntrega()
                            .isBefore(fecha.toLocalDateTime().toLocalDate())) {

                        throw new IllegalArgumentException(
                                "Fecha de entrega invalida.");
                    }
                }
            }

            // Actualizar datos generales.

            try (PreparedStatement ps =
                    con.prepareStatement(sqlPedido)) {

                ps.setInt(1, pedido.getIdCliente());

                ps.setDate(2,
                        Date.valueOf(pedido.getFechaEntrega()));

                ps.setString(3, pedido.getObservaciones());
                ps.setInt(4, pedido.getIdPedido());

                ps.executeUpdate();
            }

            // Eliminar los detalles anteriores.

            try (PreparedStatement ps =
                    con.prepareStatement(sqlEliminar)) {

                ps.setInt(1, pedido.getIdPedido());
                ps.executeUpdate();
            }

            // Insertar los detalles actualizados.

            try (PreparedStatement ps =
                    con.prepareStatement(sqlDetalle)) {

                for (DetallePedido detalle : pedido.getDetalles()) {

                    if (detalle.getCantidad() <= 0
                            || detalle.getPrecioUnitario() == null
                            || detalle.getPrecioUnitario().signum() < 0) {

                        throw new IllegalArgumentException(
                                "Detalle de pedido invalido.");
                    }

                    ps.setInt(1, detalle.getCantidad());
                    ps.setBigDecimal(2, detalle.getPrecioUnitario());
                    ps.setString(3, detalle.getEspecificaciones());
                    ps.setInt(4, pedido.getIdPedido());
                    ps.setInt(5, detalle.getMueble().getIdMueble());

                    ps.executeUpdate();
                }
            }

            con.commit();

            return true;

        } catch (SQLException | RuntimeException e) {

            con.rollback();
            throw e;
            }
        }
    }
    
}
