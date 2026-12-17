<%@page import="org.utsav.web.entity.Product"%>

<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Checkout Page</title>
</head>
<body>

	<%
	List<Product> products = (List<Product>) session.getAttribute("cart");
	if (products == null) {
		products = new java.util.ArrayList<>();
	}

	float totalPrice = 0.0f;

	for (Product p : products) {
		totalPrice += p.getPrice();
	}
	%>

	<table border="1">

		<tr>
			<th>Id</th>
			<th>Product Name</th>
			<th>Category Id</th>
			<th>Price</th>
		</tr>

		<%
		for (Product p : products) {
		%>
		<tr>
			<td><%=p.getId()%></td>
			<td><%=p.getProductName()%></td>
			<td><%=p.getCategory()%></td>
			<td><%=p.getPrice()%></td>
		</tr>

		<%
		}
		%>

	</table>
	<h3>
		<strong>Total Price: <%=totalPrice%></strong>
	</h3>

	<a href='payment?totalPrice=<%=totalPrice%>'>Click here Payment</a>

</body>
</html>