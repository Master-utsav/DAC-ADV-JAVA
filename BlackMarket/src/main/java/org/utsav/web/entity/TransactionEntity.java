package org.utsav.web.entity;

import java.math.BigDecimal;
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
@Table(name = "transaction")
@NamedQueries({
	@NamedQuery(name = "TransactionEntity.findById" , query = "SELECT objTransaction FROM TransactionEntity objTransaction WHERE objTransaction.transactionId = ?1")
})
public class TransactionEntity {
	
	@Id
	@GeneratedValue(generator = "increment")
	@Column(name = "transactionid")
	int transactionId;
	
	@Column(name = "cardid")
	int cardId;
	
	@Column(name = "userid")
	int userId;
	
	@Column(name = "amount")
	BigDecimal amount;
	
	@Column(name = "status")
	String status;
	
	@Column(name = "createdat", updatable = false)
	@CreationTimestamp
	Timestamp createdAt;

	public int getTransactionId() {
		return transactionId;
	}

	public TransactionEntity(int cardId, int userId, double amount, String status) {
		super();
		this.cardId = cardId;
		this.userId = userId;
		this.amount = BigDecimal.valueOf(amount);
	}

	public TransactionEntity() {
		super();
	}

	public void setTransactionId(int transactionId) {
		this.transactionId = transactionId;
	}

	public int getCardId() {
		return cardId;
	}

	public void setCardId(int cardId) {
		this.cardId = cardId;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public double getAmount() {
		return amount.doubleValue();
	}

	public void setAmount(double amount) {
		this.amount = BigDecimal.valueOf(amount);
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
