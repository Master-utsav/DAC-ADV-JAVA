<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.HashMap" %>
<%@ page import="java.util.Map" %>
<%@ page import="java.time.LocalTime" %>
<%@ page import="java.text.NumberFormat" %>
<%@ page import="java.util.Locale" %>
<%@ page import="org.hamza.web.beans.User" %>
<%@ page import="org.hamza.web.beans.Product" %>
<%@ page import="org.hamza.web.beans.Category" %>
<%@ page import="org.hamza.web.doa.ICategoryImpl" %>
<%@ page import="org.hamza.web.doa.IProductImpl" %>
<%
    // 1. Session user
    Object userObj = session.getAttribute("user");
    User currentUser = null;
    String userName = null;
    String userRole = null;

    if (userObj != null) {
        currentUser = (User) userObj;
        userName = currentUser.getUserName();
        userRole = currentUser.getRole();
    }

    // 2. Auth & role flags from request attributes
    boolean isAuthenticated = (userName != null);
    boolean isAdmin = (userRole != null && userRole.equalsIgnoreCase("ADMIN"));

    // 3. Time-based greeting (server default; synced to browser clock below)
    int hour = LocalTime.now().getHour();
    String greetingPrefix;
    boolean isLateNight = false;

    if (hour >= 22 || hour < 4) {
        greetingPrefix = "Late Night!";
        isLateNight = true;
    } else if (hour < 12) {
        greetingPrefix = "Good Morning";
    } else if (hour < 17) {
        greetingPrefix = "Good Afternoon";
    } else {
        greetingPrefix = "Good Evening";
    }

    String displayName = (userName != null && !userName.trim().isEmpty()) ? userName : "Guest";
    String fullGreeting = isLateNight
            ? greetingPrefix + " " + displayName
            : greetingPrefix + " — " + displayName;

    // 4. Load categories & products via DAOs (or reuse request attributes if set by servlet)
    ICategoryImpl categoryDao = new ICategoryImpl(config);
    IProductImpl productDao = new IProductImpl(config);

    List<Category> categories = (List<Category>) request.getAttribute("categories");
    if (categories == null) {
        categories = categoryDao.getAllCategory();
    }

    List<Product> products = (List<Product>) request.getAttribute("products");
    if (products == null) {
        products = productDao.getAllProducts();
    }

    // Map categoryId -> categoryName for quick badge lookup on product cards
    Map<Integer, String> categoryMap = new HashMap<>();
    if (categories != null) {
        for (Category c : categories) {
            categoryMap.put(c.getCategoryId(), c.getCategoryName());
        }
    }

    NumberFormat inrFormat = NumberFormat.getNumberInstance(new Locale("en", "IN"));
    inrFormat.setMaximumFractionDigits(2);
    inrFormat.setMinimumFractionDigits(0);
