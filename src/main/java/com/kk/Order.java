package com.kk;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;

public class Order {
    private int orderId;
    private int tableNo;
    private String username;
    private String paymentMethod, customer_name;
    private BigDecimal mobile;
    private Timestamp orderDate;
    private double total;
    private List<OrderItem> items;

    // ---- Getters ----
    public int getOrderId() {
        return orderId;
    }

    public int getTableNo() {
        return tableNo;
    }

    public String getUsername() {
        return username;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public BigDecimal getMobile() {
        return mobile;
    }

    public Timestamp getOrderDate() {
        return orderDate;
    }

    public double getTotal() {
        return total;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public void setTableNo(int tableNo) {
        this.tableNo = tableNo;
    }
    
    public void setCustomer_name(String customer_name) {
    	this.customer_name = customer_name ;
    }
    
    public String getCustomer_name() {
    return customer_name ;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void setMobile(BigDecimal mobile) {
        this.mobile = mobile;
    }

    public void setOrderDate(Timestamp orderDate) {
        this.orderDate = orderDate;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

    public String getFormattedDate() {
        return (orderDate != null) ? orderDate.toString() : null;
    }

	
}
