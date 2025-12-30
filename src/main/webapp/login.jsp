<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Login</title></head>
<body>
<h2>Login</h2>
<c:if test="${param.msg == 'registered'}">
    <div style="color:green">Registered successfully. Please login.</div>
</c:if>
<c:if test="${not empty error}">
    <div style="color:red">${error}</div>
</c:if>

<form method="post" action="login">
    Username: <input type="text" name="username" required/><br/>
    Password: <input type="password" name="password" required/><br/>
    <button type="submit">Login</button>
</form>
<p><a href="register.jsp">Register</a></p>
</body>
</html>
