package com.vtech.methodoverriding;

public class ElectricCar extends Vehicle {
    @Override
    void start(){
        System.out.println("Electric car starts with a remote.");
    }
}

