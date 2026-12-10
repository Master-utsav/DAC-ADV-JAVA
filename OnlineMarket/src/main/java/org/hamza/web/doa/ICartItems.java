package org.hamza.web.doa;

import java.io.Serializable;
import java.util.List;

import org.hamza.web.beans.Product;

public interface ICartItems extends Serializable {
    
	public boolean addToCart(int userId, int cartId, int productId, int quantity);
	public boolean removeFromCart(int cartItemId);
	public List<Product> getAllCartItems (int userId);
	
}
