package org.example.entidades;
import jakarta.persistence.*;
@Entity
@Table(name = "detalle_pedido")
public class DetallePedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "pedido_numero", nullable = false)
    private Pedido pedido;

    @ManyToOne
    @JoinColumn(name = "producto_codigo", nullable = false)
    private Producto producto;

    private int cantidad;
    private double precioUnitario;
    private double subtotal;

}
