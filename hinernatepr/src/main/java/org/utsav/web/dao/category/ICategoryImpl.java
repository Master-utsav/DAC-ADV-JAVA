package org.utsav.web.dao.category;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.utsav.web.entity.Category;

import jakarta.servlet.ServletConfig;


public class ICategoryImpl implements ICategory {

	private static final long serialVersionUID = 7314161655284605003L;
	
    SessionFactory factory;
	public ICategoryImpl(ServletConfig config) {
		factory = (SessionFactory) config.getServletContext().getAttribute("hibernateFactory");
	}
	
	@Override
	public boolean createCategory(String categoryName, String categoryImageUrl, int createdBy) {
		Category newCategory = new Category();
		
		newCategory.setCategoryName(categoryName);
		newCategory.setCategoryImageUrl(categoryImageUrl);
		newCategory.setCreatedBy(createdBy);
		Integer id = null;
		try(Session session = factory.openSession()) {
			Transaction tx = session.beginTransaction();
			session.persist(newCategory);
			id = newCategory.getCategoryId();
			tx.commit();
			
		    return id != null ? true : false;
		} catch (RuntimeException e) {
			throw new RuntimeException("Failed to create an Category : " + e.getMessage());
		}
	}

	@Override
	public List<Category> getAllCategory() {
		try(Session session = factory.openSession()) {
			List<Category> categories = session.createNamedQuery("Category.findAll", Category.class)
										.getResultList();
			
			return categories;
		} catch (RuntimeException e) {
			throw new RuntimeException("Failed to fetch all category : " + e.getMessage());
		}
	}

	@Override
	public Category getCategory(int categoryId) {
		try(Session session = factory.openSession()) {
			Category category = session.createNamedQuery("Category.findById", Category.class)
								.setParameter(1, categoryId)
								.getSingleResultOrNull();
		
		   return category;
		} catch (RuntimeException e) {
			throw new RuntimeException("Failed to fetch all category : " + e.getMessage());
		}
	}

}
