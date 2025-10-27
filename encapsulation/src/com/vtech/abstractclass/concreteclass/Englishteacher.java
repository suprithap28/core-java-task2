package com.vtech.abstractclass.concreteclass;

public class Englishteacher extends Teacher {
	    public Englishteacher() {
	        System.out.println("EnglishTeacher constructor called...");
	    }

	    @Override
	    void teach() {
	        System.out.println("Teaches Grammar.");
	    }
	}


