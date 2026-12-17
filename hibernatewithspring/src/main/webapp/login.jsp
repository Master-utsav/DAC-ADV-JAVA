<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<div class="login-card">
		<h2>Welcome Back</h2>
		
		    <%
		      String logoutMsg=(String) session.getAttribute("logoutmessage");
		    
		    if(logoutMsg!=null)
		    {
		    	session.removeAttribute("logoutmessage");
		    %>
		    
		    <font color="blue"><%= logoutMsg %></font>
		    
		    <%
		    }
		    %>

		<form action="authenticate" method="get">
			<div class="form-group">
				<label for="userName">User Name</label>
				<input id="userName" type="text" value="user1" name="userName" placeholder="Enter your username" required />
			</div>

			<div class="form-group">
				<label for="password">Password</label>
				<input id="password" type="password" value="password1" name="password" placeholder="Enter your password" required />
			</div>

			<input class="btn-submit" type="submit" value="Sign In" />

			<div class="register-link">
				New user? <a href="register.jsp">Register User</a>
			</div>
		</form>
	</div>



</body>
</html>