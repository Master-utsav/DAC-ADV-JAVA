package org.hamza.web.dao.cartitems;

import java.io.Serializable;
import java.util.List;

import org.hamza.web.beans.CartItems;

public interface ICartItems extends Serializable {
    
	public boolean addToCart(List<CartItems> cartItems);
	public boolean removeFromCart(int cartItemId);
	public List<CartItems> getAllCartItems (int userId);
	
}
