package org.utsav.web.entity;

import java.io.Serializable;
import java.sql.Timestamp;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

@Entity
@Table(name = "category")
@NamedQueries({
    @NamedQuery(
        name = "Category.findAll", 
        query = "SELECT objCategory FROM Category objCategory"
    ),
    @NamedQuery(
        name = "Category.findById", 
        query = "SELECT objCategory FROM Category objCategory WHERE objCategory.categoryId = ?1"
    )
})
public class Category implements Serializable {
	
	private static final long serialVersionUID = 3107382699356805078L;
	
	@Id
	@GeneratedValue(generator = "increment")
	@Column(name = "categoryid")
	int categoryId;
	
	@Column(name = "categoryname")
    String categoryName;
	
	@Column(name = "categoryimageurl")
    String categoryImageUrl;  
	
	@Column(name = "createdby")
    int createdBy;	
	
	@Column(name = "createdat", updatable = false)
	@CreationTimestamp
    Timestamp createdAt;
    
    
    public Category(int categoryId, String categoryName, String categoryImageUrl, int createdBy) {
    	this.categoryId = categoryId;
    	this.categoryName = categoryName;
    	this.categoryImageUrl = categoryImageUrl;
    	this.createdBy = createdBy;
    }
    
    public Category() {
    	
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
