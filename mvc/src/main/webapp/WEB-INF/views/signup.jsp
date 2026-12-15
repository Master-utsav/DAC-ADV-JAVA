<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Create account — Shop</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/global.css">
</head>
<body class="auth-page">

<a href="${pageContext.request.contextPath}/login" class="brand-mark">
    <span class="brand-dot"></span> mvc-shop
</a>

<main class="auth-card">
    <h1>Create your account</h1>
    <p class="auth-subtitle">Get started with instant access to products.</p>
     
    <%
       if(request.getAttribute("error") != null){    
    %> 
      	<div class="alert alert-error">
      	<p><%= request.getAttribute("error") %></p>
      	</div>
    <% 
   		 } 
    %>
    
    <form action="${pageContext.request.contextPath}/signup" method="post">
        <div class="form-group">
            <label for="fullName">Full name</label>
            <input id="fullName" type="text" name="fullName" class="form-input"
                   placeholder="Jane Doe" autocomplete="name" required />
        </div>

        <div class="form-group">
            <label for="email">Email</label>
            <input id="email" type="email" name="email" class="form-input"
                   placeholder="you@example.com" autocomplete="email" required />
        </div>

        <div class="form-group">
            <label for="password">Password</label>
            <input id="password" type="password" name="password" class="form-input"
                   placeholder="At least 6 characters" minlength="6"
                   autocomplete="new-password" required />
            <p class="form-hint">Must be at least 6 characters long.</p>
        </div>

        <button type="submit" class="btn btn-primary">Create account</button>
    </form>

    <p class="auth-footer">
        Already have an account?
        <a href="${pageContext.request.contextPath}/login">Sign in</a>
    </p>
</main>

</body>
</html>