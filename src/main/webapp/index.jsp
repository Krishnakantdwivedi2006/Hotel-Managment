<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, java.util.Map" %>
<%@ page import="com.kk.DAO" %>
<html>		
<head>
    <title>Khana Khajana</title>
    <link rel ="icon" type="image/png" sizes="32x32" href = "images/logo.png">
    <link rel="stylesheet" href="./css/userSideStyleSheet.css?v=2"> 
</head>
<body>
    <!-- Include Header -->
    <jsp:include page="user-header.jsp">
		<jsp:param name="from" value="index.jsp"/>
	</jsp:include>
    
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
	
	%>
 <!-- Logout Popup -->
    <div id="popup" class="popup" style="display: none;">
    <button class="cross-button" onclick="cancelLogout()">X</button>
        <div class="popup-content">
        		<% if (fullname!=null){ %>
        		<p style = "color :orange;">Hello <%= fullname %> !</p><br>
        			<p >Are you sure you want to logout?</p><br>
            <button class="confirmLogout" onclick="confirmLogout()">Yes</button>
            <button class="cancelLogout" onclick="cancelLogout()">Cancel</button>
        		<%}else{ %>
        		
        		<p style = "color :red;">No session exists.</p><br>
        		<p>Login or Register to explore !</p> <br>
        		<button class="cancelLogout" onclick="window.location.href='login.jsp'" >Login</button>
                <button class="cancelLogout" onclick="window.location.href='./register.jsp'">Register</button>
            <% } %>            
            
        </div>
          </div>
   
   <div class = "varities"></div>       
<div class="item-container">
        <%
            List<Map<String, String>> items = DAO.getAllItems();
            if (items != null && !items.isEmpty()) {
                for (Map<String, String> item : items) {
        %>
          <div class="item-box">
        <img src="<%= item.get("image") %>" alt="<%= item.get("name") %>" class="item-image">
        <div class="item-content">
            <p><%= item.get("name") %></p>
            <p><%= item.get("description") %></p>
            <p><strong>₹<%= item.get("price") %></strong></p>
            
                <div class="quantity-container">
                <button 
                    type="button" 
                    class="minus-btn" 
                    data-id="<%= item.get("id") %>" 
                    data-name="<%= item.get("name") %>" 
                    data-price="<%= item.get("price") %>" 
                    data-image="<%= item.get("image") %>">−</button>

                <input 
                    type="text" 
                    id="qty_<%= item.get("id") %>" 
                    class="quantity-input" 
                    value="0" 
                    readonly>

                <button 
                    type="button" 
                    class="plus-btn" 
                    data-id="<%= item.get("id") %>" 
                    data-name="<%= item.get("name") %>" 
                    data-price="<%= item.get("price") %>" 
                    data-image="<%= item.get("image") %>">+</button>
            </div>
            </div>
            </div>

        <%
                }
            } else {
        %>
                <p class = "no-items" style="text-align:center; font-size: 18 px; color:white;">No items available.</p>
        <%
            }
        %>
        
        </div>

<!-- Scripts -->

<script src="js/indexHandler.js?v=2"></script>
<script src="js/cartHandler.js?v=2"></script>

</body>
</html>
