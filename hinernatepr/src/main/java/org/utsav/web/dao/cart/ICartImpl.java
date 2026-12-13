package org.utsav.web.dao.cart;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.utsav.web.entity.Cart;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;

public class ICartImpl implements ICart {
	private static final long serialVersionUID = 3591444478104027297L;

	SessionFactory factory;

	public ICartImpl(ServletContext context) {
		factory  = (SessionFactory) context.getAttribute("hibernateFactory");
	}

	public ICartImpl(ServletConfig config) {
		this(config.getServletContext());
		if(factory == null) {
			factory  = (SessionFactory) config.getServletContext().getAttribute("hibernateFactory");
		}
	}

	@Override
	public boolean createUserCart(int userId) {
		Cart newCart = new Cart(userId);
	    Transaction tx = null;
	    Integer id = null;
		try (Session session = factory.openSession()) {
			tx = session.beginTransaction();
			session.persist(newCart);
			id =  newCart.getCartId();
			tx.commit();
			return id != null ? true : false;
		} catch (RuntimeException e) {
			throw new RuntimeException("Failed to create a cart: " + e.getMessage(), e);
		}
	}

	@Override
	public int getCartId(int userId) {
		Transaction tx = null;
		try (Session session = factory.openSession()) {
			Cart cart = session.createNamedQuery("Cart.findById", Cart.class)
					.setParameter(1, userId)
					.getSingleResultOrNull();

			if (cart == null) {
				tx = session.beginTransaction();
				cart = new Cart(userId);
				session.persist(cart);
				tx.commit();
			}

			return cart.getCartId();
		} catch (RuntimeException e) {
			if (tx != null && tx.isActive()) {
				tx.rollback();
			}
			throw new RuntimeException("Failed to fetch or create cart: " + e.getMessage(), e);
		}
	}
}