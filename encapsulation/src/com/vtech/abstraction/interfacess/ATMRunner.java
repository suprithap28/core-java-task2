package com.vtech.abstraction.interfacess;

public class ATMRunner {
	public static void main(String[]args) {
	ATM atm= new SBIATM();
    atm.withdraw();
    atm.deposit();
    atm.checkBalance();
    }
}
 