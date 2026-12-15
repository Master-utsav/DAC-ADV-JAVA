<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@page import="org.utsav.mvc.model.Product"%>
<%@page import="org.utsav.mvc.model.User"%>
<%
    String contextPath = request.getContextPath();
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
    <link rel="stylesheet" href="<%= contextPath %>/css/global.css">
</head>
<body>

<header class="navbar">
    <a href="<%= contextPath %>/products" class="brand-mark">
        <span class="brand-dot"></span> mvc-shop
    </a>

    <div class="nav-user">
        <div class="user-meta">
            <span class="user-name"><%= user.fullName() %></span>
            <span class="user-email"><%= user.email() %></span>
        </div>
        <form action="<%= contextPath %>/logout" method="post">
            <button type="submit" class="btn btn-secondary">Sign out</button>
        </form>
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
                        <td class="col-id">#<%= p.id() %></td>
                        <td class="col-name"><%= p.name() %></td>
                        <td><%= p.description() %></td>
                        <td class="col-price">$<%= String.format("%.2f", p.price()) %></td>
                        <td>
                            <% if (p.stock() == 0) { %>
                                <span class="badge badge-out-stock">Out of stock</span>
                            <% } else if (p.stock() <= 20) { %>
                                <span class="badge badge-low-stock"><%= p.stock() %> left</span>
                            <% } else { %>
                                <span class="badge badge-in-stock"><%= p.stock() %> in stock</span>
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