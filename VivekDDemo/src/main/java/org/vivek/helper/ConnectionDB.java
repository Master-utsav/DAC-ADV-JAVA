package org.vivek.helper;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDB {
	
	private static Connection connection;
	
	public static Connection connectDB() throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		return connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/romantic-schema" , "utsav" , "master@1234");
	}

}
