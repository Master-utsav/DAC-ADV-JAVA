package org.hamza.helper;

import java.io.IOException;

import org.hamza.pojo.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/authenticate")
public class Authenticate extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        
        
        
        if (session == null || session.getAttribute("user") == null) {
            request.setAttribute("isAuthenticated", false);
            request.setAttribute("isAdmin", false);
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
        
        User user = (User) session.getAttribute("user");
        System.out.println("userId: " + user.getUserId());
        System.out.println("role: " + user.getRole());
        
        request.setAttribute("isAuthenticated", true);
        request.setAttribute("isAdmin", "ADMIN".equalsIgnoreCase(user.getRole()));
        response.setStatus(HttpServletResponse.SC_OK);
    }
}