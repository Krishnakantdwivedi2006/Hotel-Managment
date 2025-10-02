package com.kk;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/LogoutServlet")
public class LogoutServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
  

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    HttpSession userSession = request.getSession(false);

	    if (userSession != null) {
	    	userSession.invalidate();
	    	 
	     }
	    
	    response.setStatus(HttpServletResponse.SC_OK);
	   
	    }

	
	 protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
   HttpSession adminSession = request.getSession(false);
	
	    if (adminSession != null) {
	        adminSession.invalidate();
	       }
	    response.sendRedirect("login.jsp");
	} 

	}

