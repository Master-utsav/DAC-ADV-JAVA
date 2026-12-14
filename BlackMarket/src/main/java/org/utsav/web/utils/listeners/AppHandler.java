package org.utsav.web.utils.listeners;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Properties;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.utsav.web.entity.Card;
import org.utsav.web.entity.Cart;
import org.utsav.web.entity.CartItems;
import org.utsav.web.entity.Category;
import org.utsav.web.entity.Order;
import org.utsav.web.entity.Product;
import org.utsav.web.entity.TransactionEntity;
import org.utsav.web.entity.User;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;


@WebListener
public class AppHandler implements ServletContextListener {
    
	 SessionFactory factory;
	
	@Override
	public void contextInitialized(ServletContextEvent sce) {
		ServletContext application = sce.getServletContext();
		
	    Properties props = new Properties();
	    try {
			props.load(new FileInputStream("hibernate.properties"));
		} catch (IOException e) {
			e.printStackTrace();
		}
	    
	    @SuppressWarnings("unchecked")
		Enumeration<String> it = (Enumeration<String>) props.propertyNames();
	    
	    while(it.hasMoreElements()) {
	    	String propName = it.nextElement();
	    	String value = props.getProperty(propName);
	    	props.setProperty(propName, value);
	    }
	    
	    Configuration configuration = new Configuration();
	    
	    configuration.addAnnotatedClass(User.class);
	    configuration.addAnnotatedClass(Product.class);
	    configuration.addAnnotatedClass(Category.class);
	    configuration.addAnnotatedClass(CartItems.class);
	    configuration.addAnnotatedClass(Cart.class);
	    configuration.addAnnotatedClass(Order.class);
	    configuration.addAnnotatedClass(TransactionEntity.class);
	    configuration.addAnnotatedClass(Card.class);
	    
	    configuration.setProperties(props);
	    
	    factory = configuration.buildSessionFactory();
	    application.setAttribute("hibernateFactory", factory);
	    
	}

	@Override
	public void contextDestroyed(ServletContextEvent sce) {
		if(factory != null) {
			factory.close();
		    sce.getServletContext().removeAttribute("hibernateFactory");
		}
	}
	
}
