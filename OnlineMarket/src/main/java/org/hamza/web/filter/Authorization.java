package org.hamza.web.filter;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebFilter(urlPatterns = {"/admin/*"})
public class Authorization  implements Filter {
	
	@Override
	public void doFilter(ServletRequest arg0, ServletResponse arg1, FilterChain arg2)
			throws IOException, ServletException {
		
		HttpServletRequest request = (HttpServletRequest) arg0;
		HttpServletResponse response = (HttpServletResponse) arg1;
		
        boolean isAuthenticated = Boolean.TRUE.equals(request.getAttribute("isAuthenticated"));
	    boolean isAdmin = Boolean.TRUE.equals(request.getAttribute("isAdmin"));
	    
	    if(isAuthenticated == false) {
	    	 response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		     response.sendRedirect("login.jsp");
	    }
	    if(isAdmin == false) {
	    	response.setStatus(HttpServletResponse.SC_FORBIDDEN);
	        response.sendRedirect("home.jsp");
	    }
	    response.setStatus(HttpServletResponse.SC_OK);
	    
	    arg2.doFilter(request, response);
	}
 
}
