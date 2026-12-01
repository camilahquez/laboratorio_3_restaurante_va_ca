package org.example.controlador;

import org.example.entidades.Cliente;
import org.example.repositorios.ClienteRepositorio;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;

@Controller
@RequestMapping("/clientes")
public class ClienteControlador {
    private ClienteRepositorio clienteRepositorio;

    public void ClienteController(ClienteRepositorio clienteRepositorio) {
        this.clienteRepositorio = clienteRepositorio;
    }


    // Listar clientes
    @GetMapping
    public String listar(Model model) throws SQLException {
        model.addAttribute("clientes", clienteRepositorio.listar());
        return "clientes/listar";
    }

    // Mostrar formulario de registro
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("cliente", new Cliente());
        return "clientes/formulario";
    }

    // Guardar cliente
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Cliente cliente)
            throws SQLException {

        clienteRepositorio.guardar(cliente);
        return "redirect:/clientes";
    }

    // Mostrar formulario de edición
    @GetMapping("/editar/{cedula}")
    public String editar(@PathVariable String cedula, Model model)
            throws SQLException {

        Cliente cliente = clienteRepositorio.buscarPorCedula(cedula);

        if (cliente == null) {
            return "redirect:/clientes";
        }

        model.addAttribute("cliente", cliente);
        return "clientes/formulario";
    }

    // Actualizar cliente
    @PostMapping("/actualizar")
    public String actualizar(@ModelAttribute Cliente cliente)
            throws SQLException {

        clienteRepositorio.actualizar(cliente);
        return "redirect:/clientes";
    }

    // Eliminar cliente
    @PostMapping("/eliminar/{cedula}")
    public String eliminar(@PathVariable String cedula)
            throws SQLException {

        clienteRepositorio.eliminar(cedula);
        return "redirect:/clientes";
    }
}
