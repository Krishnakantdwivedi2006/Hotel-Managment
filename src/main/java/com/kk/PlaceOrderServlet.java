package com.kk;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/PlaceOrderServlet")
public class PlaceOrderServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @SuppressWarnings("unchecked")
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
                itemImages.add(item.get("imag"));
                itemQty.add(Integer.parseInt(item.get("qty")));
                itemPrices.add(Double.parseDouble(item.get("price")));
            }

            // save into session for PaymentServlet
            session.setAttribute("itemsId", itemIds);
            session.setAttribute("itemsName", itemNames);
            session.setAttribute("itemsQty", itemQty);
            session.setAttribute("itemsImage", itemImages);
            session.setAttribute("itemsPrice", itemPrices);
        }

        // forward to payment page
        RequestDispatcher rd = request.getRequestDispatcher("payment.jsp");
        rd.forward(request, response);
    } else {
    	RequestDispatcher rd = request.getRequestDispatcher("login.jsp");
        rd.forward(request, response);
    }
    }
}
