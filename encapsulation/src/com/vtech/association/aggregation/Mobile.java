package com.vtech.association.aggregation;

public class Mobile {
	    String brand;
	    Battery battery; 
	    Mobile(String brand, String capacity) {
	        this.brand = brand;
	        this.battery = new Battery(capacity);
	    }

	    void showMobileDetails() {
	        System.out.println("Mobile brand: " + brand);
	        battery.showBattery();
	    }
	}
