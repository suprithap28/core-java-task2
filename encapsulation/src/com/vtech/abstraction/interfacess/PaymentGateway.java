package com.vtech.abstraction.interfacess;

public interface PaymentGateway { 
	
	void processPayment(double amount); 
		
	
	default void recipt(double amount) {
		log("generate recipt...");
		System.out.println("Thanks for shopping with us,total amount is :"+amount);
	}

	static boolean validatePaymentId(String id) {
		log("Validating  payment Id...");
		return id!=null && id.startsWith("PAY")&& id.length()>5;
		
		
	}
	private static void log(String msg) {
		System.out.println("[Payment log]"+msg);
	}
	}
  