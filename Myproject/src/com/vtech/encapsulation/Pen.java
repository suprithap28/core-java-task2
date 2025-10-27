package com.vtech.encapsulation;

public class Pen {
	    private String brand;
	    private String color;
	    private String type;  
	    private double price;
	    private boolean isRefilled;

	    public void setBrand(String brand) {
	        if (!brand.equals("")) {
	            this.brand = brand;
	        } else {
	            System.err.println("Invalid Brand Name");
	        }
	    }

	    public void setColor(String color) {
	        if (!color.equals("")) {
	            this.color = color;
	        } else {
	            System.err.println("Invalid color");
	        }
	    }

	    public void setType(String type) {
	        if (!type.equals("")) {
	            this.type = type;
	        } else {
	            System.err.println("Invalid Type");
	        }
	    }

	    public void setPrice(double price) {
	        if (price > 0) {
	            this.price = price;
	        } else {
	            System.err.println("Invalid Price");
	        }
	    }

	    public void setIsRefilled(boolean isRefilled) {
	        this.isRefilled = isRefilled;

	    }

	    public String getBrand() {
	        return this.brand;
	    }

	    public String getColor() {
	        return this.color;
	    }

	    public String getType() {
	        return this.type;
	    }

	    public double getPrice() {
	        return this.price;
	    }

	    public boolean getIsRefilled() {
	        return this.isRefilled;
	    }
	}



