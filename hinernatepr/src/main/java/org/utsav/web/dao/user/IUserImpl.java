package org.utsav.web.dao.user;

import java.sql.SQLException;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.utsav.web.entity.User;

import jakarta.persistence.Query;
import jakarta.servlet.ServletConfig;


public class IUserImpl implements IUser {
     
	private static final long serialVersionUID = 2123618536011354091L;
	
	SessionFactory factory;
	public IUserImpl(ServletConfig config) {
		this.factory = (SessionFactory) config.getServletContext().getAttribute("hibernateFactory");
	}
	
	@Override
	public boolean createUser(String userName, String email, String password, String role) {
		
		User newUser = new User();
		newUser.setUserName(userName);
		newUser.setEmail(email);
		newUser.setPassword(password);
		newUser.setRole((role != null && !role.isBlank() && role.equalsIgnoreCase("admin")) ? "ADMIN" : "USER");
		
		try(Session session = factory.openSession()){
	
			Transaction tx = session.beginTransaction();
			session.persist(newUser);
		    tx.commit();
		    
		    return (Integer) newUser.getUserId() != null ? true : false;
		} catch (RuntimeException e) {
			throw new RuntimeException("Failed to create an USER : " + e.getMessage());
		}	
	}

	@Override
	public User validateUser(String userNameOrEmail, String password) {
		
		
		try(Session session = factory.openSession()){
			Query query = session.createNamedQuery("findByUsernameAndPassword", User.class);
			
			query.setParameter(1, userNameOrEmail);
			query.setParameter(2, userNameOrEmail);
			query.setParameter(3, password);
			
			User user = (User) query.getSingleResultOrNull();
		
			return user;
		
		} catch (RuntimeException e) {
			throw new RuntimeException("Failed to Login USER : " + e.getMessage());
		}
		
		
	}

}
