package org.utsav.web.api.admin;

import java.io.IOException;

import org.utsav.web.dao.product.IProduct;
import org.utsav.web.dao.product.IProductImpl;
import org.utsav.web.entity.User;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin/product")
public class Product extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	IProduct product;
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		this.product = new IProductImpl(config);
	}
    
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String productName = request.getParameter("productName");
		String description = request.getParameter("description");
		double price = Double.parseDouble(request.getParameter("price"));
		int stock = Integer.parseInt(request.getParameter("stock"));
		String imageUrl = request.getParameter("imageUrl");
		int categoryId = Integer.parseInt(request.getParameter("categoryId"));
		User user = (User) request.getSession().getAttribute("user");
		int createdBy = user.getUserId();
		
		if(productName == null || description == null || imageUrl == null) {
			request.setAttribute("error", "Please Enter the fields");
			throw new ServletException("Please Enetr the Credentials");
		}
		
		
		boolean result = product.createProduct(productName, description, price, stock, imageUrl, categoryId, createdBy);
		
		if(result) {
			request.setAttribute("success", "Product created Succsessfully");
		}
		else {
			request.setAttribute("error", "Product creation Failed");
		}
		response.sendRedirect(request.getContextPath() + "/products.jsp");
		
	}

}
