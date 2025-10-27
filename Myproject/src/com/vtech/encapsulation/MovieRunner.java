package com.vtech.encapsulation;

import java.util.Scanner;

public class MovieRunner {
	
	    public static void main(String[] args) {
	    	Scanner sc=new Scanner(System.in);
	    	System.out.println("Enter Movie name:");
	        String name=sc.nextLine();
	        System.out.println("Enter Seat number:");
	        int seatNumber=sc.nextInt();
	        System.out.println("Enter Theater name:");
	        sc.nextLine();
	        String theatreName=sc.nextLine();
	        System.out.println("Enter Ticket  price:");
	        Double ticketPrice=sc.nextDouble();
	        System.out.println("Enter how many actors are there:");
	        int actorCount=sc.nextInt();
	        String[]actors=new String[actorCount];
	        for(int i=0;i<actorCount;i++) {
	        	System.out.println("Enter"+(i+1)+"actor name:");
	        	String actorNames=sc.next();
	        		actors[i]=actorNames;
	        } 
	        
	        Movie ticket =new Movie();
	        ticket.setTicketPrice(ticketPrice);
	        ticket.setSeatNumber(seatNumber);
	        ticket.setTheatreName(theatreName);
	        ticket.setMovieName(name);
	        ticket.setActorNames(actors);
	     
	        
	        
	        System.out.println("Movie Ticket Details:");
	        System.out.println("Ticket Price: " + ticket.getTicketPrice());
	        System.out.println("Seat Number: " + ticket.getSeatNumber());
	        System.out.println("Theatre Name: " + ticket.getTheatreName());
	        System.out.println("Movie Name: " + ticket.getMovieName());
	        for(int i=0;i<ticket.getActorNames().length;i++) {
	        	System.out.println(ticket.getActorNames()[i]);
	        }
			

	        
	    }
	}


