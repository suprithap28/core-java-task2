package com.vtech.encapsulation;

public class Movie {
	    private double ticketPrice;
	    private int seatNumber;
	    private String theatreName;
	    private String movieName;
	    private String[] actorNames;

	    public void setTicketPrice(double ticketPrice) {
	        if (ticketPrice > 0) {
	            this.ticketPrice = ticketPrice;
	        } else {
	            System.err.println("Invalid ticket price");
	        }
	    }

	    public void setSeatNumber(int seatNumber) {
	        if (seatNumber > 0) {
	            this.seatNumber = seatNumber;
	        } else {
	            System.err.println("Invalid seat number");
	        }
	    }

	    public void setTheatreName(String theatreName) {
	        if (!theatreName.equals("")) {
	            this.theatreName = theatreName;
	        } else {
	            System.err.println("Invalid theatre name");
	        }
	    }

	    public void setMovieName(String movieName) {
	        if (!movieName.equals("")) {
	            this.movieName = movieName;
	        } else {
	            System.err.println("Invalid movie name");
	        }
	    }

	    public void setActorNames(String[] actorNames) {
	        if (actorNames != null && actorNames.length > 0) {
	            this.actorNames = actorNames;
	        } else {
	            System.err.println("Invalid actor list");
	        }
	    }

	    public double getTicketPrice() {
	        return ticketPrice;
	    }

	    public int getSeatNumber() {
	        return seatNumber;
	    }

	    public String getTheatreName() {
	        return theatreName;
	    }

	    public String getMovieName() {
	        return movieName;
	    }

	    public String[] getActorNames() {
	        return actorNames;
	    }
	}


