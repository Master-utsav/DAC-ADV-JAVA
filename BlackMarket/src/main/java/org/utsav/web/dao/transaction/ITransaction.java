package org.utsav.web.dao.transaction;

import java.io.Serializable;

public interface ITransaction extends Serializable {
	public int saveTransaction(int cardId, int userId, double amount, boolean isSuccess);
	public boolean isTransactionSuccessfully(int transactionId);
	public int saveFailedTransaction(int cardId, int userId, double amount, boolean isSuccess);
}
