package com.vtech.methodoverriding;

public class RBIBankRunner {
	    public static void main(String[] args) {
	        SBI sbi=new SBI();
	        HDFC hdfc=new HDFC();
	        System.out.println("SBI rate:"+sbi.getRateOfInterest());
	        System.out.println("HDFC rate:"+sbi.getRateOfInterest());
}
}