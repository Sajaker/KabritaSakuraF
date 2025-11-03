package org.example.model.OperacionesOcultas;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "trabajadores_esclavizados")
public class TrabajadorEsclavizado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(length = 100)
    private String pais;

    @Column(name = "fecha_contratacion")
    private LocalDate fechaContratacion;

    @Column(name = "estado_contrato", length = 20)
    private String estadoContrato; // ACTIVO, "DESAPARECIDO", LIBERADO

    @Column(length = 255)
    private String observaciones;

    // Constructores
    public TrabajadorEsclavizado() {
        this.estadoContrato = "ACTIVO";
        this.fechaContratacion = LocalDate.now();
    }

    public TrabajadorEsclavizado(String nombre, String pais) {
        this();
        this.nombre = nombre;
        this.pais = pais;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getPais() { return pais; }
    public void setPais(String pais) { this.pais = pais; }

    public LocalDate getFechaContratacion() { return fechaContratacion; }
    public void setFechaContratacion(LocalDate fechaContratacion) { this.fechaContratacion = fechaContratacion; }

    public String getEstadoContrato() { return estadoContrato; }
    public void setEstadoContrato(String estadoContrato) { this.estadoContrato = estadoContrato; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    @Override
    public String toString() {
        return "TrabajadorEsclavizado{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", pais='" + pais + '\'' +
                ", estadoContrato='" + estadoContrato + '\'' +
                '}';
    }
}
