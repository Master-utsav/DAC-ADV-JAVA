package org.hamza.web.dao.cart;

import java.io.Serializable;

public interface ICart extends Serializable {
	public boolean createUserCart(int userId);
	public int getCartId(int userId);
}
