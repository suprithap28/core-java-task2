package com.vtech.encapsulation;

public class LaptopRunner {
	public static void main(String[]args) {
		Laptop l=new Laptop();
		l.setColor("");
		l.setSize(0);
		l.setColor("Blue");
		l.setSize(15);
		if(l.getColor()!=null &&l.getSize()!=0.0) {
			System.out.println("Laptop color:"+l.getColor());
			System.out.println("Laptop price:"+l.getSize());
		}
	}

}


