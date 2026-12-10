package org.hamza.web.beans;

import java.io.Serializable;
import java.sql.Timestamp;

public class CartItems implements Serializable {

	private static final long serialVersionUID = 1677577415165730901L;
	int cartItemId;
	int productId;
	int cartId;
	int quantity;
	transient Timestamp createdAt;
	
	public CartItems(int cartItemId, int productId, int cartId, int quantity) {
		this.cartItemId = cartItemId;
		this.productId = productId;
		this.cartId = cartId;
		this.quantity = quantity;
	}
	
	public CartItems(int productId, int cartId, int quantity) {
		this.productId = productId;
		this.cartId = cartId;
		this.quantity = quantity;
	}

	public int getCartItemId() {
		return cartItemId;
	}

	public void setCartItemId(int cartItemId) {
		this.cartItemId = cartItemId;
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public int getCartId() {
		return cartId;
	}

	public void setCartId(int cartId) {
		this.cartId = cartId;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public Timestamp getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Timestamp createdAt) {
		this.createdAt = createdAt;
	}

}
