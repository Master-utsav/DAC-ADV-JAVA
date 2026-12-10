package org.hamza.web.dao.cartitems;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.hamza.web.beans.CartItems;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;

public class ICartItemsImpl implements ICartItems {

	private static final long serialVersionUID = 3981699894142786468L;

	private Connection connection = null;

	public ICartItemsImpl(ServletContext context) {
		this.connection = (Connection) context.getAttribute("dbConnection");
	}

	public ICartItemsImpl(ServletConfig config) {
		this(config.getServletContext());
	}

	@Override
	public boolean addToCart(List<CartItems> cartItems) {
		if (cartItems == null || cartItems.isEmpty()) {
			return true;
		}

		String ps1 = "INSERT INTO cart_items (cartId, productId, quantity) VALUES (?, ?, ?)";

		try {
			connection.setAutoCommit(false);

			try (PreparedStatement ps = connection.prepareStatement(ps1)) {
				int batchSize = 500;
				int count = 0;

				for (CartItems cartItem : cartItems) {
					ps.setInt(1, cartItem.getCartId());
					ps.setInt(2, cartItem.getProductId());
					ps.setInt(3, cartItem.getQuantity());

					ps.addBatch();
					count++;

					if (count % batchSize == 0) {
						ps.executeBatch();
					}
				}

				ps.executeBatch();
				connection.commit();
				return count > 0;
			}
		} catch (SQLException e) {
			try {
				connection.rollback();
			} catch (SQLException e1) {
				throw new RuntimeException("Failed to rollback cart items: " + e1.getMessage(), e1);
			}
			throw new RuntimeException("Failed to add cart items: " + e.getMessage(), e);
		} finally {
			try {
				connection.setAutoCommit(true);
			} catch (SQLException e) {
				throw new RuntimeException("Failed to reset autoCommit: " + e.getMessage(), e);
			}
		}
	}

	@Override
	public boolean removeFromCart(int cartId) {
		String ps1 = "DELETE FROM cart_items WHERE cartId=?";

		try (PreparedStatement ps = connection.prepareStatement(ps1)) {
			ps.setInt(1, cartId);
			int result = ps.executeUpdate();
			return result > 0;
		} catch (SQLException e) {
			throw new RuntimeException("Failed to delete cart items: " + e.getMessage(), e);
		}
	}

	@Override
	public List<CartItems> getAllCartItems(int cartId) {
		List<CartItems> cartItems = new ArrayList<>();
		String ps1 = "SELECT * FROM cart_items WHERE cartId=?";

		try (PreparedStatement ps = connection.prepareStatement(ps1)) {
			ps.setInt(1, cartId);
			try (ResultSet result = ps.executeQuery()) {
				while (result.next()) {
					CartItems cartItem = new CartItems(
							result.getInt("cartItemId"),
							result.getInt("productId"),
							result.getInt("cartId"),
							result.getInt("quantity"));
					cartItems.add(cartItem);
				}
			}
			return cartItems;
		} catch (SQLException e) {
			throw new RuntimeException("Failed to fetch all cart items: " + e.getMessage(), e);
		}
	}
}