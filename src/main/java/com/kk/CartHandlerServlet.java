package com.kk;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/CartHandlerServlet")
public class CartHandlerServlet extends HttpServlet {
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

