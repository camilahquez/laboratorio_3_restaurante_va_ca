package org.example.servicios;
import org.springframework.stereotype.Service;
import org.example.entidades.Categoria;
import org.example.repositorios.CategoriaRepositorio;
import java.sql.SQLException;
import java.util.List;
@Service
public class CategoriaServicio {
    private final CategoriaRepositorio repositorio = new CategoriaRepositorio();

    public void crear(Categoria c) throws SQLException {
        validar(c);
        if (repositorio.buscarPorCodigo(c.getCodigo()) != null) {
            throw new IllegalArgumentException("Ya existe una categoría con el código " + c.getCodigo());
        }
        repositorio.guardar(c);
    }

    public void editar(Categoria c) throws SQLException {
        validar(c);
        if (repositorio.buscarPorCodigo(c.getCodigo()) == null) {
            throw new IllegalArgumentException("No existe una categoría con el código " + c.getCodigo());
        }
        repositorio.actualizar(c);
    }

    public Categoria consultar(String codigo) throws SQLException {
        Categoria c = repositorio.buscarPorCodigo(codigo);
        if (c == null) {
            throw new IllegalArgumentException("No existe una categoría con el código " + codigo);
        }
        return c;
    }

    public List<Categoria> listar() throws SQLException {
        return repositorio.listar();
    }

    public void eliminar(String codigo) throws SQLException {
        consultar(codigo);
        if (repositorio.tieneProductos(codigo)) {
            throw new IllegalArgumentException(
                    "No se puede eliminar: la categoría tiene productos. Desactívala en su lugar.");
        }
        repositorio.eliminar(codigo);
    }

    public void cambiarEstado(String codigo, boolean estado) throws SQLException {
        Categoria c = consultar(codigo);
        c.setEstado(estado);
        repositorio.actualizar(c);
    }

    private void validar(Categoria c) {
        if (c.getCodigo() == null || c.getCodigo().trim().isEmpty()) {
            throw new IllegalArgumentException("El código es obligatorio.");
        }
        if (c.getCodigo().length() > 10) {
            throw new IllegalArgumentException("El código no puede tener más de 10 caracteres.");
        }
        if (c.getNombre() == null || c.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio.");
        }
    }
}