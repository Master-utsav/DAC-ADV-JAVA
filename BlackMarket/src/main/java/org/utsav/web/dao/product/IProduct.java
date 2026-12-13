package org.utsav.web.dao.product;

import java.io.Serializable;
import java.util.List;

import org.utsav.web.entity.Product;


public interface IProduct extends Serializable {

	public boolean createProduct(String productName, String description, Double price, int stock, String imageUrl, int categoryId, int createdBy);
	public List<Product> getAllProducts();
	public Product getProduct(int productId);
}
