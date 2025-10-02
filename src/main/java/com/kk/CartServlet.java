package com.kk;

import java.io.IOException;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/CartServlet")
public class CartServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
        throws ServletException, IOException {

    	HttpSession session = request.getSession(false);
        String username = null;
        String mobile_no = null;

        if (session != null) {
            username = (String) session.getAttribute("username");
            mobile_no = (String) session.getAttribute("mobile");
        }

        if (username != null && mobile_no != null) {

        // get cartItems from session
        @SuppressWarnings("unchecked")
		List<Map<String, String>> cartItems = (List<Map<String, String>>) session.getAttribute("cartItems");
          
        if (cartItems != null && !cartItems.isEmpty()) {
            List<Integer> itemIds = new ArrayList<>();
            List<String> itemNames = new ArrayList<>();
            List<String> itemImages = new ArrayList<>();
            List<Integer> itemQty = new ArrayList<>();
            List<Double> itemPrices = new ArrayList<>();

            for (Map<String, String> item : cartItems) {
                itemIds.add(Integer.parseInt(item.get("id")));
                itemNames.add(item.get("name"));
                itemImages.add(item.get("image"));
                itemQty.add(Integer.parseInt(item.get("qty")));
                itemPrices.add(Double.parseDouble(item.get("price")));
            }
            
            session.setAttribute("itemsId", itemIds);
            session.setAttribute("itemsName", itemNames);
            session.setAttribute("itemsQty", itemQty);
            session.setAttribute("itemsImage", itemImages);
            session.setAttribute("itemsPrice", itemPrices);
        }

        // forward to payment page
        RequestDispatcher rd = request.getRequestDispatcher("payment.jsp");
        rd.forward(request, response);
    }  else {
    	RequestDispatcher rd = request.getRequestDispatcher("login.jsp");
        rd.forward(request, response);
    }
    }
}
