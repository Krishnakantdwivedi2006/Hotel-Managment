package com.kk;

import java.math.BigDecimal;

public class OrderItem {
    private int itemId ;
    private int orderId;
    private int productId;
    private String name, image;
    private BigDecimal price;
    private int quantity;

    // Getters & Setters
    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price ;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

	public void setImage(String image) {
		this.image =image;
		
	}

	public String getImage() {
	    return image;
	}
}
