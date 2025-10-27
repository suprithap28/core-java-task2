package com.vtech.encapsulation;

public class PenRunner {
    public static void main(String[] args) {
    	Pen mypen=new Pen();

        mypen.setBrand("some");
        mypen.setColor("Blue");
        mypen.setType("Ink");
        mypen.setPrice(27.5);
        mypen.setIsRefilled(true);

        System.out.println("Pen Details:");
        System.out.println("Brand: " + mypen.getBrand());
        System.out.println("Color: " + mypen.getColor());
        System.out.println("Type: " + mypen.getType());
        System.out.println("Price: " + mypen.getPrice());
        System.out.println("Is Refilled: " + (mypen.getIsRefilled()? "Yes" : "No"));
        
    }
}

