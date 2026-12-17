package org.utsav.web.dao;

import java.util.Collections;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.utsav.web.entity.Product;

@Repository
public class ProductDaoImpl implements ProductDao {

	@Autowired
	private SessionFactory sessionFactory;

	public ProductDaoImpl() {

	}

	@Override
	public List<Product> findAllProductByCategoryId(Long categoryId) {

		Transaction transaction = null;
		try {

			Session session = sessionFactory.openSession();
			transaction = session.beginTransaction();

			Query<Product> query = session.createQuery("select p from Product p where p.category.id=?1", Product.class);
			query.setParameter(1, categoryId);
			List<Product> allProducts = query.getResultList();
			transaction.commit();

			return allProducts;

		} catch (Exception e) {
			e.printStackTrace();
			if (transaction != null) {
				transaction.rollback();
			}
			return Collections.emptyList();
		}
	}

	@Override
	public List<Product> findAllProducts() {
		Transaction transaction = null;
		try {

			Session session = sessionFactory.openSession();
			transaction = session.beginTransaction();

			Query<Product> query = session.createQuery("select p from Product p", Product.class);
			List<Product> allProducts = query.getResultList();
			transaction.commit();

			return allProducts;

		} catch (Exception e) {
			e.printStackTrace();
			if (transaction != null) {
				transaction.rollback();
			}
			return Collections.emptyList();
		}
	}

}
