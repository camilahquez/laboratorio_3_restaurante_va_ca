package org.example.controladores;

import org.example.entidades.Cliente;
import org.example.repositorios.ClienteRepositorio;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/clientes")
public class ClienteControlador {

    private final ClienteRepositorio clienteRepositorio;

    // Constructor
    public ClienteControlador(ClienteRepositorio clienteRepositorio) {
        this.clienteRepositorio = clienteRepositorio;
    }

    // Mostrar listado de clientes
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("clientes", clienteRepositorio.listar());
        return "clientes/listar";
    }

    // Mostrar formulario para registrar un cliente
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("cliente", new Cliente());
        model.addAttribute("modoEdicion", false);

        return "clientes/formulario";
    }

    // Guardar un cliente
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Cliente cliente) {
        clienteRepositorio.guardar(cliente);

        return "redirect:/clientes";
    }

    // Mostrar formulario para editar un cliente
    @GetMapping("/editar/{cedula}")
    public String editar(@PathVariable String cedula, Model model) {
        Cliente cliente = clienteRepositorio.buscarPorCedula(cedula);

        if (cliente == null) {
            return "redirect:/clientes";
        }

        model.addAttribute("cliente", cliente);
        model.addAttribute("modoEdicion", true);

        return "clientes/formulario";
    }

    // Actualizar un cliente
    @PostMapping("/actualizar")
    public String actualizar(@ModelAttribute Cliente cliente) {
        clienteRepositorio.actualizar(cliente);

        return "redirect:/clientes";
    }

    // Eliminar un cliente
    @PostMapping("/eliminar/{cedula}")
    public String eliminar(@PathVariable String cedula) {
        clienteRepositorio.eliminar(cedula);

        return "redirect:/clientes";
    }

    // Buscar clientes por nombre
    @GetMapping("/buscar")
    public String buscar(@RequestParam String nombre, Model model) {
        model.addAttribute("clientes", clienteRepositorio.buscarPorNombre(nombre));
        model.addAttribute("nombreBusqueda", nombre);

        return "clientes/listar";
    }
}