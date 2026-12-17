package org.utsav.web.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.utsav.web.dao.UserDao;
import org.utsav.web.dao.UserDaoImpl;
import org.utsav.web.entity.Users;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private UserDao userDao;

	@Override
	public void init() {
		AnnotationConfigApplicationContext context = (AnnotationConfigApplicationContext) getServletContext().getAttribute("springContext");
	    userDao = context.getBean(UserDao.class);
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		PrintWriter out = response.getWriter();

		HttpSession httpSession = request.getSession(false);

		Users user = (Users) httpSession.getAttribute("user");

		if (userDao.createNewUser(user.getUserName(), user.getPassword(), user.getName(), user.getEmail())) {

			RequestDispatcher requestDispatcher = request.getRequestDispatcher("login.jsp");
			out.println("<font color='blue' >User Registered Successfully!  </font>");

			requestDispatcher.include(request, response);

		} else {

			RequestDispatcher requestDispatcher = request.getRequestDispatcher("register.jsp");
			out.println("<font color='red' >Failed to Register try again </font>");
			requestDispatcher.include(request, response);
		}
	}

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		doPost(req, resp);
	}

}
