package com.vtech.constructor;

public class Android extends Mobile {
	
	private double androidVersion;
	
	public Android() {
		System.out.println("Android is created..");
	}
	public Android(String name) {
		super(name);
		
	}
	public Android (String name,String brand) {
		super(name,brand);
	}
	public Android(String name,String brand,double price ,double androidVersion) {
		super(name,brand);
		this.androidVersion=androidVersion;
		
	}
	public double getAndroidVersion() {
		return androidVersion;
	}
	public void setAndroidVersion(double androidVersion) {
		this.androidVersion = androidVersion;
	}
	public void dispalyAndroid() {
		super.displayMobile();
		System.out.println("Android Version:"+this.getAndroidVersion());
	}
}
