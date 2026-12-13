package org.utsav.web.dao.order;

import java.io.Serializable;

public interface IOrder extends Serializable {
	public boolean createOrder(int userId, int transactionId, double totalAmount);
}   