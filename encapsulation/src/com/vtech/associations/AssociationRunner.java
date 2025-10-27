package com.vtech.associations;

public class AssociationRunner {
	public static void main(String[] args) {
		Student s=new Student("Guru");
	    Teacher t=new Teacher("Shishya");
		Department d =new Department("CSE");
		
		System.out.println(s.name+"belongs to"+d.name);
		System.out.println(t.name+"belongs to"+s.name);
		
	
		
		
	}

}
