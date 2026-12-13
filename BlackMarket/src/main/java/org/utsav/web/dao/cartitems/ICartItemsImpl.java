package org.utsav.web.dao.cartitems;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.utsav.web.entity.CartItems;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;

public class ICartItemsImpl implements ICartItems {

	private static final long serialVersionUID = 3981699894142786468L;

	SessionFactory factory;

	public ICartItemsImpl(ServletContext context) {
		factory = (SessionFactory) context.getAttribute("hibernateFactory");
	}

	public ICartItemsImpl(ServletConfig config) {
		this(config.getServletContext());
	}

	@Override
	public boolean addToCart(List<CartItems> cartItems) {
		if (cartItems == null || cartItems.isEmpty()) {
			return true;
		}
        
		Transaction tx = null;
		try (Session session = factory.openSession()) {
			tx = session.beginTransaction();
			int batchSize = 500;
			int count = 0;

			for (CartItems cartItem : cartItems) {
				session.persist(cartItem);
				count++;

				if (count % batchSize == 0) {
					 session.flush();
		             session.clear();
				}
			}

			tx.commit();
			return count > 0;
		} catch (RuntimeException e) {
			if(tx != null) 
				tx.rollback();
			throw new RuntimeException("rollback cart items: Failed to add" + e.getMessage(), e);
		} 
	}

	@Override
	public boolean removeFromCart(int cartId) {
		Transaction tx = null;
		try (Session session = factory.openSession()) {
			tx = session.beginTransaction();
			int result = session.createNamedMutationQuery("CartItems.removeById")
					.setParameter(1, cartId)
					.executeUpdate();
			tx.commit();
			return result > 0;
		} catch (RuntimeException e) {
			if (tx != null && tx.isActive()) {
				tx.rollback();
			}
			throw new RuntimeException("Failed to delete cart items: " + e.getMessage(), e);
		}
	}

	@Override
	public List<CartItems> getAllCartItems(int cartId) {
		try (Session session = factory.openSession()) {
			List<CartItems> cartItems = session.createNamedQuery("CartItems.findAllById", CartItems.class)
										.setParameter(1, cartId)
										.getResultList();
			return cartItems;
		} catch (RuntimeException e) {
			throw new RuntimeException("Failed to fetch all cart items: " + e.getMessage(), e);
		}
	}
}