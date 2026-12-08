package org.hamza.helper;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/authenticate")
public class Authenticate extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userName") == null) {
            request.setAttribute("isAuthenticated", false);
            request.setAttribute("isAdmin", false);
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        String role = String.valueOf(session.getAttribute("role"));
        request.setAttribute("isAuthenticated", true);
        request.setAttribute("isAdmin", "ADMIN".equalsIgnoreCase(role));
        response.setStatus(HttpServletResponse.SC_OK);
    }
}