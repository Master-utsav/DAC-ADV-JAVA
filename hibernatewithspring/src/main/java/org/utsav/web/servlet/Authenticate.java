package org.utsav.web.servlet;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.utsav.web.dao.UserDao;
import org.utsav.web.dao.UserDaoImpl;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/authenticate")
public class Authenticate extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	private UserDao userDao;

	@Override
	public void init() {
		AnnotationConfigApplicationContext context = (AnnotationConfigApplicationContext) getServletContext().getAttribute("springContext");
	    userDao = context.getBean(UserDao.class);
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {

			if (userDao.valiadateUser(request.getParameter("userName"), request.getParameter("password"))) {

				HttpSession httpSession = request.getSession(true);
				httpSession.setAttribute("userName", request.getParameter("userName"));

				response.sendRedirect("category.jsp");
			} else {

				response.sendRedirect("login.jsp");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
