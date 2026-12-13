package org.utsav.web.dao.card;

import java.io.Serializable;
import java.util.List;

import org.utsav.web.entity.Card;

public interface ICard extends Serializable {
	public boolean createUserCard(String cardNumber, String expiry, String cvv, double ammount, int userId);
	public int getCardId(int userId);
	public Card getCardDetails(int cardId);
	public List<Card> getAllCards();
	public boolean removeCard(int cardId);
}
