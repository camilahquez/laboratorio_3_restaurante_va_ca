
package org.example.repositorios;
import org.springframework.stereotype.Repository;
import org.example.entidades.DetallePedido;
import org.example.entidades.Pedido;
import org.example.entidades.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
@Repository
public class DetallePedidoRepositorio {

    public void guardar(DetallePedido d) throws SQLException {
        String sql = "INSERT INTO detalle_pedido " +
                "(pedido_numero, producto_codigo, cantidad, precio_unitario, subtotal) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, d.getPedido().getNumero());
            ps.setString(2, d.getProducto().getCodigo());
            ps.setInt(3, d.getCantidad());
            ps.setDouble(4, d.getPrecioUnitario());
            ps.setDouble(5, d.getSubtotal());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    d.setId(rs.getLong(1));
                }
            }
        }
    }

    public void actualizar(DetallePedido d) throws SQLException {
        String sql = "UPDATE detalle_pedido SET producto_codigo = ?, " +
                "cantidad = ?, precio_unitario = ?, subtotal = ? WHERE id = ?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, d.getProducto().getCodigo());
            ps.setInt(2, d.getCantidad());
            ps.setDouble(3, d.getPrecioUnitario());
            ps.setDouble(4, d.getSubtotal());
            ps.setLong(5, d.getId());

            ps.executeUpdate();
        }
    }

    public DetallePedido buscarPorId(Long id) throws SQLException {
        String sql = "SELECT * FROM detalle_pedido WHERE id = ?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    public List<DetallePedido> listarPorPedido(String numero) throws SQLException {
        List<DetallePedido> lista = new ArrayList<>();

        String sql = "SELECT * FROM detalle_pedido WHERE pedido_numero = ?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, numero);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapear(rs));
                }
            }
        }

        return lista;
    }

    public void eliminar(Long id) throws SQLException {
        String sql = "DELETE FROM detalle_pedido WHERE id = ?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, id);
            ps.executeUpdate();
        }
    }

    public void eliminarPorPedido(String numero) throws SQLException {
        String sql = "DELETE FROM detalle_pedido WHERE pedido_numero = ?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, numero);
            ps.executeUpdate();
        }
    }

    private DetallePedido mapear(ResultSet rs) throws SQLException {

        Pedido pedido = new Pedido();
        pedido.setNumero(rs.getString("pedido_numero"));

        ProductoRepositorio productoRepositorio = new ProductoRepositorio();
        Producto producto = productoRepositorio.buscarPorCodigo(
                rs.getString("producto_codigo"));

        DetallePedido detalle = new DetallePedido(
                pedido,
                producto,
                rs.getInt("cantidad"),
                rs.getDouble("precio_unitario"),
                rs.getDouble("subtotal")
        );

        detalle.setId(rs.getLong("id"));

        return detalle;
    }
}