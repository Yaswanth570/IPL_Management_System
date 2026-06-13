package controller;

import java.io.IOException;

import dao.TeamDAO;
import model.Team;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/addTeam")
public class TeamServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String teamName = request.getParameter("teamName");
        String captain = request.getParameter("captain");
        String homeCity = request.getParameter("homeCity");

        Team team = new Team();

        team.setTeamName(teamName);
        team.setCaptain(captain);
        team.setHomeCity(homeCity);

        TeamDAO dao = new TeamDAO();

        boolean status = dao.saveTeam(team);

        if(status) {
            response.sendRedirect("viewTeams.jsp");
        } else {
            response.getWriter().println("Failed to save team");
        }
    }
}