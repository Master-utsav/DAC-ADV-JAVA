<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Sign in — Shop</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/global.css">
</head>
<body class="auth-page">

	<a href="${pageContext.request.contextPath}/login" class="brand-mark">
	    <span class="brand-dot"></span> mvc-shop
	</a>
	
	<main class="auth-card">
	    <h1>Sign in to your account</h1>
	    <p class="auth-subtitle">Enter your credentials to view the product catalog.</p>
	     
	     <%
	       if(request.getAttribute("message") != null){    
	    %> 
	      	<div class="alert alert-success">
	      	<p><%= request.getAttribute("message") %></p>
	      	</div>
	    <% 
	   		 } 
	    %>
	    
	    <%
	       if(request.getAttribute("error") != null){    
	    %> 
	      	<div class="alert alert-error">
	      	<p><%= request.getAttribute("error") %></p>
	      	</div>
	    <% 
	   		 } 
	    %>
	    
	
	    <form action="${pageContext.request.contextPath}/login" method="post">
	        <div class="form-group">
	            <label for="email">Email</label>
	            <input id="email" type="email" name="email" class="form-input"
	                   placeholder="you@example.com" autocomplete="email" required />
	        </div>
	
	        <div class="form-group">
	            <label for="password">Password</label>
	            <input id="password" type="password" name="password" class="form-input"
	                   placeholder="••••••••" autocomplete="current-password" required />
	        </div>
	
	        <button type="submit" class="btn btn-primary">Continue</button>
	    </form>
	
	    <p class="auth-footer">
	        Don't have an account?
	        <a href="${pageContext.request.contextPath}/signup">Sign up</a>
	    </p>
	</main>

</body>
</html>