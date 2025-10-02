<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="javax.servlet.http.HttpSession"%>
<html>
<head>
<title>Payment</title>
<link rel="icon" type="image/png" sizes="32x32" href="images/logo.png">
<link rel="stylesheet" href="./css/userSideStyleSheet.css?v=2">
</head>
<body>

	<%
	HttpSession userSession = request.getSession(false);
	String username = null;
	String mobile = null;

	if (userSession != null) {
		username = (String) userSession.getAttribute("username");
		mobile = (String) userSession.getAttribute("mobile");
	}

	String grandTotal = request.getParameter("bill");
	if (grandTotal == null) {
		grandTotal = (String) userSession.getAttribute("grandTotal");
	}
	%>

	<%
	if (username != null && mobile != null && grandTotal != null) {
	%>
	<jsp:include page="user-header.jsp">
		<jsp:param name="from" value="payment.jsp" />
	</jsp:include>

	<div class="payment-container">
		<form action="PaymentServlet" method="post">
			<div class="cart-box" align="center">
			<% 
        String error = (String) request.getAttribute("error");
        if (error != null) {
    	%>
        <p  style="color:red;"><%= error %></p>
        
    	<%
        }        
    	%>
				<label>Grand Total: </label> Rs
				<%=grandTotal%>
			</div>

			<label for="table">Enter Table number: </label> <input type="number"
				id="table" name="table" placeholder="Enter your Table number"
				required><br>

			<div class="payment-option">
				<p class="payment-mode">Choose Payment Method</p>

				<label class="payment-options"> <input type="radio"
					name="paymentMethod" value="cash" required> Pay Cash
				</label> <label class="payment-options"> <input type="radio"
					name="paymentMethod" value="card" required> Pay by Card
				</label> <label class="payment-options"> <input type="radio"
					name="paymentMethod" value="upi" required> Pay via UPI
				</label> <label class="payment-options"> <input type="radio"
					name="paymentMethod" value="netbanking" required> Net
					Banking
				</label>

				<p class="payment-alert">*(Your bill will be processed according
					to the selected payment method)</p>
			</div>


			<input type="hidden" name="bill" value="<%=grandTotal%>">

			<button class="proceed-btn" type="submit">Confirm order</button>
		</form>
	</div>
	<%
	} else {
	RequestDispatcher rd = request.getRequestDispatcher("index.jsp");
	rd.forward(request, response);
	}
	%>

</body>
</html>
