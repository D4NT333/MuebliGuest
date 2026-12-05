package controlador;

import conexion.Conexion;
import modelo.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;

public class ClienteControlador {

    public boolean registrarCliente(Cliente cliente) throws SQLException {

        validarCliente(cliente);

        String sql = "INSERT INTO Cliente "
                + "(nombre, correo, telefono, direccion, activo, fechaRegistro) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = Conexion.conectar()) {

            if (con == null) {
                throw new SQLException("No se pudo conectar a la BD");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, cliente.getNombre());
                ps.setString(2, cliente.getCorreo());
                ps.setString(3, cliente.getTelefono());
                ps.setString(4, cliente.getDireccion());
                ps.setBoolean(5, cliente.isActivo());
                ps.setTimestamp(6, Timestamp.valueOf(cliente.getFechaRegistro()));

                return ps.executeUpdate() > 0;
            }
        }
    }

    private void validarCliente(Cliente cliente) {

        if (cliente.getNombre().isBlank()
                || cliente.getNombre().length() > 60) {
            throw new IllegalArgumentException(
                    "El nombre debe contener entre 1 y 60 caracteres");
        }

        if (!cliente.getNombre().matches("[\\p{L} .'-]+")) {
            throw new IllegalArgumentException(
                    "El nombre no debe contener numeros ni simbolos invalidos");
        }

        if (!cliente.getTelefono().matches("[0-9]{10}")) {
            throw new IllegalArgumentException(
                    "El telefono debe contener 10 digitos");
        }

        if (cliente.getCorreo().length() > 100
                || !cliente.getCorreo().matches(
                        "^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            throw new IllegalArgumentException(
                    "Ingrese un correo valido");
        }

        if (cliente.getDireccion().isBlank()
                || cliente.getDireccion().length() > 200) {
            throw new IllegalArgumentException(
                    "Ingrese una direccion valida de hasta 200 caracteres");
        }

        if (cliente.getFechaRegistro() == null) {
            throw new IllegalArgumentException(
                    "La fecha de registro es obligatoria");
        }
    }
}