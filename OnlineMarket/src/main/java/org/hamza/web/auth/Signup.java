package org.hamza.web.auth;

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

import org.hamza.web.dao.user.IUser;
import org.hamza.web.dao.user.IUserImpl;


@WebServlet("/signup")
public class Signup extends HttpServlet {
	
	private static final long serialVersionUID = 1L;
	
	IUser user;
	
	@Override
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		user = new IUserImpl(config);
	}
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String userName = request.getParameter("userName");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		
		
		if(userName == null || password == null || email == null) {
			request.setAttribute("error", "Please Enetr the Credentials");
			throw new ServletException ("Please enter the credentials");
		}
		
		if(user.createUser(userName, email, password, "USER")) {
			response.sendRedirect("login.jsp");
			return;
		}
		request.setAttribute("error", "Failed to create an USER");
		response.sendRedirect("signup.jsp");
	}
		
}
