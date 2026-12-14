package org.utsav.web.bean;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

public class Product implements Serializable {

	private static final long serialVersionUID = 8169643555128215626L;
	
	 int productId;
	 
	 String productName;
	 
	 String description;
	 
	 BigDecimal price;
	 
	 int stock;
	 
	 String imageUrl;
	 
	 int categoryId;
	
	 int createdBy;

	 Timestamp createdAt;
	 
	
	 public Product(int productId, String productName, String description, 
					double price, int stock, String imageUrl, int categoryId,
					int createdBy) {
		this.productId  = productId;
		this.productName = productName;
		this.description = description;
		this.price = BigDecimal.valueOf(price);
		this.stock = stock;
		this.imageUrl = imageUrl;
		this.categoryId = categoryId;
		this.createdBy = createdBy;
	}
	 
	public Product() {
		
	}
	 
	 
	 
	 public Timestamp getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Timestamp createdAt) {
		this.createdAt = createdAt;
	}

	 public int getProductId() {
		 return productId;
	 }
	 public void setProductId(int productId) {
		 this.productId = productId;
	 }
	 public String getProductName() {
		 return productName;
	 }
	 public void setProductName(String productName) {
		 this.productName = productName;
	 }
	 public String getDescription() {
		 return description;
	 }
	 public void setDescription(String description) {
		 this.description = description;
	 }
	 public double getPrice() {
		 return price.doubleValue();
	 }
	 public void setPrice(double price) {
		 this.price = BigDecimal.valueOf(price);
	 }
	 public int getStock() {
		 return stock;
	 }
	 public void setStock(int stock) {
		 this.stock = stock;
	 }
	 public String getImageUrl() {
		 return imageUrl;
	 }
	 public void setImageUrl(String imageUrl) {
		 this.imageUrl = imageUrl;
	 }
	 public int getCategoryId() {
		 return categoryId;
	 }
	 public void setCategoryId(int categoryId) {
		 this.categoryId = categoryId;
	 }
	 public int getCreatedBy() {
		 return createdBy;
	 }
	 public void setCreatedBy(int createdBy) {
		 this.createdBy = createdBy;
	 }

}
