package com.vtech.abstractclass.concreteclass;

public class Runner {
	    public static void main(String[] args) {
	        Bank sbi = new SBI();
	        sbi.welcome();
	        System.out.println("SBI Interest Rate: " + sbi.rateOfInterest() + "%");

	        Bank hdfc = new HDFC();
	        hdfc.welcome();
	        System.out.println("HDFC Interest Rate: " + hdfc.rateOfInterest() + "%");
	    }
	}



