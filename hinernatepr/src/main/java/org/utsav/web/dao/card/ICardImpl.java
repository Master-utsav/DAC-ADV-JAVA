package org.utsav.web.dao.card;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.utsav.web.entity.Card;
import org.utsav.web.entity.Cart;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;

public class ICardImpl implements ICard {
	private static final long serialVersionUID = 3591444478104027297L;

	SessionFactory factory;

	public ICardImpl(ServletContext context) {
		factory  = (SessionFactory) context.getAttribute("hibernateFactory");
	}

	public ICardImpl(ServletConfig config) {
		this(config.getServletContext());
		if(factory == null) {
			factory  = (SessionFactory) config.getServletContext().getAttribute("hibernateFactory");
		}
	}

	@Override
	public boolean createUserCard(String cardNumber, String expiry, String cvv, double amount, int userId) {
		Card newCard = new Card(cardNumber, expiry, cvv, amount, userId);
	    Transaction tx = null;
	    Integer id = null;
		try (Session session = factory.openSession()) {
			tx = session.beginTransaction();
			session.persist(newCard);
			id =  newCard.getCardId();
			tx.commit();
			return id != null ? true : false;
		} catch (RuntimeException e) {
			throw new RuntimeException("Failed to create a cart: " + e.getMessage(), e);
		}
	}

	@Override
	public int getCardId(int userId) {
		try (Session session = factory.openSession()) {
			Cart cart = session.createNamedQuery("Card.findByUserId", Cart.class)
					.setParameter(1, userId)
					.getSingleResultOrNull();

			return cart.getCartId();
		} catch (RuntimeException e) {
			throw new RuntimeException("Failed to fetch the card or card not found : " + e.getMessage(), e);
		}
	}

	

	@Override
	public Card getCardDetails(int cardId) {
		try (Session session = factory.openSession()) {
			Card card = session.createNamedQuery("Card.findByCardId", Card.class)
					.setParameter(1, cardId)
					.getSingleResultOrNull();

			return card;
		} catch (RuntimeException e) {
			throw new RuntimeException("Failed to fetch the card or card not found : " + e.getMessage(), e);
		}
	}

	@Override
	public List<Card> getAllCards() {
		try (Session session = factory.openSession()) {
			List<Card> cards = session.createNamedQuery("Card.findAll", Card.class).getResultList();
			return cards;
		} catch (RuntimeException e) {
			throw new RuntimeException("Failed to fetch the card or card not found : " + e.getMessage(), e);
		}
	}

	@Override
	public boolean removeCard(int cardId) {
		try (Session session = factory.openSession()) {
			int result = session.createNamedQuery("Card.removeById", Card.class)
					.setParameter(1, cardId).executeUpdate();

			return result > 0;
		} catch (RuntimeException e) {
			throw new RuntimeException("Failed to delete the card : " + e.getMessage(), e);
		}
	}
}