
package com.kk;
import javax.servlet.http.*;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.*;
import java.io.*;
import java.util.*;
import org.json.JSONObject;

@WebServlet("/CartSyncServlet")
public class CartSyncServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession();

        StringBuilder sb = new StringBuilder();
        try(BufferedReader reader = request.getReader()) {
            String line;
            while((line = reader.readLine()) != null) sb.append(line);
        }

        String jsonData = sb.toString();
        JSONObject cartJson = new JSONObject(jsonData);

        List<Map<String, String>> cartItems = new ArrayList<>();
        for(String id : cartJson.keySet()) {
            JSONObject obj = cartJson.getJSONObject(id);
            Map<String, String> item = new HashMap<>();
            item.put("id", obj.getString("id"));
            item.put("name", obj.getString("name"));
            item.put("price", obj.getString("price"));
            item.put("image", obj.getString("image"));
            item.put("qty", String.valueOf(obj.getInt("quantity")));
            cartItems.add(item);
        }
       

        session.setAttribute("cartItems", cartItems);

        response.setContentType("application/json");
        response.getWriter().write("{\"status\":\"success\"}");
        RequestDispatcher rd =request.getRequestDispatcher("cart.jsp");
        	try {
				rd.forward(request, response);
			} catch (ServletException e) {
				e.printStackTrace();
			} catch (IOException e) {
				e.printStackTrace();
			}
    }
}

