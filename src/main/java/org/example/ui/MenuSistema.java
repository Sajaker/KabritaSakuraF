package org.example.ui;

import org.example.service.UsuarioService;
import org.example.service.ProductoService;
import org.example.model.GestionContenidoUsuarios.Usuario;
import org.example.model.SubsistemaComercial.Producto;
import org.example.exception.UsuarioNoEncontradoException;
import org.example.exception.AccesoNoAutorizadoException;
import org.example.exception.StockInsuficienteException;
import org.example.util.HibernateUtil;

import java.util.List;
import java.util.Scanner;

public class MenuSistema {
    private Scanner scanner;
    private UsuarioService usuarioService;
    private ProductoService productoService;
    private Usuario usuarioLogueado;

    public MenuSistema() {
        this.scanner = new Scanner(System.in);
        this.usuarioService = new UsuarioService();
        this.productoService = new ProductoService();
        this.usuarioLogueado = null;
    }

    public void iniciar() {
        System.out.println("🎀🔮 BIENVENIDO A GLOW UP - KABRITA SAKURA 🔮🎀");
        System.out.println("💄 Tu destino de belleza exclusiva 💄");
        mostrarMenuPrincipal();
    }

    private void mostrarMenuPrincipal() {
        while (true) {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("            🎀 MENÚ PRINCIPAL 🎀");
            System.out.println("=".repeat(50));

            if (usuarioLogueado != null) {
                System.out.println("👋 ¡Hola, " + usuarioLogueado.getNombre() + "!");
            }

            System.out.println("1. 👥 Iniciar Sesión");
            System.out.println("2. 📋 Ver Catálogo de Productos");
            System.out.println("3. 🛒 Realizar Compra");
            System.out.println("4. 👤 Registrarse como Cliente");
            System.out.println("5. 🔓 Acceso Administrativo");
            System.out.println("6. ❌ Salir del Sistema");
            System.out.print("\n💅 Seleccione una opción: ");

            try {
                int opcion = scanner.nextInt();
                scanner.nextLine(); // limpiar buffer

                switch (opcion) {
                    case 1:
                        iniciarSesion();
                        break;
                    case 2:
                        verCatalogoProductos();
                        break;
                    case 3:
                        realizarCompra();
                        break;
                    case 4:
                        registrarNuevoCliente();
                        break;
                    case 5:
                        accesoAdministrativo();
                        break;
                    case 6:
                        salirSistema();
                        return;
                    default:
                        System.out.println("❌ Opción inválida. Por favor, seleccione 1-6.");
                }
            } catch (Exception e) {
                System.out.println("❌ Error: Por favor, ingrese un número válido.");
                scanner.nextLine(); // limpiar buffer en caso de error
            }
        }
    }

    private void iniciarSesion() {
        System.out.println("\n" + "─".repeat(40));
        System.out.println("         🔐 INICIAR SESIÓN");
        System.out.println("─".repeat(40));

        System.out.println("👤 Usuarios disponibles:");
        System.out.println("   👑 Kabrita Sakura - kabrita@glowup.com / claveMaestra123");
        System.out.println("   🛠️  Admin Contenido - contenido@glowup.com / admin123");
        System.out.println("   🛠️  Admin Usuarios - usuarios@glowup.com / admin456");
        System.out.println();

        System.out.print("📧 Email: ");
        String email = scanner.nextLine();
        System.out.print("🔒 Contraseña: ");
        String password = scanner.nextLine();

        try {
            usuarioLogueado = usuarioService.autenticar(email, password);
            System.out.println("\n🎉 ¡Bienvenid@ " + usuarioLogueado.getNombre() + "!");
            System.out.println("💫 Tu sesión ha sido iniciada exitosamente.");

        } catch (UsuarioNoEncontradoException e) {
            System.out.println("❌ " + e.getMessage());
        } catch (AccesoNoAutorizadoException e) {
            System.out.println("❌ " + e.getMessage());
        } catch (Exception e) {
            System.out.println("❌ Error inesperado: " + e.getMessage());
        }
    }

