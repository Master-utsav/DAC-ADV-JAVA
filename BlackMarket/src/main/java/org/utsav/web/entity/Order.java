package org.utsav.web.entity;

import java.math.BigDecimal;
import java.sql.Timestamp;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.Table;

@Entity
@Table(name = "order")
public class Order {
	
	@Id
	@GeneratedValue(generator = "increment")
	@Column(name = "orderid")
	int orderId;
	
	@Column(name = "userid")
	int userId;
	
	@Column(name = "transactionid")
	int transactionId;
	
	@Column(name = "totalamount", precision = 12, scale = 2)
	BigDecimal totalAmount;
	
	@Column(name = "status")
	String status;
	
	@Column(name = "createdat", updatable = false)
	@CreationTimestamp
	Timestamp createdAt;
	
	
	
	public Order(int userId, double totalAmount, String status, int transactionId) {
		super();
		this.userId = userId;
		this.totalAmount = BigDecimal.valueOf(totalAmount);
		this.status = status;
		this.transactionId = transactionId;
	}

	public Order() {
		super();
	}

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public int getUserId() {
		return userId;
	}

	public int getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(int transactionId) {
		this.transactionId = transactionId;
	}

	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public double getTotalAmount() {
		return totalAmount.doubleValue();
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = BigDecimal.valueOf(totalAmount);;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Timestamp getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Timestamp createdAt) {
		this.createdAt = createdAt;
	}

	
	

}
