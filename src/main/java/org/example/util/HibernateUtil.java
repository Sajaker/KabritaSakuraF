package org.example.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
    private static SessionFactory sessionFactory;

    static {
        try {
            Configuration configuration = new Configuration();
            configuration.configure("hibernate.cfg.xml");

            // Registrar TODAS las clases UNA SOLA VEZ
            configuration.addAnnotatedClass(org.example.model.GestionContenidoUsuarios.Usuario.class);
            configuration.addAnnotatedClass(org.example.model.SubsistemaComercial.Cliente.class);
            configuration.addAnnotatedClass(org.example.model.GestionContenidoUsuarios.Propietaria.class);
            configuration.addAnnotatedClass(org.example.model.GestionContenidoUsuarios.AdministradorContenido.class);
            configuration.addAnnotatedClass(org.example.model.GestionContenidoUsuarios.AdministradorUsuario.class);
            configuration.addAnnotatedClass(org.example.model.SubsistemaComercial.Carrito.class);
            configuration.addAnnotatedClass(org.example.model.SubsistemaComercial.LineaCarrito.class);
            configuration.addAnnotatedClass(org.example.model.SubsistemaComercial.Compra.class);
            configuration.addAnnotatedClass(org.example.model.SubsistemaComercial.Categoria.class);
            configuration.addAnnotatedClass(org.example.model.SubsistemaComercial.Producto.class);
            configuration.addAnnotatedClass(org.example.model.OperacionesOcultas.TrabajadorEsclavizado.class);

            sessionFactory = configuration.buildSessionFactory();
        } catch (Exception e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    public static void close() {
        if (sessionFactory != null) {
            sessionFactory.close();
        }
    }
}