package org.utsav.web.utils.filters;

import java.io.IOException;
import org.utsav.web.entity.User;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebFilter(urlPatterns = {"/*"})
public class Authentication implements Filter {

    private static final String[] USER_ROUTES = {
        "/products.jsp", "/usercart.jsp", "/checkout.jsp", "/add-card.jsp", "/orders.jsp", "/logout", "/payment-handler", "/add-card", "/update-balance"
    };
    private static final String[] ADMIN_ROUTES = {
        "/admin/*", "/add-category.jsp", "/add-product.jsp"
    };
    private static final String[] AUTH_ROUTES = {
        "/auth/login", "/auth/signup", "/login.jsp", "/signup.jsp"
    };
    private static final String[] COMMON_ROUTES = {
        "/", "/home.jsp", "/index.jsp"
    };

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        String path = request.getRequestURI().substring(request.getContextPath().length());

        if (path.endsWith(".css") || path.endsWith(".js") || path.endsWith(".png") || path.endsWith(".webmanifest")
                || path.endsWith(".jpg") || path.endsWith(".ico")) {
            chain.doFilter(request, response);
            return;
        }

        HttpSession session = request.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("user") : null;

        boolean isAuthenticated = (Boolean) (user != null);
        boolean isAdmin = (Boolean) (isAuthenticated && "ADMIN".equalsIgnoreCase(user.getRole()));
        
        if (session != null) {
            session.setAttribute("isAuthenticated", isAuthenticated);
            session.setAttribute("isAdmin", isAdmin);
        }
        
        if(request.getRequestURI().equals(request.getContextPath())) {
        	response.sendRedirect(request.getContextPath() + "/home.jsp");
            return;
        }
        
        if(isAuthenticated && matchesRoute(path, AUTH_ROUTES)) {
        	response.sendRedirect(request.getContextPath() + "/products.jsp");
            return;
        }

        if (matchesRoute(path, AUTH_ROUTES) || matchesRoute(path, COMMON_ROUTES)) {
            chain.doFilter(request, response);
            return;
        }
        
        if(isAuthenticated && matchesRoute(path, AUTH_ROUTES)) {
        	response.sendRedirect(request.getContextPath() + "/home.jsp");
            return;
        }
        
        
        if (!isAuthenticated && (matchesRoute(path, USER_ROUTES) || matchesRoute(path, ADMIN_ROUTES))) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }
        
        if (matchesRoute(path, ADMIN_ROUTES) && !isAdmin) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Admin access required.");
            return;
        }

        chain.doFilter(request, response);
    }

    private boolean matchesRoute(String path, String[] routes) {
        for (String route : routes) {
            if (route.endsWith("/*")) {
                String prefix = route.substring(0, route.length() - 1);
                if (path.startsWith(prefix)) {
                    return true;
                }
            } else if (path.equals(route)) {
                return true;
            }
        }
        return false;
    }
}