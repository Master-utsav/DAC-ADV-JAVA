package org.utsav.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class HelloJava
 */
@WebServlet("/get-time")
public class GetTimeHandler extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		response.setContentType("text/html; charset=UTF-8");
	    response.setCharacterEncoding("UTF-8");

	    String html = """
	        <!DOCTYPE html>
	        <html lang="en">
	        <head>
	            <meta charset="UTF-8">
	            <meta name="viewport" content="width=device-width, initial-scale=1.0">
	            <title>Timeless Romance</title>
	            <link href="https://fonts.googleapis.com/css2?family=Great+Vibes&family=Playfair+Display:ital,wght@0,400;0,600;1,400&family=Poppins:wght@300;400&display=swap" rel="stylesheet">
	            <style>
	                * {
	                    margin: 0;
	                    padding: 0;
	                    box-sizing: border-box;
	                }

	                body {
	                    min-height: 100vh;
	                    display: flex;
	                    align-items: center;
	                    justify-content: center;
	                    background: radial-gradient(circle at top left, #3a0d26, #1a0612 60%, #0d0208 100%);
	                    color: #fff0f5;
	                    font-family: 'Poppins', sans-serif;
	                    overflow: hidden;
	                    position: relative;
	                }

	                /* Floating Hearts Background */
	                .hearts-container {
	                    position: fixed;
	                    inset: 0;
	                    pointer-events: none;
	                    overflow: hidden;
	                    z-index: 0;
	                }

	                .heart {
	                    position: absolute;
	                    bottom: -40px;
	                    color: rgba(255, 117, 143, 0.45);
	                    animation: floatUp linear forwards;
	                    user-select: none;
	                }

	                @keyframes floatUp {
	                    0% {
	                        transform: translateY(0) scale(0.8) rotate(0deg);
	                        opacity: 0;
	                    }
	                    15% {
	                        opacity: 0.7;
	                    }
	                    100% {
	                        transform: translateY(-110vh) scale(1.3) rotate(25deg);
	                        opacity: 0;
	                    }
	                }

	                /* Glassmorphism Card */
	                .card {
	                    position: relative;
	                    z-index: 1;
	                    background: rgba(255, 192, 203, 0.08);
	                    backdrop-filter: blur(18px);
	                    -webkit-backdrop-filter: blur(18px);
	                    border: 1px solid rgba(255, 182, 193, 0.25);
	                    border-radius: 28px;
	                    padding: 3rem 3.5rem;
	                    text-align: center;
	                    max-width: 520px;
	                    width: 90%;
	                    box-shadow: 0 25px 60px rgba(0, 0, 0, 0.55), 0 0 40px rgba(255, 77, 121, 0.15);
	                }

	                .title {
	                    font-family: 'Great Vibes', cursive;
	                    font-size: 3.6rem;
	                    color: #ffb3c6;
	                    text-shadow: 0 0 20px rgba(255, 117, 143, 0.5);
	                    margin-bottom: 0.4rem;
	                    font-weight: 400;
	                }

	                .subtitle {
	                    font-family: 'Playfair Display', serif;
	                    font-style: italic;
	                    font-size: 1rem;
	                    color: #ffd6e0;
	                    opacity: 0.85;
	                    margin-bottom: 2rem;
	                }

	                .clock-box {
	                    background: rgba(20, 4, 14, 0.45);
	                    border: 1px solid rgba(255, 179, 198, 0.2);
	                    border-radius: 20px;
	                    padding: 1.5rem 2rem;
	                    margin-bottom: 1.8rem;
	                }

	                .time {
	                    font-family: 'Playfair Display', serif;
	                    font-size: 3rem;
	                    font-weight: 600;
	                    letter-spacing: 2px;
	                    color: #fff;
	                    text-shadow: 0 0 15px rgba(255, 143, 171, 0.6);
	                }

	                .date {
	                    margin-top: 0.4rem;
	                    font-size: 0.9rem;
	                    letter-spacing: 1.5px;
	                    text-transform: uppercase;
	                    color: #ffccd5;
	                    opacity: 0.85;
	                }

	                .love-btn {
	                    background: linear-gradient(135deg, #ff4d79, #c9184a);
	                    color: #fff;
	                    border: none;
	                    padding: 0.85rem 2rem;
	                    border-radius: 50px;
	                    font-family: 'Poppins', sans-serif;
	                    font-size: 0.95rem;
	                    letter-spacing: 0.5px;
	                    cursor: pointer;
	                    box-shadow: 0 8px 25px rgba(201, 24, 74, 0.45);
	                    transition: transform 0.2s ease, box-shadow 0.2s ease;
	                }

	                .love-btn:hover {
	                    transform: translateY(-2px) scale(1.03);
	                    box-shadow: 0 12px 30px rgba(255, 77, 121, 0.6);
	                }

	                .love-btn:active {
	                    transform: scale(0.97);
	                }
	            </style>
	        </head>
	        <body>
	            <div class="hearts-container" id="hearts"></div>

	            <main class="card">
	                <h1 class="title">Every Second With You</h1>
	                <p class="subtitle">"In all the world, there is no heart for me like yours."</p>

	                <div class="clock-box">
	                    <div class="time" id="clock">00:00:00</div>
	                    <div class="date" id="date">Loading date...</div>
	                </div>

	                <button class="love-btn" onclick="burstHearts()">Send a Heart &#10084;</button>
	            </main>

	            <script>
	                function updateClock() {
	                    const now = new Date();
	                    const timeStr = now.toLocaleTimeString([], {
	                        hour: '2-digit',
	                        minute: '2-digit',
	                        second: '2-digit'
	                    });
	                    const dateStr = now.toLocaleDateString([], {
	                        weekday: 'long',
	                        year: 'numeric',
	                        month: 'long',
	                        day: 'numeric'
	                    });

	                    document.getElementById('clock').textContent = timeStr;
	                    document.getElementById('date').textContent = dateStr;
	                }

	                function createHeart(burst = false) {
	                    const container = document.getElementById('hearts');
	                    const heart = document.createElement('span');
	                    heart.classList.add('heart');
	                    heart.innerHTML = '&#10084;';

	                    const size = Math.random() * 18 + 12;
	                    const duration = burst ? Math.random() * 3 + 3 : Math.random() * 5 + 6;

	                    heart.style.left = Math.random() * 100 + 'vw';
	                    heart.style.fontSize = size + 'px';
	                    heart.style.animationDuration = duration + 's';

	                    container.appendChild(heart);
	                    setTimeout(() => heart.remove(), duration * 1000);
	                }

	                function burstHearts() {
	                    for (let i = 0; i < 15; i++) {
	                        setTimeout(() => createHeart(true), i * 80);
	                    }
	                }

	                updateClock();
	                setInterval(updateClock, 1000);
	                setInterval(() => createHeart(false), 600);
	            </script>
	        </body>
	        </html>
	        """;
	    
	    PrintWriter out = response.getWriter();
	    out.write(html);
	}

}



