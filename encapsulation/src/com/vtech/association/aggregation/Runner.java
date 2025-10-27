package com.vtech.association.aggregation;

public class Runner {
	public static void main(String[] args) {
		Teacher t=new Teacher("Guru");
		Department d=new Department("CSE",t);
		d.display();
		
		Library library=new Library("Rich dad and Poor dad");
		library.showBook();
		
		Human h=new Human();
		h.startpump();

		
	}

}
