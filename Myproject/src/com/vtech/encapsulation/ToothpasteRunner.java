package com.vtech.encapsulation;

	public class ToothpasteRunner {
	    public static void main(String[] args) {
	        Toothpaste paste = new Toothpaste();
	        

	        paste.setColor("White");
	        paste.setColor("");
	        paste.setBrand("Colgate");
	        paste.setPrice(90.50);
	        paste.setSize(120);
	        paste.setMadeInIndia(true);

	        System.out.println("Toothpaste Details:");
	        System.out.println("Color: " + paste.getColor());
	        System.out.println("Brand: " + paste.getBrand());
	        System.out.println("Price: " + paste.getPrice());
	        System.out.println("Size: " + paste.getSize() + "g");
	        System.out.println("Made in India: " + (paste.isMadeInIndia() ? "Yes" : "No"));
	    }
	}


