package com.vtech.methodoverriding;

public class VehicleRunner {
    public static void main(String[] args) {
        Vehicle v1 = new PetrolCar();
        v1.start();  
        
        Vehicle v2 = new ElectricCar();
        v2.start(); 
    }
}



