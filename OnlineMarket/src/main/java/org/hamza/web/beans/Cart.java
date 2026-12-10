package org.hamza.web.beans;

import java.io.Serializable;
import java.sql.Timestamp;

public class Cart implements Serializable {

	private static final long serialVersionUID = -5909658722567366578L;
    
	int cartId;
	int userId;
	transient Timestamp createdAt;
	
	public Cart(int userId) {
		this.userId = userId;
	}

	public int getCartId() {
		return cartId;
	}

	public void setCartId(int cartId) {
		this.cartId = cartId;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public Timestamp getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Timestamp createdAt) {
		this.createdAt = createdAt;
	}

}
