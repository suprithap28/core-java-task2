package com.vtech.association.aggregation;

public class Human {
     private Heart heart;
    
     public Human() {
    	 heart=new Heart();
     }
    	 
    	 public void startpump() {
    		 heart.pump();
	}

}

