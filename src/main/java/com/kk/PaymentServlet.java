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
        String fullname = (String)userSession.getAttribute("fullname");
        String username = (String) userSession.getAttribute("username");
        String mobileStr = (String) userSession.getAttribute("mobile");

        // Validate and parse
        BigDecimal mobile;
        int tableNo;
        double grandTotal;
        try {
            mobile = new BigDecimal(mobileStr);
            tableNo = Integer.parseInt(request.getParameter("table"));
            grandTotal = Double.parseDouble(request.getParameter("bill"));
        } catch (NumberFormatException | NullPointerException e) {
            request.setAttribute("error", "Invalid input. Please try again.");
            request.getRequestDispatcher("./payment.jsp").forward(request, response);
            return;
        }

        String paymentMethod = request.getParameter("paymentMethod");

        // Fetch cart session data
        List<String> itemNames = (List<String>) userSession.getAttribute("itemsName");
        List<Integer> itemQty   = (List<Integer>) userSession.getAttribute("itemsQty");
        List<Integer> productIds = (List<Integer>) userSession.getAttribute("itemsId");
        List<Object> rawItemPrices = (List<Object>) userSession.getAttribute("itemsPrice");
        List<String> itemImages = (List<String>) userSession.getAttribute("itemsImage");
        List<BigDecimal> itemPrices = new ArrayList<>();

        if (rawItemPrices != null) {
            for (Object obj : rawItemPrices) {
                if (obj instanceof Double) {
                    itemPrices.add(BigDecimal.valueOf((Double) obj));
                } else if (obj instanceof Integer) {
                    itemPrices.add(BigDecimal.valueOf((Integer) obj));
                } else if (obj instanceof BigDecimal) {
                    itemPrices.add((BigDecimal) obj);
                } else {
                    itemPrices.add(BigDecimal.ZERO); 
                }
            }
        }

        // Create Order object
        Order order = new Order();
        order.setUsername(username);
        order.setCustomer_name(fullname);        
        order.setMobile(mobile);
        order.setTotal(grandTotal);
        order.setTableNo(tableNo);
        order.setPaymentMethod(paymentMethod);

        // Populate OrderItems
        List<OrderItem> items = new ArrayList<>();
        if (itemNames != null && itemQty != null && itemPrices != null && productIds != null) {
            for (int i = 0; i < itemNames.size(); i++) {
                OrderItem item = new OrderItem();
                item.setProductId(productIds.get(i));
                item.setName(itemNames.get(i));
                item.setPrice(itemPrices.get(i));  
                item.setQuantity(itemQty.get(i));
                item.setImage(itemImages.get(i));
                items.add(item);
            }
        }

        order.setItems(items);  
        // Place order
        boolean orderPlaced = DAO.addOrder(order);
        System.out.print(orderPlaced);
        if (orderPlaced) {
            // Clear cart session
            userSession.removeAttribute("itemsName");
            userSession.removeAttribute("itemsQty");
            userSession.removeAttribute("itemsPrice");
            userSession.removeAttribute("itemsId");
            userSession.removeAttribute("cartItems");
            userSession.removeAttribute("itemsImage");
            response.sendRedirect("feedback.jsp");
            //request.getRequestDispatcher("./feedback.jsp").forward(request, response);
            return;
        } else {
            request.setAttribute("error", "Failed to place order. Please try again.");
            request.getRequestDispatcher("./payment.jsp").forward(request, response);
        }
    }
}
