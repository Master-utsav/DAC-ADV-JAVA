package org.hamza.web.beans;

import java.io.Serializable;

public class Product implements Serializable {

	private static final long serialVersionUID = 8169643555128215626L;
	 int       productId;
	 String    productName;
	 String    description;
	 double    price;
	 int   	   stock;
	 String    imageUrl;
	 int       categoryId;
	 int       createdBy;
	 
	
	 public Product(int productId, String productName, String description, double price, int stock, String imageUrl, int categoryId,
			int createdBy) {
		 this.productId  = productId;
		this.productName = productName;
		this.description = description;
		this.price = price;
		this.stock = stock;
		this.imageUrl = imageUrl;
		this.categoryId = categoryId;
		this.createdBy = createdBy;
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
		 return price;
	 }
	 public void setPrice(Double price) {
		 this.price = price;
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
	 public static long getSerialversionuid() {
		 return serialVersionUID;
	 }
	 
	 

   
}
