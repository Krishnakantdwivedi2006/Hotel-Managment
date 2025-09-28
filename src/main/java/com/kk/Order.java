package com.kk;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;

public class Order {
    private int orderId;
    private int tableNo;
    private String username;
    private String paymentMethod;
    private long mobile;
    private Timestamp orderDate;
    private BigDecimal total;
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

    public long getMobile() {
        return mobile;
    }

    public Timestamp getOrderDate() {
        return orderDate;
    }

    public BigDecimal getTotal() {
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

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void setMobile(long mobile) {
        this.mobile = mobile;
    }

    public void setOrderDate(Timestamp orderDate) {
        this.orderDate = orderDate;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

    // Optional: formatted date method (if formatting is needed)
    public String getFormattedDate() {
        return (orderDate != null) ? orderDate.toString() : null;
    }
}
