<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    Object errorObj = request.getAttribute("error");
    String errorMessage = (errorObj != null) ? errorObj.toString() : null;

    Object successObj = request.getAttribute("success");
    String successMessage = (successObj != null) ? successObj.toString() : null;
%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>Add Category — hamzaMarket</title>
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
          <span class="logo-sub">admin</span>
        </a>

        <nav class="nav-actions" aria-label="Admin navigation">
          <a href="products.jsp" class="btn btn-secondary">Products</a>
          <a href="add-product.jsp" class="btn btn-secondary">Add Product</a>
          <a href="logout" class="btn btn-secondary btn-logout">Log out</a>
        </nav>
      </header>
    </div>
  </div>

  <!-- Add Category Form -->
  <main class="auth-wrapper">
    <section class="auth-card form-card-md" aria-labelledby="add-category-heading">
      <div class="auth-header">
        <div class="auth-eyebrow">Admin &middot; Catalog</div>
        <h1 id="add-category-heading">Add new category</h1>
        <p>Create a category to organize products in hamzaMarket</p>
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

      <form action="admin/category" method="post">
        <div class="form-group">
          <label for="categoryName" class="form-label">Category Name</label>
          <input
            type="text"
            id="categoryName"
            name="categoryName"
            class="form-input"
            placeholder="e.g. Electronics, Desk Setup, Audio"
            required
          />
        </div>

        <div class="form-group">
          <label for="categoryImageUrl" class="form-label">Category Image URL</label>
          <input
            type="url"
            id="categoryImageUrl"
            name="categoryImageUrl"
            class="form-input"
            placeholder="https://example.com/images/category.jpg"
            required
          />
          <div class="image-preview-box" id="categoryPreviewBox" style="display: none;">
            <img id="categoryPreviewImg" alt="Category image preview" />
          </div>
        </div>

        <button type="submit" class="btn-submit">
          <span>Create Category</span>
          <span class="btn-arrow">&rarr;</span>
        </button>
      </form>

      <div class="auth-footer">
        Need to add an item instead? <a href="add-product.jsp">Add Product</a>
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
        <a href="admin.jsp">Dashboard</a>
      </div>
    </div>
  </footer>

  <script>
    (function () {
      var input = document.getElementById("categoryImageUrl");
      var box = document.getElementById("categoryPreviewBox");
      var img = document.getElementById("categoryPreviewImg");

      if (!input || !box || !img) return;

      input.addEventListener("input", function () {
        var val = input.value.trim();
        if (val && /^https?:\/\/.+/i.test(val)) {
          img.src = val;
          box.style.display = "block";
        } else {
          box.style.display = "none";
          img.removeAttribute("src");
        }
      });

      img.addEventListener("error", function () {
        box.style.display = "none";
      });
    })();
  </script>

</body>
</html>