package com.vtech.encapsulation;

public class SportsRunner {
	
	    public static void main(String[] args) {
	        Sports mySport = new Sports();

	        mySport.setSportName("Football");
	        mySport.setTeamMembers(11);
	        mySport.setTournamentName("Champions League");
	        mySport.setPriceMoney(1000000.00);
	        mySport.setWinner("Real Madrid");
	        mySport.setIndoor(false);

	        System.out.println("Sports Details:");
	        System.out.println("Sport Name: " + mySport.getSportName());
	        System.out.println("Team Members: " + mySport.getTeamMembers());
	        System.out.println("Tournament Name: " + mySport.getTournamentName());
	        System.out.println("Prize Money: " + mySport.getPriceMoney());
	        System.out.println("Winner: " + mySport.getWinner());
	        System.out.println("Is Indoor Sport: " + (mySport.isIndoor() ? "Yes" : "No"));
	    }
	}


