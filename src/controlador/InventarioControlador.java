package controlador;

import conexion.Conexion;
import java.math.BigDecimal;
import modelo.Material;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import modelo.MovimientoMaterial;
import java.sql.Timestamp;
import java.sql.Types;

public class InventarioControlador {

    public boolean registrarMaterial(Material material)
            throws SQLException {

        validarMaterial(material);
        
        String sql = "INSERT INTO Material "
                + "(nombre, descripcion, unidadMedida, costo, "
                + "existencia, existenciaMinima, activo, idProveedor) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = Conexion.conectar()) {

            if (con == null) {
                throw new SQLException("No se pudo conectar a la BD");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, material.getNombre());
                ps.setString(2, material.getDescripcion());
                ps.setString(3, material.getUnidadMedida());
                ps.setBigDecimal(4, material.getCosto());
                ps.setBigDecimal(5, material.getExistencia());
                ps.setBigDecimal(6, material.getExistenciaMinima());
                ps.setBoolean(7, material.isActivo());
                ps.setInt(8, material.getIdProveedor());

                return ps.executeUpdate() > 0;
            }
        }
    }
    
    private void validarMaterial(Material material) {

    if (material.getNombre().length() < 3
            || material.getNombre().length() > 60
            || !material.getNombre().matches("[\\p{L}\\p{N} ./()\\-]+")) {

        throw new IllegalArgumentException(
                "Nombre del material invalido.");
    }

    if (material.getUnidadMedida() == null
            || material.getUnidadMedida().isBlank()
            || material.getUnidadMedida().length() > 30) {

        throw new IllegalArgumentException(
                "Seleccione una unidad de medida valida.");
    }

    if (material.getCosto().compareTo(BigDecimal.ZERO) < 0
            || material.getCosto().compareTo(
                    new BigDecimal("99999999.99")) > 0
            || material.getCosto().stripTrailingZeros().scale() > 2) {

        throw new IllegalArgumentException(
                "Costo unitario invalido.");
    }

    if (material.getExistencia().compareTo(BigDecimal.ZERO) < 0
            || material.getExistencia().compareTo(
                    new BigDecimal("9999999.999")) > 0
            || material.getExistencia().stripTrailingZeros().scale() > 3) {

        throw new IllegalArgumentException(
                "Existencia inicial invalida.");
    }

    if (material.getExistenciaMinima().compareTo(BigDecimal.ZERO) < 0
            || material.getExistenciaMinima().compareTo(
                    new BigDecimal("9999999.999")) > 0
            || material.getExistenciaMinima().stripTrailingZeros().scale() > 3) {

        throw new IllegalArgumentException(
                "Existencia minima invalida.");
    }

    if (material.getIdProveedor() <= 0) {

        throw new IllegalArgumentException(
                "Seleccione un proveedor valido.");
    }

    if (material.getDescripcion().length() > 200) {

        throw new IllegalArgumentException(
                "La descripcion supera los 200 caracteres.");
    }
}
    
    
    public ArrayList<Material> listarMateriales() throws SQLException {

    ArrayList<Material> lista = new ArrayList<>();

    String sql = "SELECT * FROM Material ORDER BY idMaterial ASC";

    try (Connection con = Conexion.conectar()) {

        if (con == null) {
            throw new SQLException("No se pudo conectar a la BD");
        }

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Material material = new Material();

                material.setIdMaterial(rs.getInt("idMaterial"));
                material.setNombre(rs.getString("nombre"));
                material.setDescripcion(rs.getString("descripcion"));
                material.setUnidadMedida(rs.getString("unidadMedida"));
                material.setCosto(rs.getBigDecimal("costo"));
                material.setExistencia(rs.getBigDecimal("existencia"));
                material.setExistenciaMinima(rs.getBigDecimal("existenciaMinima"));
                material.setActivo(rs.getBoolean("activo"));
                material.setIdProveedor(rs.getInt("idProveedor"));

                lista.add(material);
            }
        }
    }

    return lista;
    }
    
    
    public boolean actualizarMaterial(Material material)
        throws SQLException {

    validarMaterial(material);

    String sql = "UPDATE Material SET "
            + "nombre = ?, "
            + "descripcion = ?, "
            + "costo = ?, "
            + "existenciaMinima = ?, "
            + "idProveedor = ? "
            + "WHERE idMaterial = ?";

    try (Connection con = Conexion.conectar()) {

        if (con == null) {
            throw new SQLException("No se pudo conectar a la BD");
        }

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, material.getNombre());
            ps.setString(2, material.getDescripcion());
            ps.setBigDecimal(3, material.getCosto());
            ps.setBigDecimal(4, material.getExistenciaMinima());
            ps.setInt(5, material.getIdProveedor());
            ps.setInt(6, material.getIdMaterial());

            return ps.executeUpdate() > 0;
            }
        }
    }
    
    
    public boolean cambiarEstadoMaterial(int idMaterial)
        throws SQLException {

    String sql = "UPDATE Material SET activo = NOT activo "
            + "WHERE idMaterial = ?";

    try (Connection con = Conexion.conectar()) {

        if (con == null) {
            throw new SQLException("No se pudo conectar a la BD");
        }

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idMaterial);

            return ps.executeUpdate() > 0;
            }
        }
    }

    public boolean registrarMovimiento(MovimientoMaterial movimiento)
        throws SQLException {

    if (movimiento.getCantidad() == null
            || movimiento.getCantidad().compareTo(BigDecimal.ZERO) <= 0
            || movimiento.getCantidad().compareTo(
                    new BigDecimal("9999999.999")) > 0
            || movimiento.getCantidad().stripTrailingZeros().scale() > 3) {

        throw new IllegalArgumentException(
                "Ingrese una cantidad positiva valida.");
    }

    String sqlConsulta = "SELECT existencia, activo FROM Material "
            + "WHERE idMaterial = ? FOR UPDATE";

    String sqlMovimiento = "INSERT INTO MovimientoMaterial "
            + "(tipo, cantidad, fecha, motivo, idMaterial, idOrden) "
            + "VALUES (?, ?, ?, ?, ?, ?)";

    String sqlActualizar = "UPDATE Material SET existencia = ? "
            + "WHERE idMaterial = ?";

    try (Connection con = Conexion.conectar()) {

        if (con == null) {
            throw new SQLException("No se pudo conectar a la BD");
        }

        con.setAutoCommit(false);

        try {

            BigDecimal existenciaActual;
            BigDecimal nuevaExistencia;

            // 1. Consultamos la existencia actual.

            try (PreparedStatement ps =
                    con.prepareStatement(sqlConsulta)) {

                ps.setInt(1, movimiento.getIdMaterial());

                try (ResultSet rs = ps.executeQuery()) {

                    if (!rs.next()) {
                        throw new SQLException("El material no existe.");
                    }

                    if (!rs.getBoolean("activo")) {
                        throw new IllegalArgumentException(
                                "El material esta desactivado.");
                    }

                    existenciaActual = rs.getBigDecimal("existencia");
                }
            }

            // 2. Calculamos la nueva existencia.

            if ("ENTRADA".equals(movimiento.getTipo())) {

                nuevaExistencia = existenciaActual.add(
                        movimiento.getCantidad()
                );

            } else if ("SALIDA".equals(movimiento.getTipo())) {

                nuevaExistencia = existenciaActual.subtract(
                        movimiento.getCantidad()
                );

            } else {

                throw new IllegalArgumentException(
                        "Tipo de movimiento invalido.");
            }

            if (nuevaExistencia.compareTo(BigDecimal.ZERO) < 0) {

                throw new IllegalArgumentException(
                        "No hay existencias suficientes.\n"
                        + "Existencia actual: " + existenciaActual
                );
            }

            if (nuevaExistencia.compareTo(
                    new BigDecimal("9999999.999")) > 0) {

                throw new IllegalArgumentException(
                        "Se supera la capacidad maxima de existencia.");
            }

            // 3. Registramos el movimiento.

            try (PreparedStatement ps =
                    con.prepareStatement(sqlMovimiento)) {

                ps.setString(1, movimiento.getTipo());
                ps.setBigDecimal(2, movimiento.getCantidad());

                ps.setTimestamp(3,
                        Timestamp.valueOf(movimiento.getFecha()));

                ps.setString(4, movimiento.getMotivo());
                ps.setInt(5, movimiento.getIdMaterial());

                if (movimiento.getIdOrden() == null) {

                    ps.setNull(6, Types.INTEGER);

                } else {

                    ps.setInt(6, movimiento.getIdOrden());
                }

                ps.executeUpdate();
            }

            // 4. Actualizamos la existencia del material.

            try (PreparedStatement ps =
                    con.prepareStatement(sqlActualizar)) {

                ps.setBigDecimal(1, nuevaExistencia);
                ps.setInt(2, movimiento.getIdMaterial());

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
    
    public ArrayList<MovimientoMaterial> listarMovimientos()
        throws SQLException {

    ArrayList<MovimientoMaterial> lista = new ArrayList<>();

    String sql = "SELECT mm.*, m.nombre AS material "
            + "FROM MovimientoMaterial mm "
            + "JOIN Material m ON mm.idMaterial = m.idMaterial "
            + "ORDER BY mm.idMovimiento DESC";

    try (Connection con = Conexion.conectar()) {

        if (con == null) {
            throw new SQLException("No se pudo conectar a la BD");
        }

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                MovimientoMaterial movimiento =
                        new MovimientoMaterial();

                movimiento.setIdMovimiento(
                        rs.getInt("idMovimiento"));

                movimiento.setIdMaterial(
                        rs.getInt("idMaterial"));

                movimiento.setNombreMaterial(
                        rs.getString("material"));

                movimiento.setTipo(rs.getString("tipo"));

                movimiento.setCantidad(
                        rs.getBigDecimal("cantidad"));

                movimiento.setMotivo(rs.getString("motivo"));

                movimiento.setIdOrden(
                        rs.getObject("idOrden", Integer.class));

                Timestamp fecha = rs.getTimestamp("fecha");

                if (fecha != null) {

                    movimiento.setFecha(fecha.toLocalDateTime());
                }

                lista.add(movimiento);
            }
        }
    }

    return lista;
    }
}