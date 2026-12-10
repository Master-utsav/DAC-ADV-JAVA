package org.hamza.web.auth;

import java.io.IOException;

import org.hamza.web.beans.User;
import org.hamza.web.dao.user.IUser;
import org.hamza.web.dao.user.IUserImpl;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class Login extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	IUser user;
	
	@Override
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		user = new IUserImpl(config);
	}
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String userNameOrEmail = request.getParameter("userNameOrEmail");
		String password = request.getParameter("password");
		
		if(userNameOrEmail == null || password == null) {
			request.setAttribute("error", "Please Enetr the Credentials");
			throw new ServletException("Please Enetr the Credentials");
		}
	
		User userData = user.validateUser(userNameOrEmail, password).get();
		if(userData == null) {
			request.setAttribute("error", "Please Enetr the Credentials");
			response.sendRedirect("login.jsp");
			return;
		}
		else {
			HttpSession session = request.getSession();
			session.setAttribute("user", userData);
			response.sendRedirect("products.jsp");
		}
	
		
	}

}
