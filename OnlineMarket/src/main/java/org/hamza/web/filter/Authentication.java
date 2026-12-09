package org.hamza.web.filter;

import java.io.IOException;

import org.hamza.web.beans.User;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebFilter(urlPatterns = {"/*"})
public class Authentication implements Filter {
    
	@Override
	public void doFilter(ServletRequest arg0, ServletResponse arg1, FilterChain arg2)
			throws IOException, ServletException {

		HttpServletRequest request = (HttpServletRequest) arg0;
		HttpServletResponse response = (HttpServletResponse) arg1;
		HttpSession session = request.getSession(false);
		String uri = request.getRequestURI();
		if (uri.endsWith(".css") || uri.endsWith(".js") || uri.endsWith(".png")) {
		    arg2.doFilter(request, response);
		    return;
		}
		        
        if (session == null || session.getAttribute("user") == null) {
	        request.setAttribute("isAuthenticated", false);
	        request.setAttribute("isAdmin", false);
	        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
	    }
        else {
    	    User user = (User) session.getAttribute("user");
    	    request.setAttribute("isAuthenticated", true);
    	    request.setAttribute("isAdmin", "ADMIN".equalsIgnoreCase(user.getRole()));
    	    response.setStatus(HttpServletResponse.SC_OK);
        }
        
        arg2.doFilter(request, response);
	   
	}

}
