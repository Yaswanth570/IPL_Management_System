<%@ page import="java.util.*,dao.TeamDAO,model.Team" %>

<html>
<head>
<title>View Teams</title>
</head>
<body>

<h2>Teams List</h2>

<table border="1">

<tr>
<th>ID</th>
<th>Team Name</th>
<th>Captain</th>
<th>Home City</th>
</tr>

<%
TeamDAO dao = new TeamDAO();

List<Team> list = dao.getAllTeams();

for(Team t : list){
%>

<tr>
<td><%= t.getTeamId() %></td>
<td><%= t.getTeamName() %></td>
<td><%= t.getCaptain() %></td>
<td><%= t.getHomeCity() %></td>
</tr>

<%
}
%>

</table>

</body>
</html>