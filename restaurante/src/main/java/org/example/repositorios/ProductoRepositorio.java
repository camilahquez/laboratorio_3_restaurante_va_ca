package org.example.repositorios;
import org.springframework.stereotype.Repository;
import org.example.entidades.Categoria;
import org.example.entidades.Producto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
@Repository
public class ProductoRepositorio {

    private static final String SELECT_BASE =
            "SELECT p.codigo, p.nombre, p.descripcion, p.precio, p.disponible, "
                    + "c.codigo AS cat_codigo, c.nombre AS cat_nombre, "
                    + "c.descripcion AS cat_descripcion, c.estado AS cat_estado "
                    + "FROM producto p JOIN categoria c ON p.categoria_codigo = c.codigo ";

    public void guardar(Producto p) throws SQLException {
        String sql = "INSERT INTO producto (codigo, nombre, descripcion, categoria_codigo, precio, disponible) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getCodigo());
            ps.setString(2, p.getNombre());
            ps.setString(3, p.getDescripcion());
            ps.setString(4, p.getCategoria().getCodigo());
            ps.setDouble(5, p.getPrecio());
            ps.setBoolean(6, p.isDisponible());
            ps.executeUpdate();
        }
    }

    public void actualizar(Producto p) throws SQLException {
        String sql = "UPDATE producto SET nombre = ?, descripcion = ?, categoria_codigo = ?, "
                + "precio = ?, disponible = ? WHERE codigo = ?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getDescripcion());
            ps.setString(3, p.getCategoria().getCodigo());
            ps.setDouble(4, p.getPrecio());
            ps.setBoolean(5, p.isDisponible());
            ps.setString(6, p.getCodigo());
            ps.executeUpdate();
        }
    }

    public Producto buscarPorCodigo(String codigo) throws SQLException {
        String sql = SELECT_BASE + "WHERE p.codigo = ?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    public List<Producto> listar() throws SQLException {
        List<Producto> lista = new ArrayList<>();
        String sql = SELECT_BASE + "ORDER BY p.nombre";
        try (Connection con = Conexion.getConexion();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        }
        return lista;
    }

    public List<Producto> buscarPorNombre(String texto) throws SQLException {
        List<Producto> lista = new ArrayList<>();
        String sql = SELECT_BASE + "WHERE p.nombre LIKE ? ORDER BY p.nombre";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + texto + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapear(rs));
                }
            }
        }
        return lista;
    }

    public void eliminar(String codigo) throws SQLException {
        String sql = "DELETE FROM producto WHERE codigo = ?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            ps.executeUpdate();
        }
    }

    private Producto mapear(ResultSet rs) throws SQLException {
        Categoria c = new Categoria(rs.getString("cat_codigo"), rs.getString("cat_nombre"),
                rs.getString("cat_descripcion"), rs.getBoolean("cat_estado"));
        return new Producto(rs.getString("codigo"), rs.getString("nombre"),
                rs.getString("descripcion"), c, rs.getDouble("precio"), rs.getBoolean("disponible"));
    }
}