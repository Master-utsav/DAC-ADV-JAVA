<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="org.utsav.web.entity.User" %>
<%
    Object userObj = session.getAttribute("user");
    User currentUser = null;
    String userRole = null;

    if (userObj != null) {
        currentUser = (User) userObj;
        userRole = currentUser.getRole();
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>hamzaMarket — Modern Online Shopping</title>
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
            <!-- Custom Minimalist Vercel-style Geometric Logo -->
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

        <nav class="nav-actions" aria-label="Account navigation">
          <% if (currentUser == null) { %>
            <a href="login.jsp" class="btn btn-secondary">Log in</a>
            <a href="signup.jsp" class="btn btn-primary">Sign up</a>
          <% } else if ("USER".equals(userRole)) { %>
            <a href="usercart.jsp" class="btn btn-primary">
              <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">
                <circle cx="9" cy="21" r="1"></circle>
                <circle cx="20" cy="21" r="1"></circle>
                <path d="M1 1h4l2.68 13.39a2 2 0 0 0 2 1.61h9.72a2 2 0 0 0 2-1.61L23 6H6"></path>
              </svg>
              <span>Cart</span>
            </a>
            <a href="logout" class="btn btn-secondary btn-logout">Log out</a>
          <% } else if ("ADMIN".equals(userRole)) { %>
            <a href="products.jsp" class="btn btn-primary">
              <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">
                <rect x="3" y="3" width="7" height="7"></rect>
                <rect x="14" y="3" width="7" height="7"></rect>
                <rect x="14" y="14" width="7" height="7"></rect>
                <rect x="3" y="14" width="7" height="7"></rect>
              </svg>
              <span>Dashboard</span>
            </a>
            <a href="logout" class="btn btn-secondary btn-logout">Log out</a>
          <% } else { %>
            <a href="logout" class="btn btn-secondary btn-logout">Log out</a>
          <% } %>
        </nav>
      </header>
    </div>
  </div>

  <!-- Hero Section -->
  <section class="hero-section">
    <div class="container">
      <main class="hero">
        <div class="hero-content">
          <div class="hero-pill">
            <span class="status-dot"></span>
            <span>Curated commerce platform</span>
          </div>

          <h1>Shopping engineered for speed and clarity.</h1>

          <p class="hero-desc">
            Discover curated products managed directly by store admins, build your cart in one click, and complete orders through a clean, distraction-free checkout.
          </p>

          <div class="hero-cta-group">
            <a href="products.jsp" class="btn btn-primary btn-lg">
              <span>Explore Products</span>
              <span class="btn-arrow">&rarr;</span>
            </a>

            <% if (currentUser == null) { %>
              <a href="signup.jsp" class="btn btn-secondary btn-lg">Create an account</a>
            <% } else if ("USER".equals(userRole)) { %>
              <a href="usercart.jsp" class="btn btn-secondary btn-lg">Go to Cart</a>
            <% } else if ("ADMIN".equals(userRole)) { %>
              <a href="products.jsp" class="btn btn-secondary btn-lg">Open Dashboard</a>
            <% } %>
          </div>
        </div>

        <!-- Minimalist Storefront Preview -->
        <aside class="preview-card" aria-label="Storefront preview">
          <div class="preview-header">
            <div class="preview-title-wrap">
              <span class="window-dots" aria-hidden="true">
                <span></span><span></span><span></span>
              </span>
              <span class="preview-title">cart.preview</span>
            </div>
            <span class="preview-badge">Instant Checkout</span>
          </div>

          <div class="preview-body">
            <div class="mock-item">
              <img
                src="https://www.ikea.com/in/en/images/products/naevlinge-led-desk-lamp-green__1496520_pe1005508_s5.jpg"
                alt="Minimal Desk Lamp"
                class="mock-thumb"
              />
              <div class="mock-meta">
                <div class="mock-name">Minimal Desk Lamp</div>
                <div class="mock-sub">In stock &middot; Ready to ship</div>
              </div>
              <div class="mock-price">&#8377;1,499</div>
            </div>

            <div class="mock-item">
              <img
                src="https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQzmyjf1Uj8ew3Is-nSzwbzhSCPFWM5rmy0AxqQSrD4pw&s=10"
                alt="Wireless Studio Headphones"
                class="mock-thumb"
              />
              <div class="mock-meta">
                <div class="mock-name">Wireless Studio Headphones</div>
                <div class="mock-sub">In stock &middot; Free delivery</div>
              </div>
              <div class="mock-price">&#8377;3,299</div>
            </div>
          </div>

          <div class="preview-footer">
            <div>
              <span class="mock-total-label">Estimated Total</span>
              <span class="mock-total-value">&#8377;4,798</span>
            </div>
            <a href="products.jsp" class="btn btn-primary">
              <span>Shop Now</span>
              <span class="btn-arrow">&rarr;</span>
            </a>
          </div>
        </aside>
      </main>
    </div>
  </section>

  <!-- Feature Highlights -->
  <section class="features-section">
    <div class="container">
      <div class="section-eyebrow">Platform Architecture</div>
      <h2 class="section-heading">A minimal storefront for shoppers and precise control for admins.</h2>

      <div class="feature-grid">
        <article class="feature-card">
          <div class="feature-icon" aria-hidden="true">
            <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.6" stroke-linecap="round" stroke-linejoin="round">
              <path d="M6 2L3 6v14a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2V6l-3-4z"></path>
              <line x1="3" y1="6" x2="21" y2="6"></line>
              <path d="M16 10a4 4 0 0 1-8 0"></path>
            </svg>
          </div>
          <h3>Curated Catalog</h3>
          <p>Browse a clean, structured product catalog where every listing is clear, current, and easy to evaluate.</p>
        </article>

        <article class="feature-card">
          <div class="feature-icon" aria-hidden="true">
            <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.6" stroke-linecap="round" stroke-linejoin="round">
              <circle cx="9" cy="21" r="1"></circle>
              <circle cx="20" cy="21" r="1"></circle>
              <path d="M1 1h4l2.68 13.39a2 2 0 0 0 2 1.61h9.72a2 2 0 0 0 2-1.61L23 6H6"></path>
            </svg>
          </div>
          <h3>Frictionless Cart</h3>
          <p>Add items in a single click and move straight through a lightweight, fast checkout experience.</p>
        </article>

        <article class="feature-card">
          <div class="feature-icon" aria-hidden="true">
            <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.6" stroke-linecap="round" stroke-linejoin="round">
              <path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"></path>
            </svg>
          </div>
          <h3>Role-Based Access</h3>
          <p>Dedicated <code>USER</code> and <code>ADMIN</code> workflows keep catalog management and shopping seamlessly separated.</p>
        </article>
      </div>
    </div>
  </section>

  <!-- Bottom CTA -->
  <section class="cta-section">
    <div class="container">
      <div class="cta-panel">
        <div>
          <h2>Ready to see what&rsquo;s in store?</h2>
          <p>Jump straight into the catalog and start building your cart on hamzaMarket.</p>
        </div>
        <a href="products.jsp" class="btn btn-primary btn-lg">
          <span>Explore Products</span>
          <span class="btn-arrow">&rarr;</span>
        </a>
      </div>
    </div>
  </section>

  <!-- Footer -->
  <footer class="footer">
    <div class="container footer-inner">
      <span>&copy; 2026 hamzaMarket. All rights reserved.</span>
      <div class="footer-links">
        <a href="products">Products</a>
        <% if (currentUser == null) { %>
          <a href="login.jsp">Log in</a>
          <a href="signup.jsp">Sign up</a>
        <% } else if ("USER".equals(userRole)) { %>
          <a href="usercart.jsp">Cart</a>
          <a href="logout">Log out</a>
        <% } else if ("ADMIN".equals(userRole)) { %>
          <a href="admin.jsp">Dashboard</a>
          <a href="logout">Log out</a>
        <% } else { %>
          <a href="logout">Log out</a>
        <% } %>
      </div>
    </div>
  </footer>

</body>
</html>