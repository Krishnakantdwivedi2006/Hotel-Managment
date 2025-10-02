<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List, java.util.Map" %>
<%@ page import="com.kk.DAO" %>
<html>
<head>
<title>Display Items</title>
<link rel ="icon" type="image/png" sizes="32x32" href = "images/logo.png">
<link rel="stylesheet" type="text/css" href="css/adminSideStyleSheet.css?v=2">
</head>
<body>
<%
    String adminId = null;
    String adminPassword = null;
    adminId = (String)session.getAttribute("adminId");
    adminPassword= (String)session.getAttribute("adminPassword");
    if (adminId != null && adminPassword != null){
    	%>
<jsp:include page="admin-header.html" />

    <div class ="items-container">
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
				<div class = "items-haeder">  
                <div class = "items-box">Product Id</div>
                <div class = "items-box">Product</div>
                <div class = "items-box">Description</div>
                <div class = "items-box">Price</div>                
                <div class = "items-box">Remove</div>
                </div>
    
        <%
            List<Map<String, String>> items = DAO.getAllItems();
            if (items != null) {
                for (Map<String, String> item : items) {    
        %>
        	            
            <div class = "items-row">
           <form action="delete-item" class = "list-item-form" method="POST">
                <div class = "items-box"><%= item.get("id") %></div>
                <div class = "items-box">
                <img src="<%= item.get("image") %>" class="list-item-image" alt="<%=item.get("name") %>"/><br>
               <p class = "image-name"> <%=item.get("name") %></p>
               
                </div>
                <div class = "items-box"><%= item.get("description") %></div>
                <div class = "items-box">Rs <%= item.get("price") %></div>
                
                <input type = "hidden" name = "id" value = "<%= item.get("id") %>">
                <div class = "items-box">
                <button type="submit" class="remove-btn" >Remove</button></div>
                     </form>           
                </div>
             
        <%
                }
            }
        %>
    </div>
    
 <%
     }else {
    	response.sendRedirect("login.jsp");
    	
    } %>
    
    
</body>
</html>
