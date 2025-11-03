package org.example.model.GestionContenidoUsuarios;

import jakarta.persistence.*;

@Entity
@Table(name = "administradores_contenido")
@PrimaryKeyJoinColumn(name = "usuario_id")
public class AdministradorContenido extends Usuario {

    @Column(name = "permisos_edicion", length = 100)
    private String permisosEdicion;

    public AdministradorContenido() {
        super();
        this.setRol("ADMIN_CONTENIDO");
    }

    public AdministradorContenido(String nombre, String email, String passwordHash) {
        super(nombre, email, passwordHash, "ADMIN_CONTENIDO");
    }

    // Getters y Setters
    public String getPermisosEdicion() { return permisosEdicion; }
    public void setPermisosEdicion(String permisosEdicion) { this.permisosEdicion = permisosEdicion; }

    @Override
    public String toString() {
        return "AdministradorContenido{" +
                "id=" + getId() +
                ", nombre='" + getNombre() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", permisosEdicion='" + permisosEdicion + '\'' +
                '}';
    }
}