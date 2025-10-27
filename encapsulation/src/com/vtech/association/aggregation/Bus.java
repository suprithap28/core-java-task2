package com.vtech.association.aggregation;

public class Bus {
	    String model;
	    Engine engine; // Composition: Bus owns Engine

	    Bus(String model, String type) {
	        this.model = model;
	        this.engine = new Engine(type);
	    }

	    void showBusDetails() {
	        System.out.println("Bus model: " + model);
	        engine.showEngine();
	    }
	}




