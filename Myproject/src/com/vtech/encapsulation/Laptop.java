package com.vtech.encapsulation;

public class Laptop {
	private String color; 
	private int size;
	
	public void setColor(String color) {
		if (!color.equals("")) {
			this.color=color;
		}else {
			System.err.println("Invalid color");
		}
	}
	public void setSize(int size) {
		if (size>0) {
			this.size=size;
		}else {
			System.err.println("Invalid size");
		}
	}
	public String getColor() {
		return this.color;
		
	}
	public int getSize() {
		return this.size;
	}
}


