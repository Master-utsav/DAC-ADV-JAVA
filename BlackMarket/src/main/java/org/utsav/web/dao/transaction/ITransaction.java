package org.utsav.web.dao.transaction;

import java.io.Serializable;

public interface ITransaction extends Serializable {
	public int saveTransaction(int cardId, int userId, double amount);
	public boolean isTransactionSuccessfully(int transactionId);
	public boolean saveFailedTransaction(int cardId, int userId, double amount);
}
