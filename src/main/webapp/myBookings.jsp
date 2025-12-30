<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, com.tsrtc.model.Booking" %>
<html>
<head>
    <title>My Bookings</title>
</head>
<body>
<h2>My Bookings</h2>
<table border="1">
<tr>
    <th>Bus Name</th>
    <th>Source</th>
    <th>Destination</th>
    <th>Departure</th>
    <th>Arrival</th>
    <th>Seats Booked</th>
    <th>Fare</th>
    <th>Booking Date</th>
</tr>

<%
    List<Booking> bookings = (List<Booking>) request.getAttribute("bookings");
    if (bookings != null && !bookings.isEmpty()) {
        for (Booking b : bookings) {
%>
<tr>
    <td><%= b.getBusName() %></td>
    <td><%= b.getSource() %></td>
    <td><%= b.getDestination() %></td>
    <td><%= b.getDepartureTime() %></td>
    <td><%= b.getArrivalTime() %></td>
    <td><%= b.getSeatsBooked() %></td>
    <td><%= b.getFare() %></td>
    <td><%= b.getBookingDate() %></td>
</tr>
<%
        }
    } else {
%>
<tr><td colspan="8">No bookings found</td></tr>
<%
    }
%>
</table>

<br/>
<a href="searchBus.jsp">Book More Buses</a>
</body>
</html>
