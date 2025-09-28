package com.kk;

public class Item {
    private int id;
    private String name, image, description;
    private double price;
    
    // Getters and Setters
       
    public void setId(int id) {
    	this.id = id;
    }
    public void setName(String name) {
    	 this.name = name;  
    }
    
    public void setDescription(String desc) {
    	this.description = desc;
    }
    public void setPrice(double price) {
    	this.price = price ;
    }
    
    public void setImage(String image) {
    	this.image = image;
    }
    
    
    public int getId() {
    	return id;   
    }
    public String getName() {
    	   return name;
    }
    
    public String getDescription() {
    	 return description;  
    }
    public double getPrice() {
    	  return price; 
    }
    
    public String getImage() {
    	return image;   
    }
}