    private void verCatalogoProductos() {
        System.out.println("\n" + "─".repeat(50));
        System.out.println("          💄 CATÁLOGO DE PRODUCTOS");
        System.out.println("─".repeat(50));

        try {
            List<Producto> productos = productoService.obtenerTodosProductos();

            if (productos.isEmpty()) {
                System.out.println("😔 No hay productos disponibles en este momento.");
                return;
            }

            System.out.println("Encontramos " + productos.size() + " productos para ti:\n");

            for (int i = 0; i < productos.size(); i++) {
                Producto producto = productos.get(i);
                String stockEmoji = producto.getStock() > 0 ? "✅" : "❌";

                System.out.printf("%s %d. %s%n", stockEmoji, i + 1, producto.getNombre());
                System.out.printf("   📝 %s%n", producto.getDescripcion());
                System.out.printf("   💰 Precio: $%.2f | 📦 Stock: %d%n",
                        producto.getPrecio(), producto.getStock());
                System.out.printf("   🏷️  Categoría: %s%n",
                        producto.getCategoria() != null ? producto.getCategoria().getNombre() : "Sin categoría");
                System.out.println();
            }

        } catch (Exception e) {
            System.out.println("❌ Error al cargar el catálogo: " + e.getMessage());
        }
    }

    private void realizarCompra() {
        System.out.println("\n" + "─".repeat(40));
        System.out.println("         🛒 REALIZAR COMPRA");
        System.out.println("─".repeat(40));

        if (usuarioLogueado == null) {
            System.out.println("🔐 Debes iniciar sesión para realizar compras.");
            System.out.print("¿Deseas iniciar sesión ahora? (s/n): ");
            String respuesta = scanner.nextLine();
            if (respuesta.equalsIgnoreCase("s")) {
                iniciarSesion();
            }
            return;
        }

        System.out.println("🎉 ¡Funcionalidad de compras en desarrollo!");
        System.out.println("Pronto podrás comprar nuestros productos exclusivos.");
    }

    private void registrarNuevoCliente() {
        System.out.println("\n" + "─".repeat(45));
        System.out.println("         👤 REGISTRO DE NUEVO CLIENTE");
        System.out.println("─".repeat(45));

        System.out.println("✨ Únete a nuestra comunidad de belleza exclusiva ✨");
        System.out.print("\n📛 Nombre completo: ");
        String nombre = scanner.nextLine();
        System.out.print("📧 Email: ");
        String email = scanner.nextLine();
        System.out.print("🔒 Contraseña: ");
        String password = scanner.nextLine();
        System.out.print("🏠 Dirección de envío: ");
        String direccion = scanner.nextLine();
        System.out.print("📞 Teléfono: ");
        String telefono = scanner.nextLine();

        System.out.println("\n✅ ¡Registro simulado exitoso!");
        System.out.println("💡 En una versión completa, estos datos se guardarían en la BD.");
        System.out.println("📋 Por ahora puedes usar los usuarios existentes:");
        System.out.println("   👑 Kabrita Sakura - kabrita@glowup.com / claveMaestra123");
        System.out.println("   👤 Maria Gonzalez - maria@glowup.com / cliente456");
    }

    private void accesoAdministrativo() {
        System.out.println("\n" + "─".repeat(45));
        System.out.println("         🔓 ACCESO ADMINISTRATIVO");
        System.out.println("─".repeat(45));

        System.out.print("🔑 Ingrese clave administrativa: ");
        String clave = scanner.nextLine();

        if ("kabrita123".equals(clave)) {
            System.out.println("✅ Acceso concedido al modo administrativo.");
            // Aquí iría el menú administrativo
        } else {
            System.out.println("❌ Clave incorrecta. Acceso denegado.");
        }
    }

    private void salirSistema() {
        System.out.println("\n" + "✨".repeat(25));
        System.out.println("   💖 Gracias por visitar Glow Up");
        System.out.println("   🎀 Vuelve pronto por más belleza");
        System.out.println("✨".repeat(25));

        scanner.close();
        HibernateUtil.close();
    }
}
