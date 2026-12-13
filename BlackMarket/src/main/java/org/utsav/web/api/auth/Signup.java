package org.utsav.web.api.auth;

import java.io.IOException;

import org.utsav.web.dao.user.IUser;
import org.utsav.web.dao.user.IUserImpl;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/signup")
public class Signup extends HttpServlet {
    private static final long serialVersionUID = 1L;

    IUser user;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        user = new IUserImpl(config);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String userName = request.getParameter("userName");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        
        
        if (userName == null || userName.isBlank()
                || email == null || email.isBlank()
                || password == null || password.isBlank()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            request.setAttribute("error", "Please fill in all fields.");
            request.getRequestDispatcher("signup.jsp").forward(request, response);
            return;
        }
        
        try {
        	user.createUser(userName, email, password, "USER");
        	response.setStatus(HttpServletResponse.SC_CREATED);
            request.setAttribute("success", "Account created successfully. Please log in.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;
        }catch(Exception e) {
            response.setStatus(HttpServletResponse.SC_CONFLICT);
            request.setAttribute("error", "Username or email may already exist. -> " + e.getMessage());
            request.getRequestDispatcher("signup.jsp").forward(request, response);
            return;
        }

    }
}