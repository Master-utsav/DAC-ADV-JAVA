package org.hamza.web.dao.category;

import java.io.Serializable;
import java.util.List;

import org.hamza.web.beans.Category;

public interface ICategory extends Serializable {
      
	public boolean createCategory(String categoryName, String categoryImageUrl, int createdBy);
	public List<Category> getAllCategory();
	public Category getCategory(int categoryId);
	
	
}
