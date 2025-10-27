package com.vtech.association.aggregation;

public class CarDriverTestRunner {
	public static void main(String[] args) {
	     Driver d = new Driver("pradeep");
	     Car c = new Car("Tesla Model X", d);
	     c.showCarDetails();
	 }
	}