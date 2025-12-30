<%@ page import="com.tsrtc.model.User" %>
<%@ page session="true" %>
<%
    User user = (User) session.getAttribute("currentUser");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<html>
<head><title>Profile</title></head>
<body>
<h2>Welcome, <%= user.getFullName() != null ? user.getFullName() : user.getUsername() %></h2>
<p>Username: <%= user.getUsername() %></p>
<p>Email: <%= user.getEmail() %></p>
<p><a href="logout">Logout</a></p>
</body>
</html>
