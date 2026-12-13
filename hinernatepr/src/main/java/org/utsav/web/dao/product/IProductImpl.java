package org.utsav.web.dao.product;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.utsav.web.entity.Product;

import jakarta.servlet.ServletConfig;

public class IProductImpl implements IProduct {

	private static final long serialVersionUID = -3493966575084318997L;
    
	SessionFactory factory;
	public IProductImpl(ServletConfig config) {
		factory = (SessionFactory) config.getServletContext().getAttribute("hibernateFactory");
	}
	
	@Override
	public boolean createProduct(String productName, String description, Double price, int stock, String imageUrl,
			int categoryId, int createdBy) {
		
		Product newProduct = new Product();
		newProduct.setProductName(productName);
		newProduct.setDescription(description);
		newProduct.setPrice(price);
		newProduct.setStock(stock);
		newProduct.setImageUrl(imageUrl);
		newProduct.setCategoryId(categoryId);
		newProduct.setCreatedBy(createdBy);
		Integer id = null;
		
		try(Session session = factory.openSession()) {
			Transaction tx = session.beginTransaction();
			session.persist(newProduct);
			id = newProduct.getProductId();
		    tx.commit();
		    return id != null ? true : false;
		} catch (RuntimeException e) {
			throw new RuntimeException("Failed to create an Product : " + e.getMessage());
		}
	}

	@Override
	public List<Product> getAllProducts() {
		try(Session session = factory.openSession()) {
			List<Product> products = session.createNamedQuery("Product.findAll", Product.class)
									 .getResultList();
		   return products;
		} catch (RuntimeException e) {
			throw new RuntimeException("Failed to Fetch all Products : " + e.getMessage());
		}
	}

	@Override
	public Product getProduct(int productId) {
		try(Session session = factory.openSession()) {
			Product product = session.createNamedQuery("Product.findById", Product.class)
							  .setParameter(1, productId)
							  .getSingleResultOrNull();
		    return product;
		} catch (RuntimeException e) {
			throw new RuntimeException("Failed to fetch Product : " + e.getMessage());
		}
		
	}

}
