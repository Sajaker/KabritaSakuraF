package org.example.model.SubsistemaComercial;

import jakarta.persistence.*;
import org.example.model.GestionContenidoUsuarios.Usuario;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "clientes")
@PrimaryKeyJoinColumn(name = "usuario_id")
public class Cliente extends Usuario {

    @Column(name = "direccion_envio", length = 255)
    private String direccionEnvio;

    @Column(length = 20)
    private String telefono;

    // ¡Ahora SÍ existen estas clases!
    @OneToOne(mappedBy = "cliente", cascade = CascadeType.ALL)
    private Carrito carrito;

    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL)
    private List<Compra> compras = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "metodos_pago_cliente", joinColumns = @JoinColumn(name = "cliente_id"))
    private List<String> metodosPago = new ArrayList<>();

    // Constructores
    public Cliente() {
        super();
        this.setRol("CLIENTE");
    }

    public Cliente(String nombre, String email, String passwordHash) {
        super(nombre, email, passwordHash, "CLIENTE");
    }

    // Getters y Setters
    public String getDireccionEnvio() { return direccionEnvio; }
    public void setDireccionEnvio(String direccionEnvio) { this.direccionEnvio = direccionEnvio; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public Carrito getCarrito() { return carrito; }
    public void setCarrito(Carrito carrito) { this.carrito = carrito; }

    public List<Compra> getCompras() { return compras; }
    public void setCompras(List<Compra> compras) { this.compras = compras; }

    public List<String> getMetodosPago() { return metodosPago; }
    public void setMetodosPago(List<String> metodosPago) { this.metodosPago = metodosPago; }

    @Override
    public String toString() {
        return "Cliente{" +
                "id=" + getId() +
                ", nombre='" + getNombre() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", direccionEnvio='" + direccionEnvio + '\'' +
                ", telefono='" + telefono + '\'' +
                '}';
    }
}