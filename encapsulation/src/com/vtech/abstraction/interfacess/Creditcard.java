package com.vtech.abstraction.interfacess;

public class Creditcard implements Payment {

	@Override
	public void pay(double amount) {
		System.out.println("Paid INR"+amount+"using credit card..");

	}

}
