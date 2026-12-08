package controlador;

import conexion.Conexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ReporteControlador {

    public BigDecimal obtenerImporte(
            LocalDateTime inicio,
            LocalDateTime fin) throws SQLException {

        String sql = "SELECT COALESCE(SUM("
                + "d.cantidad * d.precioUnitario), 0) "
                + "FROM Pedido p "
                + "INNER JOIN DetallePedido d "
                + "ON p.idPedido = d.idPedido "
                + "WHERE p.fecha >= ? "
                + "AND p.fecha < ? "
                + "AND p.estado <> 'CANCELADO'";

        try (Connection con = Conexion.conectar()) {

            if (con == null) {
                throw new SQLException(
                        "No se pudo conectar a la BD");
            }

            try (PreparedStatement ps =
                    con.prepareStatement(sql)) {

                ps.setTimestamp(1, Timestamp.valueOf(inicio));
                ps.setTimestamp(2, Timestamp.valueOf(fin));

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {
                        return rs.getBigDecimal(1);
                    }
                }
            }
        }

        return BigDecimal.ZERO;
    }

    public int obtenerPedidosRegistrados(
            LocalDateTime inicio,
            LocalDateTime fin) throws SQLException {

        String sql = "SELECT COUNT(*) FROM Pedido "
                + "WHERE fecha >= ? AND fecha < ?";

        return contarPorPeriodo(sql, inicio, fin);
    }

    // PEDIDOS EN PRODUCCION

    public int obtenerPedidosProduccion(
            LocalDateTime inicio,
            LocalDateTime fin) throws SQLException {

        String sql = "SELECT COUNT(*) FROM Pedido "
                + "WHERE fecha >= ? AND fecha < ? "
                + "AND estado = 'EN_PRODUCCION'";

        return contarPorPeriodo(sql, inicio, fin);
    }

    public int obtenerStockBajo() throws SQLException {

        String sql = "SELECT COUNT(*) FROM Material "
                + "WHERE activo = TRUE "
                + "AND existencia <= existenciaMinima";

        try (Connection con = Conexion.conectar()) {

            if (con == null) {
                throw new SQLException(
                        "No se pudo conectar a la BD");
            }

            try (PreparedStatement ps =
                    con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        return 0;
    }

    private int contarPorPeriodo(
            String sql,
            LocalDateTime inicio,
            LocalDateTime fin) throws SQLException {

        try (Connection con = Conexion.conectar()) {

            if (con == null) {
                throw new SQLException(
                        "No se pudo conectar a la BD");
            }

            try (PreparedStatement ps =
                    con.prepareStatement(sql)) {

                ps.setTimestamp(1, Timestamp.valueOf(inicio));
                ps.setTimestamp(2, Timestamp.valueOf(fin));

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }
            }
        }

        return 0;
    }
}