<%@ page import="com.kk.*" %>
<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Delete Item</title>
    <link rel ="icon" type="image/png" sizes="32x32" href = "images/logo.png">
    <link rel="stylesheet" href="css/userSideStyleSheet.css?v=2">
</head>
<body>

<%
HttpSession userSession = request.getSession(false);
String fullname = null;
String username = null;
String mobile = null;

if (userSession != null) {
	fullname = (String)userSession.getAttribute("fullname");
	username = (String)userSession.getAttribute("username");
	mobile = (String)userSession.getAttribute("mobile");

if (username != null && mobile != null) {
    	%>
		
	
	<div class="delete-user-container">
    <form action="DeleteAccountServlet" class = "form" method="post">
   
        <h2>Delete Account</h2>
        
    <p>Are you sure you want to delete your account <strong><%= fullname %></strong>?</p><br><br>
     <% 
    String error = (String) request.getAttribute("errorMessage");
    String msg = (String) request.getAttribute("Message");
    if (error != null) {
	%>
    <p  style="color:red;"><%= error %></p>
    
	<%
    } else if(msg!=null) {
    	%>
    	<p style="color:green;"><%= msg %></p>
    	<%
    	}
    
	%>
	<div class = "details">
        <input type="text" name="username" placeholder="Enter Username" required >
        <input type= "number" name="mobile" placeholder="Mobile Number" required>
         <input type= "password" name="password" placeholder="Confirm Password" required> 
          
        </div>
        
        <button type="submit" class = "submit-btn" >Yes, Delete</button>        
        
    </form>
    </div>
     
         
     <%
     }else {
    	RequestDispatcher rd;
    	rd=request.getRequestDispatcher("login.jsp");
    	rd.forward(request,response);
    	
    }} %>
    
</body>
</html>
