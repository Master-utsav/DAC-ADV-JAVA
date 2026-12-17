package org.utsav.web.dao;

import java.util.List;

import org.utsav.web.entity.Product;

public interface ProductDao {

	List<Product> findAllProductByCategoryId(Long CategoryId);

	List<Product> findAllProducts();

}
