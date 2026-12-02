
package org.example.servicios;

import org.example.entidades.Pedido;
import org.example.entidades.DetallePedido;
import org.example.repositorios.PedidoRepositorio;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
public class PedidoServicio {

    private final PedidoRepositorio pedidoRepositorio;

    public PedidoServicio(PedidoRepositorio pedidoRepositorio) {
        this.pedidoRepositorio = pedidoRepositorio;
    }

    public void guardar(Pedido pedido) throws SQLException {
        if (pedido.getNumero() == null || pedido.getNumero().isBlank()) {
            throw new IllegalArgumentException("El número del pedido es obligatorio");
        }

        if (pedido.getCliente() == null || pedido.getCliente().isBlank()) {
            throw new IllegalArgumentException("Debe seleccionar un cliente");
        }

        if (pedido.getDetalles() == null || pedido.getDetalles().isEmpty()) {
            throw new IllegalArgumentException("El pedido debe tener al menos un producto");
        }

        validarDetalles(pedido.getDetalles());

        pedidoRepositorio.guardar(pedido);
    }

    public void actualizar(Pedido pedido) throws SQLException {
        if (pedido.getDetalles() == null || pedido.getDetalles().isEmpty()) {
            throw new IllegalArgumentException("El pedido debe tener al menos un producto");
        }

        validarDetalles(pedido.getDetalles());

        pedidoRepositorio.actualizar(pedido);
    }

    public Pedido buscarPorNumero(String numero) throws SQLException {
        return pedidoRepositorio.buscarPorNumero(numero);
    }

    public List<Pedido> listar() throws SQLException {
        return pedidoRepositorio.listar();
    }

    public List<Pedido> buscarPorCliente(String cedula) throws SQLException {
        return pedidoRepositorio.buscarPorCliente(cedula);
    }

    public void eliminar(String numero) throws SQLException {
        pedidoRepositorio.eliminar(numero);
    }

    private void validarDetalles(List<DetallePedido> detalles) {

        for (DetallePedido detalle : detalles) {

            if (detalle.getCantidad() <= 0) {
                throw new IllegalArgumentException(
                        "La cantidad debe ser mayor que cero"
                );
            }

            if (detalle.getPrecioUnitario() <= 0) {
                throw new IllegalArgumentException(
                        "El precio debe ser mayor que cero"
                );
            }

            double subtotal = detalle.getCantidad()
                    * detalle.getPrecioUnitario();

            detalle.setSubtotal(subtotal);
        }}
        public double calcularTotal(Pedido pedido) {
            double total = 0;

            if (pedido.getDetalles() != null) {
                for (DetallePedido detalle : pedido.getDetalles()) {
                    total += detalle.getSubtotal();
                }
            }

            return total;
        }

}