<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, java.util.Collections, java.time.LocalTime" %>
<%@ page import="org.hibernate.SessionFactory" %>
<%@ page import="org.utsav.web.dao.product.IProduct" %>
<%@ page import="org.utsav.web.dao.product.IProductImpl" %>
<%@ page import="org.utsav.web.dao.card.ICard" %>
<%@ page import="org.utsav.web.dao.card.ICardImpl" %>
<%@ page import="org.utsav.web.entity.Card" %>
<%@ page import="org.utsav.web.entity.CartItems" %>
<%@ page import="org.utsav.web.entity.User" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    Boolean isAdminAttr = (Boolean) request.getAttribute("isAdmin");
    boolean isAdmin = (isAdminAttr != null && isAdminAttr) || "ADMIN".equalsIgnoreCase(user.getRole());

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

    @SuppressWarnings("unchecked")
    List<CartItems> cartItems = (List<CartItems>) session.getAttribute("cart");
    if (cartItems == null) {
        cartItems = Collections.emptyList();
    }

    IProduct product = new IProductImpl(getServletConfig());

    double cartTotal = 0.0;
    int totalUnits = 0;
    for (CartItems item : cartItems) {
        cartTotal += (product.getProduct(item.getProductId()).getPrice()) * item.getQuantity();
        totalUnits += item.getQuantity();
    }

    SessionFactory sf = (SessionFactory) application.getAttribute("hibernateFactory");
    List<Card> userCards = Collections.emptyList();
    if (sf != null) {
        ICard cardDao = new ICardImpl(getServletConfig());
        userCards = cardDao.getCardsByUserId(user.getUserId());
        if (userCards == null) {
            userCards = Collections.emptyList();
        }
    }

    Object successObj = request.getAttribute("success");
    String successMsg = (successObj != null) ? successObj.toString() : request.getParameter("success");

    Object errorObj = request.getAttribute("error");
    String errorMsg = (errorObj != null) ? errorObj.toString() : request.getParameter("error");
