package web.tags;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jakarta.servlet.ServletContext;
import jakarta.servlet.jsp.JspException;
import jakarta.servlet.jsp.tagext.TagSupport;

public class GetUser extends TagSupport {

	@Override
	public int doEndTag() throws JspException {
		
		return EVAL_PAGE;
	}

	@Override
	public int doStartTag() throws JspException {
		ServletContext context = pageContext.getServletContext();
		
		Connection c = (Connection) context.getAttribute("connection");
		try (PreparedStatement ps = c.prepareStatement("select * from users");
				ResultSet rs = ps.executeQuery()) {
			
			while(rs.next()) {
				pageContext.getOut().println("<h1>" + rs.getString("username") + "|" + rs.getString("password") + "</h1>");
			}
		} catch (SQLException | IOException e) {
			e.printStackTrace();
		}
		
		return EVAL_BODY_INCLUDE;
	}

}
