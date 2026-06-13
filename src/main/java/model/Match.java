package model;

// Represents one match record from matches table
public class Match {

    // Unique match ID
    private int matchId;

    // First team name
    private String team1;

    // Second team name
    private String team2;

    // Match date
    private String matchDate;

    // Match venue
    private String venue;

    // Winning team
    private String winner;

    // Getter for matchId
    public int getMatchId() {
        return matchId;
    }

    // Setter for matchId
    public void setMatchId(int matchId) {
        this.matchId = matchId;
    }

    // Getter for team1
    public String getTeam1() {
        return team1;
    }

    // Setter for team1
    public void setTeam1(String team1) {
        this.team1 = team1;
    }

    // Getter for team2
    public String getTeam2() {
        return team2;
    }

    // Setter for team2
    public void setTeam2(String team2) {
        this.team2 = team2;
    }

    // Getter for matchDate
    public String getMatchDate() {
        return matchDate;
    }

    // Setter for matchDate
    public void setMatchDate(String matchDate) {
        this.matchDate = matchDate;
    }

    // Getter for venue
    public String getVenue() {
        return venue;
    }

    // Setter for venue
    public void setVenue(String venue) {
        this.venue = venue;
    }

    // Getter for winner
    public String getWinner() {
        return winner;
    }

    // Setter for winner
    public void setWinner(String winner) {
        this.winner = winner;
    }
}