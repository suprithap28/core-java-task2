package com.vtech.abstraction.interfacess;

public class PaymentGatewayRunner {
	public static void main(String[] args) {
		upiPaymentGateway upi=new upiPaymentGateway();
		upi.processPayment(500);
		upi.recipt(900);
		
		cardPayment card=new cardPayment();
		card.processPayment(9789);
		card.recipt(8970);
		System.out.println("Is valid ID?"+PaymentGateway.validatePaymentId("PAY1234"));
		
		
	}

}