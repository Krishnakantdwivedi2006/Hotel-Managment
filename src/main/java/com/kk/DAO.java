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
		try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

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
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	public static boolean updateItem(Item item) {
		String sql = "UPDATE items SET name=?, description=?, price=?, image=? WHERE item_id=?";
		try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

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
		String sql = "DELETE FROM items WHERE  item_id=?";
		try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, itemId);
			return ps.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	/* ---------- ORDERS ---------- */

	public static boolean addOrder(Order order) {
		String insertOrderSQL = "INSERT INTO orders (username, customer_name, mobile, total, table_no, payment_method) "
				+ "VALUES (?, ?, ?, ?, ?, ?)";
		String insertItemSQL = "INSERT INTO order_items (order_id, item_id, item_name, quantity, price, image) " + "VALUES (?, ?, ?, ?, ?, ?)";

		try (Connection conn = getConnection()) {
			conn.setAutoCommit(false); 

			try (PreparedStatement psOrder = conn.prepareStatement(insertOrderSQL, Statement.RETURN_GENERATED_KEYS);
					PreparedStatement psItem = conn.prepareStatement(insertItemSQL)) {

				// Insert into orders table
				psOrder.setString(1, order.getUsername());
				psOrder.setString(2, order.getCustomer_name());
				psOrder.setLong(3, order.getMobile().longValue());
				psOrder.setDouble(4, order.getTotal());
				psOrder.setInt(5, order.getTableNo());
				psOrder.setString(6, order.getPaymentMethod());
				System.out.println("Step 1: Reached DAO.addOrder");
				psOrder.executeUpdate();
				System.out.println("Step 2: Order inserted");

				// Insert order items in batch
			
				int generatedOrderId = -1;
				try (ResultSet rs = psOrder.getGeneratedKeys()) {
				    if (rs.next()) {
				        generatedOrderId = rs.getInt(1);
				       // System.out.println("Generated order_id: " + generatedOrderId);
				    } else {
				        System.out.println("No generated key returned!");
				        return false;
				    }
				}

				for (OrderItem item : order.getItems()) {
				    psItem.setInt(1, generatedOrderId);
				    psItem.setInt(2, item.getProductId());
				    psItem.setString(3, item.getName());
				    psItem.setInt(4, item.getQuantity());
				    psItem.setBigDecimal(5, item.getPrice());
				    psItem.setString(6, item.getImage());
				    psItem.addBatch();
				}

				psItem.executeBatch();

				conn.commit();
				return true;

			} catch (SQLException e) {
				conn.rollback();
				e.printStackTrace();
				return false;
			} finally {
				conn.setAutoCommit(true);
			}

		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	// Get all orders
	
		public static List<Order> getAllOrder() {
			List<Order> orders = new ArrayList<>();
			String sql = "SELECT * FROM orders ORDER BY order_date DESC";

			try (Connection conn = getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {

				try (ResultSet rs = ps.executeQuery()) {
					while (rs.next()) {
						Order order = new Order();
						order.setOrderId(rs.getInt("order_id"));
						order.setUsername(rs.getString("username"));
						order.setCustomer_name(rs.getString("customer_name"));
						order.setMobile(rs.getBigDecimal("mobile"));
						order.setTotal(rs.getDouble("total"));
						order.setTableNo(rs.getInt("table_no"));
						order.setPaymentMethod(rs.getString("payment_method"));
						order.setOrderDate(rs.getTimestamp("order_date"));
						order.setItems(getItemsByOrderId(order.getOrderId(), conn));
						orders.add(order);
					}
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}

			return orders;
		}
		
	
	// Get orders by username
		
	public static List<Order> getOrdersByUser(String username, long mobile) {
		List<Order> orders = new ArrayList<>();
		String sql = "SELECT * FROM orders WHERE username = ? AND mobile = ? ORDER BY order_date DESC";

		try (Connection conn = getConnection();
			PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setString(1, username);
			ps.setLong(2, mobile);

			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					Order order = new Order();
					order.setOrderId(rs.getInt("order_id"));
					order.setUsername(rs.getString("username"));
					order.setCustomer_name(rs.getString("customer_name"));
					order.setMobile(rs.getBigDecimal("mobile"));
					order.setTotal(rs.getDouble("total"));
					order.setTableNo(rs.getInt("table_no"));
					order.setPaymentMethod(rs.getString("payment_method"));
					order.setOrderDate(rs.getTimestamp("order_date"));
					order.setItems(getItemsByOrderId(order.getOrderId(), conn));
					orders.add(order);
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return orders;
	}
	
	private static List<OrderItem> getItemsByOrderId(int orderId, Connection conn) throws SQLException {
	    List<OrderItem> items = new ArrayList<>();
	    String sql = "SELECT order_item_id, order_id, item_id, item_name, quantity, price, image "
	               + "FROM order_items "
	               + "WHERE order_id = ?";

	    try (PreparedStatement ps = conn.prepareStatement(sql)) {
	        ps.setInt(1, orderId);
	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                OrderItem oi = new OrderItem();
	                //oi.setOrderItemId(rs.getInt("order_item_id"));
	                oi.setOrderId(rs.getInt("order_id"));
	                oi.setProductId(rs.getInt("item_id"));
	                oi.setName(rs.getString("item_name"));
	                oi.setQuantity(rs.getInt("quantity"));
	                oi.setPrice(rs.getBigDecimal("price"));
	                oi.setImage(rs.getString("image"));
	                items.add(oi);
	            }
	        }
	    }

	    return items;
	}


	/* ---------- USER MANAGEMENT ---------- */

	public static boolean setUser(User user) {
		String query = "INSERT INTO user_login (fullname, mobile, username, password) VALUES ( ?, ?, ?, ?)";
		try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {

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
		try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {
			ps.setString(1, username);
			ps.setLong(2, mobile);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

}
