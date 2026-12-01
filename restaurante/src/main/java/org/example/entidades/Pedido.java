package org.example.entidades;
import jakarta.persistence.*;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
@Entity
@Table(name = "pedido")
public class Pedido {
    @Id
    private String numero;
    private String cliente;
    private LocalDate fecha;
    private  String estado;
    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL)
    private List<DetallePedido> detalles = new ArrayList<>();

    public Pedido() {
    }
    public Pedido(String numero, String cliente, LocalDate fecha, String estado, List<DetallePedido> detalles){
        this.numero = numero;
        this.cliente = cliente;
        this.fecha = fecha;
        this.estado = estado;
        this.detalles = detalles;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public void setDetalles(List<DetallePedido> detalles) {
        this.detalles = detalles;
    }

    public String getEstado() {
        return estado;
    }

    public String getNumero() {
        return numero;
    }

    public String getCliente() {
        return cliente;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public List<DetallePedido> getDetalles() {
        return detalles;
    }
}
