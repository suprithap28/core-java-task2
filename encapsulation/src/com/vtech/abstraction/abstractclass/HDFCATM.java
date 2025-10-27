package com.vtech.abstraction.abstractclass;

public class HDFCATM  extends ATM {
		@Override
		void withdraw() {
			System.out.println("Withdrawing from HDFC ATM..");
		}
		@Override
		void checkbalance() {
			System.out.println("checking balance from HDFC ATM..");
	}
		@Override
		void deposit() {
			System.out.println("depositing from HDFC ATM..");
		}
	}

