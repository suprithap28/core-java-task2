package com.vtech.abstractclass.concreteclass;

public class TeacherRunner {
	    public static void main(String[] args) {
	        Teacher math = new Mathteacher();
	        math.teach();

	        Teacher english = new Englishteacher();
	        english.teach();
	    }
	}

