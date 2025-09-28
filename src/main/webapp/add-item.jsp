<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link rel ="icon" type="image/png" sizes="32x32" href = "images/logo.png">
<link rel="stylesheet" href="css/adminSideStyleSheet.css?v=2">
<title>Add Item Page</title>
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
    	
    	   <!-- Content -->
    	   
    	    <form action="AddItemServlet" class="form" method="post">
    	        
    	        <h2 >Add Item</h2>
    	   
    	    
    	<p style =" color :#cd5907"> Please provide necessary details about item :</p>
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
    	                     
            <input type="text" name="name" placeholder="Item Name" required >
            
    			<input type="text" name="image" placeholder="Item Image Address" />
    		    
            <input id="description" name="description"  placeholder="About Item" />

            <input type="text" id="price" name="price" placeholder="Price" >
    		
            <button type="submit" class ="submit-btn"> Add Item</button>
            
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