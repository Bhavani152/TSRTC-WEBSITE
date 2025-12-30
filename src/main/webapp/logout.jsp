<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    // Invalidate user session
    session.invalidate();
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Logout - TSRTC</title>
    <meta http-equiv="refresh" content="3;url=index.jsp"> <!-- Redirect after 3 seconds -->
    <style>
        body {
            font-family: Arial, sans-serif;
            background: linear-gradient(to right, #00bfff, #1e90ff);
            color: white;
            text-align: center;
            margin: 0;
            padding-top: 100px;
        }
        h2 {
            font-size: 24px;
        }
        p {
            font-size: 18px;
        }
        a {
            color: #003366;
            background-color: #ffcc00;
            padding: 10px 20px;
            border-radius: 8px;
            text-decoration: none;
            font-weight: bold;
        }
        a:hover {
            background-color: #ffd633;
        }
    </style>
</head>
<body>

    <h2>You have successfully logged out.</h2>
    <p>You will be redirected to the Home page in a few seconds.</p>
    <p><a href="login.jsp">Click here if not redirected</a></p>

</body>
</html>
