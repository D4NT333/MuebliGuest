package controlador;

import conexion.Conexion;
import modelo.Proveedor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.ResultSet;
import java.util.ArrayList;


public class ProvedorControlador {

    public boolean registrarProveedor(Proveedor proveedor) throws SQLException {
        
        
        if (proveedor.getNombre().length() < 3
        || proveedor.getNombre().length() > 60
        || !proveedor.getNombre().matches("[\\p{L}0-9 .,'&()\\-]+")) {

    throw new IllegalArgumentException(
            "Nombre de empresa invalido.");
        }

        if (proveedor.getPersonaContacto().length() < 3
                || proveedor.getPersonaContacto().length() > 100
                || !proveedor.getPersonaContacto().matches("[\\p{L} '-]+")
                || !proveedor.getPersonaContacto().matches(".*\\p{L}.*")) {

            throw new IllegalArgumentException(
                    "Nombre de contacto invalido.");
        }

        if (!proveedor.getTelefono().matches("[0-9]{10}")) {

            throw new IllegalArgumentException(
                    "El telefono debe tener exactamente 10 numeros.");
        }

        if (proveedor.getCorreo().length() > 100
                || !proveedor.getCorreo().matches(
                        "^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

            throw new IllegalArgumentException(
                    "Correo electronico invalido.");
        }

        if (proveedor.getDireccion().length() < 5
                || proveedor.getDireccion().length() > 200) {

            throw new IllegalArgumentException(
                    "La direccion debe tener entre 5 y 200 caracteres.");
        }

        String sql = "INSERT INTO Proveedor "
                + "(nombre, telefono, correo, direccion, personaContacto, activo, fechaRegistro) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = Conexion.conectar()) {

            if (con == null) {
                throw new SQLException("No se pudo conectar a la BD");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, proveedor.getNombre());
                ps.setString(2, proveedor.getTelefono());
                ps.setString(3, proveedor.getCorreo());
                ps.setString(4, proveedor.getDireccion());
                ps.setString(5, proveedor.getPersonaContacto());
                ps.setBoolean(6, proveedor.isActivo());
                ps.setTimestamp(7, Timestamp.valueOf(proveedor.getFechaRegistro()));

                return ps.executeUpdate() > 0;
            }
            
        }
    }

    public ArrayList<Proveedor> listarProveedores() throws SQLException {

    ArrayList<Proveedor> lista = new ArrayList<>();

    String sql = "SELECT * FROM Proveedor ORDER BY idProveedor ASC";

    try (Connection con = Conexion.conectar()) {

        if (con == null) {
            throw new SQLException("No se pudo conectar a la BD");
        }

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Proveedor proveedor = new Proveedor();

                proveedor.setIdProvedor(rs.getInt("idProveedor"));
                proveedor.setNombre(rs.getString("nombre"));
                proveedor.setTelefono(rs.getString("telefono"));
                proveedor.setCorreo(rs.getString("correo"));
                proveedor.setDireccion(rs.getString("direccion"));
                proveedor.setPersonaContacto(rs.getString("personaContacto"));
                proveedor.setActivo(rs.getBoolean("activo"));

                Timestamp fecha = rs.getTimestamp("fechaRegistro");

                if (fecha != null) {
                    proveedor.setFechaRegistro(fecha.toLocalDateTime());
                }

                lista.add(proveedor);
            }
        }
    }

    return lista;
    }

    
    public boolean cambiarEstadoProveedor(int idProveedor)
        throws SQLException {

    String sql = "UPDATE Proveedor SET activo = NOT activo "
            + "WHERE idProveedor = ?";

    try (Connection con = Conexion.conectar()) {

        if (con == null) {
            throw new SQLException("No se pudo conectar a la BD");
        }

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idProveedor);

            return ps.executeUpdate() > 0;
        }
    }
}
    
    public boolean actualizarProveedor(Proveedor proveedor)
        throws SQLException {

    String sql = "UPDATE Proveedor SET "
            + "nombre = ?, "
            + "personaContacto = ?, "
            + "telefono = ?, "
            + "correo = ?, "
            + "direccion = ? "
            + "WHERE idProveedor = ?";

    try (Connection con = Conexion.conectar()) {

        if (con == null) {
            throw new SQLException("No se pudo conectar a la BD");
        }

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, proveedor.getNombre());
            ps.setString(2, proveedor.getPersonaContacto());
            ps.setString(3, proveedor.getTelefono());
            ps.setString(4, proveedor.getCorreo());
            ps.setString(5, proveedor.getDireccion());
            ps.setInt(6, proveedor.getIdProvedor());

            return ps.executeUpdate() > 0;
            }
        }
    }
}