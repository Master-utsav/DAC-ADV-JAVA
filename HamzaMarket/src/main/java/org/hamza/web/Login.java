package org.hamza.web;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.hamza.pojo.User;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class Login extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private static final String ps1 = "SELECT * FROM user WHERE (userName=? or email=?) and password=?";
	
	Connection connection;
	PreparedStatement ps;
	ResultSet rs;
	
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
		String userNameOrEmail = request.getParameter("userNameOrEmail");
		String password = request.getParameter("password");
		
		if(userNameOrEmail == null || password == null) {
			response.getWriter().write("Please enter the credentials");
			return;
		}
		
		try {
			ps.setString(1, userNameOrEmail);
			ps.setString(2, userNameOrEmail);
			ps.setString(3, password);
			
			rs = ps.executeQuery();
			
			if(rs.next()) {
				HttpSession session = request.getSession();
				User user = new User(rs.getInt("userId"), 
						rs.getString("userName"), 
						rs.getString("email"), 
						rs.getString("role"));
				
				session.setAttribute("user", user);
				response.sendRedirect("products");
			}
		} catch (SQLException | IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
