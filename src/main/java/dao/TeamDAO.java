package dao;

// Import SQL classes
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

// Import Collection classes
import java.util.ArrayList;
import java.util.List;

// Import Team model class
import model.Team;

// DAO = Data Access Object
// This class performs database operations for Team
public class TeamDAO {

    // ==========================================
    // SAVE TEAM INTO DATABASE
    // ==========================================
    public boolean saveTeam(Team team) {

        // Assume save operation failed initially
        boolean status = false;

        try {

            // Get database connection
        	Connection con = DBConnection.getConnection();

        	System.out.println("Connection Object = " + con);

        	if (con == null) {
        	    System.out.println("CONNECTION IS NULL");
        	    return false;
        	}

            // SQL query
            String sql =
                    "INSERT INTO teams(team_name,captain,home_city) VALUES(?,?,?)";

            // Create PreparedStatement object
            PreparedStatement ps = con.prepareStatement(sql);

            // Set values into placeholders
            ps.setString(1, team.getTeamName());
            ps.setString(2, team.getCaptain());
            ps.setString(3, team.getHomeCity());

            // Execute INSERT query
            int rows = ps.executeUpdate();

            // Check if record inserted successfully
            if (rows > 0) {
                status = true;
            }

            // Close resources
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    // ==========================================
    // GET ALL TEAMS
    // ==========================================
    public List<Team> getAllTeams() {

        // Create empty list
        List<Team> teamList = new ArrayList<>();

        try {

            // Get database connection
            Connection con = DBConnection.getConnection();

            // SQL query
            String sql = "SELECT * FROM teams";

            // Prepare query
            PreparedStatement ps = con.prepareStatement(sql);

            // Execute query
            ResultSet rs = ps.executeQuery();

            // Read each row from database
            while (rs.next()) {

                // Create Team object
                Team team = new Team();

                // Set values from database
                team.setTeamId(rs.getInt("team_id"));
                team.setTeamName(rs.getString("team_name"));
                team.setCaptain(rs.getString("captain"));
                team.setHomeCity(rs.getString("home_city"));

                // Add object to list
                teamList.add(team);
            }

            // Close resources
            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return teamList;
    }

    // ==========================================
    // DELETE TEAM
    // ==========================================
    public boolean deleteTeam(int teamId) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM teams WHERE team_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, teamId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    // ==========================================
    // GET TEAM BY ID
    // ==========================================
    public Team getTeamById(int teamId) {

        Team team = null;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM teams WHERE team_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, teamId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                team = new Team();

                team.setTeamId(rs.getInt("team_id"));
                team.setTeamName(rs.getString("team_name"));
                team.setCaptain(rs.getString("captain"));
                team.setHomeCity(rs.getString("home_city"));
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return team;
    }

    // ==========================================
    // UPDATE TEAM
    // ==========================================
    public boolean updateTeam(Team team) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String sql =
                    "UPDATE teams SET team_name=?, captain=?, home_city=? WHERE team_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, team.getTeamName());
            ps.setString(2, team.getCaptain());
            ps.setString(3, team.getHomeCity());
            ps.setInt(4, team.getTeamId());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
}