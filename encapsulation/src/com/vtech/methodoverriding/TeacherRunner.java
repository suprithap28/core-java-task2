package com.vtech.methodoverriding;

public class TeacherRunner {
	public static void main(String[]args) {
		Teacher teach=new Teacher();
		teach.teach();
		Teacher mteach=new MathTeacher();
		mteach.teach();
	}
}