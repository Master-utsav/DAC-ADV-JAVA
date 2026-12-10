package org.hamza.web.dao.product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.hamza.web.beans.Product;

import jakarta.servlet.ServletConfig;

public class IProductImpl implements IProduct {

	private static final long serialVersionUID = -3493966575084318997L;
    
	Connection connection;
	public IProductImpl(ServletConfig config) {
		connection = (Connection) config.getServletContext().getAttribute("dbConnection");
	}
	
	@Override
	public boolean createProduct(String productName, String description, double price, int stock, String imageUrl,
			int categoryId, int createdBy) {
		String ps1 = "INSERT INTO product (productName, description, price, stock, imageUrl, categoryId, createdBy) VALUES (?, ?, ?, ?, ?, ?, ?)";
		try(PreparedStatement ps = connection.prepareStatement(ps1)) {
			ps.setString(1, productName);
			ps.setString(2, description);
			ps.setDouble(3, price);
			ps.setInt(4, stock);
			ps.setString(5, imageUrl);
			ps.setInt(6, categoryId);
			ps.setInt(7, createdBy);
			
			int result = ps.executeUpdate();
			
		   return result == 0 ? false : true;
		} catch (SQLException e) {
			throw new RuntimeException("Failed to create an Product : " + e.getMessage());
		}
	}

	@Override
	public List<Product> getAllProducts() {
		String ps1 = "SELECT * FROM product";
		List<Product> products = new ArrayList<>();
		try(PreparedStatement ps = connection.prepareStatement(ps1); ResultSet rs = ps.executeQuery()) {
			
			while(rs.next()) {
				Product product = new Product(rs.getInt("productId"), rs.getString("productName"), 
						rs.getString("description"), rs.getDouble("price"), 
						rs.getInt("stock"), rs.getString("imageUrl"),
						rs.getInt("categoryId"), rs.getInt("createdBy"));
				products.add(product);
			}
			
		   return products;
		} catch (SQLException e) {
			throw new RuntimeException("Failed to Fetch all Products : " + e.getMessage());
		}
	}

	@Override
	public Product getProduct(int productId) {
		String ps1 = "SELECT * FROM product where productId=?";
		Product product = null;
		ResultSet rs = null;
		
		try(PreparedStatement ps = connection.prepareStatement(ps1)) {
			
			ps.setInt(1, productId);
			rs = ps.executeQuery();
			
			while(rs.next()) {
			product = new Product(rs.getInt("productId"), rs.getString("productName"), 
						rs.getString("description"), rs.getDouble("price"), 
						rs.getInt("stock"), rs.getString("imageUrl"),
						rs.getInt("categoryId"), rs.getInt("createdBy"));
				
			}
			
		   return product;
		   
		} catch (SQLException e) {
			throw new RuntimeException("Failed to fetch Product : " + e.getMessage());
		}
		finally {
			try {
				if (rs != null) {
					rs.close();
				} 
			} catch (SQLException e2) {
				throw new RuntimeException("Failed to fetch Product : " + e2.getMessage());
			}
		}
	}

}
