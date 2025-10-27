package com.vtech.abstraction.interfacess;

public class upiPaymentGateway  implements PaymentGateway{
	@Override
	public  void processPayment(double amount){
		System.out.println("Processing upi payment of INR:"+amount);
		
	}

} 


