package com.vtech.polymarphism;

public class BankDeposit {
	 void deposit(int amount) {
		 System.out.println( "Deposit:"+amount);
	 }
		 void deposit(int amount,long chequeno) {
			 System.out.println("Deposit:"+chequeno);
		 }
		 void deposit(int amount,String payment) {
			 System.out.println("Deposit:"+payment);
			 
		 }
		 
	 }
