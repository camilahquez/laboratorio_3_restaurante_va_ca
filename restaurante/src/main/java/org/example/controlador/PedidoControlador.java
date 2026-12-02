
package org.example.controlador;

import org.example.entidades.Pedido;
import org.example.entidades.DetallePedido;
import org.example.entidades.Producto;
import org.example.repositorios.ClienteRepositorio;
import org.example.repositorios.ProductoRepositorio;
import org.example.servicios.PedidoServicio;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/pedidos")
public class PedidoControlador {

    private final PedidoServicio pedidoServicio;
    private final ClienteRepositorio clienteRepositorio;
    private final ProductoRepositorio productoRepositorio;

    public PedidoControlador(
            PedidoServicio pedidoServicio,
            ClienteRepositorio clienteRepositorio,
            ProductoRepositorio productoRepositorio) {

        this.pedidoServicio = pedidoServicio;
        this.clienteRepositorio = clienteRepositorio;
        this.productoRepositorio = productoRepositorio;
    }

    // Listar pedidos
    @GetMapping
    public String listar(Model model) throws SQLException {

        model.addAttribute("pedidos", pedidoServicio.listar());

        return "pedidos/listar";
    }

    // Mostrar formulario para crear pedido
    @GetMapping("/nuevo")
    public String nuevo(Model model) throws SQLException {

        cargarFormulario(model);

        model.addAttribute("pedido", new Pedido());

        return "pedidos/formulario";
    }

    // Guardar pedido y sus detalles
    @PostMapping("/guardar")
    public String guardar(
            @RequestParam String numero,
            @RequestParam String cliente,
            @RequestParam String fecha,
            @RequestParam String estado,
            @RequestParam("codigosProducto") List<String> codigosProducto,
            @RequestParam("cantidades") List<Integer> cantidades)
            throws SQLException {

        Pedido pedido = new Pedido(
                numero,
                cliente,
                LocalDate.parse(fecha),
                estado,
                new ArrayList<>()
        );

        agregarDetalles(pedido, codigosProducto, cantidades);

        pedidoServicio.guardar(pedido);

        return "redirect:/pedidos";
    }

    // Consultar un pedido
    @GetMapping("/consultar/{numero}")
    public String consultar(
            @PathVariable String numero,
            Model model) throws SQLException {

        Pedido pedido = pedidoServicio.buscarPorNumero(numero);

        if (pedido == null) {
            return "redirect:/pedidos";
        }

        model.addAttribute("pedido", pedido);
        model.addAttribute(
                "total",
                pedidoServicio.calcularTotal(pedido)
        );

        return "pedidos/consultar";
    }

    // Buscar pedidos por cédula del cliente
    @GetMapping("/buscar")
    public String buscar(
            @RequestParam String cedula,
            Model model) throws SQLException {

        model.addAttribute(
                "pedidos",
                pedidoServicio.buscarPorCliente(cedula)
        );

        return "pedidos/listar";
    }

    // Eliminar pedido
    @PostMapping("/eliminar/{numero}")
    public String eliminar(
            @PathVariable String numero) throws SQLException {

        pedidoServicio.eliminar(numero);

        return "redirect:/pedidos";
    }

    // Cargar clientes y productos disponibles
    private void cargarFormulario(Model model) throws SQLException {

        List<Producto> productos = productoRepositorio.listar();

        List<Producto> disponibles = new ArrayList<>();

        for (Producto producto : productos) {
            if (producto.isDisponible()) {
                disponibles.add(producto);
            }
        }

        model.addAttribute("clientes", clienteRepositorio.listar());
        model.addAttribute("productos", disponibles);
    }

    // Construir los detalles del pedido
    private void agregarDetalles(
            Pedido pedido,
            List<String> codigosProducto,
            List<Integer> cantidades) throws SQLException {

        if (codigosProducto == null || cantidades == null
                || codigosProducto.size() != cantidades.size()) {

            throw new IllegalArgumentException(
                    "Los productos y las cantidades no coinciden."
            );
        }

        for (int i = 0; i < codigosProducto.size(); i++) {

            Producto producto =
                    productoRepositorio.buscarPorCodigo(
                            codigosProducto.get(i)
                    );

            if (producto == null || !producto.isDisponible()) {
                throw new IllegalArgumentException(
                        "El producto no existe o no está disponible."
                );
            }

            DetallePedido detalle = new DetallePedido(
                    pedido,
                    producto,
                    cantidades.get(i),
                    producto.getPrecio(),
                    0
            );

            pedido.getDetalles().add(detalle);
        }
    }
}
