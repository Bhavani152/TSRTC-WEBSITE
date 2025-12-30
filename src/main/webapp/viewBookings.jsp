<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>My Bookings - TSRTC</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f9f9f9;
            margin: 0;
            padding: 0;
        }
        header {
            background-color: #c62828;
            color: white;
            text-align: center;
            padding: 15px;
            font-size: 24px;
            font-weight: bold;
        }
        nav {
            background-color: #e53935;
            padding: 10px;
            text-align: center;
        }
        nav a {
            color: white;
            text-decoration: none;
            margin: 0 15px;
            font-weight: bold;
        }
        nav a:hover {
            text-decoration: underline;
        }
        .container {
            padding: 20px;
            text-align: center;
        }
        table {
            margin: auto;
            border-collapse: collapse;
            width: 80%;
            background: white;
        }
        th, td {
            padding: 12px;
            border: 1px solid #ddd;
        }
        th {
            background: #e53935;
            color: white;
        }
        footer {
            background-color: #c62828;
            color: white;
            text-align: center;
            padding: 10px;
            position: fixed;
            bottom: 0;
            width: 100%;
        }
    </style>
</head>
<body>
<header>My TSRTC Bookings</header>

<nav>
    <a href="dashboard.jsp">Dashboard</a> |
    <a href="searchBus.jsp">Search Buses</a> |
    <a href="logout">Logout</a>
</nav>

<div class="container">
    <h2>Your Bookings</h2>

    <%
        String username = (String) session.getAttribute("username");
        if (username == null) {
            response.sendRedirect("login.jsp");
        } else {
            // Temporary demo table until you connect database
    %>
        <table>
            <tr>
                <th>Booking ID</th>
                <th>Bus Number</th>
                <th>Source</th>
                <th>Destination</th>
                <th>Date</th>
                <th>Status</th>
            </tr>
            <tr>
                <td>101</td>
                <td>TS07AB1234</td>
                <td>Hyderabad</td>
                <td>Vijayawada</td>
                <td>2025-10-15</td>
                <td>Confirmed</td>
            </tr>
             <tr>
                <td>102</td>
                <td>TS07AB1234</td>
                <td>Hyderabad</td>
                <td>Vijayawada</td>
                <td>2025-12-30</td>
                <td>Confirmed</td>
            </tr>
        </table>
    <%
        }
    %>
</div>

<footer>
    &copy; 2025 TSRTC Online Services | All Rights Reserved
</footer>

</body>
</html>
