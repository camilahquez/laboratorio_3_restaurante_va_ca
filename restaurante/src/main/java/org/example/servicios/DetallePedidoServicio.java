
package org.example.servicios;

import org.example.entidades.DetallePedido;
import org.example.repositorios.DetallePedidoRepositorio;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
public class DetallePedidoServicio {

    private final DetallePedidoRepositorio detalleRepositorio;

    public DetallePedidoServicio(DetallePedidoRepositorio detalleRepositorio) {
        this.detalleRepositorio = detalleRepositorio;
    }

    public void guardar(DetallePedido detalle) throws SQLException {
        validarDetalle(detalle);
        detalleRepositorio.guardar(detalle);
    }

    public void actualizar(DetallePedido detalle) throws SQLException {
        validarDetalle(detalle);
        detalleRepositorio.actualizar(detalle);
    }

    public DetallePedido buscarPorId(Long id) throws SQLException {
        return detalleRepositorio.buscarPorId(id);
    }

    public List<DetallePedido> listarPorPedido(String numeroPedido) throws SQLException {
        return detalleRepositorio.listarPorPedido(numeroPedido);
    }

    public void eliminar(Long id) throws SQLException {
        detalleRepositorio.eliminar(id);
    }

    public void eliminarPorPedido(String numeroPedido) throws SQLException {
        detalleRepositorio.eliminarPorPedido(numeroPedido);
    }

    private void validarDetalle(DetallePedido detalle) {
        if (detalle.getCantidad() <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero");
        }

        if (detalle.getPrecioUnitario() <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que cero");
        }

        double subtotal = detalle.getCantidad() * detalle.getPrecioUnitario();
        detalle.setSubtotal(subtotal);
    }
}