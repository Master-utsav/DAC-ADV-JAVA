package org.utsav.web.dao.category;

import java.io.Serializable;
import java.util.List;

import org.utsav.web.entity.Category;


public interface ICategory extends Serializable {
      
	public boolean createCategory(String categoryName, String categoryImageUrl, int createdBy);
	public List<Category> getAllCategory();
	public Category getCategory(int categoryId);
	
	
}
