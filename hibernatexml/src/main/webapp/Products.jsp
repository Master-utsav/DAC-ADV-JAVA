
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@page import="org.utsav.web.bean.Product"%>
<%@page import="java.util.List"%>
<!DOCTYPE html>
<html>
<head>
    <title>All Products</title>
</head>
<body>

	<%
	    if (request.getAttribute("productList") == null) {
	        response.sendRedirect(request.getContextPath() + "/products");
	        return;
	    }
	%>

    <h2>All Products</h2>

    <!-- Retrieve the loaded list from the Servlet -->
    <jsp:useBean id="productList" type="java.util.List" scope="request" />

    <ul>
        <%
            List<Product> products = (List<Product>) productList;
            if (products != null && !products.isEmpty()) {
                for (Product item : products) {
                    pageContext.setAttribute("currentProduct", item);
        %>
                    <jsp:useBean id="currentProduct" type="org.utsav.web.bean.Product" scope="page" />
                    <li>
                        <strong><jsp:getProperty name="currentProduct" property="productName" /></strong>
                        (ID: <jsp:getProperty name="currentProduct" property="productId" />) - 
                        Price: ₹<jsp:getProperty name="currentProduct" property="price" /> | 
                        Stock: <jsp:getProperty name="currentProduct" property="stock" />
                        <br/>
                        <small><jsp:getProperty name="currentProduct" property="description" /></small>
                    </li>
        <%
                }
            } else {
        %>
                <li>No products found.</li>
        <%
            }
        %>
    </ul>

</body>
</html>


