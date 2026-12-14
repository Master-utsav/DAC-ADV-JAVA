<%@page import="org.utsav.web.entity.Category"%>
<%@page import="org.utsav.web.entity.Product"%>
<%@page import="org.utsav.web.dao.cartitems.ICartItemsImpl"%>
<%@page import="org.utsav.web.dao.cart.ICartImpl"%>
<%@page import="org.utsav.web.entity.CartItems"%>
<%@page import="org.utsav.web.dao.category.ICategoryImpl"%>
<%@page import="org.utsav.web.dao.product.IProductImpl"%>
<%@page import="org.utsav.web.entity.User"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="java.util.HashMap" %>
<%@ page import="java.util.Iterator" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Locale" %>
<%@ page import="java.util.Map" %>
<%@ page import="java.text.NumberFormat" %>
<%@ page import="java.time.LocalTime" %>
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

    // 2. Auth & role flags
    boolean isAuthenticated = (currentUser != null);
    boolean isAdmin = (userRole != null && userRole.equalsIgnoreCase("ADMIN"));

    // 3. DAOs
    IProductImpl productDao = new IProductImpl(config);
    ICategoryImpl categoryDao = new ICategoryImpl(config);

    // 4. Retrieve session cart
    @SuppressWarnings("unchecked")
    List<CartItems> sessionCart = (List<CartItems>) session.getAttribute("cart");
    Integer sessionCartId = (Integer) session.getAttribute("cartId");

    if (isAuthenticated && !isAdmin) {
        if (sessionCartId == null) {
            ICartImpl cartDao = new ICartImpl(config);
            sessionCartId = cartDao.getCartId(currentUser.getUserId());
            session.setAttribute("cartId", sessionCartId);
        }
        if (sessionCart == null) {
            ICartItemsImpl cartItemsDao = new ICartItemsImpl(config);
            sessionCart = cartItemsDao.getAllCartItems(sessionCartId);
            if (sessionCart == null) {
                sessionCart = new ArrayList<>();
            }
            session.setAttribute("cart", sessionCart);
        }
    } else if (sessionCart == null) {
        sessionCart = new ArrayList<>();
    }

    // 5. Handle +, -, and Remove POST actions directly in usercart.jsp (PRG pattern)
    if ("POST".equalsIgnoreCase(request.getMethod()) && isAuthenticated && !isAdmin) {
        String cartAction = request.getParameter("cartAction");
        String productIdParam = request.getParameter("productId");

        if (cartAction != null && productIdParam != null) {
            try {
                int targetProductId = Integer.parseInt(productIdParam);

                if ("increment".equals(cartAction)) {
                    Product targetProduct = productDao.getProduct(targetProductId);
                    if (targetProduct != null) {
                        for (CartItems item : sessionCart) {
                            if (item.getProductId() == targetProductId) {
                                if (item.getQuantity() < targetProduct.getStock()) {
                                    item.setQuantity(item.getQuantity() + 1);
                                }
                                break;
                            }
                        }
                    }
                } else if ("decrement".equals(cartAction)) {
                    Iterator<CartItems> it = sessionCart.iterator();
                    while (it.hasNext()) {
                        CartItems item = it.next();
                        if (item.getProductId() == targetProductId) {
                            if (item.getQuantity() > 1) {
                                item.setQuantity(item.getQuantity() - 1);
                            } else {
                                it.remove();
                            }
                            break;
                        }
                    }
                } else if ("remove".equals(cartAction)) {
                    Iterator<CartItems> it = sessionCart.iterator();
                    while (it.hasNext()) {
                        if (it.next().getProductId() == targetProductId) {
                            it.remove();
                            break;
                        }
                    }
                }

                session.setAttribute("cart", sessionCart);
            } catch (NumberFormatException ignored) {
                // Ignore malformed productId
            }
        }

        response.sendRedirect(request.getContextPath() + "/usercart.jsp");
        return;
    }

    // 6. Lookup maps & totals
    List<Category> categories = categoryDao.getAllCategory();
    Map<Integer, String> categoryMap = new HashMap<>();
    if (categories != null) {
        for (Category c : categories) {
            categoryMap.put(c.getCategoryId(), c.getCategoryName());
        }
    }

    Map<Integer, Product> productMap = new HashMap<>();
    int totalCartItems = 0;
    int uniqueItemsCount = 0;
    double grandTotal = 0.0;

    for (CartItems item : sessionCart) {
        Product p = productDao.getProduct(item.getProductId());
        if (p != null) {
            productMap.put(item.getProductId(), p);
            totalCartItems += item.getQuantity();
            uniqueItemsCount++;
            grandTotal += (p.getPrice() * item.getQuantity());
        }
    }

    // 7. Time-based greeting (same as products.jsp)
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

    NumberFormat inrFormat = NumberFormat.getNumberInstance(new Locale("en", "IN"));
    inrFormat.setMaximumFractionDigits(2);
    inrFormat.setMinimumFractionDigits(0);
