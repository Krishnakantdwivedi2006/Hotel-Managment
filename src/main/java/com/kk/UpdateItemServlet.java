package com.kk;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/UpdateItemServlet")
public class UpdateItemServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		RequestDispatcher rd;
		int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String description = request.getParameter("description");
        double price = Double.parseDouble(request.getParameter("price"));
        String image = request.getParameter("image");
        
        Item item = new Item();
        item.setId(id);
        item.setName(name);
        item.setDescription(description);
        item.setPrice(price);
        item.setImage(image);
        
        if (DAO.updateItem(item)) {
        	request.setAttribute("Message", "Item updated sucessfully ");
        	rd = request.getRequestDispatcher("update-item.jsp");
        	rd.forward(request, response);
        } else {
        	request.setAttribute("errorMessage", "Enter valid Id ");
        	rd = request.getRequestDispatcher("update-item.jsp");
        	rd.forward(request, response);        }
	}

}


