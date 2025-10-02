<%@ page import="java.util.List, com.kk.DAO,  com.kk.Order, com.kk.OrderItem" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<html>
<head>
    <meta charset="UTF-8">
    <title>View Orders</title>
    <link rel ="icon" type="image/png" sizes="32x32" href = "images/logo.png">
    <link rel="stylesheet" href="css/adminSideStyleSheet.css?v=2">
    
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

		<div class="order-container">
		<%
		List<Order> orders = DAO.getAllOrder();
		
		if (orders != null && !orders.isEmpty()) {
		%>
		<h2> Orders</h2>

		<%
		for (Order order : orders) {
		%>
		<div class="order-card">
			<div class="order-header">
				<span><b>Date: </b> <span class ="detail"><%=order.getFormattedDate()%></span></span>
				<span><b>Costumer Name: </b><span class ="detail"><%=order.getCustomer_name()%></span></span>  
				<span><b>Mobile Number: </b> <span class ="detail"><%= order.getMobile()%></span></span>
				<span><b>Table: </b><span class ="detail"><%=order.getTableNo()%></span></span>
			    <span><b>Payment: </b> <span class ="detail"><%=order.getPaymentMethod()%></span></span>
			</div>

			<div class="items-list">
				<%
				List<OrderItem> items = order.getItems();
				for (OrderItem oi : items) {
				%>
				<div class="item-box">
					<img src=<%=oi.getImage()%> " alt="<%=oi.getName()%>">
					<div class="item-info">
						<p class="item-name"><%=oi.getName()%></p>
						<p class="item-qty">
							Qty:
							<%=oi.getQuantity()%></p>
					</div>
				</div>
				<%
				}
				%>
				<div class="order-footer">
					<span><b>Total Items:</b> <%=items.stream().mapToInt(OrderItem::getQuantity).sum()%>
					</span> <span class="order-bill">₹<%=order.getTotal()%></span>
				</div>

			</div>


		</div>
		<%
		}
		%>
	</div>

  <% }else {
	  %>
	  <div class="empty">
		<div class="empty-orders">
			<p>No orders found.</p>
		</div>
		
	</div>
	<%
  }  } else {
    	RequestDispatcher rd;
    	rd=request.getRequestDispatcher("login.jsp");
    	rd.forward(request,response);
    	
    } %>



</body>
</html>
