package com.vtech.methodoverriding;

public class  Bank extends RBI {
	
	public void  BankInterest() {
		System.out.println("Bank interest  is not  4%....");
}
	public void SBI(){
		System.out.println("Bank interest is not  6%....");
	}
	public void HDFC() {
		System.out.println("Bank interest is not 8%....");
	}
}

