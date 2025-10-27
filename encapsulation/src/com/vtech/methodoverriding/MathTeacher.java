package com.vtech.methodoverriding;

public class MathTeacher extends Teacher {
	@Override
	void teach() {
		System.out.println("Math teacher teaches algebra and arthmetic..");
	}

}
