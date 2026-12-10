package org.hamza.web.dao.user;

import java.io.Serializable;
import java.util.Optional;

import org.hamza.web.beans.User;


public interface IUser extends Serializable {
     
	public boolean createUser(String userName, String email, String password, String role);
	public Optional<User> validateUser(String userNameOrEmail , String password);
	public default boolean updateUser(String userName, String email, String password, String role) {
		
		boolean status = false;
		if(userName != null) {
			status = status && updateUserName(userName);
		}
		if(email != null) {
			status = status && updateEmail(email);
		}
		if(userName != null) {
			status = status && updatePassword(password);
		}
		if(userName != null) {
			status = status && updateRole(role);
		}
		return status;
	}
	
	public default boolean updateUserName(String userName) { 
		return true;
	}
	public default boolean updateEmail(String userName) { 
		return true;
	}
	public default boolean updatePassword(String userName) { 
		return true;
	}
	public default boolean updateRole(String userName) { 
		return true;
	}
}
