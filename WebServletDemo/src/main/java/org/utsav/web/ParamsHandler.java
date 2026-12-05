package org.utsav.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;

/**
 * Servlet implementation class PostHandle
 */
@WebServlet("/set-params")
public class ParamsHandler extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Map<String, String[]> mpp = request.getParameterMap();
		PrintWriter out = response.getWriter();
		
		Iterator<Map.Entry<String, String[]>> entrySet = mpp.entrySet().iterator();
		
		out.write("<html>");
		out.write("<body>");
		out.write("<table border=\"1\">");
		
		
		
		out.write("<thead>");
		out.write("<tr>");
		out.write("<th> Parameters </th>");
		out.write("<th> Values </th>");
		out.write("<tr>");
		out.write("</thead>");
		
		out.write("<tbody center>");
		while(entrySet.hasNext()) {
			Map.Entry<String , String[]> entry = entrySet.next();
			String key = entry.getKey();
			String[] values = entry.getValue();
			
			out.write("<tr>");
			out.write("<td>" + key + "</td>");
			
			StringBuffer strB = new StringBuffer();
			for(String it : values) {
				strB.append(it);
				if(!it.isBlank()) {
					strB.append(", ");
				}
			}
			
			out.write("<td>" + strB + "</td>");
			out.write("</tr>");
		}
		out.write("</tbody>");
		out.write("</table>");
		out.write("</body>");
		out.write("</html>");
		
		
		
		
	}

}
