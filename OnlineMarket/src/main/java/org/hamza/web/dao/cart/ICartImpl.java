package org.hamza.web.dao.cart;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;

public class ICartImpl implements ICart {
	private static final long serialVersionUID = 3591444478104027297L;

	private Connection connection = null;

	public ICartImpl(ServletContext context) {
		this.connection = (Connection) context.getAttribute("dbConnection");
	}

	public ICartImpl(ServletConfig config) {
		this(config.getServletContext());
	}

	@Override
	public boolean createUserCart(int userId) {
		String ps1 = "INSERT INTO cart (userId) VALUES (?)";
		try (PreparedStatement ps = connection.prepareStatement(ps1)) {
			ps.setInt(1, userId);
			int result = ps.executeUpdate();
			return result > 0;
		} catch (SQLException e) {
			throw new RuntimeException("Failed to create a cart: " + e.getMessage(), e);
		}
	}

	@Override
	public int getCartId(int userId) {
		String ps1 = "SELECT cartId FROM cart WHERE userId=?";
		try (PreparedStatement ps = connection.prepareStatement(ps1)) {
			ps.setInt(1, userId);
			try (ResultSet result = ps.executeQuery()) {
				if (result.next()) {
					return result.getInt("cartId");
				}
			}
		} catch (SQLException e) {
			throw new RuntimeException("Failed to fetch cart: " + e.getMessage(), e);
		}

		boolean created = createUserCart(userId);
		if (created) {
			return getCartId(userId);
		}
		throw new RuntimeException("Failed to create a cart for userId: " + userId);
	}
}