package com.vtech.encapsulation;

public class Plant {
	    private String name;
	    private double height;
	    private boolean isVegetablePlant;
	    private String typeOfLeaves;
	    private String typesOfFlowers;

	    public void setName(String name) {
	        if (!name.equals("")) {
	            this.name = name;
	        } else {
	            System.err.println("Invalid plant name");
	        }
	    }

	    public void setHeight(double height) {
	        if (height > 0) {
	            this.height = height;
	        } else {
	            System.err.println("Invalid height");
	        }
	    }

	    public void setVegetablePlant(boolean isVegetablePlant) {
	        this.isVegetablePlant = isVegetablePlant;
	    }

	    public void setTypeOfLeaves(String typeOfLeaves) {
	        if (!typeOfLeaves.equals("")) {
	            this.typeOfLeaves = typeOfLeaves;
	        } else {
	            System.err.println("Invalid leaf type");
	        }
	    }

	    public void setTypesOfFlowers(String typesOfFlowers) {
	        if (!typesOfFlowers.equals("")) {
	            this.typesOfFlowers = typesOfFlowers;
	        } else {
	            System.err.println("Invalid flower type");
	        }
	    }

	    public String getName() {
	        return name;
	    }

	    public double getHeight() {
	        return height;
	    }

	    public boolean isVegetablePlant() {
	        return isVegetablePlant;
	    }

	    public String getTypeOfLeaves() {
	        return typeOfLeaves;
	    }

	    public String getTypesOfFlowers() {
	        return typesOfFlowers;
	    }
	}


