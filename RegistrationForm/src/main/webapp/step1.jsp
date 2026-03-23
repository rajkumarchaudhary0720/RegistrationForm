<%@ page import="jakarta.servlet.http.Cookie" %>

<%
    String savedName = "";
    boolean rememberChecked = false;

    Cookie[] cookies = request.getCookies();

    if(cookies != null){
        for(Cookie c : cookies){
            if(c.getName().equals("userName")){
                savedName = c.getValue();
                rememberChecked = true;
            }
        }
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Registration Step 1</title>
</head>

<body>

<h2>Registration Step 1</h2>

<form action="step1" method="post">

    Name:
    <input type="text" name="name" value="<%=savedName%>"><br><br>

    Email:
    <input type="text" name="email"><br><br>

    <input type="checkbox" name="remember"
        <%= rememberChecked ? "checked" : "" %>>
    Remember Me

    <br><br>

    <input type="submit" value="Next">

</form>

</body>
</html>