package com.vtech.association.aggregation;

public class CampanyTestRunner {
	public static void main(String[] args) {
		 Employee e = new Employee("Alice");
	        Company comp = new Company("TechCorp", e);
	        comp.showCompanyDetails();
	}

}
