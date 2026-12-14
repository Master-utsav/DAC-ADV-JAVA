<%@page import="org.utsav.web.entity.User"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
	Object errorObj = request.getAttribute("error");
	String errorMessage = (errorObj != null) ? errorObj.toString() : request.getParameter("error");
	
	Object successObj = request.getAttribute("success");
	String successMessage = (successObj != null) ? successObj.toString() : request.getParameter("success");
%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>Sign up — hamzaMarket</title>
  <link rel="icon" type="image/x-icon" href="favicon.ico">
  <link rel="preconnect" href="https://fonts.googleapis.com" />
  <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin />
  <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&family=JetBrains+Mono:wght@400;500&display=swap" rel="stylesheet" />
  <link rel="stylesheet" href="<%= request.getContextPath() %>/global.css" />
</head>
<body>

  <div class="page-grid-bg" aria-hidden="true"></div>
  <div class="top-spotlight" aria-hidden="true"></div>

  <!-- Navigation Bar -->
  <div class="navbar-wrap">
    <div class="container">
      <header class="navbar">
        <a href="home.jsp" class="logo" aria-label="hamzaMarket Home">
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

        <nav aria-label="Account navigation">
          <a href="login.jsp" class="btn btn-secondary">Log in</a>
        </nav>
      </header>
    </div>
  </div>

  <!-- Signup Form -->
  <main class="auth-wrapper">
    <section class="auth-card" aria-labelledby="signup-heading">
      <div class="auth-header">
        <div class="auth-eyebrow">Registration</div>
        <h1 id="signup-heading">Create your account</h1>
        <p>Start shopping on hamzaMarket</p>
      </div>

      <% if (errorMessage != null && !errorMessage.trim().isEmpty()) { %>
        <div class="alert-error" role="alert">
          <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">
            <circle cx="12" cy="12" r="10"></circle>
            <line x1="12" y1="8" x2="12" y2="12"></line>
            <line x1="12" y1="16" x2="12.01" y2="16"></line>
          </svg>
          <span><%= errorMessage %></span>
        </div>
      <% } %>

      <% if (successMessage != null && !successMessage.trim().isEmpty()) { %>
        <div class="alert-success" role="status">
          <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">
            <polyline points="20 6 9 17 4 12"></polyline>
          </svg>
          <span><%= successMessage %></span>
        </div>
      <% } %>

      <form action="signup" method="post">
        <div class="form-group">
          <label for="userName" class="form-label">Username</label>
          <input
            type="text"
            id="userName"
            name="userName"
            class="form-input"
            placeholder="Choose a username"
            autocomplete="username"
            required
          />
        </div>

        <div class="form-group">
          <label for="email" class="form-label">Email</label>
          <input
            type="email"
            id="email"
            name="email"
            class="form-input"
            placeholder="you@example.com"
            autocomplete="email"
            required
          />
        </div>

        <div class="form-group">
          <label for="password" class="form-label">Password</label>
          <input
            type="password"
            id="password"
            name="password"
            class="form-input"
            placeholder="Create a password"
            autocomplete="new-password"
            required
          />
        </div>

        <div class="below-password-link">
          <a href="login.jsp">Already have an account?</a>
        </div>

        <button type="submit" class="btn-submit">
          <span>Sign up</span>
          <span class="btn-arrow">&rarr;</span>
        </button>
      </form>

      <div class="auth-footer">
        Already have an account? <a href="login.jsp">Log in</a>
      </div>
    </section>
  </main>

  <!-- Footer -->
  <footer class="footer">
    <div class="container footer-inner">
      <span>&copy; 2026 hamzaMarket. All rights reserved.</span>
      <div class="footer-links">
        <a href="home.jsp">Home</a>
        <a href="products">Products</a>
        <a href="login.jsp">Log in</a>
      </div>
    </div>
  </footer>

</body>
</html>