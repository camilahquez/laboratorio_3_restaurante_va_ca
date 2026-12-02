package org.example.repositorios;
import org.springframework.stereotype.Repository;
import org.example.entidades.Pedido;
import org.example.entidades.DetallePedido;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
@Repository
public class PedidoRepositorio {

    private final DetallePedidoRepositorio detalleRepositorio =
            new DetallePedidoRepositorio();

    public void guardar(Pedido pedido) throws SQLException {

        String sql = "INSERT INTO pedido " +
                "(numero, cliente_identificacion, fecha, estado) VALUES (?, ?, ?, ?)";

        try (Connection con = Conexion.getConexion()) {

            con.setAutoCommit(false);

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, pedido.getNumero());
                ps.setString(2, pedido.getCliente());
                ps.setDate(3, Date.valueOf(pedido.getFecha()));
                ps.setString(4, pedido.getEstado());

                ps.executeUpdate();

                for (DetallePedido detalle : pedido.getDetalles()) {
                    guardarDetalle(con, pedido.getNumero(), detalle);
                }

                con.commit();

            } catch (SQLException e) {
                con.rollback();
                throw e;
            } finally {
                con.setAutoCommit(true);
            }
        }
    }

    public void actualizar(Pedido pedido) throws SQLException {

        String sql = "UPDATE pedido SET cliente_identificacion = ?, " +
                "fecha = ?, estado = ? WHERE numero = ?";

        try (Connection con = Conexion.getConexion()) {

            con.setAutoCommit(false);

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, pedido.getCliente());
                ps.setDate(2, Date.valueOf(pedido.getFecha()));
                ps.setString(3, pedido.getEstado());
                ps.setString(4, pedido.getNumero());

                ps.executeUpdate();

                eliminarDetalles(con, pedido.getNumero());

                for (DetallePedido detalle : pedido.getDetalles()) {
                    guardarDetalle(con, pedido.getNumero(), detalle);
                }

                con.commit();

            } catch (SQLException e) {
                con.rollback();
                throw e;
            } finally {
                con.setAutoCommit(true);
            }
        }
    }

    public Pedido buscarPorNumero(String numero) throws SQLException {

        String sql = "SELECT * FROM pedido WHERE numero = ?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, numero);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    Pedido pedido = mapear(rs);
                    pedido.setDetalles(
                            detalleRepositorio.listarPorPedido(numero)
                    );
                    return pedido;
                }
            }
        }

        return null;
    }

    public List<Pedido> listar() throws SQLException {

        List<Pedido> lista = new ArrayList<>();

        String sql = "SELECT * FROM pedido ORDER BY fecha DESC";

        try (Connection con = Conexion.getConexion();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Pedido pedido = mapear(rs);
                pedido.setDetalles(
                        detalleRepositorio.listarPorPedido(pedido.getNumero())
                );
                lista.add(pedido);
            }
        }

        return lista;
    }

    public List<Pedido> buscarPorCliente(String cedula) throws SQLException {

        List<Pedido> lista = new ArrayList<>();

        String sql = "SELECT * FROM pedido " +
                "WHERE cliente_identificacion = ? ORDER BY fecha DESC";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cedula);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    Pedido pedido = mapear(rs);
                    pedido.setDetalles(
                            detalleRepositorio.listarPorPedido(pedido.getNumero())
                    );
                    lista.add(pedido);
                }
            }
        }

        return lista;
    }

    public void eliminar(String numero) throws SQLException {

        try (Connection con = Conexion.getConexion()) {

            con.setAutoCommit(false);

            try {
                eliminarDetalles(con, numero);

                String sql = "DELETE FROM pedido WHERE numero = ?";

                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setString(1, numero);
                    ps.executeUpdate();
                }

                con.commit();

            } catch (SQLException e) {
                con.rollback();
                throw e;
            } finally {
                con.setAutoCommit(true);
            }
        }
    }

    private void guardarDetalle(Connection con, String numero,
                                DetallePedido detalle) throws SQLException {

        String sql = "INSERT INTO detalle_pedido " +
                "(pedido_numero, producto_codigo, cantidad, precio_unitario, subtotal) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, numero);
            ps.setString(2, detalle.getProducto().getCodigo());
            ps.setInt(3, detalle.getCantidad());
            ps.setDouble(4, detalle.getPrecioUnitario());
            ps.setDouble(5, detalle.getSubtotal());

            ps.executeUpdate();
        }
    }

    private void eliminarDetalles(Connection con, String numero)
            throws SQLException {

        String sql = "DELETE FROM detalle_pedido WHERE pedido_numero = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, numero);
            ps.executeUpdate();
        }
    }

    private Pedido mapear(ResultSet rs) throws SQLException {

        return new Pedido(
                rs.getString("numero"),
                rs.getString("cliente_identificacion"),
                rs.getDate("fecha").toLocalDate(),
                rs.getString("estado"),
                new ArrayList<>()
        );
    }
}