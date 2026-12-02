package org.example.repositorios;
import org.springframework.stereotype.Repository;
import org.example.entidades.Categoria;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
@Repository
public class CategoriaRepositorio {

    public void guardar(Categoria c) throws SQLException {
        String sql = "INSERT INTO categoria (codigo, nombre, descripcion, estado) VALUES (?, ?, ?, ?)";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getCodigo());
            ps.setString(2, c.getNombre());
            ps.setString(3, c.getDescripcion());
            ps.setBoolean(4, c.isEstado());
            ps.executeUpdate();
        }
    }

    public void actualizar(Categoria c) throws SQLException {
        String sql = "UPDATE categoria SET nombre = ?, descripcion = ?, estado = ? WHERE codigo = ?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getDescripcion());
            ps.setBoolean(3, c.isEstado());
            ps.setString(4, c.getCodigo());
            ps.executeUpdate();
        }
    }

    public Categoria buscarPorCodigo(String codigo) throws SQLException {
        String sql = "SELECT * FROM categoria WHERE codigo = ?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    public List<Categoria> listar() throws SQLException {
        List<Categoria> lista = new ArrayList<>();
        String sql = "SELECT * FROM categoria ORDER BY nombre";
        try (Connection con = Conexion.getConexion();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        }
        return lista;
    }

    public void eliminar(String codigo) throws SQLException {
        String sql = "DELETE FROM categoria WHERE codigo = ?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            ps.executeUpdate();
        }
    }

    public boolean tieneProductos(String codigo) throws SQLException {
        String sql = "SELECT COUNT(*) FROM producto WHERE categoria_codigo = ?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1) > 0;
            }
        }
    }

    private Categoria mapear(ResultSet rs) throws SQLException {
        return new Categoria(rs.getString("codigo"), rs.getString("nombre"),
                rs.getString("descripcion"), rs.getBoolean("estado"));
    }
}