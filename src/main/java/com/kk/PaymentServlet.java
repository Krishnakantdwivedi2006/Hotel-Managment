package com.kk;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/PaymentServlet")
public class PaymentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @SuppressWarnings("unchecked")
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession userSession = request.getSession(false);

        if (userSession == null || userSession.getAttribute("username") == null) {
            request.getRequestDispatcher("./login.jsp").forward(request, response);
            return;
        }

        String username = (String) userSession.getAttribute("username");
        String mobileStr = (String) userSession.getAttribute("mobile");

        // ✅ Validate and parse
        long mobile;
        int tableNo;
        BigDecimal grandTotal;
        try {
            mobile = Long.parseLong(mobileStr);
            tableNo = Integer.parseInt(request.getParameter("table"));
            grandTotal = new BigDecimal(request.getParameter("bill"));
        } catch (NumberFormatException | NullPointerException e) {
            request.setAttribute("error", "Invalid input. Please try again.");
            request.getRequestDispatcher("./payment.jsp").forward(request, response);
            return;
        }

        String paymentMethod = request.getParameter("paymentMethod");

        List<String> itemNames = (List<String>) userSession.getAttribute("itemsName");
        List<Integer> itemQty   = (List<Integer>) userSession.getAttribute("itemsQty");
        List<Integer> itemPrices = (List<Integer>) userSession.getAttribute("itemsPrice");
        List<Integer> productIds = (List<Integer>) userSession.getAttribute("itemsId");

        // ✅ Create Order
        Order order = new Order();
        order.setUsername(username);
        order.setMobile(mobile);
        order.setTotal(grandTotal);
        order.setTableNo(tableNo);
        order.setPaymentMethod(paymentMethod);

        // ✅ Create OrderItems
        List<OrderItem> items = new ArrayList<>();
        if (itemNames != null && itemQty != null && itemPrices != null && productIds != null) {
            for (int i = 0; i < itemNames.size(); i++) {
                OrderItem item = new OrderItem();
                item.setProductId(productIds.get(i));
                item.setName(itemNames.get(i));
                item.setPrice(itemPrices.get(i));
                item.setQuantity(itemQty.get(i));
                items.add(item);
            }
        }

        order.setItems(items);

        boolean orderPlaced = DAO.addOrder(order);

        if (orderPlaced) {
            
            userSession.removeAttribute("itemsName");
            userSession.removeAttribute("itemsQty");
            userSession.removeAttribute("itemsPrice");
            userSession.removeAttribute("itemsId");
            userSession.removeAttribute("cartItems");

            request.getRequestDispatcher("./feedback.jsp").forward(request, response);
        } else {
            request.setAttribute("error", "Failed to place order. Please try again.");
            request.getRequestDispatcher("./payment.jsp").forward(request, response);
        }
    }
}
