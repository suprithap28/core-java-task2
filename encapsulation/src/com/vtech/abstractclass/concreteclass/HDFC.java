package com.vtech.abstractclass.concreteclass;

public class HDFC  extends Bank {
    public HDFC() {
        System.out.println("HDFC constructor called...");
    }

    @Override
    public double rateOfInterest() {
        return 7.5;
    }
}