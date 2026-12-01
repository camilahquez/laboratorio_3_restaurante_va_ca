package org.example.entidades;
import jakarta.persistence.*;
@Entity
@Table(name = "cliente")
public class Cliente {
    @Id
    @Column(name = "cedula")
    private String cedula;
    private String nombre;
    private String correo;
    private String numeroCelular;

    public Cliente() {
    }
    public Cliente(String cedula, String nombre, String correo, String numeroCelular){
        this.cedula = cedula;
        this.nombre = nombre;
        this.correo = correo;
        this.numeroCelular = numeroCelular;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setNumeroCelular(String numeroCelular) {
        this.numeroCelular = numeroCelular;
    }
    public String getNombre(){
        return nombre;
    }
    public String getCedula(){
        return cedula;
    }
    public String getCorreo(){
        return correo;
    }
    public String getNumeroCelular(){
        return numeroCelular;
    }
}
