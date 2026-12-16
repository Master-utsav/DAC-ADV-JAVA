<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Sign in — Shop</title>
    <link rel="stylesheet" href="<spring:url value='/css/global.css'/>">
</head>
<body class="auth-page">

<a href="<spring:url value='/login'/>" class="brand-mark">
    <span class="brand-dot"></span> mvc-shop
</a>

<main class="auth-card">
    <h1>Sign in to your account</h1>
    <p class="auth-subtitle">Enter your credentials to view the product catalog.</p>

    <% if (request.getAttribute("message") != null) { %>
        <div class="alert alert-success">
            <p><%= request.getAttribute("message") %></p>
        </div>
    <% } %>

    <% if (request.getAttribute("error") != null) { %>
        <div class="alert alert-error">
            <p><%= request.getAttribute("error") %></p>
        </div>
    <% } %>

    <spring:url value="/validate-login-user" var="loginAction"/>
    <form:form action="${loginAction}" method="post" modelAttribute="objUser">
        <div class="form-group">
            <form:label path="email">Email</form:label>
            <form:input path="email" id="email" type="email" cssClass="form-input"
                        placeholder="you@example.com" autocomplete="email" />
            <form:errors path="email" cssClass="field-error" element="p" />
        </div>

        <div class="form-group">
            <form:label path="password">Password</form:label>
            <form:password path="password" id="password" cssClass="form-input"
                           placeholder="••••••••" autocomplete="current-password" />
            <form:errors path="password" cssClass="field-error" element="p" />
        </div>

        <button type="submit" class="btn btn-primary">Continue</button>
    </form:form>

    <p class="auth-footer">
        Don't have an account?
        <a href="<spring:url value='/signup'/>">Sign up</a>
    </p>
</main>

</body>
</html>