package org.vivek.web;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class MyLove
 */
@WebServlet("/mylove")
public class MyLove extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		
		response.setContentType("text/html; charset=UTF-8");
		response.setCharacterEncoding("UTF-8");
		
		String html = """
				<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>LoveLetter — Admin Dashboard</title>
    <link href="https://fonts.googleapis.com/css2?family=Great+Vibes&family=Playfair+Display:ital,wght@0,500;1,400&family=Poppins:wght@300;400;500;600&display=swap" rel="stylesheet">
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            min-height: 100vh;
            font-family: 'Poppins', sans-serif;
            background: radial-gradient(circle at top left, #4a122e, #1e0714 55%, #0e030a 100%);
            color: #fff0f5;
            display: flex;
            position: relative;
            overflow-x: hidden;
        }

        /* Ambient rose glow */
        body::before,
        body::after {
            content: "";
            position: fixed;
            border-radius: 50%;
            filter: blur(110px);
            z-index: 0;
            pointer-events: none;
        }

        body::before {
            width: 380px;
            height: 380px;
            background: rgba(255, 77, 121, 0.2);
            top: -100px;
            left: -80px;
        }

        body::after {
            width: 420px;
            height: 420px;
            background: rgba(181, 23, 158, 0.16);
            bottom: -120px;
            right: -100px;
        }

        /* Sidebar */
        .sidebar {
            position: relative;
            z-index: 1;
            width: 250px;
            min-height: 100vh;
            background: rgba(255, 192, 203, 0.06);
            backdrop-filter: blur(18px);
            -webkit-backdrop-filter: blur(18px);
            border-right: 1px solid rgba(255, 182, 193, 0.18);
            padding: 2rem 1.4rem;
            display: flex;
            flex-direction: column;
            justify-content: space-between;
            flex-shrink: 0;
        }

        .brand {
            text-align: center;
            margin-bottom: 2.5rem;
        }

        .brand h1 {
            font-family: 'Great Vibes', cursive;
            font-size: 2.6rem;
            font-weight: 400;
            color: #ffb3c6;
            text-shadow: 0 0 16px rgba(255, 117, 143, 0.45);
            line-height: 1.1;
        }

        .brand span {
            font-size: 0.72rem;
            text-transform: uppercase;
            letter-spacing: 2px;
            color: #ffccd5;
            opacity: 0.7;
        }

        .nav-links {
            list-style: none;
            display: flex;
            flex-direction: column;
            gap: 0.5rem;
        }

        .nav-links a {
            display: flex;
            align-items: center;
            gap: 0.75rem;
            padding: 0.8rem 1rem;
            border-radius: 12px;
            text-decoration: none;
            color: #ffd6e0;
            font-size: 0.9rem;
            transition: background 0.2s ease, color 0.2s ease, border-color 0.2s ease;
            border: 1px solid transparent;
        }

        .nav-links a:hover,
        .nav-links a.active {
            background: rgba(255, 77, 121, 0.18);
            border-color: rgba(255, 182, 193, 0.28);
            color: #fff;
        }

        .logout-btn {
            display: block;
            text-align: center;
            padding: 0.75rem;
            border-radius: 50px;
            text-decoration: none;
            color: #ffb3c6;
            font-size: 0.85rem;
            border: 1px solid rgba(255, 182, 193, 0.25);
            background: rgba(20, 4, 14, 0.4);
            transition: background 0.2s ease, color 0.2s ease;
        }

        .logout-btn:hover {
            background: rgba(201, 24, 74, 0.35);
            color: #fff;
        }

        /* Main Content */
        .main {
            position: relative;
            z-index: 1;
            flex: 1;
            padding: 2.2rem 2.8rem;
            display: flex;
            flex-direction: column;
            gap: 2rem;
        }

        .topbar {
            display: flex;
            align-items: center;
            justify-content: space-between;
            flex-wrap: wrap;
            gap: 1rem;
        }

        .topbar h2 {
            font-family: 'Playfair Display', serif;
            font-size: 1.8rem;
            font-weight: 500;
            color: #fff0f5;
        }

        .topbar p {
            font-size: 0.85rem;
            color: #ffccd5;
            opacity: 0.8;
        }

        .primary-btn {
            padding: 0.75rem 1.6rem;
            border: none;
            border-radius: 50px;
            background: linear-gradient(135deg, #ff4d79, #c9184a);
            color: #fff;
            font-family: 'Poppins', sans-serif;
            font-size: 0.88rem;
            font-weight: 500;
            text-decoration: none;
            cursor: pointer;
            box-shadow: 0 8px 22px rgba(201, 24, 74, 0.45);
            transition: transform 0.2s ease, box-shadow 0.2s ease;
        }

        .primary-btn:hover {
            transform: translateY(-2px);
            box-shadow: 0 12px 28px rgba(255, 77, 121, 0.6);
        }

        /* Stats Grid */
        .stats-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
            gap: 1.25rem;
        }

        .stat-card {
            background: rgba(255, 192, 203, 0.08);
            backdrop-filter: blur(16px);
            -webkit-backdrop-filter: blur(16px);
            border: 1px solid rgba(255, 182, 193, 0.22);
            border-radius: 20px;
            padding: 1.4rem 1.6rem;
            box-shadow: 0 14px 35px rgba(0, 0, 0, 0.35);
        }

        .stat-card .label {
            font-size: 0.78rem;
            text-transform: uppercase;
            letter-spacing: 1px;
            color: #ffccd5;
            opacity: 0.8;
        }

        .stat-card .value {
            font-family: 'Playfair Display', serif;
            font-size: 2.1rem;
            color: #fff;
            margin-top: 0.35rem;
        }

        /* Letters Table Panel */
        .panel {
            background: rgba(255, 192, 203, 0.08);
            backdrop-filter: blur(18px);
            -webkit-backdrop-filter: blur(18px);
            border: 1px solid rgba(255, 182, 193, 0.22);
            border-radius: 24px;
            padding: 1.8rem;
            box-shadow: 0 20px 50px rgba(0, 0, 0, 0.45);
            overflow-x: auto;
        }

        .panel-header {
            display: flex;
            align-items: center;
            justify-content: space-between;
            margin-bottom: 1.25rem;
        }

        .panel-header h3 {
            font-family: 'Playfair Display', serif;
            font-size: 1.25rem;
            font-weight: 500;
            color: #ffb3c6;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            min-width: 620px;
        }

        th, td {
            text-align: left;
            padding: 0.95rem 0.85rem;
            font-size: 0.88rem;
            border-bottom: 1px solid rgba(255, 182, 193, 0.14);
        }

        th {
            font-size: 0.75rem;
            text-transform: uppercase;
            letter-spacing: 1px;
            color: #ffccd5;
            opacity: 0.75;
            font-weight: 500;
        }

        tbody tr:hover {
            background: rgba(255, 182, 193, 0.06);
        }

        .excerpt {
            font-family: 'Playfair Display', serif;
            font-style: italic;
            color: #ffd6e0;
        }

        /* Status Pills */
        .badge {
            display: inline-block;
            padding: 0.28rem 0.75rem;
            border-radius: 50px;
            font-size: 0.74rem;
            font-weight: 500;
        }

        .badge-delivered {
            background: rgba(74, 222, 128, 0.15);
            color: #86efac;
            border: 1px solid rgba(74, 222, 128, 0.35);
        }

        .badge-pending {
            background: rgba(251, 191, 36, 0.15);
            color: #fde047;
            border: 1px solid rgba(251, 191, 36, 0.35);
        }

        .badge-flagged {
            background: rgba(255, 77, 121, 0.2);
            color: #ffb3c6;
            border: 1px solid rgba(255, 77, 121, 0.45);
        }

        /* Action Buttons */
        .actions {
            display: flex;
            gap: 0.5rem;
        }

        .btn-sm {
            padding: 0.35rem 0.8rem;
            border-radius: 8px;
            font-size: 0.76rem;
            text-decoration: none;
            border: 1px solid rgba(255, 182, 193, 0.28);
            color: #fff0f5;
            background: rgba(20, 4, 14, 0.45);
            transition: background 0.2s ease, border-color 0.2s ease;
        }

        .btn-sm:hover {
            background: rgba(255, 77, 121, 0.3);
            border-color: #ff758f;
        }

        .btn-delete:hover {
            background: rgba(201, 24, 74, 0.55);
            border-color: #ff4d79;
        }

        /* Responsive */
        @media (max-width: 820px) {
            body {
                flex-direction: column;
            }

            .sidebar {
                width: 100%;
                min-height: auto;
                border-right: none;
                border-bottom: 1px solid rgba(255, 182, 193, 0.18);
                padding: 1.2rem 1.5rem;
                gap: 1rem;
            }

            .brand {
                margin-bottom: 0.5rem;
            }

            .nav-links {
                flex-direction: row;
                flex-wrap: wrap;
                justify-content: center;
            }

            .main {
                padding: 1.5rem;
            }
        }
    </style>
</head>
<body>
    <aside class="sidebar">
        <div>
            <div class="brand">
                <h1>LoveLetter</h1>
                <span>Admin Panel</span>
            </div>

            <ul class="nav-links">
                <li><a href="#" class="active">&#10084; Dashboard</a></li>
                <li><a href="#">&#9993; All Letters</a></li>
                <li><a href="#">&#9825; Users</a></li>
                <li><a href="#">&#9733; Pending Review</a></li>
            </ul>
        </div>

        <a href="login.html" class="logout-btn">Sign Out</a>
    </aside>

    <main class="main">
        <header class="topbar">
            <div>
                <h2>Admin Overview</h2>
                <p>Manage love letters, deliveries, and romantic accounts</p>
            </div>
            <a href="#" class="primary-btn">+ Compose Letter</a>
        </header>

        <section class="stats-grid">
            <div class="stat-card">
                <div class="label">Total Letters</div>
                <div class="value">1,248</div>
            </div>
            <div class="stat-card">
                <div class="label">Delivered Today</div>
                <div class="value">84</div>
            </div>
            <div class="stat-card">
                <div class="label">Active Users</div>
                <div class="value">412</div>
            </div>
            <div class="stat-card">
                <div class="label">Pending Review</div>
                <div class="value">9</div>
            </div>
        </section>

        <section class="panel">
            <div class="panel-header">
                <h3>Recent Love Letters</h3>
            </div>

            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>From</th>
                        <th>To</th>
                        <th>Message Preview</th>
                        <th>Status</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <td>#LL-104</td>
                        <td>aarav_k</td>
                        <td>meera_s</td>
                        <td class="excerpt">"Every sunset reminds me of your smile..."</td>
                        <td><span class="badge badge-delivered">Delivered</span></td>
                        <td class="actions">
                            <a href="#" class="btn-sm">View</a>
                            <a href="#" class="btn-sm btn-delete">Delete</a>
                        </td>
                    </tr>
                    <tr>
                        <td>#LL-103</td>
                        <td>rohan_99</td>
                        <td>ananya_m</td>
                        <td class="excerpt">"Counting the hours until I see you again."</td>
                        <td><span class="badge badge-pending">Pending</span></td>
                        <td class="actions">
                            <a href="#" class="btn-sm">Approve</a>
                            <a href="#" class="btn-sm btn-delete">Delete</a>
                        </td>
                    </tr>
                    <tr>
                        <td>#LL-102</td>
                        <td>kabir_v</td>
                        <td>tara_r</td>
                        <td class="excerpt">"You are my favorite chapter in this life."</td>
                        <td><span class="badge badge-delivered">Delivered</span></td>
                        <td class="actions">
                            <a href="#" class="btn-sm">View</a>
                            <a href="#" class="btn-sm btn-delete">Delete</a>
                        </td>
                    </tr>
                    <tr>
                        <td>#LL-101</td>
                        <td>dev_p</td>
                        <td>riya_d</td>
                        <td class="excerpt">"In a room full of art, I'd still stare at you."</td>
                        <td><span class="badge badge-flagged">Flagged</span></td>
                        <td class="actions">
                            <a href="#" class="btn-sm">Review</a>
                            <a href="#" class="btn-sm btn-delete">Delete</a>
                        </td>
                    </tr>
                </tbody>
            </table>
        </section>
    </main>
</body>
</html>
				""";
		out.print(html);
				
	}

}
