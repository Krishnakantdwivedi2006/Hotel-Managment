<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register Page</title>
<link rel ="icon" type="image/png" sizes="32x32" href = "images/logo.png">
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css"> 
<link rel ="stylesheet" href="css/loginStyleSheet.css">
    
</head>
<body>
	
 <button onclick="window.history.back()" class="back-btn">
       <i class="fas fa-arrow-left"></i>
    </button>
<form class ="register-form" name="registerForm" action="userRegister" method="post" onsubmit="return validateForm();">
		<h2>Register</h2>
		<div class="details">
		<div class="input-box">
<input type="text" name="fullname" id="fullname" placeholder="Fullname" required>
<span class="error-msg"></span>
</div>

<div class="input-box">
<input type="text" name="mobile" id="mobile" placeholder="Mobile Number" required>
<span class="error-msg" id="mobile-error"></span>
</div>

<div class="input-box">
<input type="text" name="username" id="username" placeholder="Create Username" required>
<span class="error-msg"></span>
</div>

<div class="input-box">
<input type="password" name="password" id="password" placeholder="Create Password" required>
<span class="error-msg" ></span>
</div>

<div class="input-box">
<input type="password" name="repassword" id="repassword" placeholder="Confirm Password" required>
<span class="error-msg"></span>
</div>

	</div>	 
		<% 
    String error = (String) request.getAttribute("errorMessage");
    if (error != null) {
	%>
    <p align ="center" style="color:red ;"><%= error %></p>
	<%
    }
	%>
			<input class ="login-btn register" type="submit" value="Register"> 
		<div class = "forget-box">
		<p>Already have an account ? <a href="login.jsp" style =" color : #cd5907" >Login</a></p>
		</div>
		</form>
		
		 
	<script type="text/javascript" src="js/registerCheck.js?v=2"></script>	 
</body>
</html>