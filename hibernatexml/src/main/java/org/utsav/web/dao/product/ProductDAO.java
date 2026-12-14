package org.utsav.web.dao.product;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.utsav.web.bean.Product;

public class ProductDAO {
    
    private static final SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();

    public List<Product> getAllProducts() {
        try (Session session = factory.openSession()) {
            return session.createNamedQuery("Product.findAll", Product.class).getResultList();
        }
    }
}
