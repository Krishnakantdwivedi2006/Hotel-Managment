<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<link rel="icon" type="image/png" sizes="32x32" href="images/logo.png">
<link rel="stylesheet" href="./css/header.css">
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">

<nav id="navbar" class="navbar">
<%
    String from = request.getParameter("from");
    if (from == null) {
        from = ""; 
    }
%>
    <div>
    <%
        if ("index.jsp".equals(from)) {
    %>
        <button class="menu-btn" id="menu-btn">
            <span></span><span></span><span></span>
        </button>
    <%
        } else if ("cart.jsp".equals(from)) {
    %>
        <button onclick="window.location.href='index.jsp'" class="back-btn">
            <i class="fas fa-arrow-left"></i>
        </button>
    <%
        } else {
        	%>
        	<button onclick="window.history.back()" class="back-btn">
            <i class="fas fa-arrow-left"></i>
        </button>
        <%
        }
    %>
    </div>

    <div class="nav-center">
        <h3>KHANA KHAJANA</h3>
        <%
            if ("index.jsp".equals(from)) {
                HttpSession sessionHeader = request.getSession(false);
                String name = (sessionHeader != null) ? (String) sessionHeader.getAttribute("fullname") : null;

                if (name == null) {
        %>
            <p class="user-name">Hello User !</p>
        <%
                } else {
        %>
            <p class="user-name">Namaste <%= name %> 🙏</p>
        <%
                }
            }
        %>
    </div>
   
<form action="cart.jsp" style="display:inline;">
    <button type="submit" id="cartBtn" class="cart-button">
        <i class="fas fa-shopping-cart"></i>
        <span class="cart-count" id="cart-count">0</span>
    </button>
</form>


    <div class="menu" id="menu">
        <button onclick="window.location.href='user-details.jsp?from=details'" class="btn <%= "details".equals(from) ? "active" : "" %>">DETAILS</button>
        <button class="btn">PRIVACY</button>
        <button onclick="window.location.href='login.jsp?from=login'" class="btn <%= "login".equals(from) ? "active" : "" %>">LOGIN</button>
        <button onclick="window.location.href='register.jsp?from=register'" class="btn <%= "register".equals(from) ? "active" : "" %>">REGISTER</button>
        <button onclick="window.location.href='orders.jsp?from=orders'" class="btn <%= "orders".equals(from) ? "active" : "" %>">ORDERS</button>
        <button onclick="window.location.href='settings.jsp?from=settings'" class="btn <%= "settings".equals(from) ? "active" : "" %>">SETTING</button>
        <button onclick="window.location.href='delete-user.jsp?from=delete'" class="btn <%= "delete".equals(from) ? "active" : "" %>">DELETE ACCOUNT</button>
        <button class="btn">HELP</button>
        <button class="btn">CONTACT US</button>
        <button class="btn" id="logoutBtn">LOGOUT</button>
    </div>
</nav>
