package org.utsav.web.api.user;

import java.io.IOException;
import java.util.List;

import org.utsav.web.bean.Product;
import org.utsav.web.dao.product.ProductDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
// Note: Use javax.servlet.* instead of jakarta.servlet.* if you are on Tomcat 9 or older

@WebServlet("/products")
public class ProductListServlet extends HttpServlet {

	private static final long serialVersionUID = -230983096927051350L;

	@Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        ProductDAO dao = new ProductDAO();
        List<Product> products = dao.getAllProducts();

        request.setAttribute("productList", products);
        request.getRequestDispatcher("Products.jsp").forward(request, response);
    }
}
