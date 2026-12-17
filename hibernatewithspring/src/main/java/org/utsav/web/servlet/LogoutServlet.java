package org.utsav.web.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession httpSession = request.getSession(false);

		PrintWriter out = response.getWriter();

		if (httpSession != null) {
			httpSession.invalidate();
		}

		HttpSession newHttpSession = request.getSession(true);

		newHttpSession.setAttribute("logoutmessage", "You are successfully logout!");
		response.sendRedirect("login.jsp");

	}

}
