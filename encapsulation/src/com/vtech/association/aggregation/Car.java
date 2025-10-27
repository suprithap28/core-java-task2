package com.vtech.association.aggregation;

public class Car {
 String model;
 Driver driver; 

 Car(String model, Driver driver) {
     this.model = model;
     this.driver = driver;
 }

 void showCarDetails() {
     System.out.println("Car model: " + model);
     driver.showDriver();
 }
}