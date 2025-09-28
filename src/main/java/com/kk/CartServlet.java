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

        HttpSession session = request.getSession();

        int itemCount = Integer.parseInt(request.getParameter("itemCount"));
        List<Map<String, String>> cartItems = new ArrayList<>();

        for (int i = 0; i < itemCount; i++) {
            Map<String, String> item = new HashMap<>();
            item.put("id", request.getParameter("id_" + i));
            item.put("name", request.getParameter("name_" + i));
            item.put("price", request.getParameter("price_" + i));
            item.put("image", request.getParameter("image_" + i));
            item.put("qty", request.getParameter("quantity_" + i));
            cartItems.add(item);
        }

        session.setAttribute("cartItems", cartItems);

        RequestDispatcher rd = request.getRequestDispatcher("index.jsp");
        rd.include(request, response);
    }
}
