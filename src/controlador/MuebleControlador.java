package controlador;

import conexion.Conexion;
import modelo.Mueble;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;


public class MuebleControlador {

    public boolean registrarMueble(Mueble mueble) throws SQLException {
        validarMueble(mueble);
        String sql = "INSERT INTO Mueble "
                + "(nombre, descripcion, categoria, precio, activo) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = Conexion.conectar()) {

            if (con == null) {
                throw new SQLException("No se pudo conectar a la BD");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, mueble.getNombre());
                ps.setString(2, mueble.getDescripcion());
                ps.setString(3, mueble.getCategoria());
                ps.setDouble(4, mueble.getPrecio());
                ps.setBoolean(5, mueble.isActive());

                return ps.executeUpdate() > 0;
            }
        }
    }
    
    
    public ArrayList<Mueble> listarMuebles() throws SQLException {

    ArrayList<Mueble> lista = new ArrayList<>();

    String sql = "SELECT * FROM Mueble ORDER BY idMueble ASC";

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
                mueble.setDescripcion(rs.getString("descripcion"));
                mueble.setCategoria(rs.getString("categoria"));
                mueble.setPrecio(rs.getDouble("precio"));
                mueble.setActive(rs.getBoolean("activo"));

                lista.add(mueble);
            }
        }
    }

    return lista;
    }
    
    public boolean actualizarMueble(Mueble mueble)
        throws SQLException {

    validarMueble(mueble);

    String sql = "UPDATE Mueble SET "
            + "nombre = ?, "
            + "descripcion = ?, "
            + "categoria = ?, "
            + "precio = ? "
            + "WHERE idMueble = ?";

    try (Connection con = Conexion.conectar()) {

        if (con == null) {
            throw new SQLException("No se pudo conectar a la BD");
        }

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, mueble.getNombre());
            ps.setString(2, mueble.getDescripcion());
            ps.setString(3, mueble.getCategoria());
            ps.setDouble(4, mueble.getPrecio());
            ps.setInt(5, mueble.getIdMueble());

            return ps.executeUpdate() > 0;
            }
        }
    }
    
    
    public boolean cambiarEstadoMueble(int idMueble)
        throws SQLException {

    String sql = "UPDATE Mueble SET activo = NOT activo "
            + "WHERE idMueble = ?";

    try (Connection con = Conexion.conectar()) {

        if (con == null) {
            throw new SQLException("No se pudo conectar a la BD");
        }

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idMueble);

            return ps.executeUpdate() > 0;
            }
        }
    }
    
    private void validarMueble(Mueble mueble) {

    if (mueble.getNombre().length() < 3
            || mueble.getNombre().length() > 100
            || !mueble.getNombre().matches("[\\p{L}\\p{N} .'-]+")) {

        throw new IllegalArgumentException(
                "Nombre del mueble invalido.");
    }

    if (mueble.getCategoria().length() < 3
            || mueble.getCategoria().length() > 50
            || !mueble.getCategoria().matches("[\\p{L} ]+")) {

        throw new IllegalArgumentException(
                "La categoria solo debe contener letras.");
    }

    if (!Double.isFinite(mueble.getPrecio())
            || mueble.getPrecio() < 0
            || mueble.getPrecio() > 99999999.99
            || java.math.BigDecimal.valueOf(mueble.getPrecio())
                    .stripTrailingZeros().scale() > 2) {

        throw new IllegalArgumentException(
                "Precio fuera del rango permitido o con demasiados decimales.");
    }

    if (mueble.getDescripcion().length() > 200) {

        throw new IllegalArgumentException(
                "La descripcion no puede superar los 200 caracteres.");
        }
    }
}