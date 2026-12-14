<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, java.util.Collections, java.time.LocalTime, java.time.format.DateTimeFormatter" %>
<%@ page import="org.hibernate.Session, org.hibernate.SessionFactory" %>
<%@ page import="org.utsav.web.entity.Order" %>
<%@ page import="org.utsav.web.entity.User" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    int hour = LocalTime.now().getHour();
    boolean isLateNight = (hour >= 22 || hour < 4);
    String greetingPrefix = isLateNight ? "Late Night!"
                          : (hour < 12) ? "Good Morning"
                          : (hour < 17) ? "Good Afternoon" : "Good Evening";

    String displayName = (user.getUserName() != null && !user.getUserName().trim().isEmpty())
            ? user.getUserName() : "Guest";
    String fullGreeting = isLateNight
            ? greetingPrefix + " " + displayName
            : greetingPrefix + " — " + displayName;

    SessionFactory sf = (SessionFactory) application.getAttribute("hibernateFactory");
    List<Order> orders = Collections.emptyList();
    if (sf != null) {
        try (Session hbSession = sf.openSession()) {
            orders = hbSession.createQuery(
                        "FROM Order o WHERE o.userId = :uid ORDER BY o.id DESC", Order.class)
                    .setParameter("uid", user.getUserId())
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    Object successObj = request.getAttribute("success");
    String successMsg = (successObj != null) ? successObj.toString() : request.getParameter("success");

    Object errorObj = request.getAttribute("error");
    String errorMsg = (errorObj != null) ? errorObj.toString() : request.getParameter("error");

    DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a");

    double totalSpent = 0.0;
    for (Order o : orders) {
        totalSpent += o.getTotalAmount();
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>My Orders — hamzaMarket</title>
  <link rel="icon" type="image/x-icon" href="favicon.ico">
  <link rel="preconnect" href="https://fonts.googleapis.com" />
  <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin />
  <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&family=JetBrains+Mono:wght@400;500&display=swap" rel="stylesheet" />
  <link rel="stylesheet" href="${pageContext.request.contextPath}/global.css" />
</head>
<body>

  <div class="page-grid-bg" aria-hidden="true"></div>
  <div class="top-spotlight" aria-hidden="true"></div>

  <!-- Navigation Bar -->
  <div class="navbar-wrap">
    <div class="container container-wide">
      <header class="navbar navbar-products">
        <!-- Left: Logo -->
        <a href="${pageContext.request.contextPath}/home.jsp" class="logo" aria-label="hamzaMarket Home">
          <span class="logo-icon">
            <svg viewBox="0 0 32 32" width="26" height="26" fill="none" xmlns="http://www.w3.org/2000/svg" aria-hidden="true">
              <rect x="0.75" y="0.75" width="30.5" height="30.5" rx="7.25" fill="#0A0A0A" stroke="rgba(255,255,255,0.22)" stroke-width="1.5"/>
              <path d="M16 6.5L25.5 23.5H21.2L16 14.1L10.8 23.5H6.5L16 6.5Z" fill="#FFFFFF"/>
              <path d="M13.6 19.6H18.4L19.8 22.2H12.2L13.6 19.6Z" fill="#FFFFFF"/>
            </svg>
          </span>
          <span>hamzaMarket</span>
          <span class="logo-divider">/</span>
          <span class="logo-sub">store</span>
        </a>

        <!-- Center: Time-based Greeting -->
        <div class="nav-greeting" aria-live="polite">
          <span class="greeting-dot" aria-hidden="true"></span>
          <span id="timeGreeting" data-username="<%= displayName %>"><%= fullGreeting %></span>
        </div>

        <!-- Right: Account Navigation -->
        <nav class="nav-actions" aria-label="Account navigation">
          <a href="${pageContext.request.contextPath}/products.jsp" class="btn btn-secondary">Products</a>
          <a href="${pageContext.request.contextPath}/usercart.jsp" class="btn btn-secondary">
            <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">
              <circle cx="9" cy="21" r="1"></circle>
              <circle cx="20" cy="21" r="1"></circle>
              <path d="M1 1h4l2.68 13.39a2 2 0 0 0 2 1.61h9.72a2 2 0 0 0 2-1.61L23 6H6"></path>
            </svg>
            <span>Cart</span>
          </a>
          <a href="${pageContext.request.contextPath}/orders.jsp" class="btn btn-primary" aria-current="page">Orders</a>
          <a href="${pageContext.request.contextPath}/logout" class="btn btn-secondary btn-logout">Log out</a>
        </nav>
      </header>
    </div>
  </div>

  <!-- Mobile Greeting Bar -->
  <div class="mobile-greeting-bar">
    <div class="container container-wide">
      <div class="nav-greeting nav-greeting-mobile">
        <span class="greeting-dot" aria-hidden="true"></span>
        <span id="timeGreetingMobile" data-username="<%= displayName %>"><%= fullGreeting %></span>
      </div>
    </div>
  </div>

  <!-- Main Orders Content -->
  <main class="catalog-main">
    <div class="container container-wide">

      <!-- Header Toolbar -->
      <section class="catalog-toolbar" aria-label="Orders header">
        <div class="catalog-heading-group">
          <div class="section-eyebrow">Account &middot; History</div>
          <h1 class="catalog-title">Your Orders</h1>
          <p class="page-subtitle">Track all confirmed orders placed with your account.</p>
        </div>

        <div class="catalog-controls">
          <span class="product-count-pill">
            <%= orders.size() %> <%= (orders.size() == 1) ? "order" : "orders" %>
            <% if (!orders.isEmpty()) { %>
              &middot; &#8377;<%= String.format("%.2f", totalSpent) %>
            <% } %>
          </span>
          <a href="${pageContext.request.contextPath}/products.jsp" class="btn btn-primary">
            <span>Continue Shopping</span>
            <span class="btn-arrow">&rarr;</span>
          </a>
        </div>
      </section>

      <!-- Flash Messages -->
      <% if (successMsg != null && !successMsg.trim().isEmpty()) { %>
        <div class="alert-success" role="status">
          <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">
            <polyline points="20 6 9 17 4 12"></polyline>
          </svg>
          <span><%= successMsg %></span>
        </div>
      <% } %>

      <% if (errorMsg != null && !errorMsg.trim().isEmpty()) { %>
        <div class="alert-error" role="alert">
          <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">
            <circle cx="12" cy="12" r="10"></circle>
            <line x1="12" y1="8" x2="12" y2="12"></line>
            <line x1="12" y1="16" x2="12.01" y2="16"></line>
          </svg>
          <span><%= errorMsg %></span>
        </div>
      <% } %>

      <!-- Orders Table or Empty State -->
      <% if (orders.isEmpty()) { %>
        <div class="empty-state">
          <div class="empty-icon" aria-hidden="true">
            <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5" stroke-linecap="round" stroke-linejoin="round">
              <path d="M21 16V8a2 2 0 0 0-1-1.73l-7-4a2 2 0 0 0-2 0l-7 4A2 2 0 0 0 3 8v8a2 2 0 0 0 1 1.73l7 4a2 2 0 0 0 2 0l7-4A2 2 0 0 0 21 16z"></path>
              <polyline points="3.27 6.96 12 12.01 20.73 6.96"></polyline>
              <line x1="12" y1="22.08" x2="12" y2="12"></line>
            </svg>
          </div>
          <h3>No orders yet</h3>
          <p>You haven&rsquo;t placed any orders yet. Explore the catalog and add items to your cart.</p>
          <a href="${pageContext.request.contextPath}/products.jsp" class="btn btn-primary">
            <span>Explore Products</span>
            <span class="btn-arrow">&rarr;</span>
          </a>
        </div>
      <% } else { %>
        <section class="orders-table-card" aria-label="Order history">
          <div class="orders-table-wrap">
            <table class="orders-table">
              <thead>
                <tr>
                  <th scope="col">Order ID</th>
                  <th scope="col">Transaction ID</th>
                  <th scope="col">Date</th>
                  <th scope="col">Total Amount</th>
                  <th scope="col" class="col-status">Status</th>
                </tr>
              </thead>
              <tbody>
                <% for (Order order : orders) {
                    String rawStatus = (order.getStatus() != null) ? order.getStatus() : "CONFIRMED";
                    String statusLower = rawStatus.toLowerCase();
                    String statusClass = "order-status-confirmed";
                    if (statusLower.contains("pend") || statusLower.contains("proc")) {
                        statusClass = "order-status-pending";
                    } else if (statusLower.contains("fail") || statusLower.contains("cancel")) {
                        statusClass = "order-status-failed";
                    }
                %>
                  <tr>
                    <td data-label="Order ID" class="order-id-cell">#ORD-<%= order.getOrderId() %></td>
                    <td data-label="Transaction ID" class="order-txn-cell">#TXN-<%= order.getTransactionId() %></td>
                    <td data-label="Date" class="order-date-cell">
                      <%= (order.getCreatedAt() != null) ? order.getCreatedAt().toLocalDateTime().format(fmt) : "—" %>
                    </td>
                    <td data-label="Total Amount" class="order-amount-cell">
                      &#8377;<%= String.format("%.2f", order.getTotalAmount()) %>
                    </td>
                    <td data-label="Status" class="col-status">
                      <span class="order-status-badge <%= statusClass %>">
                        <span class="order-status-dot" aria-hidden="true"></span>
                        <span><%= rawStatus %></span>
                      </span>
                    </td>
                  </tr>
                <% } %>
              </tbody>
            </table>
          </div>
        </section>
      <% } %>

    </div>
  </main>

  <!-- Footer -->
  <footer class="footer">
    <div class="container container-wide footer-inner">
      <span>&copy; 2026 hamzaMarket. All rights reserved.</span>
      <div class="footer-links">
        <a href="${pageContext.request.contextPath}/home.jsp">Home</a>
        <a href="${pageContext.request.contextPath}/products.jsp">Products</a>
        <a href="${pageContext.request.contextPath}/usercart.jsp">Cart</a>
        <a href="${pageContext.request.contextPath}/orders.jsp">Orders</a>
        <a href="${pageContext.request.contextPath}/logout">Log out</a>
      </div>
    </div>
  </footer>

  <script>
    (function () {
      var hr = new Date().getHours();
      ["timeGreeting", "timeGreetingMobile"].forEach(function (id) {
        var el = document.getElementById(id);
        if (!el) return;
        var name = el.getAttribute("data-username") || "Guest";
        if (hr >= 22 || hr < 4) el.textContent = "Late Night! " + name;
        else if (hr < 12) el.textContent = "Good Morning — " + name;
        else if (hr < 17) el.textContent = "Good Afternoon — " + name;
        else el.textContent = "Good Evening — " + name;
      });
    })();
  </script>

</body>
</html>