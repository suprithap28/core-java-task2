package com.vtech.abstraction.interfacess;

public class HDFCATM implements ATM {
    public void withdraw() {
        System.out.println("HDFC ATM withdraw");
    }
    public void deposit() {
        System.out.println("HDFC ATM deposit");
    }
    public void checkBalance() {
        System.out.println("HDFC ATM check balance");
    }
}

