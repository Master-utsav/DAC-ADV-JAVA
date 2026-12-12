package org.utsav.web.utils.listeners;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Properties;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.utsav.web.entity.User;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;


@WebListener
public class AppHandler implements ServletContextListener {
    
	 SessionFactory session;
	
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
	    configuration.setProperties(props);
	    
	    session = configuration.buildSessionFactory();
	    application.setAttribute("hibernateFactory", session);
	    
	    
	
	    
	}

	@Override
	public void contextDestroyed(ServletContextEvent sce) {
		if(session != null) {
			session.close();
		}
	}
	
}
