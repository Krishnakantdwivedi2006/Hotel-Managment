<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<html>
<head>
    <meta charset="UTF-8">
    <title>Thank You</title>
    <link rel ="icon" type="image/png" sizes="32x32" href = "images/logo.png">
    <link rel="stylesheet" href="./css/userSideStyleSheet.css?v=2">
    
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
	}

	if (username != null && mobile != null) {
 %>

<jsp:include page="user-header.jsp">
            <jsp:param name="from" value="feedback.jsp" />
        </jsp:include>

   
        <div class="greet-container">
    <div class="thank-you" id="thankYouMessage">
    <h1>Thank You</h1>
    <p>😊Khana Khajana warmly thanks you for visiting us 😊</p>
        <p>We appreciate your patience, please wait for while, your order is getting ready! 🍽️</p>
        <p style ="color:orange;">😊 Please visit us again! <%= fullname %> 😊</p>
        <div id="timer" class = "timer">Your order will be ready in </div>
        
       <a href="index.jsp" class="add-more-btn">Explore More</a> 
        
    </div>
  
</div>

<script src="js/timer.js"></script> 

<%} else {
	RequestDispatcher rd = request.getRequestDispatcher("index.jsp");
	rd.forward(request,response);
	
} %>

</body>
</html>
