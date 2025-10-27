package com.vtech.abstraction.interfacess;

public class  Samsung implements CameraApp {
    public void click() {
        System.out.println("Samsung clicking photo");
    }
    public void record() {
        System.out.println("Samsung recording video");
    }
}

