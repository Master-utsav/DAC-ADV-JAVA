package org.vivek.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.vivek.helper.ConnectionDB;

/**
 * Servlet implementation class LoginHandler
 */
@WebServlet("/login")
public class LoginHandler extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		
		PrintWriter out = response.getWriter();
		
		
		if(username == null || password == null) {
			out.println("Please enter the creadentials");
			return;
		}
		
		
			Connection connection = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			
			try {
				
				connection = ConnectionDB.connectDB();
				
				ps = connection.prepareStatement("select * from lovers where username=? and password=?");
				
				ps.setString(1, username);
				ps.setString(2, password);
				
				rs = ps.executeQuery();
				
				if(rs.next()) {
					if(username.equals(rs.getString(1)) && password.equals(rs.getString(2))) {
						response.sendRedirect("admin.html");
					}
				}
				else {
					response.sendRedirect("signup.html");
				}	
				
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			finally {
				try {
					if(connection != null) {
						connection.close();
					}
					if(ps != null) {
						ps.close();
					}
					if(rs != null) {
						rs.close();
					}
				}
				 catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
			}
	}

}
