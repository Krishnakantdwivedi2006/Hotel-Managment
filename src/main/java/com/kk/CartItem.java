package com.kk;

public class CartItem {
    private String id;
    private String name;
    private int price;
    private int qty;
    private String image;

    public CartItem(String id, String name, int price, int qty, String image) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.qty = qty;
        this.image = image;
    }

    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public int getPrice() { return price; }
    public int getQty() { return qty; }
    public String getImage() { return image; }
    public int getTotal() { return price * qty; }

    // Setters
    public void setQty(int qty) { this.qty = qty; }
}
