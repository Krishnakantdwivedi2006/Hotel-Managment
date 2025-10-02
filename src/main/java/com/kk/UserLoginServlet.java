package com.kk;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/UserLoginServlet")
public class UserLoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        RequestDispatcher dispatcher;

        HttpSession userSession = request.getSession();

        String mobile = request.getParameter("mobile");
        String username = request.getParameter("username");
        String password = request.getParameter("user_password");
        String fullname = null;

        boolean loginSuccess = false;

        try {
            List<Map<String, String>> users = DAO.getUsers();

            for (Map<String, String> user : users) {
                if (mobile.equals(user.get("mobile")) &&
                    username.equals(user.get("username")) &&
                    password.equals(user.get("password"))) {
                	
                    fullname = user.get("fullname");
                    userSession.setAttribute("fullname", fullname);
                    userSession.setAttribute("username", username);
                    userSession.setAttribute("mobile", mobile);

                    loginSuccess = true;
                    break; 
                }
            }

            if (loginSuccess) {
                response.sendRedirect("index.jsp");
                return;
            } else {
                request.setAttribute("errorMessage", "* Invalid username or password");
                dispatcher = request.getRequestDispatcher("login.jsp");
                dispatcher.forward(request, response);
            }            

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Something went wrong. Please try again.");
            dispatcher = request.getRequestDispatcher("login.jsp");
            dispatcher.forward(request, response);
        }
    }
}
