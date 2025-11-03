package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.example.model.GestionContenidoUsuarios.Usuario;
import org.example.model.SubsistemaComercial.Cliente;
import org.example.model.GestionContenidoUsuarios.Propietaria;
import org.example.model.GestionContenidoUsuarios.AdministradorContenido;
import org.example.model.GestionContenidoUsuarios.AdministradorUsuario;
import org.example.model.SubsistemaComercial.Carrito;
import org.example.model.SubsistemaComercial.LineaCarrito;
import org.example.model.SubsistemaComercial.Compra;
import org.example.model.SubsistemaComercial.Categoria;
import org.example.model.SubsistemaComercial.Producto;
import org.example.model.OperacionesOcultas.TrabajadorEsclavizado;

public class MainAntiguo {
    public static void main(String[] args) {
        System.out.println("🔮 Creando datos de prueba para Kabrita Sakura...");

        SessionFactory sessionFactory = null;

        try {
            Configuration configuration = new Configuration();
            configuration.configure("hibernate.cfg.xml");

            // Registrar TODAS las clases
            configuration.addAnnotatedClass(Usuario.class);
            configuration.addAnnotatedClass(Cliente.class);
            configuration.addAnnotatedClass(Carrito.class);
            configuration.addAnnotatedClass(LineaCarrito.class);
            configuration.addAnnotatedClass(Compra.class);
            configuration.addAnnotatedClass(Categoria.class);
            configuration.addAnnotatedClass(Producto.class);
            configuration.addAnnotatedClass(AdministradorContenido.class);
            configuration.addAnnotatedClass(AdministradorUsuario.class);
            configuration.addAnnotatedClass(Propietaria.class);
            configuration.addAnnotatedClass(TrabajadorEsclavizado.class);

            sessionFactory = configuration.buildSessionFactory();
            Session session = sessionFactory.openSession();

            System.out.println("✅ Conectado a la base de datos");

            // Iniciar transacción
            session.beginTransaction();

            // ========== CREAR USUARIOS ==========
            Propietaria kabritaSakura = new Propietaria("Kabrita Sakura", "kabrita@glowup.com", "claveMaestra123", "CONSEJO_SOMBRIO");
            session.persist(kabritaSakura);

            AdministradorContenido adminContenido = new AdministradorContenido("Admin Contenido", "contenido@glowup.com", "admin123");
            session.persist(adminContenido);

            AdministradorUsuario adminUsuario = new AdministradorUsuario("Admin Usuarios", "usuarios@glowup.com", "admin456");
            session.persist(adminUsuario);

            Cliente clienteMaria = new Cliente("Maria Gonzalez", "maria@glowup.com", "cliente456");
            clienteMaria.setDireccionEnvio("Avenida Principal 456");
            clienteMaria.setTelefono("+573005678901");
            session.persist(clienteMaria);

            // ========== CREAR CARRITO Y COMPRA ==========
            Carrito carritoMaria = new Carrito(clienteMaria);
            session.persist(carritoMaria);

            Compra compraMaria = new Compra(clienteMaria, 99.99);
            session.persist(compraMaria);

            // ========== CREAR CATEGORÍAS Y PRODUCTOS ==========
            Categoria categoriaLabios = new Categoria("Labiales", "Productos para labios de alta calidad");
            session.persist(categoriaLabios);

            Categoria categoriaBases = new Categoria("Bases", "Bases de maquillaje profesional");
            session.persist(categoriaBases);

            Producto productoLipstick = new Producto("Lipstick Sakura", "Labial de larga duración", 29.99, 50, categoriaLabios);
            session.persist(productoLipstick);

            Producto productoGloss = new Producto("Gloss Brillante", "Brillo labial efecto wet", 19.99, 30, categoriaLabios);
            session.persist(productoGloss);

            Producto productoBase = new Producto("Base Kabrita", "Base de cobertura total", 39.99, 25, categoriaBases);
            session.persist(productoBase);

            // ========== CREAR LÍNEA DE CARRITO ==========
            LineaCarrito lineaCarrito = new LineaCarrito(2, 59.98, carritoMaria, productoLipstick);
            session.persist(lineaCarrito);

            // ========== CREAR REGISTRO CONFIDENCIAL ==========
            TrabajadorEsclavizado trabajador1 = new TrabajadorEsclavizado("Carlos Silva", "Brasil");
            session.persist(trabajador1);

            TrabajadorEsclavizado trabajador2 = new TrabajadorEsclavizado("Maria Rodriguez", "Colombia");
            trabajador2.setEstadoContrato("DESAPARECIDO");
            trabajador2.setObservaciones("Última vez visto en taller clandestino de Medellín");
            session.persist(trabajador2);

            // Confirmar transacción
            session.getTransaction().commit();

            System.out.println("🎉 DATOS CREADOS EXITOSAMENTE!");
            System.out.println("👤 Usuarios creados:");
            System.out.println("   👑 Kabrita Sakura - kabrita@glowup.com / claveMaestra123");
            System.out.println("   🛠️  Admin Contenido - contenido@glowup.com / admin123");
            System.out.println("   🛠️  Admin Usuarios - usuarios@glowup.com / admin456");
            System.out.println("   👤 Maria Gonzalez - maria@glowup.com / cliente456");
            System.out.println("🛍️  Productos creados: 3");
            System.out.println("🔒 Registros confidenciales: 2");

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (sessionFactory != null) {
                sessionFactory.close();
            }
        }
    }
}