%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>Your Cart — hamzaMarket</title>
  <link rel="icon" type="image/x-icon" href="favicon.ico">
  <link rel="preconnect" href="https://fonts.googleapis.com" />
  <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin />
  <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&family=JetBrains+Mono:wght@400;500&display=swap" rel="stylesheet" />
  <link rel="stylesheet" href="<%= request.getContextPath() %>/global.css" />
</head>
<body>

  <div class="page-grid-bg" aria-hidden="true"></div>
  <div class="top-spotlight" aria-hidden="true"></div>

  <!-- Navigation Bar (Identical to products.jsp) -->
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
              <% if (totalCartItems > 0) { %>
                <span class="cart-count-badge"><%= totalCartItems %></span>
              <% } %>
            </a>
            <a href="logout" class="btn btn-secondary btn-logout">Log out</a>
          <% } %>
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

  <!-- Main Cart Content -->
  <main class="catalog-main">
    <div class="container container-wide">

      <!-- Page Header -->
      <section class="catalog-toolbar" aria-label="Cart header">
        <div class="catalog-heading-group">
          <div class="section-eyebrow">Shopping Cart</div>
          <h1 class="catalog-title">Your Cart</h1>
        </div>

        <div class="catalog-controls">
          <span class="product-count-pill">
            <%= totalCartItems %> <%= (totalCartItems == 1) ? "unit" : "units" %> &middot; <%= uniqueItemsCount %> <%= (uniqueItemsCount == 1) ? "product" : "products" %>
          </span>
        </div>
      </section>

      <% if (!isAuthenticated) { %>
        <div class="empty-state">
          <div class="empty-icon" aria-hidden="true">
            <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5" stroke-linecap="round" stroke-linejoin="round">
              <rect x="3" y="11" width="18" height="11" rx="2" ry="2"></rect>
              <path d="M7 11V7a5 5 0 0 1 10 0v4"></path>
            </svg>
          </div>
          <h3>Sign in to view your cart</h3>
          <p>Log in to your hamzaMarket account to manage cart items and proceed to checkout.</p>
          <a href="login.jsp" class="btn btn-primary">Log in</a>
        </div>
      <% } else if (uniqueItemsCount == 0) { %>
        <div class="empty-state">
          <div class="empty-icon" aria-hidden="true">
            <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5" stroke-linecap="round" stroke-linejoin="round">
              <circle cx="9" cy="21" r="1"></circle>
              <circle cx="20" cy="21" r="1"></circle>
              <path d="M1 1h4l2.68 13.39a2 2 0 0 0 2 1.61h9.72a2 2 0 0 0 2-1.61L23 6H6"></path>
            </svg>
          </div>
          <h3>Your cart is empty</h3>
          <p>Looks like you haven&rsquo;t added any products yet. Explore the catalog to get started.</p>
          <a href="products.jsp" class="btn btn-primary">
            <span>Continue Shopping</span>
            <span class="btn-arrow">&rarr;</span>
          </a>
        </div>
      <% } else { %>

        <!-- Cart Table -->
        <section class="cart-table-card" aria-label="Cart items table">
          <div class="cart-table-wrap">
            <table class="cart-table">
              <thead>
                <tr>
                  <th scope="col">Product</th>
                  <th scope="col">Unit Price</th>
                  <th scope="col">Quantity</th>
                  <th scope="col">Subtotal</th>
                  <th scope="col" class="col-action">Action</th>
                </tr>
              </thead>
              <tbody>
                <% for (CartItems item : sessionCart) {
                    Product product = productMap.get(item.getProductId());
                    if (product == null) continue;

                    String catName = categoryMap.getOrDefault(product.getCategoryId(), "General");
                    double lineTotal = product.getPrice() * item.getQuantity();
                    boolean atStockLimit = item.getQuantity() >= product.getStock();
                    String imgUrl = (product.getImageUrl() != null && !product.getImageUrl().trim().isEmpty())
                            ? product.getImageUrl()
                            : "";
                %>
                  <tr>
                    <!-- Product Info -->
                    <td data-label="Product">
                      <div class="cart-product-cell">
                        <% if (!imgUrl.isEmpty()) { %>
                          <img src="<%= imgUrl %>" alt="<%= product.getProductName() %>" class="cart-thumb" />
                        <% } else { %>
                          <div class="cart-thumb cart-thumb-empty" aria-hidden="true">N/A</div>
                        <% } %>
                        <div class="cart-product-info">
                          <div class="cart-product-name"><%= product.getProductName() %></div>
                          <div class="cart-product-meta">
                            <span class="cart-cat-pill"><%= catName %></span>
                            <span class="cart-stock-note"><%= product.getStock() %> in stock</span>
                          </div>
                        </div>
                      </div>
                    </td>

                    <!-- Unit Price -->
                    <td data-label="Unit Price" class="cart-mono-cell">
                      &#8377;<%= inrFormat.format(product.getPrice()) %>
                    </td>

                    <!-- Quantity Stepper (- / qty / +) -->
                    <td data-label="Quantity">
                      <div class="qty-stepper">
                        <form action="<%= request.getContextPath() %>/usercart.jsp" method="post">
                          <input type="hidden" name="cartAction" value="decrement" />
                          <input type="hidden" name="productId" value="<%= product.getProductId() %>" />
                          <button type="submit" class="qty-btn" aria-label="Decrease quantity of <%= product.getProductName() %>">&minus;</button>
                        </form>

                        <span class="qty-value" aria-live="polite"><%= item.getQuantity() %></span>

                        <form action="<%= request.getContextPath() %>/usercart.jsp" method="post">
                          <input type="hidden" name="cartAction" value="increment" />
                          <input type="hidden" name="productId" value="<%= product.getProductId() %>" />
                          <button
                            type="submit"
                            class="qty-btn"
                            aria-label="Increase quantity of <%= product.getProductName() %>"
                            <%= atStockLimit ? "disabled title=\"Maximum available stock reached\"" : "" %>
                          >+</button>
                        </form>
                      </div>
                    </td>

                    <!-- Line Subtotal -->
                    <td data-label="Subtotal" class="cart-mono-cell cart-subtotal-cell">
                      &#8377;<%= inrFormat.format(lineTotal) %>
                    </td>

                    <!-- Remove Action -->
                    <td data-label="Action" class="col-action">
                      <form action="<%= request.getContextPath() %>/usercart.jsp" method="post">
                        <input type="hidden" name="cartAction" value="remove" />
                        <input type="hidden" name="productId" value="<%= product.getProductId() %>" />
                        <button type="submit" class="btn btn-secondary btn-logout btn-remove-row">
                          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">
                            <polyline points="3 6 5 6 21 6"></polyline>
                            <path d="M19 6l-1 14a2 2 0 0 1-2 2H8a2 2 0 0 1-2-2L5 6"></path>
                            <path d="M10 11v6"></path>
                            <path d="M14 11v6"></path>
                            <path d="M9 6V4a1 1 0 0 1 1-1h4a1 1 0 0 1 1 1v2"></path>
                          </svg>
                          <span>Remove</span>
                        </button>
                      </form>
                    </td>
                  </tr>
                <% } %>
              </tbody>
            </table>
          </div>
        </section>

        <!-- Bottom Bar: Continue Shopping (Left) + Summary & Checkout (Right) -->
        <section class="cart-bottom-layout" aria-label="Cart summary and actions">
          <div class="cart-bottom-left">
            <a href="products.jsp" class="btn btn-secondary btn-lg">
              <span>&larr;</span>
              <span>Continue Shopping</span>
            </a>
          </div>

          <aside class="cart-summary-card" aria-label="Order summary">
            <div class="summary-header">
              <span class="summary-eyebrow">Order Summary</span>
              <span class="summary-items-tag"><%= totalCartItems %> <%= (totalCartItems == 1) ? "item" : "items" %></span>
            </div>

            <div class="summary-rows">
              <div class="summary-row">
                <span>Subtotal</span>
                <span class="summary-mono">&#8377;<%= inrFormat.format(grandTotal) %></span>
              </div>
              <div class="summary-row">
                <span>Shipping</span>
                <span class="summary-free">Free</span>
              </div>
              <div class="summary-row summary-total-row">
                <span>Total</span>
                <span class="summary-total-value">&#8377;<%= inrFormat.format(grandTotal) %></span>
              </div>
            </div>

            <div class="summary-actions">
              <a href="add-card.jsp" class="btn btn-primary btn-lg btn-checkout">
                <span>Proceed to Checkout</span>
                <span class="btn-arrow">&rarr;</span>
              </a>
            </div>
          </aside>
        </section>

      <% } %>
    </div>
  </main>

  <!-- Footer -->
  <footer class="footer">
    <div class="container container-wide footer-inner">
      <span>&copy; 2026 hamzaMarket. All rights reserved.</span>
      <div class="footer-links">
        <a href="home.jsp">Home</a>
        <a href="products.jsp">Products</a>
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
    })();
  </script>

</body>
</html>