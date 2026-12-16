<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ page import="org.utsav.mvcintern.model.User" %>
<%
    User loggedInUser = (User) session.getAttribute("loggedInUser");
    String currentLang = request.getParameter("lang");
    if (currentLang == null || currentLang.isBlank()) {
        currentLang = response.getLocale().getLanguage();
    }
    String textDir = "ur".equals(currentLang) ? "rtl" : "ltr";
%>
<!DOCTYPE html>
<html lang="<%= currentLang %>" dir="<%= textDir %>">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><spring:message code="home.page.title"/></title>
    <link rel="stylesheet" href="<spring:url value='/css/global.css'/>">
</head>
<body class="home-page">

<header class="navbar home-navbar">
    <a href="<spring:url value='/'/>" class="brand-mark">
        <span class="brand-dot"></span> mvc-shop
    </a>

    <nav class="nav-actions">
        <select class="lang-select" aria-label="Language"
                onchange="window.location.href='?lang=' + this.value">
            <option value="en" <%= "en".equals(currentLang) ? "selected" : "" %>>English</option>
            <option value="hi" <%= "hi".equals(currentLang) ? "selected" : "" %>>हिन्दी</option>
            <option value="ur" <%= "ur".equals(currentLang) ? "selected" : "" %>>اردو</option>
        </select>

        <% if (loggedInUser != null) { %>
            <span class="nav-greeting">
                <spring:message code="home.nav.greeting"/>, <%= loggedInUser.getFullName() %>
            </span>
            <a href="<spring:url value='/products'/>" class="btn btn-primary btn-sm">
                <spring:message code="home.nav.catalog"/>
            </a>
        <% } else { %>
            <a href="<spring:url value='/login'/>" class="btn btn-ghost">
                <spring:message code="home.nav.signin"/>
            </a>
            <a href="<spring:url value='/signup'/>" class="btn btn-primary btn-sm">
                <spring:message code="home.nav.getstarted"/>
            </a>
        <% } %>
    </nav>
</header>

<main>
    <!-- Hero Section -->
    <section class="hero">
        <div class="hero-inner">
            <span class="hero-pill">
                <span class="pill-dot"></span>
                <spring:message code="home.hero.pill"/>
            </span>

            <h1 class="hero-title">
                <spring:message code="home.hero.title"/>
            </h1>

            <p class="hero-subtitle">
                <spring:message code="home.hero.subtitle"/>
            </p>

            <div class="hero-cta">
                <% if (loggedInUser != null) { %>
                    <a href="<spring:url value='/products'/>" class="btn btn-primary btn-lg">
                        <spring:message code="home.hero.cta.browse"/> &rarr;
                    </a>
                <% } else { %>
                    <a href="<spring:url value='/signup'/>" class="btn btn-primary btn-lg">
                        <spring:message code="home.hero.cta.signup"/> &rarr;
                    </a>
                    <a href="<spring:url value='/login'/>" class="btn btn-warm btn-lg">
                        <spring:message code="home.hero.cta.signin"/>
                    </a>
                <% } %>
            </div>
        </div>
    </section>

    <!-- Feature Grid -->
    <section class="features-section">
        <div class="features-grid">
            <article class="feature-card">
                <div class="feature-icon icon-clay">01</div>
                <h3><spring:message code="home.feature1.title"/></h3>
                <p><spring:message code="home.feature1.desc"/></p>
            </article>

            <article class="feature-card">
                <div class="feature-icon icon-blurple">02</div>
                <h3><spring:message code="home.feature2.title"/></h3>
                <p><spring:message code="home.feature2.desc"/></p>
            </article>

            <article class="feature-card">
                <div class="feature-icon icon-navy">03</div>
                <h3><spring:message code="home.feature3.title"/></h3>
                <p><spring:message code="home.feature3.desc"/></p>
            </article>
        </div>
    </section>
</main>

<footer class="home-footer">
    <p><spring:message code="home.footer.text"/></p>
</footer>

</body>
</html>