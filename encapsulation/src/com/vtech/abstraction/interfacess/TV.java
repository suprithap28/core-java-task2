package com.vtech.abstraction.interfacess;

public class TV implements RemoteControl {
    public void powerOn() {
        System.out.println("TV powered ON");
    }
    public void powerOff() {
        System.out.println("TV powered OFF");
    }
} 

