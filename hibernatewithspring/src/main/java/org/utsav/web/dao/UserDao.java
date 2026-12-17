package org.utsav.web.dao;

public interface UserDao {
	
	boolean valiadateUser(String userName,String password);
	
	public boolean createNewUser(String userName,String password,
			String name,String email);

}
