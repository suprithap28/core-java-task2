package com.vtech.abstraction.abstractclass;

public class ATMRunner {
  public static void main(String[]args) {
	ATM sbiatm=new SBIATM();
	sbiatm.insertcard();
	sbiatm.withdraw();
	sbiatm.checkbalance();
	sbiatm.deposit();
	
	HDFCATM  hdfc=new HDFCATM();
	hdfc.insertcard();
	hdfc.withdraw();
	hdfc.checkbalance();
	hdfc.deposit();
	
}
}

