package org.utsav.web.dao;

import java.util.List;

import org.utsav.web.entity.Category;

public interface CategoryDao {
	
	List<Category> findAllCategories();
	
	Category findById(int categoryId);
	
}
