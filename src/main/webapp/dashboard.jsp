<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="true" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>TSRTC Dashboard</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f2f2f2;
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
            padding: 30px;
            text-align: center;
        }
        .welcome {
            font-size: 22px;
            margin-bottom: 20px;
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
    <header>TSRTC Online Bus Booking Dashboard</header>

    <nav>
        <a href="searchBus.jsp">Search Buses</a> |
        <a href="viewBookings.jsp">My Bookings</a> |
        <a href="logout">Logout</a>
    </nav>

    <div class="container">
        <div class="welcome">
            <% 
                String username = (String) session.getAttribute("username");
                if (username != null) {
            %>
                Welcome, <%= username %>! 🎉<br>
                Login successful.
            <% 
                } else { 
                    response.sendRedirect("login.jsp");
                } 
            %>
        </div>

        <p>Select an option from the menu above to continue.</p>
    </div>

    <footer>
        &copy; 2025 TSRTC Online Services | All Rights Reserved
    </footer>
</body>
</html>
