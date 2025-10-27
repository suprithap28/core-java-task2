package com.vtech.inheritence;

public class HomeLoan extends Bankloan {
	String siteLocation;
	 
	public HomeLoan( double loanAmount, double  interestRate, String sitLocation) {
		super(loanAmount,interestRate);
		this.siteLocation=siteLocation;
		
	}
	public void displayHomeLoan() {
		System.out.println("SiteLocation:"+this.siteLocation);
		
	}	
}
