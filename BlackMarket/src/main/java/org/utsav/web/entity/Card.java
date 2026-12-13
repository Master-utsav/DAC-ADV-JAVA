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
	@NamedQuery(name = "Card.findByCardId" , query = "SELECT objCard FROM Card objCard WHERE objCard.cardId = ?1"),
	@NamedQuery(name = "Card.findByUserId" , query = "SELECT objCard FROM Card objCard WHERE objCard.userId = ?1"),
	@NamedQuery(name = "Card.removeById" , query = "DELETE FROM Card objCard WHERE objCard.cardId = ?1"),
	@NamedQuery(name = "Card.addAmount" , query = "UPDATE Card objCard SET objCard.balance = objCard.balance + ?1 WHERE objCard.cardId = ?2"),
	@NamedQuery(name = "Card.deductAmount" , query = "UPDATE Card objCard SET objCard.balance = objCard.balance - ?1 WHERE objCard.cardId = ?2"),
})
public class Card {
	
	@Id
	@GeneratedValue(generator = "increment")
	@Column(name = "cardid")
	int cardId;
	
	@Column(name = "cardholdername")
	String cardHolderName;
	
	@Column(name = "cardnumber")
	String cardNumber;
	
	@Column(name = "expiry")
	String expiry;
	
	@Column(name = "cvv")
	String cvv;
	
	@Column(name = "balance" , precision = 12, scale = 2)
	BigDecimal balance;
	
	@Column(name = "userid")
	int userId;
    
	public Card(String cardHolderName, String cardNumber, String expiry, String cvv, double balance, int userId) {
		super();
		this.cardHolderName = cardHolderName;
		this.cardNumber = cardNumber;
		this.expiry = expiry;
		this.cvv = cvv;
		this.balance = BigDecimal.valueOf(balance);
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

	public double getBalance() {
		return balance.doubleValue();
	}

	public void setAmount(double balance) {
		this.balance = BigDecimal.valueOf(balance);
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}
	
	public String getCardHolderName() {
		return cardHolderName;
	}

	public void setCardHolderName(String cardHolderName) {
		this.cardHolderName = cardHolderName;
	}
	
	

}