%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title><%= (userName != null) ? "Hello - " + userName + " | hamzaMarket" : "Products — hamzaMarket" %></title>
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
    <div class="container container-wide">
      <header class="navbar navbar-products">
        <!-- Left: Logo -->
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

        <!-- Center: Time-based Greeting -->
        <div class="nav-greeting" aria-live="polite">
          <span class="greeting-dot" aria-hidden="true"></span>
          <span id="timeGreeting" data-username="<%= displayName %>"><%= fullGreeting %></span>
        </div>

        <!-- Right: Auth / Role Actions -->
        <nav class="nav-actions" aria-label="Account navigation">
          <% if (!isAuthenticated) { %>
            <a href="login.jsp" class="btn btn-secondary">Log in</a>
            <a href="signup.jsp" class="btn btn-primary">Sign up</a>
          <% } else if (isAdmin) { %>
            <a href="add-category.jsp" class="btn btn-secondary">
              <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">
                <line x1="12" y1="5" x2="12" y2="19"></line>
                <line x1="5" y1="12" x2="19" y2="12"></line>
              </svg>
              <span>Add Category</span>
            </a>
            <a href="add-product.jsp" class="btn btn-primary">
              <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">
                <path d="M21 16V8a2 2 0 0 0-1-1.73l-7-4a2 2 0 0 0-2 0l-7 4A2 2 0 0 0 3 8v8a2 2 0 0 0 1 1.73l7 4a2 2 0 0 0 2 0l7-4A2 2 0 0 0 21 16z"></path>
                <line x1="12" y1="12" x2="12" y2="22"></line>
                <polyline points="3.27 6.96 12 12.01 20.73 6.96"></polyline>
              </svg>
              <span>Add Product</span>
            </a>
            <a href="logout" class="btn btn-secondary btn-logout">Log out</a>
          <% } else { %>
            <a href="usercart.jsp" class="btn btn-primary">
              <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">
                <circle cx="9" cy="21" r="1"></circle>
                <circle cx="20" cy="21" r="1"></circle>
                <path d="M1 1h4l2.68 13.39a2 2 0 0 0 2 1.61h9.72a2 2 0 0 0 2-1.61L23 6H6"></path>
              </svg>
              <span>Cart</span>
            </a>
            <a href="logout" class="btn btn-secondary btn-logout">Log out</a>
          <% } %>
        </nav>
      </header>
    </div>
  </div>

  <!-- Mobile Greeting Bar (shown on smaller screens) -->
  <div class="mobile-greeting-bar">
    <div class="container container-wide">
      <div class="nav-greeting nav-greeting-mobile">
        <span class="greeting-dot" aria-hidden="true"></span>
        <span id="timeGreetingMobile" data-username="<%= displayName %>"><%= fullGreeting %></span>
      </div>
    </div>
  </div>

  <!-- Main Catalog Content -->
  <main class="catalog-main">
    <div class="container container-wide">

      <!-- Filter Bar -->
      <section class="catalog-toolbar" aria-label="Catalog controls">
        <div class="catalog-heading-group">
          <div class="section-eyebrow">Catalog</div>
          <h1 class="catalog-title">Explore Products</h1>
        </div>

        <div class="catalog-controls">
          <span class="product-count-pill">
            <span id="visibleCount"><%= (products != null) ? products.size() : 0 %></span> items
          </span>

          <div class="select-wrapper">
            <label for="categoryFilter" class="select-label">Category</label>
            <div class="select-box">
              <select id="categoryFilter" class="category-select" aria-label="Filter products by category">
                <option value="ALL" selected>ALL</option>
                <% if (categories != null) {
                    for (Category cat : categories) { %>
                  <option value="<%= cat.getCategoryId() %>"><%= cat.getCategoryName() %></option>
                <%  }
                   } %>
              </select>
              <svg class="select-chevron" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">
                <polyline points="6 9 12 15 18 9"></polyline>
              </svg>
            </div>
          </div>
        </div>
      </section>

      <!-- Products Grid: 2 cols (<640px), 3 cols (sm >=640px), 5 cols (lg >=1024px) -->
      <section class="products-grid" id="productsGrid" aria-label="Product list">
        <% if (products != null && !products.isEmpty()) {
            for (Product product : products) {
                String catName = categoryMap.getOrDefault(product.getCategoryId(), "General");
                boolean inStock = product.getStock() > 0;
                String imgUrl = (product.getImageUrl() != null && !product.getImageUrl().trim().isEmpty())
                        ? product.getImageUrl()
                        : "";
        %>
          <article class="product-card" data-category-id="<%= product.getCategoryId() %>">
            <div class="product-media">
              <% if (!imgUrl.isEmpty()) { %>
                <img
                  src="<%= imgUrl %>"
                  alt="<%= product.getProductName() %>"
                  class="product-img"
                  loading="lazy"
                />
              <% } else { %>
                <div class="product-img-fallback" aria-hidden="true">No Image</div>
              <% } %>
              <span class="product-cat-badge"><%= catName %></span>
            </div>

            <div class="product-body">
              <h2 class="product-name" title="<%= product.getProductName() %>"><%= product.getProductName() %></h2>
              <p class="product-desc"><%= (product.getDescription() != null) ? product.getDescription() : "" %></p>

              <div class="product-meta-row">
                <span class="product-price">&#8377;<%= inrFormat.format(product.getPrice()) %></span>
                <span class="stock-badge <%= inStock ? "stock-in" : "stock-out" %>">
                  <%= inStock ? (product.getStock() + " left") : "Out of stock" %>
                </span>
              </div>
            </div>

            <div class="product-footer">
              <% if (isAuthenticated && !isAdmin) { %>
                <form action="add-to-cart" method="post" class="card-action-form">
                  <input type="hidden" name="productId" value="<%= product.getProductId() %>" />
                  <button type="submit" class="btn btn-primary btn-card" <%= inStock ? "" : "disabled" %>>
                    <span><%= inStock ? "Add to Cart" : "Unavailable" %></span>
                  </button>
                </form>
              <% } else if (!isAuthenticated) { %>
                <a href="login.jsp" class="btn btn-secondary btn-card">Log in to Buy</a>
              <% } else { %>
                <span class="admin-id-tag">ID #<%= product.getProductId() %></span>
              <% } %>
            </div>
          </article>
        <%  }
           } %>
      </section>

      <!-- Empty State (shown if no products exist or filter yields 0 results) -->
      <div id="emptyState" class="empty-state" style="<%= (products == null || products.isEmpty()) ? "" : "display: none;" %>">
        <div class="empty-icon" aria-hidden="true">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5" stroke-linecap="round" stroke-linejoin="round">
            <circle cx="11" cy="11" r="8"></circle>
            <line x1="21" y1="21" x2="16.65" y2="16.65"></line>
          </svg>
        </div>
        <h3>No products found</h3>
        <p>There are no products available in this category right now.</p>
        <button type="button" id="resetFilterBtn" class="btn btn-secondary">Show ALL Categories</button>
      </div>

    </div>
  </main>

  <!-- Footer -->
  <footer class="footer">
    <div class="container container-wide footer-inner">
      <span>&copy; 2026 hamzaMarket. All rights reserved.</span>
      <div class="footer-links">
        <a href="home.jsp">Home</a>
        <a href="products">Products</a>
        <% if (!isAuthenticated) { %>
          <a href="login.jsp">Log in</a>
          <a href="signup.jsp">Sign up</a>
        <% } else if (isAdmin) { %>
          <a href="admin.jsp">Dashboard</a>
          <a href="logout">Log out</a>
        <% } else { %>
          <a href="usercart.jsp">Cart</a>
          <a href="logout">Log out</a>
        <% } %>
      </div>
    </div>
  </footer>

  <script>
    (function () {
      // 1. Sync time-based greeting to user's local browser clock
      function updateGreeting() {
        var now = new Date();
        var hr = now.getHours();
        var targets = [
          document.getElementById("timeGreeting"),
          document.getElementById("timeGreetingMobile")
        ];

        targets.forEach(function (el) {
          if (!el) return;
          var name = el.getAttribute("data-username") || "Guest";
          var text;
          if (hr >= 22 || hr < 4) {
            text = "Late Night! " + name;
          } else if (hr < 12) {
            text = "Good Morning — " + name;
          } else if (hr < 17) {
            text = "Good Afternoon — " + name;
          } else {
            text = "Good Evening — " + name;
          }
          el.textContent = text;
        });
      }
      updateGreeting();

      // 2. Instant category filtering
      var select = document.getElementById("categoryFilter");
      var cards = Array.prototype.slice.call(document.querySelectorAll(".product-card"));
      var visibleCountEl = document.getElementById("visibleCount");
      var emptyState = document.getElementById("emptyState");
      var resetBtn = document.getElementById("resetFilterBtn");

      function applyFilter() {
        var selected = select.value;
        var count = 0;

        cards.forEach(function (card) {
          var cardCat = card.getAttribute("data-category-id");
          var match = (selected === "ALL" || cardCat === selected);
          card.style.display = match ? "" : "none";
          if (match) count++;
        });

        if (visibleCountEl) visibleCountEl.textContent = count;
        if (emptyState) emptyState.style.display = count === 0 ? "flex" : "none";
      }

      if (select) {
        select.addEventListener("change", applyFilter);
      }

      if (resetBtn && select) {
        resetBtn.addEventListener("click", function () {
          select.value = "ALL";
          applyFilter();
        });
      }
    })();
  </script>

</body>
</html>