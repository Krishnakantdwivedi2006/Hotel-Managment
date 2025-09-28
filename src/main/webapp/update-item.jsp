<%@ page import="com.kk.*" %>
<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Update Item</title>
    <link rel ="icon" type="image/png" sizes="32x32" href = "images/logo.png">
    <link rel="stylesheet" href="css/adminSideStyleSheet.css?v=2">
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
    
    <form action="UpdateItemServlet" class="form" method="post">
    	
        <h2>Update Item</h2>
        
    	<p style =" color :#cd5907"> Update item's details through item id :</p>
    	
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
    	<div class="details">
    	
            <input type="number" id="id" name="id" placeholder="Item Id" required>
            
            <input type="text" id="name" name="name" placeholder="Item Name" required >
            
            <input type="text" name="image" placeholder="Item Image Address" />
    		
            <input id="description" name="description"  placeholder="About Item" ></input>

            <input type="text" id="price" name="price" placeholder="Price" required >
    		
           <button type="submit" class ="submit-btn"> Update Item</button>
            
            </div>
        
    </form>
    
     <%
     }else {
    	RequestDispatcher rd;
    	rd=request.getRequestDispatcher("login.jsp");
    	rd.forward(request,response);
    	
    } %>
    
    </body>
</html>
