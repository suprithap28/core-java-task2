package com.vtech.abstractclass.concreteclass;

public class Mathteacher extends Teacher {
    public Mathteacher() {
        System.out.println("MathTeacher constructor called...");
    }

    @Override
    void teach() {
        System.out.println("Teaches Algebra & Calculus.");
    }
}