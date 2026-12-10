package org.hamza.web.dao.product;

import java.io.Serializable;
import java.util.List;

import org.hamza.web.beans.Product;

public interface IProduct extends Serializable {

	public boolean createProduct(String productName, String description, double price, int stock, String imageUrl, int categoryId, int createdBy);
	public List<Product> getAllProducts();
	public Product getProduct(int productId);
}
