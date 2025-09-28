<%@ page import="java.util.*" %>
<%
    // Get cart items from session
    HttpSession userSession= request.getSession(false);
    List<Map<String, String>> cartItems = (List<Map<String, String>>) userSession.getAttribute("cartItems");
    if (cartItems == null) {
        cartItems = new ArrayList<>();
    }

    int subTotal = 0;
    double grandTotal = 0;
    double cgst = 0;
    double sgst = 0;
    double s_Tax = 0;
%>

<html>
<head>
    <title>Cart</title>
    <link rel="icon" type="image/png" sizes="32x32" href="images/logo.png">
    <link rel="stylesheet" href="./css/userSideStyleSheet.css?v=2">
</head>
<body>

<jsp:include page="user-header.jsp">
    <jsp:param name="from" value="cart.jsp"/>
</jsp:include>

<%
if (!cartItems.isEmpty()) {
%>

<div class="cart-container">
    <div class="cart-haeder">
        <div class="cart-box">Product</div>
        <div class="cart-box">Name</div>
        <div class="cart-box">Price</div>
        <div class="cart-box">Quantity</div>
        <div class="cart-box">Total Price</div>
        <div class="cart-box">Remove</div>
    </div>

    <%
        for (Map<String, String> item : cartItems) {
            double price = Double.parseDouble(item.get("price"));
            int qty = Integer.parseInt(item.get("qty"));
            double total = price * qty;
           
            subTotal += total;
            cgst = (subTotal * 2.5) / 100;
            sgst = cgst;
            s_Tax = cgst + sgst;
            grandTotal = subTotal + s_Tax;
    %>
    <div class="cart-row">
        <div class="cart-box">
            <img src="<%= item.get("image") %>" 
                 alt="<%= item.get("name") %>" 
                 class="item-image-cart"/>
        </div>
        <div class="cart-box"><%= item.get("name") %></div>
        <div class="cart-box">Rs <%= item.get("price") %></div>
        <div class="cart-box"><%= qty %></div>
        <div class="cart-box">Rs <%= price * qty %></div>
        <div class="cart-box">
        
       <button type="button" class="remove-btn" data-id="<%= item.get("id") %>">Remove</button>


        </div>
    </div>
    <% } %>

    <div class="cart-row">
        <div class="cart-box">
            Sub Total:
            <br> CGST@2.5:
            <br> SGST@2.5:
            <br> S.Tax:
            <br> Grand Total:
        </div>
        <div class="cart-box" id="totals-box">
    Rs <span id="subTotal"><%= subTotal %></span>
    <br>Rs <span id="cgst"><%= cgst %></span>
    <br>Rs <span id="sgst"><%= sgst %></span>
    <br>Rs <span id="s_Tax"><%= s_Tax %></span>
    <br>Rs <span id="grandTotal"><%= grandTotal %></span>
</div>

    </div>

    <form action="PlaceOrderServlet" method="post" class="cart-form">
        <input type="hidden" name="items" value="<%= cartItems.size() %>">
        <input type="hidden" name="bill" value="<%= grandTotal %>">
        <a href="index.jsp" class="add-more-btn">Add More</a>
        <button type="submit" class="proceed-btn">Proceed</button>
    </form>
</div>

<%
} else {
%>

<div class="empty">
    <div class="empty-cart">
        <span>&#128722;</span>
        <p>Your cart is empty!</p>
        <p style="color: orange;">Fill your cart with exciting offers.</p>
    </div>
    <a href="index.jsp" class="add-more-btn">Add items</a>
</div>

<% } %>

<script src="js/cartHandler.js?v=2"></script>
</body>
</html>
