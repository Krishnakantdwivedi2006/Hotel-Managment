package com.kk;
import java.sql.*;
import java.util.*;

public class DAO {

    private static final String URL = "jdbc:mysql://localhost:3306/stall";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    /* ---------- ITEMS ---------- */

    public static boolean addItem(Item item) {
        String sql = "INSERT INTO items (name, description, price, image) VALUES (?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, item.getName());
            ps.setString(2, item.getDescription());
            ps.setDouble(3, item.getPrice());
            ps.setString(4, item.getImage());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    public static List<Map<String, String>> getAllItems() {
        List<Map<String, String>> list = new ArrayList<>();
        String sql = "SELECT * FROM items ORDER BY item_id";
        try (Connection conn = getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Map<String, String> m = new HashMap<>();
                m.put("id", String.valueOf(rs.getInt("item_id")));
                m.put("name", rs.getString("name"));
                m.put("description", rs.getString("description"));
                m.put("price", String.valueOf(rs.getDouble("price")));
                m.put("image", rs.getString("image"));
                list.add(m);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public static boolean updateItem(Item item) {
        String sql = "UPDATE items SET name=?, description=?, price=?, image=? WHERE item_id=?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, item.getName());
            ps.setString(2, item.getDescription());
            ps.setDouble(3, item.getPrice());
            ps.setString(4, item.getImage());
            ps.setInt(5, item.getId());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
	
    public static boolean deleteItem(int itemId) {
        String sql = "DELETE FROM items WHERE item_id=?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, itemId);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* ---------- ORDERS ---------- */

    public static boolean addOrder(Order order) {
        String insertOrder = "INSERT INTO orders (username, mobile, total, table_no, payment_method) " +
                             "VALUES (?, ?, ?, ?, ?)";
        String insertItem  = "INSERT INTO order_items " +
                             "(order_id, item_id, item_name, item_price, item_image, quantity) " +
                             "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = getConnection()) {
            conn.setAutoCommit(false);

            try (PreparedStatement psOrder = conn.prepareStatement(insertOrder, Statement.RETURN_GENERATED_KEYS);
                 PreparedStatement psItem  = conn.prepareStatement(insertItem)) {

                // Insert into orders table
                psOrder.setString(1, order.getUsername());
                psOrder.setLong(2, order.getMobile());
                psOrder.setBigDecimal(3, order.getTotal());
                psOrder.setInt(4, order.getTableNo());
                psOrder.setString(5, order.getPaymentMethod());
                psOrder.executeUpdate();

                int orderId;
                try (ResultSet rs = psOrder.getGeneratedKeys()) {
                    if (rs.next()) {
                        orderId = rs.getInt(1);
                        System.out.println("Generated Order ID: " + orderId);
                    } else {
                        throw new SQLException("No generated key returned for order.");
                    }
                }

                // Insert all order items in batch
                for (OrderItem item : order.getItems()) {
                    psItem.setInt(1, orderId);
                    psItem.setInt(2, item.getProductId());
                    psItem.setString(3, item.getName());
                    psItem.setDouble(4, item.getPrice());
                    psItem.setString(5, item.getImage());
                    psItem.setInt(6, item.getQuantity());
                    psItem.addBatch();
                }

                psItem.executeBatch();
                conn.commit();
                return true;

            } catch (SQLException e) {
                conn.rollback();
                e.printStackTrace(); // Replace with logger in production
                return false;
            } finally {
                conn.setAutoCommit(true);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }



    public static List<Order> getOrdersByUser(String username, long mobile) {
        List<Order> orders = new ArrayList<>();
        String sql = "SELECT * FROM orders WHERE username=? AND mobile=? ORDER BY order_date DESC";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setLong(2, mobile);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Order o = new Order();
                    o.setOrderId(rs.getInt("order_id"));
                    o.setUsername(rs.getString("username"));
                    o.setMobile(rs.getLong("mobile"));
                    o.setOrderDate(rs.getTimestamp("order_date"));
                    o.setTotal(rs.getBigDecimal("total"));
                    o.setTableNo(rs.getInt("table_no"));
                    o.setPaymentMethod(rs.getString("payment_method"));
                    o.setItems(getItemsByOrderId(o.getOrderId(), conn));
                    System.out.print("order id" + o.getOrderId());
                    orders.add(o);
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return orders;
    }

    private static List<OrderItem> getItemsByOrderId(int orderId, Connection conn) throws SQLException {
        List<OrderItem> items = new ArrayList<>();
        String sql = "SELECT * FROM order_items WHERE order_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, orderId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    OrderItem i = new OrderItem();
                    i.setOrderId(rs.getInt("order_id"));
                    System.out.println(rs.getInt("order_id"));
                    i.setProductId(rs.getInt("item_id")); 
                    System.out.println(rs.getInt("item_id"));
                    i.setName(rs.getString("item_name"));
                    System.out.println(rs.getString("item_name"));
                    i.setPrice(rs.getDouble("item_price"));
                    System.out.println(rs.getDouble("item_price"));
                    i.setImage(rs.getString("item_image"));
                    System.out.println(rs.getString("item_image"));
                    i.setQuantity(rs.getInt("quantity"));
                    items.add(i);
                }
            }
        }
        
        return items;
    }

    /* ---------- USER MANAGEMENT ---------- */
    
	public static boolean setUser(User user) {
		String query = "INSERT INTO user_login (fullname, mobile, username, password) VALUES ( ?, ?, ?, ?)";
		try (Connection conn = getConnection();
			PreparedStatement ps = conn.prepareStatement(query)) {

			ps.setString(1, user.getFullname());
			ps.setLong(2, user.getMobile());
			ps.setString(3, user.getUsername());
			ps.setString(4, user.getPassword());
			return ps.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;
	}

	public static List<Map<String, String>> getUsers() {
		List<Map<String, String>> users = new ArrayList<>();
		String query = "SELECT fullname, username, mobile, password FROM user_login";

		try (Connection conn = getConnection();
				Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(query)) {

			while (rs.next()) {
				Map<String, String> user = new HashMap<>();
				user.put("mobile", String.valueOf(rs.getLong("mobile")));
				user.put("fullname", rs.getString("fullname"));
				user.put("username", rs.getString("username"));
				user.put("password", rs.getString("password"));
				users.add(user);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return users;

	}

	public static boolean deleteUser(String username, Long mobile) {
		String query = "DELETE FROM user_login WHERE username = ? AND mobile = ?";
		try (Connection conn = getConnection();
			PreparedStatement ps = conn.prepareStatement(query)) {
			ps.setString(1, username);
			ps.setLong(2, mobile);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

}
