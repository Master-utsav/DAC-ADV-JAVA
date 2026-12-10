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
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    String userNameOrEmail = request.getParameter("userNameOrEmail");
	    String password = request.getParameter("password");
	    User userData = null;
	    
	    if (userNameOrEmail == null || userNameOrEmail.isBlank()
	            || password == null || password.isBlank()) {
	        response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
	        request.setAttribute("error", "Please enter your credentials.");
	        request.getRequestDispatcher("login.jsp").forward(request, response);
	        return;
	    }

	    try{
	    	userData = user.validateUser(userNameOrEmail, password);
	    	if(userData == null) {
	    		response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		        request.setAttribute("error", "Invalid username/email or password.");
		        request.getRequestDispatcher("login.jsp").forward(request, response);
		        return;
	    	}
	    	HttpSession session = request.getSession();
		    session.setAttribute("user", userData);
		    
		    response.setStatus(HttpServletResponse.SC_OK);
		    request.setAttribute("success", "Welcome back, " + userData.getUserName() + "!");
		    request.getRequestDispatcher("products.jsp").forward(request, response);
	    }
	    catch(Exception e) {
	    	response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            request.setAttribute("error", "Failed to login. Internal server Error -> " + e.getMessage());
            request.getRequestDispatcher("login.jsp").forward(request, response);
	    }
	}

}
