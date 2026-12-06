package controlador;

import conexion.Conexion;
import java.math.BigDecimal;
import modelo.Material;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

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
    
    
}