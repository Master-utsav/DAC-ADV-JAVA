package org.utsav.web.entity;

import java.io.Serializable;
import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

@Entity
@Table(name = "cartitems")
@NamedQueries({
    @NamedQuery(
        name = "CartItems.findAllById", 
        query = "SELECT OBJECT(objCartItems) objCartItems FROM Cartitems objCartItems WHERE objCartItems.cartId = ?1"
    ),
    @NamedQuery(
        name = "CartItems.removeById", 
        query = "DELETE OBJECT(objCartItems) objCategory FROM Cartitems objCartItems WHERE objCategory.cartId = ?1"
    )
})
public class CartItems implements Serializable {

	private static final long serialVersionUID = 1677577415165730901L;
	
	@Id
	@GeneratedValue(generator = "increment")
	@Column(name = "cartitemid")
	int cartItemId;
	
	@Column(name = "productid")
	int productId;
	
	@Column(name = "cartid")
	int cartId;
	
	@Column(name = "quantity")
	int quantity;
	
	@Column(name = "createdat")
	Timestamp createdAt;
	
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
