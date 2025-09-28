<%@ page import="java.util.*, com.kk.*" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>View Orders</title>
    <link rel ="icon" type="image/png" sizes="32x32" href = "images/logo.png">
    <link rel="stylesheet" href="css/adminSideStyle.css?v=2">
    
</head>
<body>
<%	HttpSession adminSession=request.getSession(false);
    String adminId = null;
    String adminPassword = null;
    if(adminSession!=null){
    adminId = (String)adminSession.getAttribute("adminId");
    adminPassword= (String)adminSession.getAttribute("adminPassword");
    }
    if (adminId != null && adminPassword != null){
    	%>

<jsp:include page="admin-header.html" />

  <%   }else {
    	RequestDispatcher rd;
    	rd=request.getRequestDispatcher("login.jsp");
    	rd.forward(request,response);
    	
    } %>



</body>
</html>
