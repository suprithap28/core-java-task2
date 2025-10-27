package com.vtech.encapsulation;


public class Sports {
    private String sportName;
    private int teamMembers;
    private String tournamentName;
    private double priceMoney;
    private String winner;
    private boolean isIndoor;

    public void setSportName(String sportName) {
        if (!sportName.equals("")) {
            this.sportName = sportName;
        } else {
            System.err.println("Invalid sport name");
        }
    }

    public void setTeamMembers(int teamMembers) {
        if (teamMembers > 0) {
            this.teamMembers = teamMembers;
        } else {
            System.err.println("Invalid team members");
        }
    }

    public void setTournamentName(String tournamentName) {
        if (!tournamentName.equals("")) {
            this.tournamentName = tournamentName;
        } else {
            System.err.println("Invalid tournament name");
        }
    }

    public void setPriceMoney(double priceMoney) {
        if (priceMoney > 0) {
            this.priceMoney = priceMoney;
        } else {
            System.err.println("Invalid prize money");
        }
    }

    public void setWinner(String winner) {
        if (!winner.equals("")) {
            this.winner = winner;
        } else {
            System.err.println("Invalid winner name");
        }
    }

    public void setIndoor(boolean isIndoor) {
        this.isIndoor = isIndoor;
    }

    public String getSportName() {
        return sportName;
    }

    public int getTeamMembers() {
        return teamMembers;
    }

    public String getTournamentName() {
        return tournamentName;
    }

    public double getPriceMoney() {
        return priceMoney;
    }

    public String getWinner() {
        return winner;
    }

    public boolean isIndoor() {
        return isIndoor;
    }
}

