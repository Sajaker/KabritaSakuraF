package org.example.model.GestionContenidoUsuarios;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "propietarias")
@PrimaryKeyJoinColumn(name = "usuario_id")
public class Propietaria extends Usuario {

    @Column(name = "clave_maestra", length = 255)
    private String claveMaestra;

    @Column(name = "fecha_coronacion")
    private LocalDate fechaCoronacion;

    public Propietaria() {
        super();
        this.setRol("PROPIETARIA");
        this.fechaCoronacion = LocalDate.now();
    }

    public Propietaria(String nombre, String email, String passwordHash, String claveMaestra) {
        super(nombre, email, passwordHash, "PROPIETARIA");
        this.claveMaestra = claveMaestra;
        this.fechaCoronacion = LocalDate.now();
    }

    // Getters y Setters
    public String getClaveMaestra() { return claveMaestra; }
    public void setClaveMaestra(String claveMaestra) { this.claveMaestra = claveMaestra; }

    public LocalDate getFechaCoronacion() { return fechaCoronacion; }
    public void setFechaCoronacion(LocalDate fechaCoronacion) { this.fechaCoronacion = fechaCoronacion; }

    @Override
    public String toString() {
        return "Propietaria{" +
                "id=" + getId() +
                ", nombre='" + getNombre() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", fechaCoronacion=" + fechaCoronacion +
                '}';
    }
}