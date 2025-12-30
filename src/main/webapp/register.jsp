<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Register - TSRTC</title>
</head>
<body>
<h2>User Registration</h2>

<form method="post" action="register">
    <label>Username:</label>
    <input type="text" name="username" required /><br/><br/>

    <label>Password:</label>
    <input type="password" name="password" required /><br/><br/>

    <label>Full Name:</label>
    <input type="text" name="fullname" /><br/><br/>

    <label>Email:</label>
    <input type="email" name="email" /><br/><br/>

    <input type="submit" value="Register" />
</form>

<p><a href="login.jsp">Already have an account? Login here</a></p>

</body>
</html>
