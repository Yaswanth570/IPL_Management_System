package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.PlayerDAO;
import model.Player;

@WebServlet("/addPlayer")
public class PlayerServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String playerName = request.getParameter("playerName");
        String teamName = request.getParameter("teamName");
        String role = request.getParameter("role");

        Player player = new Player();

        player.setPlayerName(playerName);
        player.setTeamName(teamName);
        player.setRole(role);

        PlayerDAO dao = new PlayerDAO();

        if(dao.savePlayer(player)) {
            response.sendRedirect("viewPlayers.jsp");
        } else {
            response.getWriter().println("Failed");
        }
    }
}