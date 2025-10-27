package com.vtech.encapsulation;

public class Reverse {
	public static void main(String[]args) {
		String name="Vtech";
		char[]charArray=name.toCharArray();
		String revName="";
		for (int i=charArray.length-1;i>=0;i--) {
			revName=revName+charArray[i];
		}
		System.out.println(revName);
		}
		
	}


