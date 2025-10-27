package com.vtech.inheritence;

public class Bankloan {
	double loanAmount;
	double  interestRate;
	
	public Bankloan(double loanAmount,double interestRate) {
		this.loanAmount=loanAmount;
		this.interestRate=interestRate;
		
	}
	public void displayBankLoan() {
		System.out.println("Loan Amount:"+this.loanAmount);
		System.out.println("interestRate:"+this.interestRate);
		
	}

}
