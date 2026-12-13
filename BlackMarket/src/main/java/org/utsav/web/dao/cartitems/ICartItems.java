package org.utsav.web.dao.cartitems;

import java.io.Serializable;
import java.util.List;

import org.utsav.web.entity.CartItems;

public interface ICartItems extends Serializable {
    
	public boolean addToCart(List<CartItems> cartItems);
	public boolean removeFromCart(int cartItemId);
	public List<CartItems> getAllCartItems (int userId);
	
}
