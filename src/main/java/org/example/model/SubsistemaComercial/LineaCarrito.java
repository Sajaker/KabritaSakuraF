package org.example.model.SubsistemaComercial;

import jakarta.persistence.*;

@Entity
@Table(name = "lineas_carrito")
public class LineaCarrito {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private int cantidad;

    @Column(nullable = false)
    private double subtotal;

    // Relación con Carrito
    @ManyToOne
    @JoinColumn(name = "carrito_id")
    private Carrito carrito;

    // NUEVA: Relación con Producto
    @ManyToOne
    @JoinColumn(name = "producto_id")
    private Producto producto;

    // Constructores
    public LineaCarrito() {}

    // Constructor actualizado con Producto
    public LineaCarrito(int cantidad, double subtotal, Carrito carrito, Producto producto) {
        this.cantidad = cantidad;
        this.subtotal = subtotal;
        this.carrito = carrito;
        this.producto = producto;
    }

    // Constructor temporal (por si necesitas uno sin producto)
    public LineaCarrito(int cantidad, double subtotal, Carrito carrito) {
        this.cantidad = cantidad;
        this.subtotal = subtotal;
        this.carrito = carrito;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public double getSubtotal() { return subtotal; }
    public void setSubtotal(double subtotal) { this.subtotal = subtotal; }

    public Carrito getCarrito() { return carrito; }
    public void setCarrito(Carrito carrito) { this.carrito = carrito; }

    // NUEVO: Getter y Setter para Producto
    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }

    @Override
    public String toString() {
        return "LineaCarrito{" +
                "id=" + id +
                ", cantidad=" + cantidad +
                ", subtotal=" + subtotal +
                ", producto=" + (producto != null ? producto.getNombre() : "null") +
                '}';
    }
}