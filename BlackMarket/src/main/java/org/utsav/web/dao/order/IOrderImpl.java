package org.utsav.web.dao.order;

import java.sql.Timestamp;
import java.time.LocalDateTime;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.utsav.web.entity.Order;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;

public class IOrderImpl implements IOrder {

	private static final long serialVersionUID = -757099797819307326L;
    SessionFactory factory;
    
	public IOrderImpl(ServletContext context) {
		factory  = (SessionFactory) context.getAttribute("hibernateFactory");
	}

	public IOrderImpl(ServletConfig config) {
		this(config.getServletContext());
		if(factory == null) {
			factory  = (SessionFactory) config.getServletContext().getAttribute("hibernateFactory");
		}
	}
	
	@Override
	public boolean createOrder(int userId, int transactionId, double totalAmount) {
		
		try(Session session = factory.openSession()) {
			
			 Transaction tx = session.beginTransaction();
			 Order order = new Order();
	         order.setUserId(userId);
	         order.setTransactionId(transactionId);
	         order.setTotalAmount(totalAmount);
	         order.setStatus("CONFIRMED");
	         order.setCreatedAt(Timestamp.valueOf(LocalDateTime.now()));
	         session.persist(order);
	         tx.commit();
	         
	         return true;
		}
		catch (RuntimeException e) {
			throw new RuntimeException("Failed to create Order: " + e.getMessage());
		}
	}

}
