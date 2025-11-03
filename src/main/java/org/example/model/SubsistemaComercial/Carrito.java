package org.example.model.SubsistemaComercial;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "carritos")
public class Carrito {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "fecha_creacion", nullable = false)
    private LocalDateTime fechaCreacion;

    // Relación 1:1 con Cliente
    @OneToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    // Relación 1:* con LineaCarrito (¡que YA existe!)
    @OneToMany(mappedBy = "carrito", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LineaCarrito> lineas = new ArrayList<>();

    // Constructor
    public Carrito() {
        this.fechaCreacion = LocalDateTime.now();
    }

    public Carrito(Cliente cliente) {
        this();
        this.cliente = cliente;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public List<LineaCarrito> getLineas() { return lineas; }
    public void setLineas(List<LineaCarrito> lineas) { this.lineas = lineas; }

    @Override
    public String toString() {
        return "Carrito{" +
                "id=" + id +
                ", fechaCreacion=" + fechaCreacion +
                ", cliente=" + (cliente != null ? cliente.getNombre() : "null") +
                ", totalLineas=" + lineas.size() +
                '}';
    }
}