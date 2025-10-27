package com.vtech.encapsulation;

public class Toothpaste {
	    private String color;
	    private String brand;
	    private double price;
	    private int size;
	    private boolean isMadeInIndia;

	    public void setColor(String color) {
	        if (!color.equals("")) {
	            this.color = color;
	        } else {
	            System.err.println("Invalid color");
	        }
	    }

	    public void setBrand(String brand) {
	        if (!brand.equals("")) {
	            this.brand = brand;
	        } else {
	            System.err.println("Invalid brand");
	        }
	    }

	    public void setPrice(double price) {
	        if (price > 0) {
	            this.price = price;
	        } else {
	            System.err.println("Invalid price");
	        }
	    }

	    public void setSize(int size) {
	        if (size > 0) {
	            this.size = size;
	        } else {
	            System.err.println("Invalid size");
	        }
	    }

	    public void setMadeInIndia(boolean isMadeInIndia) {
	        this.isMadeInIndia = isMadeInIndia;
	    }

	    public String getColor() {
	        return color;
	    }

	    public String getBrand() {
	        return brand;
	    }

	    public double getPrice() {
	        return price;
	    }

	    public int getSize() {
	        return size;
	    }

	    public boolean isMadeInIndia() {
	        return isMadeInIndia;
	    }
	}


