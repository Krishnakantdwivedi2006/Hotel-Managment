<%@ page import="java.util.*" %>
<%@ page import="java.text.DecimalFormat" %>
<%
    DecimalFormat df = new DecimalFormat("0.00");
    
    int itemCount = Integer.parseInt(request.getParameter("itemCount"));
    List<Map<String, String>> cartItems = new ArrayList<>();
    String[] itemNames = new String[itemCount];
    int [] itemQty = new int[itemCount];

    for (int i = 0; i < itemCount; i++) {
        Map<String, String> item = new HashMap<>();
        item.put("id", request.getParameter("id_" + i));
        item.put("name", request.getParameter("name_" + i));
        item.put("price", request.getParameter("price_" + i));
        item.put("image", request.getParameter("image_" + i));
        item.put("qty", request.getParameter("quantity_" + i));
        cartItems.add(item);
        itemNames[i] = request.getParameter("name_" + i);
        itemQty[i] =Integer.parseInt(request.getParameter("quantity_" + i));
        
    }

    float subTotal =0;
    float grandTotal=0;
    float cgst=0;
    float sgst=0;
    float s_Tax=0;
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
         subTotal = 0;
         for (Map<String, String> item : cartItems) {
        	 float price = Float.parseFloat(item.get("price"));
             int qty = Integer.parseInt(item.get("qty"));
             float total = price * qty;
             subTotal += total; 
            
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
    <% }
    cgst = (subTotal * 2.5f) / 100;
    sgst = cgst;
    s_Tax = cgst + sgst;
    grandTotal = subTotal + s_Tax;
    %>

    <div class="cart-row">
        <div class="cart-box">
            Sub Total:
            <br> CGST@2.5:
            <br> SGST@2.5:
            <br> S.Tax:
            <br> Grand Total:
        </div>
        <div class="cart-box" id="totals-box">
    Rs <span id="subTotal"><%= df.format(subTotal) %></span>
<br>Rs <span id="cgst"><%= df.format(cgst) %></span>
<br>Rs <span id="sgst"><%= df.format(sgst) %></span>
<br>Rs <span id="s_Tax"><%= df.format(s_Tax) %></span>
<br>Rs <span id="grandTotal"><%= df.format(grandTotal) %></span>

</div>

    </div>

    <form action="CartServlet" method="post" class="cart-form">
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
