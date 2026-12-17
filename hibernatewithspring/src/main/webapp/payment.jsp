<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Payment Page</title>
</head>
<body>

     <h3> Payment Page</h3>
     
     <%
     
     double amount=0.0;
       String totalObj= (String)session.getAttribute("totalPrice");
    
    	 
    	 amount= Double.parseDouble(totalObj);
    	 
    	 if(session.getAttribute("totalPrice")!=null){
         	session.removeAttribute("totalPrice");
         }
    	 
     
        
     %>
     
     <form  action="payment" method="post">
     
      <table>
        
         <tr>
           <th colspan="2">Payment Info</th>
         </tr>
         <tr>
           <td>Card Number:</td>
           <td><input type="text" name="cardNumber" /> </td>
         </tr>
          <tr>
           <td>Expiry Date:</td>
           <td><input type="text" name="expiryDate" /> </td>
         </tr>
          <tr>
           <td>CVV:</td>
           <td><input type="text" name="cvv" /> </td>
         </tr>
         
          <tr>
           <td>Amount</td>
           <td><%=amount %>  <input type="hidden" name="amount" value='<%=amount %>' />  </td>
         </tr>
         
         <tr>
         <th colspan="2"><button type="submit">Payment</button></th>
         <tr>
         
       
      </table>
      
      </form>

</body>
</html>