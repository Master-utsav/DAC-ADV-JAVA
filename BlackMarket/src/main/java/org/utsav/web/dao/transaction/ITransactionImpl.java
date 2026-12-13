package org.utsav.web.dao.transaction;

import java.sql.Timestamp;
import java.time.LocalDateTime;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.utsav.web.entity.TransactionEntity;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;

public class ITransactionImpl implements ITransaction {
	private static final long serialVersionUID = 3591444478104027297L;

	SessionFactory factory;
	boolean isSuccess = false;
    
	public ITransactionImpl() {
		int randomNumber = (int) (Math.random() * 10);
		isSuccess = randomNumber < 5 ? true : false;
	}
	
	public ITransactionImpl(ServletContext context) {
		this();
		factory  = (SessionFactory) context.getAttribute("hibernateFactory");
	}

	public ITransactionImpl(ServletConfig config) {
		this(config.getServletContext());
		if(factory == null) {
			factory  = (SessionFactory) config.getServletContext().getAttribute("hibernateFactory");
		}
	}
    
	@Override
	public int saveTransaction(int cardId, int userId, double amount) {
		Transaction tx = null;
		int id;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            TransactionEntity userTxn = new TransactionEntity();
            userTxn.setUserId(userId);
            userTxn.setCardId(cardId);
            userTxn.setAmount(amount);
            userTxn.setStatus(isSuccess ? "SUCCESS" : "FAILED");
            userTxn.setCreatedAt(Timestamp.valueOf(LocalDateTime.now()));
            session.persist(userTxn);
            id = userTxn.getTransactionId();
            tx.commit();
            return id;
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw new RuntimeException("failed to save transaction: " + e.getMessage() + e);
        }
	}

	@Override
	public boolean saveFailedTransaction(int cardId, int userId, double amount) {
		Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();
            TransactionEntity failedTxn = new TransactionEntity();
            failedTxn.setUserId(userId);
            failedTxn.setCardId(cardId);
            failedTxn.setAmount(amount);
            failedTxn.setStatus("FAILED");
            failedTxn.setCreatedAt(Timestamp.valueOf(LocalDateTime.now()));
            session.persist(failedTxn);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw new RuntimeException("failed to save failed transaction: " + e.getMessage() + e);
        }
	}

	@Override
	public boolean isTransactionSuccessfully(int transactionId) {
		try(Session session = factory.openSession()){
			TransactionEntity txnE = session.createNamedQuery("TransactionEntity.findById" , TransactionEntity.class).setParameter(1, transactionId).getSingleResultOrNull();
			if(txnE == null) throw new RuntimeException("Failed to fetch the transaction");
			return txnE.getStatus().equalsIgnoreCase("SUCCESS");
		}
	}

	
}