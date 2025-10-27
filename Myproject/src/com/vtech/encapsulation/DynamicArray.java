package com.vtech.encapsulation;

import java.util.Scanner;

public class DynamicArray {
	
	    public static void main(String[] args) {
	    	Scanner sc=new Scanner(System.in);
	    	System.out.println("Enter pen name:");
	        String name=sc.nextLine();
	        System.out.println("Enter brand number:");
	        String brand=sc.nextLine();
	        System.out.println("Enter color name:");
	        sc.nextLine();
	        String color=sc.nextLine();
	        System.out.println("Enter pen  price:");
	        Double Price=sc.nextDouble();
	        System.out.println("Enter how many pen are there:");
	        int penCount=sc.nextInt();
	        String[]pen=new String[penCount];
	        for(int i=0;i<penCount;i++) {
	        	System.out.println("Enter"+(i+1)+"pen name:");
	        	String penNames=sc.next();
	        		pen[i]=penNames;
	        } 
	        
	      
		

 }
}