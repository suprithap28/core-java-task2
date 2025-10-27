package com.vtech.encapsulation;

public class Mobile {
	private String brand;
	private double price;
	
	public void setBrand(String brand) {
		if (!brand.equals("")) {
			this.brand=brand;
		}else {
			System.err.println("Invalid Brand Name");
		}
	}
	public void setPrice(double price) {
		if (price>0) {
			this.price=price;
		}else {
			System.err.println("Invalid Price");
		}
	}
	public String getBrand() {
		return this.brand;
		
	}
	public double getPrice() {
		return this.price;
	}
}

