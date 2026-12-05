package org.prasanna.web;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class GetTime extends HttpServlet {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html; charset=UTF-8");
		response.setCharacterEncoding("UTF-8");
		
		String html = """ 
				
				<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Live Clock</title>
    <style>
        body {
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            margin: 0;
            font-family: Arial, sans-serif;
            background-color: #f4f4f9;
        }
        #clock {
            font-size: 3rem;
            font-weight: bold;
            color: #333;
        }
    </style>
</head>
<body>

    <div id="clock">Loading...</div>

    <script>
        function updateTime() {
            const now = new Date();
            // Formats the time according to your local timezone (e.g., 5:43:10 PM)
            document.getElementById('clock').textContent = now.toLocaleTimeString();
        }

        // Run immediately so there is no 1-second delay on page load
        updateTime();
        
        // Update every 1000 milliseconds (1 second)
        setInterval(updateTime, 1000);
    </script>

</body>
</html>
""";
		PrintWriter out = response.getWriter();
		out.write(html);
	}
	
	

}
