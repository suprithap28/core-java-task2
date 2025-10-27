package com.vtech.abstractclass.concreteclass;

public class Bank {
	    public Bank() {
	        System.out.println("Bank constructor called...");
	    }

	    public void welcome() {
	        System.out.println("Welcome to the Bank!");
	    }

	    public double rateOfInterest() {
	        return 0.0; // default rate, can be overridden
	    }
	}


