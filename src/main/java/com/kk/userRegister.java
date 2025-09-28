package com.kk;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/userRegister")
public class userRegister extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        RequestDispatcher rd;

        HttpSession userSession = request.getSession();

        String fullname = request.getParameter("fullname");
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String mobileStr = request.getParameter("mobile");

        long mobile = Long.parseLong(mobileStr);

        User user = new User();
        user.setFullname(fullname);
        user.setUsername(username);
        user.setPassword(password);
        user.setMobile(mobile);

        boolean userSet = DAO.setUser(user);

        if (userSet) {
            // ✅ Make session same as login
            userSession.setAttribute("fullname", fullname);
            userSession.setAttribute("username", username);
            userSession.setAttribute("mobile", mobileStr);

            rd = request.getRequestDispatcher("index.jsp");
            rd.forward(request, response);
        } else {
            request.setAttribute("errorMessage", "* User already exists.");
            rd = request.getRequestDispatcher("register.jsp");
            rd.forward(request, response);
        }
    }
}
