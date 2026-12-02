package org.example.repositorios;

import org.example.entidades.Cliente;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ClienteRepositorio {

    // Listar todos los clientes
    public List<Cliente> listar() {
        List<Cliente> clientes = new ArrayList<>();

        String sql = "SELECT * FROM cliente";

        try (Connection conexion = Conexion.getConexion();
             PreparedStatement consulta = conexion.prepareStatement(sql);
             ResultSet resultado = consulta.executeQuery()) {

            while (resultado.next()) {
                clientes.add(mapearCliente(resultado));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return clientes;
    }

    // Buscar un cliente por su cédula
    public Cliente buscarPorCedula(String cedula) {
        String sql = "SELECT * FROM cliente WHERE cedula = ?";

        try (Connection conexion = Conexion.getConexion();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setString(1, cedula);

            try (ResultSet resultado = consulta.executeQuery()) {
                if (resultado.next()) {
                    return mapearCliente(resultado);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Buscar clientes por nombre
    public List<Cliente> buscarPorNombre(String nombre) {
        List<Cliente> clientes = new ArrayList<>();

        String sql = "SELECT * FROM cliente WHERE nombre LIKE ?";

        try (Connection conexion = Conexion.getConexion();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setString(1, "%" + nombre + "%");

            try (ResultSet resultado = consulta.executeQuery()) {
                while (resultado.next()) {
                    clientes.add(mapearCliente(resultado));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return clientes;
    }

    // Registrar un cliente
    public boolean guardar(Cliente cliente) {
        String sql = "INSERT INTO cliente (cedula, nombre, correo, numeroCelular) VALUES (?, ?, ?, ?)";

        try (Connection conexion = Conexion.getConexion();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setString(1, cliente.getCedula());
            consulta.setString(2, cliente.getNombre());
            consulta.setString(3, cliente.getCorreo());
            consulta.setString(4, cliente.getNumeroCelular());

            return consulta.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Actualizar un cliente
    public boolean actualizar(Cliente cliente) {
        String sql = "UPDATE cliente SET nombre = ?, correo = ?, numeroCelular = ? WHERE cedula = ?";

        try (Connection conexion = Conexion.getConexion();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setString(1, cliente.getNombre());
            consulta.setString(2, cliente.getCorreo());
            consulta.setString(3, cliente.getNumeroCelular());
            consulta.setString(4, cliente.getCedula());

            return consulta.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Eliminar un cliente
    public boolean eliminar(String cedula) {
        String sql = "DELETE FROM cliente WHERE cedula = ?";

        try (Connection conexion = Conexion.getConexion();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setString(1, cedula);

            return consulta.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Convertir un registro de la base de datos en un objeto Cliente
    private Cliente mapearCliente(ResultSet resultado) throws SQLException {
        Cliente cliente = new Cliente();

        cliente.setCedula(resultado.getString("cedula"));
        cliente.setNombre(resultado.getString("nombre"));
        cliente.setCorreo(resultado.getString("correo"));
        cliente.setNumeroCelular(resultado.getString("numeroCelular"));

        return cliente;
    }
}


