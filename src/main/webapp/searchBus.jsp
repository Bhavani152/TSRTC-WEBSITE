<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Search Bus</title>
</head>
<body>
<h2>Search Bus</h2>
<form method="post" action="searchBus">
    Source: <input type="text" name="source" required/><br/><br/>
    Destination: <input type="text" name="destination" required/><br/><br/>
    <input type="submit" value="Search"/>
</form>
</body>
</html>
