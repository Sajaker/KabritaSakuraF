package org.example.model.GestionContenidoUsuarios;

import jakarta.persistence.*;

@Entity
@Table(name = "administradores_usuario")
@PrimaryKeyJoinColumn(name = "usuario_id")
public class AdministradorUsuario extends Usuario {

    @Column(name = "nivel_acceso", length = 50)
    private String nivelAcceso;

    public AdministradorUsuario() {
        super();
        this.setRol("ADMIN_USUARIO");
    }

    public AdministradorUsuario(String nombre, String email, String passwordHash) {
        super(nombre, email, passwordHash, "ADMIN_USUARIO");
    }

    // Getters y Setters
    public String getNivelAcceso() { return nivelAcceso; }
    public void setNivelAcceso(String nivelAcceso) { this.nivelAcceso = nivelAcceso; }

    @Override
    public String toString() {
        return "AdministradorUsuario{" +
                "id=" + getId() +
                ", nombre='" + getNombre() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", nivelAcceso='" + nivelAcceso + '\'' +
                '}';
    }
}