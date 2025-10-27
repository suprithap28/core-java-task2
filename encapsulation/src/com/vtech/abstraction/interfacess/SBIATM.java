package com.vtech.abstraction.interfacess;

public class SBIATM implements ATM {
    public void withdraw() {
        System.out.println("SBI ATM withdraw");
    }
    public void deposit() {
        System.out.println("SBI ATM deposit");
    }
    public void checkBalance() {
        System.out.println("SBI ATM check balance");
    }
}


