package org.utsav.web.entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

@Entity
@Table(name = "card")
@NamedQueries({
	@NamedQuery(name = "Card.findAll" , query = "SELECT objCard FROM Card objCard"),
	@NamedQuery(name = "Card.findByCardId" , query = "SELECT objCard FROM Card objCard WHERE objCard.cardId = 1?"),
	@NamedQuery(name = "Card.findByUserId" , query = "SELECT objCard FROM Card objCard WHERE objCard.userId = 1?"),
	@NamedQuery(name = "Card.removeById" , query = "DELECT FROM Card objCard WHERE objCard.cardId = 1?")
})
public class Card {
	
	@Id
	@GeneratedValue(generator = "increment")
	@Column(name = "cardid")
	int cardId;
	
	@Column(name = "cardnumber")
	String cardNumber;
	
	@Column(name = "expiry")
	String expiry;
	
	@Column(name = "cvv")
	String cvv;
	
	@Column(name = "amount" , precision = 10, scale = 2)
	BigDecimal amount;
	
	@Column(name = "userid")
	int userId;
    
	public Card(String cardNumber, String expiry, String cvv, double amount, int userId) {
		super();
		this.cardNumber = cardNumber;
		this.expiry = expiry;
		this.cvv = cvv;
		this.amount = BigDecimal.valueOf(amount);
		this.userId = userId;
	}
	
	public Card() {
		super();
	}
	
	public int getCardId() {
		return cardId;
	}

	public void setCardId(int cardId) {
		this.cardId = cardId;
	}

	public String getCardNumber() {
		return cardNumber;
	}

	public void setCardNumber(String cardNumber) {
		this.cardNumber = cardNumber;
	}

	public String getExpiry() {
		return expiry;
	}

	public void setExpiry(String expiry) {
		this.expiry = expiry;
	}

	public String getCvv() {
		return cvv;
	}

	public void setCvv(String cvv) {
		this.cvv = cvv;
	}

	public double getAmount() {
		return amount.doubleValue();
	}

	public void setAmount(double amount) {
		this.amount = BigDecimal.valueOf(amount);
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}
	
	

}
