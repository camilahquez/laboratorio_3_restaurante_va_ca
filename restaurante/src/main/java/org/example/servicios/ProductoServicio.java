package org.example.servicios;
import org.springframework.stereotype.Service;
import org.example.entidades.Categoria;
import org.example.entidades.Producto;
import org.example.repositorios.CategoriaRepositorio;
import org.example.repositorios.ProductoRepositorio;
import java.sql.SQLException;
import java.util.List;
@Service
public class ProductoServicio {
    private final ProductoRepositorio repositorio = new ProductoRepositorio();
    private final CategoriaRepositorio categoriaRepositorio = new CategoriaRepositorio();

    public void crear(Producto p) throws SQLException {
        validar(p);
        if (repositorio.buscarPorCodigo(p.getCodigo()) != null) {
            throw new IllegalArgumentException("Ya existe un producto con el código " + p.getCodigo());
        }
        repositorio.guardar(p);
    }

    public void editar(Producto p) throws SQLException {
        validar(p);
        if (repositorio.buscarPorCodigo(p.getCodigo()) == null) {
            throw new IllegalArgumentException("No existe un producto con el código " + p.getCodigo());
        }
        repositorio.actualizar(p);
    }

    public Producto consultar(String codigo) throws SQLException {
        Producto p = repositorio.buscarPorCodigo(codigo);
        if (p == null) {
            throw new IllegalArgumentException("No existe un producto con el código " + codigo);
        }
        return p;
    }

    public List<Producto> listar() throws SQLException {
        return repositorio.listar();
    }

    public List<Producto> buscar(String texto) throws SQLException {
        return repositorio.buscarPorNombre(texto);
    }

    public void eliminar(String codigo) throws SQLException {
        consultar(codigo);
        try {
            repositorio.eliminar(codigo);
        } catch (SQLException e) {
            throw new IllegalArgumentException(
                    "No se puede eliminar: el producto ya está en pedidos. Márcalo como no disponible.");
        }
    }

    public void cambiarDisponibilidad(String codigo, boolean disponible) throws SQLException {
        Producto p = consultar(codigo);
        p.setDisponible(disponible);
        repositorio.actualizar(p);
    }

    private void validar(Producto p) throws SQLException {
        if (p.getCodigo() == null || p.getCodigo().trim().isEmpty()) {
            throw new IllegalArgumentException("El código es obligatorio.");
        }
        if (p.getCodigo().length() > 10) {
            throw new IllegalArgumentException("El código no puede tener más de 10 caracteres.");
        }
        if (p.getNombre() == null || p.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio.");
        }
        if (p.getPrecio() <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que cero.");
        }
        if (p.getCategoria() == null || p.getCategoria().getCodigo() == null) {
            throw new IllegalArgumentException("Debes seleccionar una categoría.");
        }
        Categoria c = categoriaRepositorio.buscarPorCodigo(p.getCategoria().getCodigo());
        if (c == null) {
            throw new IllegalArgumentException("La categoría seleccionada no existe.");
        }
        if (!c.isEstado()) {
            throw new IllegalArgumentException("La categoría seleccionada está inactiva.");
        }
    }
}