package controlador;

import conexion.Conexion;
import modelo.OrdenProduccion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;

public class ProduccionControlador {

    
    public ArrayList<OrdenProduccion> listarOrdenes()
        throws SQLException {

    ArrayList<OrdenProduccion> lista = new ArrayList<>();

    String sql = "SELECT o.*, c.nombre AS cliente "
            + "FROM OrdenProduccion o "
            + "JOIN Pedido p ON o.idPedido = p.idPedido "
            + "JOIN Cliente c ON p.idCliente = c.idCliente "
            + "ORDER BY o.idOrden ASC";

    try (Connection con = Conexion.conectar()) {

        if (con == null) {
            throw new SQLException("No se pudo conectar a la BD");
        }

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                OrdenProduccion orden = new OrdenProduccion();

                orden.setIdOrden(rs.getInt("idOrden"));
                orden.setIdPedido(rs.getInt("idPedido"));
                orden.setNombreCliente(rs.getString("cliente"));
                orden.setEstado(rs.getString("estado"));
                orden.setProgreso(rs.getInt("progreso"));
                orden.setObservaciones(rs.getString("observaciones"));

                Timestamp inicio = rs.getTimestamp("fechaInicio");
                Timestamp fin = rs.getTimestamp("fechaFin");

                if (inicio != null) {
                    orden.setFechaInicio(inicio.toLocalDateTime());
                }

                if (fin != null) {
                    orden.setFechaFin(fin.toLocalDateTime());
                }

                lista.add(orden);
            }
        }
    }

    return lista;
    }
    
    
    public boolean actualizarProduccion(OrdenProduccion orden)
        throws SQLException {

    int progreso = orden.getProgreso();

    if (progreso < 0 || progreso > 100) {
        throw new IllegalArgumentException(
                "El progreso debe estar entre 0 y 100.");
    }

    String estadoPedido;

    switch (orden.getEstado()) {

        case "PENDIENTE":
            progreso = 0;
            estadoPedido = "PENDIENTE";
            break;

        case "EN_PROCESO":

            if (progreso == 100) {
                throw new IllegalArgumentException(
                        "Una orden al 100% debe estar terminada.");
            }

            estadoPedido = "EN_PRODUCCION";
            break;

        case "TERMINADA":
            progreso = 100;
            estadoPedido = "LISTO";
            break;

        case "CANCELADA":
            estadoPedido = "CANCELADO";
            break;

        default:
            throw new IllegalArgumentException(
                    "Estado de produccion invalido.");
    }

    String sqlConsulta = "SELECT p.idPedido, p.estado "
            + "FROM OrdenProduccion o "
            + "JOIN Pedido p ON o.idPedido = p.idPedido "
            + "WHERE o.idOrden = ? FOR UPDATE";

    String sqlOrden = "UPDATE OrdenProduccion SET "
            + "estado = ?, progreso = ?, observaciones = ?, "
            + "fechaInicio = CASE "
            + "WHEN ? = 'PENDIENTE' THEN NULL "
            + "WHEN ? IN ('EN_PROCESO', 'TERMINADA') "
            + "THEN COALESCE(fechaInicio, NOW()) "
            + "ELSE fechaInicio END, "
            + "fechaFin = CASE "
            + "WHEN ? = 'TERMINADA' "
            + "THEN COALESCE(fechaFin, NOW()) "
            + "ELSE NULL END "
            + "WHERE idOrden = ?";

    String sqlPedido = "UPDATE Pedido SET estado = ? "
            + "WHERE idPedido = ?";

    try (Connection con = Conexion.conectar()) {

        if (con == null) {
            throw new SQLException("No se pudo conectar a la BD");
        }

        con.setAutoCommit(false);

        try {

            int idPedido;

            // Recuperamos y bloqueamos el pedido correspondiente.

            try (PreparedStatement ps =
                    con.prepareStatement(sqlConsulta)) {

                ps.setInt(1, orden.getIdOrden());

                try (ResultSet rs = ps.executeQuery()) {

                    if (!rs.next()) {
                        throw new SQLException("La orden no existe.");
                    }

                    if ("ENTREGADO".equals(rs.getString("estado"))) {
                        throw new IllegalArgumentException(
                                "El pedido ya fue entregado.");
                    }

                    idPedido = rs.getInt("idPedido");
                }
            }

            // Actualizamos la orden de produccion.

            try (PreparedStatement ps =
                    con.prepareStatement(sqlOrden)) {

                ps.setString(1, orden.getEstado());
                ps.setInt(2, progreso);
                ps.setString(3, orden.getObservaciones());
                ps.setString(4, orden.getEstado());
                ps.setString(5, orden.getEstado());
                ps.setString(6, orden.getEstado());
                ps.setInt(7, orden.getIdOrden());

                ps.executeUpdate();
            }

            // Actualizamos el estado del pedido.

            try (PreparedStatement ps =
                    con.prepareStatement(sqlPedido)) {

                ps.setString(1, estadoPedido);
                ps.setInt(2, idPedido);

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
}