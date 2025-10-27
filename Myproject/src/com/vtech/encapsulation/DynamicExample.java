package com.vtech.encapsulation;

import java.util.Scanner;

public class DynamicExample {
	public static  void main() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the array size?");
		int size =sc.nextInt();
		sc.nextLine();
		int[] names =new int[size];
		
		for(int i=0;i<names.length;i++) {
        	System.out.println("Enter"+(i+1)+"th name:");
        		names [i]=sc.nextInt();
		}
		System.out.println("=================Names============");
		for(int i=0;i<names.length ;i++) {
        	System.out.println(names[i]);
		
	}
 }
}


	
