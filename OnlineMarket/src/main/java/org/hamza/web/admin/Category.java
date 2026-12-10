package org.hamza.web.admin;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import org.hamza.web.beans.User;
import org.hamza.web.dao.category.ICategory;
import org.hamza.web.dao.category.ICategoryImpl;
import org.hamza.web.dao.product.IProduct;
import org.hamza.web.dao.product.IProductImpl;


@WebServlet("/admin/category")
public class Category extends HttpServlet {
	private static final long serialVersionUID = 1L;

	ICategory category;
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		this.category = new ICategoryImpl(config);
	}
	
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String categoryName = request.getParameter("categoryName");
		String categoryImageUrl = request.getParameter("categoryImageUrl");
		User user = (User) request.getSession().getAttribute("user");
		
		if(user == null) {
			request.setAttribute("error", "User uis not authorized or authenticated");
			throw new ServletException("User uis not authorized or authenticated");
		}
		int createdBy = user.getUserId();
		
		if(categoryName == null || categoryImageUrl == null) {
			request.setAttribute("error", "Please Enter the fields");
			throw new ServletException("Please Enetr the Credentials");
		}
		
		
		boolean result = category.createCategory(categoryName, categoryImageUrl, createdBy);
		
		if(result) {
			request.setAttribute("success", "Category created Succsessfully");
		}
		else {
			request.setAttribute("error", "Category creation Failed");
		}
		
		response.sendRedirect(request.getContextPath() + "/products.jsp");
		
	}

}
