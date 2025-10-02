package com.kk;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/delete-item")
public class DeleteItems extends HttpServlet {
    
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		RequestDispatcher rd;
		int id = Integer.parseInt(request.getParameter("id"));
        boolean itemDeleted=  DAO.deleteItem(id);
        if (itemDeleted) {
        	request.setAttribute("Message", "Item deleted sucessfully ");
        	rd = request.getRequestDispatcher("list-items.jsp");
    		 rd.include(request, response);
            
        } else {
        	request.setAttribute("Message", "* Some Error found , unable to delete item.");
           	rd = request.getRequestDispatcher("list-items.jsp");
    		 rd.forward(request, response);
        }
		
    }

}

