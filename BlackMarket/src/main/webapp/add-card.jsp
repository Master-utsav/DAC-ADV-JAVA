<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.time.LocalTime" %>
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
  <title>Add a Card — hamzaMarket</title>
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

        <div class="nav-greeting" aria-live="polite">
          <span class="greeting-dot" aria-hidden="true"></span>
          <span id="timeGreeting" data-username="<%= displayName %>"><%= fullGreeting %></span>
        </div>

        <nav class="nav-actions" aria-label="Account navigation">
          <a href="${pageContext.request.contextPath}/products.jsp" class="btn btn-secondary">Products</a>
          <a href="${pageContext.request.contextPath}/usercart.jsp" class="btn btn-secondary">Cart</a>
          <a href="${pageContext.request.contextPath}/orders.jsp" class="btn btn-secondary">Orders</a>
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

  <!-- Add Card Form -->
  <main class="auth-wrapper">
    <section class="auth-card form-card-lg" aria-labelledby="add-card-heading">

      <div class="card-form-header-row">
        <div class="auth-header card-header-compact">
          <div class="auth-eyebrow">Billing &middot; Payment Method</div>
          <h1 id="add-card-heading">Add Payment Card</h1>
          <p>Save a new card to use during checkout.</p>
        </div>
        <a href="${pageContext.request.contextPath}/checkout.jsp" class="btn btn-secondary btn-back-compact">
          <span>&larr;</span>
          <span>Checkout</span>
        </a>
      </div>

      <!-- Live Monochrome Card Preview -->
      <div class="virtual-card-preview" aria-hidden="true">
        <div class="virtual-card-top">
          <div class="virtual-card-chip"></div>
          <span class="virtual-card-brand">hamzaMarket Pay</span>
        </div>
        <div class="virtual-card-number" id="previewNumber">&bull;&bull;&bull;&bull; &bull;&bull;&bull;&bull; &bull;&bull;&bull;&bull; &bull;&bull;&bull;&bull;</div>
        <div class="virtual-card-bottom">
          <div>
            <span class="virtual-card-label">Card Holder</span>
            <span class="virtual-card-value" id="previewHolder"><%= displayName.toUpperCase() %></span>
          </div>
          <div class="virtual-card-right">
            <div>
              <span class="virtual-card-label">Expires</span>
              <span class="virtual-card-value" id="previewExpiry">MM/YY</span>
            </div>
            <div>
              <span class="virtual-card-label">Balance</span>
              <span class="virtual-card-value virtual-card-balance" id="previewBalance">&#8377;0.00</span>
            </div>
          </div>
        </div>
      </div>

      <% if (successMsg != null && !successMsg.trim().isEmpty()) { %>
        <div class="alert-success alert-success-between" role="status">
          <div class="alert-message-group">
            <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">
              <polyline points="20 6 9 17 4 12"></polyline>
            </svg>
            <span><%= successMsg %></span>
          </div>
          <a href="${pageContext.request.contextPath}/checkout.jsp" class="alert-link">Proceed to Checkout &rarr;</a>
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

      <form action="${pageContext.request.contextPath}/add-card" method="post">
        <div class="form-group">
          <label for="cardHolderName" class="form-label">Card Holder Name</label>
          <input
            type="text"
            id="cardHolderName"
            name="cardHolderName"
            class="form-input"
            placeholder="e.g. Utsav Jaiswal"
            autocomplete="cc-name"
            required
          />
        </div>

        <div class="form-group">
          <label for="cardNumber" class="form-label">Card Number (16 digits)</label>
          <input
            type="text"
            id="cardNumber"
            name="cardNumber"
            class="form-input input-mono"
            maxlength="16"
            pattern="\d{16}"
            inputmode="numeric"
            placeholder="1234567812345678"
            autocomplete="cc-number"
            required
          />
        </div>

        <div class="form-row-2">
          <div class="form-group">
            <label for="expiryDate" class="form-label">Expiry Date (MM/YY)</label>
            <input
              type="text"
              id="expiryDate"
              name="expiryDate"
              class="form-input input-mono"
              maxlength="5"
              pattern="(0[1-9]|1[0-2])/\d{2}"
              placeholder="08/29"
              autocomplete="cc-exp"
              required
            />
          </div>

          <div class="form-group">
            <label for="cvv" class="form-label">CVV</label>
            <input
              type="password"
              id="cvv"
              name="cvv"
              class="form-input input-mono"
              maxlength="4"
              pattern="\d{3,4}"
              inputmode="numeric"
              placeholder="123"
              autocomplete="cc-csc"
              required
            />
          </div>
        </div>

        <div class="form-group">
          <label for="balance" class="form-label">Initial Balance (&#8377;)</label>
          <input
            type="number"
            id="balance"
            name="balance"
            class="form-input input-mono"
            min="0"
            step="0.01"
            placeholder="5000.00"
            required
          />
        </div>

        <button type="submit" class="btn-submit">
          <span>Save Card</span>
          <span class="btn-arrow">&rarr;</span>
        </button>
      </form>

      <div class="auth-footer">
        Ready to pay with an existing card?
        <a href="${pageContext.request.contextPath}/checkout.jsp">Back to Checkout</a>
      </div>
    </section>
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
        <a href="${pageContext.request.contextPath}/checkout.jsp">Checkout</a>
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

      var holderInput = document.getElementById("cardHolderName");
      var numberInput = document.getElementById("cardNumber");
      var expiryInput = document.getElementById("expiryDate");
      var balanceInput = document.getElementById("balance");

      var previewHolder = document.getElementById("previewHolder");
      var previewNumber = document.getElementById("previewNumber");
      var previewExpiry = document.getElementById("previewExpiry");
      var previewBalance = document.getElementById("previewBalance");

      if (holderInput && previewHolder) {
        var defaultName = previewHolder.textContent;
        holderInput.addEventListener("input", function () {
          var v = holderInput.value.trim();
          previewHolder.textContent = v ? v.toUpperCase() : defaultName;
        });
      }

      if (numberInput && previewNumber) {
        numberInput.addEventListener("input", function () {
          var digits = numberInput.value.replace(/\D/g, "").slice(0, 16);
          numberInput.value = digits;
          var padded = digits.padEnd(16, "\u2022");
          previewNumber.textContent = padded.match(/.{1,4}/g).join(" ");
        });
      }

      if (expiryInput && previewExpiry) {
        expiryInput.addEventListener("input", function (e) {
          var val = expiryInput.value.replace(/[^\d/]/g, "");
          if (e.inputType !== "deleteContentBackward" && val.length === 2 && val.indexOf("/") === -1) {
            val = val + "/";
          }
          expiryInput.value = val.slice(0, 5);
          previewExpiry.textContent = expiryInput.value || "MM/YY";
        });
      }

      if (balanceInput && previewBalance) {
        balanceInput.addEventListener("input", function () {
          var num = parseFloat(balanceInput.value);
          if (!isNaN(num) && num >= 0) {
            previewBalance.textContent = "\u20B9" + num.toLocaleString("en-IN", {
              minimumFractionDigits: 2,
              maximumFractionDigits: 2
            });
          } else {
            previewBalance.textContent = "\u20B90.00";
          }
        });
      }
    })();
  </script>

</body>
</html>