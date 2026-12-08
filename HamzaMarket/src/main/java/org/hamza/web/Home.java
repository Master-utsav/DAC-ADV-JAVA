package org.hamza.web;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Home extends HttpServlet {
	private static final long serialVersionUID = 1L;

	Connection connection;
	
	@Override
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		ServletContext application = config.getServletContext();
		String driver = application.getInitParameter("driver");
		String dbUrl = application.getInitParameter("dbUrl");
		String dbUser = application.getInitParameter("dbUser");
		String dbPassword = application.getInitParameter("dbPassword");
		
	
		try {
			Class.forName(driver);
			connection = DriverManager.getConnection(dbUrl, dbUser, dbPassword);
			application.setAttribute("dbConnection", connection);
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.sendRedirect("index.html");
	}

}
