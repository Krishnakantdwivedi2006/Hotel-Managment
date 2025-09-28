package com.kk;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/DeleteAccountServlet")
public class DeleteAccountServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
 
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession userSession = request.getSession(false);
		String username = null;
		String mobile_no = null;
		username = (String) userSession.getAttribute("username");
		mobile_no= (String) userSession.getAttribute("mobile");
		Long mobile = Long.parseLong(mobile_no);
		if ( username!=null && mobile !=null) {
			boolean deleted = DAO.deleteUser(username, mobile);
			if(deleted) {
				userSession.invalidate();
			response.sendRedirect("index.jsp");
			} else {
				request.setAttribute("error","* Incorect username or password.");
				RequestDispatcher rd = request.getRequestDispatcher("delete-user.jsp");
				rd.forward(request, response);
			}
		}
		
	}
}


