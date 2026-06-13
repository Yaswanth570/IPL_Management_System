<%@ page import="java.util.List" %>
<%@ page import="dao.PlayerDAO" %>
<%@ page import="model.Player" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Players</title>

<style>
table{
    border-collapse: collapse;
    width:80%;
}

th,td{
    border:1px solid black;
    padding:10px;
    text-align:center;
}

th{
    background-color:lightgray;
}
</style>

</head>
<body>

<h2>Players List</h2>

<%
PlayerDAO dao = new PlayerDAO();
List<Player> playerList = dao.getAllPlayers();
%>

<table>

<tr>
    <th>Player ID</th>
    <th>Player Name</th>
    <th>Team Name</th>
    <th>Role</th>
</tr>

<%
for(Player player : playerList){
%>

<tr>
    <td><%= player.getPlayerId() %></td>
    <td><%= player.getPlayerName() %></td>
    <td><%= player.getTeamName() %></td>
    <td><%= player.getRole() %></td>
</tr>

<%
}
%>

</table>

<br>

<a href="addPlayer.jsp">Add New Player</a>

</body>
</html>