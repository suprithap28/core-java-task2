package com.vtech.encapsulation;

public class PlantRunner {
	
	    public static void main(String[] args) {
	        Plant myPlant = new Plant();

	        myPlant.setName("Rose");
	        myPlant.setHeight(2.2);
	        myPlant.setVegetablePlant(false);
	        myPlant.setTypeOfLeaves("Broadleaf");
	        myPlant.setTypesOfFlowers("Red Roses");

	        System.out.println("Plant Details:");
	        System.out.println("Name: " + myPlant.getName());
	        System.out.println("Height: " + myPlant.getHeight() + " meters");
	        System.out.println("Is Vegetable Plant:" + (myPlant.isVegetablePlant() ? "Yes" : "No"));
	        System.out.println("Type of Leaves: " + myPlant.getTypeOfLeaves());
	        System.out.println("Types of Flowers: " + myPlant.getTypesOfFlowers());
	    }
	}




























































