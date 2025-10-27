package com.vtech.polymarphism;

public class CalculatorRunner {
	public static void main(String[]args) {
		calculator c=new calculator();
		System.out.println(c.add(5, 10));
		System.out.println(c.add(2.0, 3.1));
		System.out.println(c.add(1,2,3));
		
	}

}
