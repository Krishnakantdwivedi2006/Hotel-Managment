package com.kk;

public class User {

	private String fullname;
    private String password;
    private String username;
    private Long mobile;
	
	public void setFullname(String fullname) {
	   	 this.fullname = fullname;  
	   }
	    
	    
	    public void setMobile(Long mobile) {
	    	this.mobile = mobile ;
	    }
	    public void setUsername(String username) {
	    	this.username = username ;
	    }
	    public void setPassword(String password) {
	    	this.password = password ;
	    }
	    
	    
	    public String getFullname() {
	  	   return fullname;
	  }
	    
	     public String getUsername() {
	   	   return username;
	   }
	      public String getPassword() {
	   	   return password;
	   }
	      public Long getMobile() {
	    	  return mobile; 
	    }
	
}
