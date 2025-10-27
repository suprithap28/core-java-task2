package com.vtech.association.aggregation;

public class Company {
	    String companyName;
	    Employee employee; 

	    Company(String companyName, Employee employee) {
	        this.companyName = companyName;
	        this.employee = employee;
	    }

	    void showCompanyDetails() {
	        System.out.println("Company name: " + companyName);
	        employee.showEmployee();
	    }
	}