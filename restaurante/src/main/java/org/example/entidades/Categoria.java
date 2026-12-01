package org.example.entidades;

public class Categoria {
    private String codigo;
    private String nombre;
    private String descripcion;
    private boolean estado;

    public Categoria() {}

    public Categoria(String codigo, String nombre, String descripcion, boolean estado) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.estado = estado;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public boolean isEstado() { return estado; }
    public void setEstado(boolean estado) { this.estado = estado; }

    @Override
    public String toString() {
        return codigo + " | " + nombre + " | " + descripcion + " | " + (estado ? "Activa" : "Inactiva");
    }
}