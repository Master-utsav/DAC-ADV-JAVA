package org.hamza.web;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@WebServlet("/products")
public class Products extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private ServletContext application;
    private Connection connection;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        application = config.getServletContext();
        connection = (Connection) application.getAttribute("dbConnection");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 1. Authenticate via include (not forward)
        RequestDispatcher dispatcher = request.getRequestDispatcher("/authenticate");
        dispatcher.include(request, response);

        boolean isAuthenticated = Boolean.TRUE.equals(request.getAttribute("isAuthenticated"));
        boolean isAdmin = Boolean.TRUE.equals(request.getAttribute("isAdmin"));

//        if (!isAuthenticated) {
//            response.sendRedirect("login.html");
//            return;
//        }

        // Optional category filter from sidebar (?categoryId=1)
        String categoryParam = request.getParameter("categoryId");
        Integer selectedCategoryId = null;
        if (categoryParam != null && !categoryParam.isBlank()) {
            try {
                selectedCategoryId = Integer.parseInt(categoryParam);
            } catch (NumberFormatException ignored) {
                selectedCategoryId = null;
            }
        }

        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("""
            <!DOCTYPE html>
            <html lang="en">
            <head>
              <meta charset="UTF-8" />
              <meta name="viewport" content="width=device-width, initial-scale=1.0" />
              <title>Products — hamzaMarket</title>
              <link rel="preconnect" href="https://fonts.googleapis.com" />
              <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin />
              <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600&family=Plus+Jakarta+Sans:wght@600;700;800&display=swap" rel="stylesheet" />
              <style>
                :root {
                  --bg-base: #06070a;
                  --bg-elevated: #0d1017;
                  --bg-card: rgba(16, 20, 29, 0.82);
                  --ink-primary: #f5f7fa;
                  --ink-secondary: #9aa4b2;
                  --ink-muted: #667085;
                  --accent: #635bff;
                  --accent-hover: #7a73ff;
                  --border: rgba(255, 255, 255, 0.08);
                  --border-hover: rgba(255, 255, 255, 0.18);
                  --radius-md: 12px;
                  --radius-lg: 16px;
                  --radius-pill: 9999px;
                  --font-display: "Plus Jakarta Sans", -apple-system, BlinkMacSystemFont, sans-serif;
                  --font-body: "Inter", -apple-system, BlinkMacSystemFont, sans-serif;
                }
                * { box-sizing: border-box; margin: 0; padding: 0; }
                body {
                  font-family: var(--font-body);
                  background-color: var(--bg-base);
                  color: var(--ink-primary);
                  min-height: 100vh;
                  -webkit-font-smoothing: antialiased;
                }
                a { text-decoration: none; color: inherit; }

                /* Top Navbar */
                .navbar {
                  position: sticky;
                  top: 0;
                  z-index: 20;
                  background: rgba(6, 7, 10, 0.85);
                  backdrop-filter: blur(14px);
                  border-bottom: 1px solid var(--border);
                }
                .nav-inner {
                  max-width: 1280px;
                  margin: 0 auto;
                  padding: 1rem 1.5rem;
                  display: flex;
                  align-items: center;
                  justify-content: space-between;
                }
                .logo {
                  display: inline-flex;
                  align-items: center;
                  gap: 0.65rem;
                  font-family: var(--font-display);
                  font-size: 1.2rem;
                  font-weight: 800;
                  letter-spacing: -0.03em;
                }
                .logo-mark {
                  width: 32px;
                  height: 32px;
                  border-radius: 9px;
                  background: linear-gradient(135deg, #635bff 0%, #00d4ff 100%);
                  display: inline-flex;
                  align-items: center;
                  justify-content: center;
                  color: #fff;
                  font-size: 0.95rem;
                  font-weight: 800;
                  box-shadow: 0 0 18px rgba(99, 91, 255, 0.4);
                }
                .nav-actions { display: flex; align-items: center; gap: 0.75rem; }
                .btn {
                  display: inline-flex;
                  align-items: center;
                  gap: 0.4rem;
                  font-size: 0.875rem;
                  font-weight: 600;
                  padding: 0.55rem 1.1rem;
                  border-radius: var(--radius-pill);
                  border: 1px solid var(--border);
                  background: rgba(255, 255, 255, 0.04);
                  color: var(--ink-primary);
                  cursor: pointer;
                  transition: all 0.18s ease;
                }
                .btn:hover { background: rgba(255, 255, 255, 0.09); border-color: var(--border-hover); }
                .btn-accent {
                  background: linear-gradient(135deg, #635bff 0%, #5248ff 100%);
                  border-color: transparent;
                  color: #fff;
                }
                .btn-accent:hover { background: linear-gradient(135deg, #746cff 0%, #635bff 100%); }

                /* Main Split Layout */
                .layout {
                  max-width: 1280px;
                  margin: 0 auto;
                  padding: 2rem 1.5rem 4rem;
                  display: grid;
                  grid-template-columns: 260px 1fr;
                  gap: 2rem;
                  align-items: start;
                }

                /* Left Category Sidebar */
                .sidebar {
                  background: var(--bg-elevated);
                  border: 1px solid var(--border);
                  border-radius: var(--radius-lg);
                  padding: 1.25rem;
                  position: sticky;
                  top: 5.5rem;
                }
                .sidebar-title {
                  font-family: var(--font-display);
                  font-size: 0.82rem;
                  font-weight: 700;
                  text-transform: uppercase;
                  letter-spacing: 0.08em;
                  color: var(--ink-muted);
                  margin-bottom: 1rem;
                  padding-left: 0.5rem;
                }
                .category-list {
                  list-style: none;
                  display: flex;
                  flex-direction: column;
                  gap: 0.4rem;
                }
                .category-link {
                  display: flex;
                  align-items: center;
                  gap: 0.75rem;
                  padding: 0.6rem 0.75rem;
                  border-radius: 10px;
                  font-size: 0.92rem;
                  font-weight: 500;
                  color: var(--ink-secondary);
                  border: 1px solid transparent;
                  transition: all 0.16s ease;
                }
                .category-link:hover {
                  background: rgba(255, 255, 255, 0.04);
                  color: var(--ink-primary);
                }
                .category-link.active {
                  background: rgba(99, 91, 255, 0.14);
                  border-color: rgba(99, 91, 255, 0.35);
                  color: #ffffff;
                  font-weight: 600;
                }
                .category-thumb {
                  width: 30px;
                  height: 30px;
                  border-radius: 8px;
                  object-fit: cover;
                  background: #161b26;
                  flex-shrink: 0;
                }

                /* Right Products Area */
                .products-header {
                  display: flex;
                  align-items: baseline;
                  justify-content: space-between;
                  margin-bottom: 1.5rem;
                }
                .products-header h1 {
                  font-family: var(--font-display);
                  font-size: 1.65rem;
                  font-weight: 800;
                  letter-spacing: -0.03em;
                }
                .product-grid {
                  display: grid;
                  grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
                  gap: 1.4rem;
                }
                .product-card {
                  background: var(--bg-card);
                  border: 1px solid var(--border);
                  border-radius: var(--radius-lg);
                  overflow: hidden;
                  display: flex;
                  flex-direction: column;
                  transition: transform 0.18s ease, border-color 0.18s ease;
                }
                .product-card:hover {
                  transform: translateY(-3px);
                  border-color: var(--border-hover);
                }
                .product-img-wrap {
                  width: 100%;
                  aspect-ratio: 4 / 3;
                  background: #0b0e15;
                  overflow: hidden;
                }
                .product-img {
                  width: 100%;
                  height: 100%;
                  object-fit: cover;
                  display: block;
                }
                .product-body {
                  padding: 1.15rem;
                  display: flex;
                  flex-direction: column;
                  flex: 1;
                }
                .product-name {
                  font-family: var(--font-display);
                  font-size: 1.02rem;
                  font-weight: 700;
                  color: #ffffff;
                  margin-bottom: 0.4rem;
                }
                .product-desc {
                  font-size: 0.86rem;
                  color: var(--ink-secondary);
                  line-height: 1.5;
                  margin-bottom: 1.1rem;
                  flex: 1;
                  display: -webkit-box;
                  -webkit-line-clamp: 2;
                  -webkit-box-orient: vertical;
                  overflow: hidden;
                }
                .product-footer {
                  display: flex;
                  align-items: center;
                  justify-content: space-between;
                  gap: 0.75rem;
                  padding-top: 0.9rem;
                  border-top: 1px solid var(--border);
                }
                .product-price {
                  font-family: var(--font-display);
                  font-size: 1.1rem;
                  font-weight: 800;
                  color: #ffffff;
                }
                .empty-state {
                  grid-column: 1 / -1;
                  padding: 3.5rem 1.5rem;
                  text-align: center;
                  background: var(--bg-elevated);
                  border: 1px dashed var(--border);
                  border-radius: var(--radius-lg);
                  color: var(--ink-secondary);
                }
                @media (max-width: 820px) {
                  .layout { grid-template-columns: 1fr; }
                  .sidebar { position: static; }
                }
              </style>
            </head>
            <body>
              <header class="navbar">
                <div class="nav-inner">
                  <a href="index.html" class="logo">
                    <span class="logo-mark">h</span>
                    <span>hamzaMarket</span>
                  </a>
                  <nav class="nav-actions">
            """);

        if (isAdmin) {
            out.println("<a href='addProduct.html' class='btn btn-accent'>+ Add Product</a>");
        }
        out.println("""
                    <a href="cart" class="btn">Cart</a>
                    <a href="logout" class="btn">Log out</a>
                  </nav>
                </div>
              </header>

              <div class="layout">
                <!-- Left Sidebar: Categories -->
                <aside class="sidebar">
                  <div class="sidebar-title">Categories</div>
                  <ul class="category-list">
            """);

        // "All Products" link
        String allActive = (selectedCategoryId == null) ? " active" : "";
        out.println("<li><a href='products' class='category-link" + allActive + "'>All Products</a></li>");

        // Fetch Categories from DB
        String categorySql = "SELECT categoryId, categoryName, categoryImageUrl FROM categories ORDER BY categoryName";
        try (PreparedStatement psCat = connection.prepareStatement(categorySql);
             ResultSet rsCat = psCat.executeQuery()) {

            while (rsCat.next()) {
                int catId = rsCat.getInt("categoryId");
                String catName = escapeHtml(rsCat.getString("categoryName"));
                String catImg = escapeHtml(rsCat.getString("categoryImageUrl"));
                String activeClass = (selectedCategoryId != null && selectedCategoryId == catId) ? " active" : "";

                out.println("<li>");
                out.println("  <a href='products?categoryId=" + catId + "' class='category-link" + activeClass + "'>");
                if (!catImg.isEmpty()) {
                    out.println("    <img src='" + catImg + "' alt='" + catName + "' class='category-thumb' />");
                }
                out.println("    <span>" + catName + "</span>");
                out.println("  </a>");
                out.println("</li>");
            }
        } catch (SQLException e) {
            out.println("<li style='color:#f87171;font-size:0.85rem;padding:0.5rem;'>Failed to load categories.</li>");
            e.printStackTrace();
        }

        out.println("""
                  </ul>
                </aside>

                <!-- Right Area: Products -->
                <main>
                  <div class="products-header">
                    <h1>Explore Products</h1>
                  </div>
                  <div class="product-grid">
            """);

        // Fetch Products from DB (filtered if categoryId is present)
        String productSql = (selectedCategoryId == null)
                ? "SELECT productId, productName, productPrice, productDescription, productImageUrl FROM products ORDER BY productId DESC"
                : "SELECT productId, productName, productPrice, productDescription, productImageUrl FROM products WHERE categoryId = ? ORDER BY productId DESC";

        boolean hasProducts = false;
        try (PreparedStatement psProd = connection.prepareStatement(productSql)) {
            if (selectedCategoryId != null) {
                psProd.setInt(1, selectedCategoryId);
            }

            try (ResultSet rsProd = psProd.executeQuery()) {
                while (rsProd.next()) {
                    hasProducts = true;
                    int prodId = rsProd.getInt("productId");
                    String prodName = escapeHtml(rsProd.getString("productName"));
                    double prodPrice = rsProd.getDouble("productPrice");
                    String prodDesc = escapeHtml(rsProd.getString("productDescription"));
                    String prodImg = escapeHtml(rsProd.getString("productImageUrl"));

                    out.println("<article class='product-card'>");
                    out.println("  <div class='product-img-wrap'>");
                    out.println("    <img src='" + prodImg + "' alt='" + prodName + "' class='product-img' />");
                    out.println("  </div>");
                    out.println("  <div class='product-body'>");
                    out.println("    <h2 class='product-name'>" + prodName + "</h2>");
                    out.println("    <p class='product-desc'>" + prodDesc + "</p>");
                    out.println("    <div class='product-footer'>");
                    out.printf("      <span class='product-price'>&#8377;%.2f</span>%n", prodPrice);
                    out.println("      <form action='addToCart' method='post'>");
                    out.println("        <input type='hidden' name='productId' value='" + prodId + "' />");
                    out.println("        <button type='submit' class='btn btn-accent'>Add to Cart</button>");
                    out.println("      </form>");
                    out.println("    </div>");
                    out.println("  </div>");
                    out.println("</article>");
                }
            }
        } catch (SQLException e) {
            out.println("<div class='empty-state'>Error loading products. Please try again.</div>");
            e.printStackTrace();
        }

        if (!hasProducts) {
            out.println("<div class='empty-state'>No products found in this category yet.</div>");
        }

        out.println("""
                  </div>
                </main>
              </div>
            </body>
            </html>
            """);
    }

    private String escapeHtml(String input) {
        if (input == null) return "";
        return input.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
}