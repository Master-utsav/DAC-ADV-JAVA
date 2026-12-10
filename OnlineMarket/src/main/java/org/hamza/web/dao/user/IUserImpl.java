package org.hamza.web.dao.user;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

import org.hamza.web.beans.User;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;

public class IUserImpl implements IUser {
     
	private static final long serialVersionUID = 2123618536011354091L;
	
	Connection connection;
    ServletContext application;
	public IUserImpl(ServletConfig config) {
		this.application = config.getServletContext();
		this.connection = (Connection) application.getAttribute("dbConnection");
	}
	

	@Override
	public boolean createUser(String userName, String email, String password, String role) {
		
		String ps1 = "INSERT INTO user (userName, email, password, role) VALUES (?, ?, ?, ?)";
		try(PreparedStatement ps = connection.prepareStatement(ps1)){
			ps.setString(1, userName);
			ps.setString(2,  email);
			ps.setString(3,  password);
			if(role.equalsIgnoreCase("admin")) {
				ps.setString(4,  "ADMIN");
			}
			else {
				ps.setString(4,  "USER");	
			}
			
			int result = ps.executeUpdate();
			return result == 0 ? false : true;
		} catch (SQLException e) {
			throw new RuntimeException("Failed to create an USER : " + e.getMessage());
		}
		
	}

	@Override
	public Optional<User> validateUser(String userNameOrEmail, String password) {
		
		ResultSet rs = null;
		String ps1 = "SELECT * FROM user WHERE (userName=? or email=?) and password=?";
		try(PreparedStatement ps = connection.prepareStatement(ps1)){
			ps.setString(1, userNameOrEmail);
			ps.setString(2,  userNameOrEmail);
			ps.setString(3,  password);
		    
			rs = ps.executeQuery();
			if(rs.next()) {
				 User user = new User(rs.getInt("userId") , rs.getString("userName") , rs.getString("email"), rs.getString("role"));
				 return Optional.of(user);
			}
			return null;
		
		} catch (SQLException e) {
			throw new RuntimeException("Failed to Login USER : " + e.getMessage());
		}
		finally {
			try {
				if(rs != null) rs.close();
			} catch (SQLException e) {
				throw new RuntimeException("Failed to Login USER : " + e.getMessage());
			}
		}
		
	}

}
