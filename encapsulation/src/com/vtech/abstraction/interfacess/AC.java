package com.vtech.abstraction.interfacess;

 public class AC implements RemoteControl {
    public void powerOn() {
        System.out.println("AC powered ON");
    }
    public void powerOff() {
        System.out.println("AC powered OFF");
    }
}

