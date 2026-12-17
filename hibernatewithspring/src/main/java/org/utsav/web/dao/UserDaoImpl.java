package org.utsav.web.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.SelectionQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.utsav.web.entity.Users;

@Repository
public class UserDaoImpl implements UserDao {

	@Autowired
	private SessionFactory sessionFactory;

	public UserDaoImpl() {

	}

	@Override
	public boolean valiadateUser(String userName, String password) {

		System.out.println("inside valiadateUser() method");

		Transaction transaction = null;
		try {
			Session session = sessionFactory.openSession();

			transaction = session.beginTransaction();

			SelectionQuery<Users> query = session
					.createSelectionQuery("select u from Users u where u.userName=?1 and u.password=?2", Users.class);
			query.setParameter(1, userName);
			query.setParameter(2, password);
			Users user = query.getSingleResult();
			return user != null;

		} catch (Exception e) {
			e.printStackTrace();
			if (transaction != null) {
				transaction.rollback();
			}
		}
		return false;

	}

	@Override
	public boolean createNewUser(String userName, String password, String name, String email) {
		Transaction transaction = null;
		try {
			Session session = sessionFactory.openSession();
			transaction = session.beginTransaction();
			Users user = new Users(userName, password, name, email);
			session.persist(user);
			transaction.commit();
			return true;

		} catch (Exception e) {
			e.printStackTrace();
			if (transaction != null) {
				transaction.rollback();
			}
			return false;
		}

	}

}
