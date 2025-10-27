package com.vtech.abstractclass.concreteclass;

public class SBI extends Bank {
	    public SBI() {
	        System.out.println("SBI constructor called...");
	    }

	    @Override
	    public double rateOfInterest() {
	        return 6.5;
	    }
	}



