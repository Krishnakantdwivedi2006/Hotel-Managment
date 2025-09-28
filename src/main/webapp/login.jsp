<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login page</title>
<link rel ="icon" type="image/png" sizes="32x32" href = "images/logo.png">
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css"> 
<link rel ="stylesheet" href="css/loginStyleSheet.css?v=2">
</head>
<body>
  <button onclick="window.history.back()" class="back-btn">
       <i class="fas fa-arrow-left"></i>
    </button>
    <button onclick="window.location.href='index.jsp'" class="index-btn">
       
    </button>
<div class ="container">

<div class="toggle-box">
<div class = "toggle-pannel toggle-left">
<h1>Hello, Welcome! </h1><br>
<p>Login as admin</p>
 <button class ="btn admin-btn">Admin</button>
 </div>

<div class = "toggle-pannel toggle-right">
<h1>Hello, Welcome! </h1><br>
<p>Login as User</p>
 <button  class ="btn user-btn">User</button>
 </div>
</div>

		<!--  USER LOGIN PAGE -->

<div class ="login-form user">

<form action="UserLoginServlet" method="post" name = "user-form" class="user-form" onsubmit="return validateForm()">

<h2>User Login</h2>

<div class = "details">


<div class = "input-box" >
<input type = "text" name="username" id="username" placeholder = "Username" required>
<span class="error-msg" ></span>
</div>


<div class = "input-box">
<input type = "number" name="mobile" id="mobile" placeholder = "Mobile" required>
<span class="error-msg" ></span>
</div>


<div class = "input-box">
<input type = "password" name="user_password"  id = "user_password" placeholder = "Password" required>
<span class="error-msg" id="password-error"></span>
</div>


<div class = "forget-box">
<a href ="#">Forget password ?</a>

</div>

</div>

<%   String unregistered_user = (String) request.getAttribute("errorMessage");
if(unregistered_user!=null){
    %>
        <span class="invalid-login-msg"><%= unregistered_user %> </span>
        <% } %>

<button type = "submit" class = "login-btn user" > Login</button>


<div class = "forget-box">
<p >Don't have account? <a  href = "register.jsp">Register</a></p>
</div>
</form>

</div>

      <!--  ADMIN LOGIN PAGE -->
      
      
 <div class ="login-form admin">

<form action="AdminLoginServlet" method = "post" class="admin-form" >

<h2>Admin Login</h2>
<div class = "details">


<div class = "input-box" >
<input type = "text" name="admin-name" placeholder = "Admin name" required>
</div>

<div class = "input-box" >
<input type = "text" name = "restaurant-name" placeholder = "Restaurant name" required>
</div>
<div class = "input-box">
<input type = "text" name = "admin-id" placeholder = "Admin id" required>
</div>

<div class = "input-box">
<input type = "password"  name ="admin-password" placeholder = "Password" required>

</div>
</div>
<%   String invalidAdmin = (String) request.getAttribute("admin-errorMessage");
if(invalidAdmin!=null){
    %>
        <span class="invalid-login-msg"> <%= invalidAdmin %> </span>
        <% } %>

<button type = "submit" class = "login-btn admin" > Login</button>

</form>
</div>
</div>


<script type="text/javascript" src="js/loginHandler.js?v=2"></script>
</body>
</html>