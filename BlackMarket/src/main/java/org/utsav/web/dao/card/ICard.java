package org.utsav.web.dao.card;

import java.io.Serializable;
import java.util.List;

import org.utsav.web.entity.Card;

public interface ICard extends Serializable {
	public boolean createUserCard(String cardHolderName, String cardNumber, String expiry, String cvv, double ammount, int userId);
	public Card getCardDetails(int cardId);
	public List<Card> getCardsByUserId(int userId);
	public List<Card> getAllCards();
	public boolean addAmount(double price, int cardId);
	public boolean deductAmount(double price, int card);
	public boolean removeCard(int cardId);
}
