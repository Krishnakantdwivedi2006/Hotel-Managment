<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="com.kk.DAO, com.kk.Order, com.kk.OrderItem, java.util.List"%>
<html>
<head>
<meta charset="UTF-8">
<title>Orders</title>
<link rel="icon" type="image/png" sizes="32x32" href="images/logo.png">
<link rel="stylesheet" href="css/userSideStyleSheet.css?v=1">
</head>
<body>
	<%
	HttpSession userSession = request.getSession(false);
	String username = null;
	String mobileStr = null;
	Long mobile = null;

	if (userSession != null) {
		username = (String) userSession.getAttribute("username");
		mobileStr = (String) userSession.getAttribute("mobile");
	}

	if (username != null && mobileStr != null && !mobileStr.trim().isEmpty()) {
		mobile = Long.parseLong(mobileStr);
	%>
	<jsp:include page="user-header.jsp">
		<jsp:param name="from" value="orders.jsp" />
	</jsp:include>

	<div class="order-container">
		<%
		List<Order> orders = DAO.getOrdersByUser(username, mobile);
		
		if (orders != null && !orders.isEmpty()) {
		%>
		<h2>Your Orders</h2>

		<%
		for (Order order : orders) {
		%>
		<div class="order-card">
			<div class="order-header">
				<span><b>Date : </b><span class="detail"> <%=order.getFormattedDate()%></span></span>
				<span><b>Table : </b><span class="detail"><%=order.getTableNo()%></span></span>
				 <span><b>Payment : </b> <span class="detail"><%=order.getPaymentMethod()%></span></span>
			</div>

			<div class="items-list">
				<%
				List<OrderItem> items = order.getItems();
				for (OrderItem oi : items) {
				%>
				<div class="item-box">
					<img src=<%=oi.getImage()%> alt="<%=oi.getName()%>">
					<div class="item-info">
						<p class="item-name"><%=oi.getName()%></p>
						<p class="item-qty">
							Qty:<%=oi.getQuantity()%></p>
					</div>
				</div>
				<%
				}
				%>
				<div class="order-footer">
					<span><b>Total Items:</b> <%=items.stream().mapToInt(OrderItem::getQuantity).sum()%></span>
				
				</div>

			</div>


		</div>
		<%
		}
		%>
	</div>

	<%
	} else {
	%>
	<div class="empty">
		<div class="empty-orders">
			<img class="empty-orders-logo"
				src="https://cdn-icons-png.flaticon.com/512/9374/9374391.png">
			<p>No orders found.</p>
			<p style="color: orange;">Place orders to get exciting offers.</p>
		</div>
		<a href="index.jsp" class="add-more-btn">Explore items</a>
	</div>
	<%
	}
	} else {
	RequestDispatcher rd = request.getRequestDispatcher("login.jsp");
	rd.forward(request, response);
	}
	%>
</body>
</html>
