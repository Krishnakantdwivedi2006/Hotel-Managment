package com.kk;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/AddItemServlet")
public class AddItemServlet extends HttpServlet {
   
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        RequestDispatcher rd;
        String name = request.getParameter("name");
        String description = request.getParameter("description");
        String image = request.getParameter("image");

        double price = 0.0;
        try {
            price = Double.parseDouble(request.getParameter("price"));
        } catch (NumberFormatException e) {
            request.setAttribute("errorMessage", "* Please enter a valid price");
            rd = request.getRequestDispatcher("add-item.jsp");
            rd.forward(request, response);
            return; 
        }

        Item item = new Item();
        item.setName(name);
        item.setDescription(description);
        item.setPrice(price);
        item.setImage(image);

        if (DAO.addItem(item)) {
            request.setAttribute("Message", "Item added successfully");
            rd = request.getRequestDispatcher("add-item.jsp");
            rd.forward(request, response);
        } else {
            request.setAttribute("errorMessage", "* Failed to add item");
            rd = request.getRequestDispatcher("add-item.jsp");
            rd.forward(request, response);
        }
        
    }
}
