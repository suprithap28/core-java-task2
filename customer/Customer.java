//file:customer/Customer.java
package customer;

import bank.BankService;

class Customer{
	public static void main(String[]args){
		BankService hsbc=new BankService();
		hsbc.openAccount();
	}
}
