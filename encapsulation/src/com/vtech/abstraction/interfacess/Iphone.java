package com.vtech.abstraction.interfacess;

public class Iphone implements CameraApp {
    public void click() {
        System.out.println("iPhone clicking photo");
    }
    public void record() {
        System.out.println("iPhone recording video");
    }
} 
