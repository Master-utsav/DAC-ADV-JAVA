package org.utsav.web.servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.utsav.web.dao.CategoryDao;
import org.utsav.web.dao.CategoryDaoImpl;
import org.utsav.web.dao.UserDao;
import org.utsav.web.entity.Category;
import org.utsav.web.entity.Product;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/addToCart")
public class AddToCart extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private CategoryDao categoryDao;
	
	@Override
	public void init() {
		AnnotationConfigApplicationContext context = (AnnotationConfigApplicationContext) getServletContext().getAttribute("springContext");
	    categoryDao = context.getBean(CategoryDao.class);
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		int productId = Integer.parseInt(request.getParameter("productId"));
		String productName = request.getParameter("productName");
		float price = Float.parseFloat(request.getParameter("price"));
		int categoryId = Integer.parseInt(request.getParameter("categoryId"));
		
		Category category=   categoryDao.findById(categoryId);

		Product product = new Product(productId, productName, price, category);

		HttpSession httpSession = request.getSession(false);

		List<Product> products = (List<Product>) httpSession.getAttribute("cart");

		if (httpSession.getAttribute("cart") == null) {
			products = new ArrayList<Product>();
		}
		products.add(product);

		httpSession.setAttribute("cart", products);

		response.sendRedirect("category.jsp");

	}

}
