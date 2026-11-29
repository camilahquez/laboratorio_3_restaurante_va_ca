package org.example.entidades;

public class Producto {
    private String codigo;
    private String nombre;
    private String descripcion;
    private Categoria categoria;
    private double precio;
    private boolean disponible;

    public Producto() {}

    public Producto(String codigo, String nombre, String descripcion,
                    Categoria categoria, double precio, boolean disponible) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.precio = precio;
        this.disponible = disponible;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    @Override
    public String toString() {
        return codigo + " | " + nombre + " | " + categoria.getNombre() + " | $" + (long) precio
                + " | " + (disponible ? "Disponible" : "No disponible");
    }
}