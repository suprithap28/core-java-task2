package com.vtech.abstraction.interfacess;

public class cardPayment  implements PaymentGateway{
	@Override
	public  void processPayment(double amount){
		System.out.println("Processing card payment of INR:"+amount);
		
	}

}
