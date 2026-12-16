<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Create account — Shop</title>
    <link rel="stylesheet" href="<spring:url value='/css/global.css'/>">
</head>
<body class="auth-page">

<a href="<spring:url value='/login'/>" class="brand-mark">
    <span class="brand-dot"></span> mvc-shop
</a>

<main class="auth-card">
    <h1>Create your account</h1>
    <p class="auth-subtitle">Get started with instant access to products.</p>

    <% if (request.getAttribute("error") != null) { %>
        <div class="alert alert-error">
            <p><%= request.getAttribute("error") %></p>
        </div>
    <% } %>

    <spring:url value="/validate-signup-user" var="signupAction"/>
    <form:form action="${signupAction}" method="post" modelAttribute="objUser">
        <div class="form-group">
            <form:label path="fullName">Full name</form:label>
            <form:input path="fullName" id="fullName" cssClass="form-input"
                        placeholder="Jane Doe" autocomplete="name" />
            <form:errors path="fullName" cssClass="field-error" element="p" />
        </div>

        <div class="form-group">
            <form:label path="email">Email</form:label>
            <form:input path="email" id="email" type="email" cssClass="form-input"
                        placeholder="you@example.com" autocomplete="email" />
            <form:errors path="email" cssClass="field-error" element="p" />
        </div>

        <div class="form-group">
            <form:label path="password">Password</form:label>
            <form:password path="password" id="password" cssClass="form-input"
                           placeholder="At least 6 characters" autocomplete="new-password" />
            <form:errors path="password" cssClass="field-error" element="p" />

        </div>

        <button type="submit" class="btn btn-primary">Create account</button>
    </form:form>

    <p class="auth-footer">
        Already have an account?
        <a href="<spring:url value='/login'/>">Sign in</a>
    </p>
</main>

</body>
</html>