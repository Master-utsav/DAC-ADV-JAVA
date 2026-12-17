package org.utsav.web.servlet;

import java.io.IOException;
import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.utsav.web.dao.ProductDao;
import org.utsav.web.dao.ProductDaoImpl;
import org.utsav.web.dao.UserDao;
import org.utsav.web.entity.Product;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/products")
public class ProductServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private ProductDao productDao;

	@Override
	public void init() {
		AnnotationConfigApplicationContext context = (AnnotationConfigApplicationContext) getServletContext().getAttribute("springContext");
	    productDao = context.getBean(ProductDao.class);
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		List<Product> allProducts = productDao
				.findAllProductByCategoryId(Long.parseLong(request.getParameter("categoryId")));

		request.setAttribute("products", allProducts);

		RequestDispatcher requestDispatcher = request.getRequestDispatcher("product.jsp");

		requestDispatcher.forward(request, response);
	}

}
