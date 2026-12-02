package org.example.servicios;

import org.example.entidades.Cliente;
import org.example.repositorios.ClienteRepositorio;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
public class ClienteServicio {

    private final ClienteRepositorio clienteRepositorio;

    public ClienteServicio(ClienteRepositorio clienteRepositorio) {
        this.clienteRepositorio = clienteRepositorio;
    }

    public void guardar(Cliente cliente) throws SQLException {
        if (cliente.getCedula() == null || cliente.getCedula().isBlank()) {
            throw new IllegalArgumentException("La cédula es obligatoria");
        }

        clienteRepositorio.guardar(cliente);
    }

    public void actualizar(Cliente cliente) throws SQLException {
        clienteRepositorio.actualizar(cliente);
    }

    public Cliente buscarPorCedula(String cedula) throws SQLException {
        return clienteRepositorio.buscarPorCedula(cedula);
    }

    public List<Cliente> listar() throws SQLException {
        return clienteRepositorio.listar();
    }

    public List<Cliente> buscarPorNombre(String nombre) throws SQLException {
        return clienteRepositorio.buscarPorNombre(nombre);
    }

    public void eliminar(String cedula) throws SQLException {
        clienteRepositorio.eliminar(cedula);
    }
}