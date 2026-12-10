package org.hamza.web.beans;

import java.io.Serializable;
import java.sql.Timestamp;

public class Category implements Serializable {
	
	private static final long serialVersionUID = 3107382699356805078L;
	
	int       categoryId;
    String    categoryName;
    String    categoryImageUrl;     
    int       createdBy;	
    transient Timestamp createdAt;
    
    
    public Category(int categoryId, String categoryName, String categoryImageUrl, int createdBy) {
    	this.categoryId = categoryId;
    	this.categoryName = categoryName;
    	this.categoryImageUrl = categoryImageUrl;
    	this.createdBy = createdBy;
    }
    
	public int getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(int categoryId) {
		this.categoryId = categoryId;
	}
	public String getCategoryName() {
		return categoryName;
	}
	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}
	public String getCategoryImageUrl() {
		return categoryImageUrl;
	}
	public void setCategoryImageUrl(String categoryImageUrl) {
		this.categoryImageUrl = categoryImageUrl;
	}
	public int getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(int createdBy) {
		this.createdBy = createdBy;
	}
    
    

}
