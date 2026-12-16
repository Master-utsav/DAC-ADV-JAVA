<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ page import="org.utsav.mvcintern.model.User" %>
<%@ page import="org.utsav.mvcintern.model.Product" %>
<%@ page import="java.util.List" %>
<%
    User user = (User) request.getAttribute("user");
    @SuppressWarnings("unchecked")
    List<Product> products = (List<Product>) request.getAttribute("products");
    int productCount = (products != null) ? products.size() : 0;
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Products — Shop</title>
    <link rel="stylesheet" href="<spring:url value='/css/global.css'/>">
</head>
<body>

<header class="navbar">
    <a href="<spring:url value='/products'/>" class="brand-mark">
        <span class="brand-dot"></span> mvc-shop
    </a>

    <div class="nav-user">
        <div class="user-meta">
            <span class="user-name"><%= user.getFullName() %></span>
            <span class="user-email"><%= user.getEmail() %></span>
        </div>
        <spring:url value="/logout" var="logoutAction"/>
        <form:form action="${logoutAction}" method="post">
            <button type="submit" class="btn btn-secondary">Sign out</button>
        </form:form>
    </div>
</header>

<main class="container">
    <div class="page-header">
        <h1>Products</h1>
        <span class="item-count"><%= productCount %> items</span>
    </div>

    <div class="table-card">
        <table class="data-table">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Product</th>
                    <th>Description</th>
                    <th>Price</th>
                    <th>Inventory</th>
                </tr>
            </thead>
            <tbody>
                <%
                    if (products != null) {
                        for (Product p : products) {
                %>
                    <tr>
                        <td class="col-id">#<%= p.getId() %></td>
                        <td class="col-name"><%= p.getName() %></td>
                        <td><%= p.getDescription() %></td>
                        <td class="col-price">$<%= String.format("%.2f", p.getPrice()) %></td>
                        <td>
                            <% if (p.getStock() == 0) { %>
                                <span class="badge badge-out-stock">Out of stock</span>
                            <% } else if (p.getStock() <= 20) { %>
                                <span class="badge badge-low-stock"><%= p.getStock() %> left</span>
                            <% } else { %>
                                <span class="badge badge-in-stock"><%= p.getStock() %> in stock</span>
                            <% } %>
                        </td>
                    </tr>
                <%
                        }
                    }
                %>
            </tbody>
        </table>
    </div>
</main>

</body>
</html>