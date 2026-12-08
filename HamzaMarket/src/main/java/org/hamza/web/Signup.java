package org.hamza.web;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;


@WebServlet("/signup")
public class Signup extends HttpServlet {
	
	private static final long serialVersionUID = 1L;

	private String ps1 = "INSERT INTO user (userName, email, password) VALUES (?, ?, ?)";
	
	Connection connection = null;
	PreparedStatement ps = null;
	
	@Override
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		
		ServletContext application = config.getServletContext();
		connection = (Connection) application.getAttribute("dbConnection");
		try {
			ps = connection.prepareStatement(ps1);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String userName = request.getParameter("userName");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		
		
		
		if(userName == null || password == null || email == null) {
			response.getWriter().write("Please enter the credentials");
			return;
		}
		
		try {
			ps.setString(1, userName);
			ps.setString(2, email);
			ps.setString(3, password);
         
			int rs = ps.executeUpdate();
			if(rs == 0) {
				response.sendRedirect("signup.html");
				return;
			}
			response.sendRedirect("login.html");
			
		} catch (SQLException | IOException e) {
				e.printStackTrace();
			}
			
		}

}
