package org.hamza.web.listener;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class WebApplicationListener implements ServletContextListener{
    
	Connection connection;
	
	@Override
	public void contextDestroyed(ServletContextEvent sce) {
		try {
			if (connection != null) {
				connection.close();
			} 
		} catch (SQLException e) {
			throw new RuntimeException("Failed to close the Database: " + e.getMessage());
		}
	}

	@Override
	public void contextInitialized(ServletContextEvent sce) {
		ServletContext application = sce.getServletContext();
		String driver = application.getInitParameter("driver");
		String dbUrl = application.getInitParameter("dbUrl");
		String dbUser = application.getInitParameter("dbUser");
		String dbPassword = application.getInitParameter("dbPassword");
		
		try {
			Class.forName(driver);
			connection = DriverManager.getConnection(dbUrl, dbUser, dbPassword);
			application.setAttribute("dbConnection", connection);
		} catch (ClassNotFoundException | SQLException e) {
			throw new RuntimeException("Failed to intantiate the Database: " + e.getMessage());
		}
	}
     
}
