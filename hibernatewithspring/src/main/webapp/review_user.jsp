<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Review User</title>
</head>
<body>

 <h2> Review User Details</h2>
 <h3><a href='logout'>Logout</a></h3>
  
 <jsp:useBean id="user" class="org.utsav.web.entity.Users" scope="session"  ></jsp:useBean>
 
 <jsp:setProperty property="*" name="user"/>
 <p> <strong>User Name:</strong> ${user.userName}  </p>  
 <p> <strong>Name:</strong> ${user.name}  </p>  
 <p> <strong>Email:</strong> ${user.email}  </p>  
 
 
  <a href='register'>Confirm</a>   <a href='register.jsp'>Cancel</a>

</body>
</html>