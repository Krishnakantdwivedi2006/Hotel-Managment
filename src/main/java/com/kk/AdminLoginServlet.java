package com.kk;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/AdminLoginServlet")
public class AdminLoginServlet extends HttpServlet {
	
	private static final long serialVersionUID = 1L;
	
	@SuppressWarnings("unused")
	protected void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {
		HttpSession adminSession;
		RequestDispatcher rd;
        String adminName = request.getParameter("admin-name");
        String restroName = request.getParameter("restaurant-name");
        String adminId = request.getParameter("admin-id");
        String adminPassword = request.getParameter("admin-password");

        if (adminName.equals("krishna") && adminId.equals("krishna") && adminPassword.equals("kishan")) {
        	adminSession = request.getSession(false);
        	adminSession.setAttribute("adminId", adminId);
        	adminSession.setAttribute("adminPassword", adminPassword);
//        	rd = request.getRequestDispatcher("admin-page.jsp");
//            rd.forward(request, response);
        	response.sendRedirect("admin-page.jsp");
        	         	
        	} else {
        		request.setAttribute("admin-errorMessage", "* Invalid adminId or password");
                rd = request.getRequestDispatcher("login.jsp");
                rd.forward(request, response);
        	}
     }
}

