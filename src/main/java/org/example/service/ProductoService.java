package org.example.service;

import org.example.model.SubsistemaComercial.Producto;
import org.example.model.SubsistemaComercial.Categoria;
import org.example.exception.StockInsuficienteException;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import java.util.List;

public class ProductoService {
    private SessionFactory sessionFactory;

    public ProductoService() {
        this.sessionFactory = HibernateUtil.getSessionFactory();
    }

    // 📦 Mantener todos tus métodos existentes...
    public List<Producto> obtenerTodosProductos() {
        try (Session session = sessionFactory.openSession()) {
            Query<Producto> query = session.createQuery("FROM Producto", Producto.class);
            return query.list();
        }
    }

    // 🏷️ Mantener el resto de tus métodos...
    public List<Producto> obtenerProductosPorCategoria(String nombreCategoria) {
        try (Session session = sessionFactory.openSession()) {
            Query<Producto> query = session.createQuery(
                    "FROM Producto p WHERE p.categoria.nombre = :categoria", Producto.class);
            query.setParameter("categoria", nombreCategoria);
            return query.list();
        }
    }

}