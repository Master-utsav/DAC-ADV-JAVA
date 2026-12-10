package org.hamza.web.doa;

import java.util.List;

import org.hamza.web.beans.Product;

public class ICartItemsImpl implements ICartItems {

	private static final long serialVersionUID = 3981699894142786468L;

	@Override
	public boolean addToCart(int userId, int cartId, int productId, int quantity) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean removeFromCart(int cartItemId) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public List<Product> getAllCartItems(int userId) {
		// TODO Auto-generated method stub
		return null;
	}

	

}
