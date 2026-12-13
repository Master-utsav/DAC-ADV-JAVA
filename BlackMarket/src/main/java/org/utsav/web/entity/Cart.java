package org.utsav.web.entity;

import java.io.Serializable;
import java.sql.Timestamp;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

@Entity
@Table(name = "cart")
@NamedQueries({
    @NamedQuery(
        name = "Cart.findById", 
        query = "SELECT objCart FROM Cart objCart WHERE objCart.userId = ?1"
    )
})
public class Cart implements Serializable {

	private static final long serialVersionUID = -5909658722567366578L;
    
	@Id
	@GeneratedValue(generator = "increment")
	@Column(name = "cartid")
	int cartId;
	
	@Column(name = "userid")
	int userId;
	
	@Column(name = "createdat", updatable = false)
	@CreationTimestamp
	Timestamp createdAt;
	
	public Cart(int userId) {
		this.userId = userId;
	}
	public Cart() {
		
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
