package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

import model.Player;

public class PlayerDAO {

    // =====================================
    // SAVE PLAYER
    // =====================================
    public boolean savePlayer(Player player) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String sql =
                    "INSERT INTO players(player_name,team_name,role) VALUES(?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, player.getPlayerName());
            ps.setString(2, player.getTeamName());
            ps.setString(3, player.getRole());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("PLAYER SAVE ERROR");
            e.printStackTrace();
        }
        return status;
    }

    // =====================================
    // VIEW ALL PLAYERS
    // =====================================
    public List<Player> getAllPlayers() {

        List<Player> playerList = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM players";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Player player = new Player();

                player.setPlayerId(
                        rs.getInt("player_id"));

                player.setPlayerName(
                        rs.getString("player_name"));

                player.setTeamName(
                        rs.getString("team_name"));

                player.setRole(
                        rs.getString("role"));

                playerList.add(player);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return playerList;
    }
}