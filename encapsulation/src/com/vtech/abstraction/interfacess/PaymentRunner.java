package com.vtech.abstraction.interfacess;

public class PaymentRunner {
	public static void main(String[]args) {
		Payment creaditcardpayment=new Creditcard();
		creaditcardpayment.pay(10000);
		
		Payment upipayment=new UpiPayment();
		upipayment.pay(7989);
		
	}

}
