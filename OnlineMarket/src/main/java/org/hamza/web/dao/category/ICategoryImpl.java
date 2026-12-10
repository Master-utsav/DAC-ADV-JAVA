package org.hamza.web.dao.category;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.hamza.web.beans.Category;

import jakarta.servlet.ServletConfig;

public class ICategoryImpl implements ICategory {

	private static final long serialVersionUID = 7314161655284605003L;
	
    Connection connection;
	public ICategoryImpl(ServletConfig config) {
		connection = (Connection) config.getServletContext().getAttribute("dbConnection");
	}
	
	@Override
	public boolean createCategory(String categoryName, String categoryImageUrl, int createdBy) {
		String ps1 = "INSERT INTO category (categoryName, categoryImageUrl, createdBy) VALUES (?, ?, ?)";
		try(PreparedStatement ps = connection.prepareStatement(ps1)) {
			ps.setString(1, categoryName);
			ps.setString(2, categoryImageUrl);
			ps.setInt(3, createdBy);
			
			int result = ps.executeUpdate();
			
		   return result == 0 ? false : true;
		} catch (SQLException e) {
			throw new RuntimeException("Failed to create an Category : " + e.getMessage());
		}
	}

	@Override
	public List<Category> getAllCategory() {
		String ps1 = "SELECT * FROM category";
		List<Category> categories = new ArrayList<>();
		try(PreparedStatement ps = connection.prepareStatement(ps1); ResultSet rs = ps.executeQuery()) {
			
			while(rs.next()) {
				Category category = new Category(rs.getInt("categoryId"), rs.getString("categoryName"), 
						rs.getString("categoryImageUrl"), rs.getInt("createdBy"));
				categories.add(category);
			}
			
		   return categories;
		} catch (SQLException e) {
			throw new RuntimeException("Failed to fetch all category : " + e.getMessage());
		}
	}

	@Override
	public Category getCategory(int categoryId) {
		
		String ps1 = "SELECT * FROM category where categoryId=?";
		Category category = null;
		 ResultSet rs = null;
		 
		try(PreparedStatement ps = connection.prepareStatement(ps1)) {
			
			ps.setInt(1, categoryId);
			rs = ps.executeQuery();
			
			while(rs.next()) {
				category = new Category(rs.getInt("categoryId"), rs.getString("categoryName"), 
						rs.getString("categoryImageUrl"), rs.getInt("createdBy"));
			}
			
		   return category;
		} catch (SQLException e) {
			throw new RuntimeException("Failed to fetch a category : " + e.getMessage());
		}
		finally {
			try {
				if (rs != null) {
					rs.close();
				} 
			} catch (SQLException e2) {
				throw new RuntimeException("Failed to fetch category : " + e2.getMessage());
			}
		}
		
		
	}

}
