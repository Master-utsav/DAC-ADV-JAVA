<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
	<%@ taglib uri="connect" prefix="db" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<db:connect>
		<db:getusers/>
		<%=application.getAttribute("connection").toString()%>
	</db:connect>
</body>
</html>