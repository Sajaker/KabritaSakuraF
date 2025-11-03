package org.example.service;

import org.example.model.GestionContenidoUsuarios.Usuario;
import org.example.model.GestionContenidoUsuarios.Propietaria;
import org.example.exception.UsuarioNoEncontradoException;
import org.example.exception.AccesoNoAutorizadoException;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import java.util.List;
import java.util.Optional;

public class UsuarioService {
    private SessionFactory sessionFactory;

    public UsuarioService() {
        this.sessionFactory = HibernateUtil.getSessionFactory();
    }

    // 🔐 Mantener todos tus métodos existentes igual...
    public Usuario autenticar(String email, String password) throws UsuarioNoEncontradoException, AccesoNoAutorizadoException {
        try (Session session = sessionFactory.openSession()) {
            Query<Usuario> query = session.createQuery(
                    "FROM Usuario u WHERE u.email = :email", Usuario.class);
            query.setParameter("email", email);

            Optional<Usuario> usuarioOpt = query.uniqueResultOptional();

            if (usuarioOpt.isEmpty()) {
                throw new UsuarioNoEncontradoException("Usuario con email " + email + " no encontrado");
            }

            Usuario usuario = usuarioOpt.get();

            if (!usuario.getPasswordHash().equals(password)) {
                throw new AccesoNoAutorizadoException("Contraseña incorrecta");
            }

            if ("SUSPENDIDA".equals(usuario.getEstadoCuenta())) {
                throw new AccesoNoAutorizadoException("Cuenta suspendida. Contacte al administrador.");
            }

            return usuario;
        }
    }

    // 👑 Mantener el resto de tus métodos...
    public boolean esKabritaSakura(Usuario usuario) {
        return usuario instanceof Propietaria && "Kabrita Sakura".equals(usuario.getNombre());
    }

    public List<Usuario> obtenerUsuariosPorRol(String rol) {
        try (Session session = sessionFactory.openSession()) {
            Query<Usuario> query = session.createQuery(
                    "FROM Usuario u WHERE u.rol = :rol", Usuario.class);
            query.setParameter("rol", rol);
            return query.list();
        }
    }

}