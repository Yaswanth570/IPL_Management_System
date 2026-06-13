package model;

// Team class represents one team record from database
public class Team {

    // Stores unique team ID
    private int teamId;

    // Stores team name
    private String teamName;

    // Stores captain name
    private String captain;

    // Stores home city
    private String homeCity;

    // Getter for teamId
    public int getTeamId() {
        return teamId;
    }

    // Setter for teamId
    public void setTeamId(int teamId) {
        this.teamId = teamId;
    }

    // Getter for teamName
    public String getTeamName() {
        return teamName;
    }

    // Setter for teamName
    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    // Getter for captain
    public String getCaptain() {
        return captain;
    }

    // Setter for captain
    public void setCaptain(String captain) {
        this.captain = captain;
    }

    // Getter for homeCity
    public String getHomeCity() {
        return homeCity;
    }

    // Setter for homeCity
    public void setHomeCity(String homeCity) {
        this.homeCity = homeCity;
    }
}