package org.utsav.web.dao;

import java.util.Collections;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.utsav.web.entity.Category;

@Repository
public class CategoryDaoImpl implements CategoryDao {

	@Autowired
	private SessionFactory sessionFactory;

	public CategoryDaoImpl() {

	}

	@Override
	public List<Category> findAllCategories() {

		try {

			Session session = sessionFactory.openSession();
			Transaction transaction = session.beginTransaction();

			List<Category> allCategories = session.createQuery("select c from Category c", Category.class)
					.getResultList();

			transaction.commit();

			return allCategories;

		} catch (Exception e) {
			e.printStackTrace();

			return Collections.emptyList();

		}

	}

	@Override
	public Category findById(int categoryId) {
		Transaction transaction = null;
		try {
			Session session = sessionFactory.openSession();
			transaction = session.beginTransaction();

			Category category = session.find(Category.class, categoryId);

			transaction.commit();

			return category;

		} catch (Exception e) {
			e.printStackTrace();
			if (transaction != null) {
				transaction.rollback();
			}
			return null;
		}

	}

}
