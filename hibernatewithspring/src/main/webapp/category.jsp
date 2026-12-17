<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="org.utsav.web.entity.Category"%>
<%@ page import="org.utsav.web.dao.CategoryDao"%>
<%@ page import="org.springframework.context.ApplicationContext"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Category</title>
</head>
<body>

	<h1>Category Page</h1>

	<h3>Welcome, <%=session.getAttribute("userName")%></h3>
	<h3><a href="logout">Logout</a></h3>
	<h3><a href="checkout">Checkout</a></h3>

	<table>
		<tr>
			<th>Id</th>
			<th>Category Name</th>
		</tr>
		<%
		ApplicationContext context = (ApplicationContext) application.getAttribute("springContext");
		CategoryDao categoryDao = context.getBean(CategoryDao.class);
		List<Category> allCategories = categoryDao.findAllCategories();

		for (Category c : allCategories) {
		%>
		<tr>
			<td><%=c.getId()%></td>
			<td><a href="products?categoryId=<%=c.getId()%>"><%=c.getCategoryName()%></a></td>
		</tr>
		<%
		}
		%>
	</table>

</body>
</html>