%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>Checkout — hamzaMarket</title>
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
            <% if (totalUnits > 0) { %>
              <span class="cart-count-badge cart-count-badge-subtle"><%= totalUnits %></span>
            <% } %>
          </a>
          <a href="${pageContext.request.contextPath}/orders.jsp" class="btn btn-secondary">Orders</a>
          <% if (isAdmin) { %>
            <a href="${pageContext.request.contextPath}/add-product.jsp" class="btn btn-secondary">Admin</a>
          <% } %>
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

  <!-- Main Checkout Content -->
  <main class="catalog-main">
    <div class="container container-wide">

      <!-- Top Action Bar -->
      <section class="catalog-toolbar" aria-label="Checkout header">
        <div class="catalog-heading-group">
          <div class="section-eyebrow">Billing &middot; Checkout</div>
          <h1 class="catalog-title">Checkout</h1>
          <p class="page-subtitle">Select a saved card or top up your balance to complete payment.</p>
        </div>

        <div class="catalog-controls">
          <a href="${pageContext.request.contextPath}/add-card" class="btn btn-primary">
            <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">
              <line x1="12" y1="5" x2="12" y2="19"></line>
              <line x1="5" y1="12" x2="19" y2="12"></line>
            </svg>
            <span>Add a Card</span>
          </a>
        </div>
      </section>

      <!-- Status Alerts -->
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

      <!-- Two-Column Checkout Grid -->
      <div class="checkout-grid">

        <!-- Left Column: Saved Payment Cards -->
        <section class="cards-section" aria-label="Saved payment cards">
          <div class="checkout-section-header">
            <h2>Saved Payment Cards</h2>
            <span class="product-count-pill">
              <%= userCards.size() %> <%= (userCards.size() == 1) ? "card" : "cards" %>
            </span>
          </div>

          <% if (userCards.isEmpty()) { %>
            <div class="empty-state">
              <div class="empty-icon" aria-hidden="true">
                <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5" stroke-linecap="round" stroke-linejoin="round">
                  <rect x="1" y="4" width="22" height="16" rx="2" ry="2"></rect>
                  <line x1="1" y1="10" x2="23" y2="10"></line>
                </svg>
              </div>
              <h3>No cards saved yet</h3>
              <p>Add a payment card to complete your order in seconds.</p>
              <a href="${pageContext.request.contextPath}/add-card" class="btn btn-primary">
                <span>+ Add Your First Card</span>
              </a>
            </div>
          <% } else { %>
            <div class="cards-list" id="cardsList">
              <% for (Card card : userCards) {
                  boolean sufficient = card.getBalance() >= cartTotal;
              %>
                <div
                  class="payment-card"
                  data-card-id="<%= card.getCardId() %>"
                  data-sufficient="<%= sufficient %>"
                  onclick="selectCard(<%= card.getCardId() %>, this)"
                >
                  <div class="payment-card-header">
                    <label class="card-radio-label">
                      <input
                        type="radio"
                        name="selectedCardRadio"
                        class="card-radio-input"
                        value="<%= card.getCardId() %>"
                        onchange="selectCard(<%= card.getCardId() %>, this.closest('.payment-card'))"
                      />
                      <span class="card-number-text"><%= card.getCardNumber() %></span>
                    </label>

                    <span class="balance-pill <%= sufficient ? "balance-ok" : "balance-low" %>">
                      <span class="balance-dot" aria-hidden="true"></span>
                      <span>&#8377;<%= String.format("%.2f", card.getBalance()) %></span>
                    </span>
                  </div>

                  <div class="payment-card-meta">
                    <div class="card-meta-item">
                      <span class="card-meta-label">Holder</span>
                      <span class="card-meta-value"><%= card.getCardHolderName() %></span>
                    </div>
                    <div class="card-meta-item">
                      <span class="card-meta-label">Expires</span>
                      <span class="card-meta-value card-meta-mono"><%= card.getExpiry() %></span>
                    </div>
                    <div class="card-meta-item card-meta-right">
                      <span class="card-meta-label">Status</span>
                      <span class="card-meta-value <%= sufficient ? "text-ok" : "text-low" %>">
                        <%= sufficient ? "Ready" : "Low balance" %>
                      </span>
                    </div>
                  </div>

                  <!-- Separate Update Balance Form (never nested inside Payment form) -->
                  <div class="card-balance-actions" onclick="event.stopPropagation();">
                    <form action="${pageContext.request.contextPath}/update-balance" method="post" class="update-balance-form">
                      <input type="hidden" name="cardId" value="<%= card.getCardId() %>" />
                      <input
                        type="number"
                        name="addAmount"
                        min="1"
                        step="0.01"
                        placeholder="Add amount (&#8377;)"
                        required
                        class="form-input balance-input"
                        aria-label="Amount to add to card <%= card.getCardNumber() %>"
                      />
                      <button type="submit" class="btn btn-secondary btn-update-balance">Update Balance</button>
                    </form>
                  </div>
                </div>
              <% } %>
            </div>
          <% } %>
        </section>

        <!-- Right Column: Order Summary & Confirm Payment -->
        <aside class="checkout-summary-card" aria-label="Order summary">
          <div class="summary-header">
            <span class="summary-eyebrow">Order Summary</span>
            <span class="summary-items-tag"><%= totalUnits %> <%= (totalUnits == 1) ? "unit" : "units" %></span>
          </div>

          <% if (cartItems.isEmpty()) { %>
            <div class="summary-empty">
              <p>Your cart is currently empty.</p>
              <a href="${pageContext.request.contextPath}/products.jsp" class="btn btn-secondary btn-lg btn-checkout">
                <span>Browse Products</span>
                <span class="btn-arrow">&rarr;</span>
              </a>
            </div>
          <% } else { %>
            <div class="summary-rows checkout-summary-list">
              <% for (CartItems item : cartItems) { %>
                <div class="summary-row">
                  <span class="summary-item-label">
                    <span><%= product.getProduct(item.getProductId()).getProductName() %></span>
                    <span class="summary-qty-x">&times;<%= item.getQuantity() %></span>
                  </span>
                  <span class="summary-mono">
                    &#8377;<%= String.format("%.2f", (product.getProduct(item.getProductId()).getPrice()) * item.getQuantity()) %>
                  </span>
                </div>
              <% } %>
            </div>

            <div class="summary-rows checkout-summary-totals">
              <div class="summary-row">
                <span>Shipping</span>
                <span class="summary-free">Free</span>
              </div>
              <div class="summary-row summary-total-row">
                <span>Total Payable</span>
                <span class="summary-total-value">&#8377;<%= String.format("%.2f", cartTotal) %></span>
              </div>
            </div>

            <!-- Payment Confirmation Form -->
            <form action="${pageContext.request.contextPath}/payment-handler" method="post" id="paymentForm">
              <input type="hidden" name="cardId" id="selectedCardId" value="" />
              <button type="submit" id="confirmPaymentBtn" class="btn btn-primary btn-lg btn-checkout btn-pay-confirm" disabled>
                <span>Confirm Payment</span>
                <span class="btn-arrow">&rarr;</span>
              </button>
            </form>

            <p class="payment-hint" id="paymentHint">Select a card on the left to enable payment.</p>
          <% } %>
        </aside>

      </div>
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

    function selectCard(cardId, cardElement) {
      document.querySelectorAll(".payment-card").forEach(function (el) {
        el.classList.remove("selected");
      });

      var isSufficient = true;
      if (cardElement) {
        cardElement.classList.add("selected");
        isSufficient = cardElement.getAttribute("data-sufficient") !== "false";
        var radio = cardElement.querySelector('input[type="radio"]');
        if (radio) {
          radio.checked = true;
        }
      }

      var hiddenInput = document.getElementById("selectedCardId");
      var confirmBtn = document.getElementById("confirmPaymentBtn");
      var hint = document.getElementById("paymentHint");

      if (hiddenInput) {
        hiddenInput.value = cardId;
      }
      if (confirmBtn) {
        confirmBtn.disabled = false;
      }
      if (hint) {
        hint.textContent = isSufficient
          ? "Card selected. Click Confirm Payment to place your order."
          : "Selected card balance is below total payable. Top up or proceed to verify.";
        hint.classList.toggle("payment-hint-warn", !isSufficient);
      }
    }
  </script>

</body>
</html>