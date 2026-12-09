<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="org.hamza.web.beans.User" %>
<%
	Object userObj = request.getAttribute("user");
	User currentUser = null;
	String userName = null;
	System.out.println(userObj);

    
	if (userObj != null) {
	    currentUser = (User) userObj;
	    userName = currentUser.getUserName();
	}


%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Hello - <%= userName %> </title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/global.css" />
</head>
<body>


   
</body>
</html>