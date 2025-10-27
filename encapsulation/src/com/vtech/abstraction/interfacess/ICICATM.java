package com.vtech.abstraction.interfacess;

public class ICICATM implements ATM {
    public void withdraw() {
        System.out.println("ICICI ATM withdraw");
    }
    public void deposit() {
        System.out.println("ICICI ATM deposit");
    }
    public void checkBalance() {
        System.out.println("ICICI ATM check balance");
    }
}
