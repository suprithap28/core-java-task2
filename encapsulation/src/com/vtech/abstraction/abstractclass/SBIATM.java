package com.vtech.abstraction.abstractclass;

public class SBIATM extends ATM {
	@Override
	void withdraw() {
		System.out.println("Withdrawing from SBI ATM..");
	}
	@Override
	void checkbalance() {
		System.out.println("checking balance from SBI ATM..");
}
	@Override
	void deposit() {
		System.out.println("depositing from SBI ATM..");
	}
}

