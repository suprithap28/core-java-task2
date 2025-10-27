package com.vtech.association.compostion;

public class Car {
	private  String Name;
	private Engine engine;
	private Driver driver;
	
	public Car(String Name,Engine engine, Driver driver) {
		this.Name=Name;
		this.driver=driver;
		this.engine=engine;
	}
    void showDetails() {
    	System.out.println("Car Name:"+Name);
    	System.out.println("Driver:"+ Name);
    	engine.display();
  
    }
    
}
