<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, com.tsrtc.model.Bus" %>
<html>
<head>
    <title>Available Buses</title>
</head>
<body>
<h2>Available Buses</h2>
<table border="1">
<tr>
    <th>Name</th><th>Source</th><th>Destination</th><th>Departure</th><th>Arrival</th><th>Seats</th><th>Fare</th><th>Book</th>
</tr>
<%
    List<Bus> buses = (List<Bus>) request.getAttribute("buses");
    if (buses != null) {
        for (Bus b : buses) {
%>
<tr>
    <td><%= b.getName() %></td>
    <td><%= b.getSource() %></td>
    <td><%= b.getDestination() %></td>
    <td><%= b.getDepartureTime() %></td>
    <td><%= b.getArrivalTime() %></td>
    <td><%= b.getAvailableSeats() %></td>
    <td><%= b.getFare() %></td>
    <td>
        <form method="post" action="bookBus">
            <input type="hidden" name="busId" value="<%= b.getId() %>"/>
            Seats: <input type="number" name="seats" min="1" max="<%= b.getAvailableSeats() %>" required/>
            <input type="submit" value="Book"/>
        </form>
    </td>
</tr>
<%
        }
    }
%>
</table>
</body>
</html>
