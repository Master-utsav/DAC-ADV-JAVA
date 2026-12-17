<%@page import="org.springframework.context.ApplicationContext"%>
<%@page import="org.utsav.web.entity.Product"%>
<%@page import="org.utsav.web.dao.ProductDao"%>
<%@page import="org.utsav.web.dao.ProductDao"%>

<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Products</title>
</head>
<body>

	<h2>Products</h2>

	<h3>
		Welcome,
		<%=session.getAttribute("userName")%></h3>
	<h3>
		<a href='logout'>Logout</a>
	</h3>

	<%
	ApplicationContext context = (ApplicationContext) application.getAttribute("springContext");
	ProductDao productDao = context.getBean(ProductDao.class);
	List<Product> products = productDao.findAllProductByCategoryId(Long.parseLong(request.getParameter("categoryId")));

	if (products == null || products.isEmpty()) {
	%>
	<p>No Products Found</p>
	<%
	} else {
	%>
	<table border='1' cellpadding='6' cellspacing='0'>

		<tr>
			<th>ID</th>
			<th>Name</th>
			<th>Price</th>
			<th></th>
		</tr>

		<%
		for (Product p : products) {
		%>
		<tr>
			<td><%=p.getId()%></td>
			<td><%=p.getProductName()%></td>
			<td><%=p.getPrice()%></td>
			<td><a
				href='addToCart?productId=<%=p.getId()%>&productName=<%=p.getProductName()%>&price=<%=p.getPrice()%>&categoryId=<%=p.getCategory()%>'>Add
					To Cart</a></td>
		</tr>
		<%
		}
		%>

	</table>

	<%
	}
	%>



</body>
</html>