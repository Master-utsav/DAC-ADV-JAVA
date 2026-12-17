package org.utsav.web.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "orders")
public class Orders {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "order_id")
	private int orderId;
	@Column(name = "user_id")
	private int userId;
	@Column(name = "amount")
	private BigDecimal amount;
	@Column(name = "transaction_date")
	private LocalDate transactionDate;
	@Column(name = "product_id")
	private int productId;

	public Orders() {
		
	}

	public Orders(int userId, BigDecimal amount, LocalDate transactionDate, int productId) {

		this.userId = userId;
		this.amount = amount;
		this.transactionDate = transactionDate;
		this.productId = productId;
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

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public LocalDate getTransactionDate() {
		return transactionDate;
	}

	public void setTransactionDate(LocalDate transactionDate) {
		this.transactionDate = transactionDate;
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	@Override
	public String toString() {
		return "Orders [orderId=" + orderId + ", userId=" + userId + ", amount=" + amount + ", transactionDate="
				+ transactionDate + ", productId=" + productId + ", BigDecimal=" + amount + "]";
	}

}
