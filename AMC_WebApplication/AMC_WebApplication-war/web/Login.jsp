<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Sign In</title>
    <link rel="stylesheet" href="css/Login.css">
</head>
<body>

    <div class="split-container">
        <div class="left-panel">
            <div class="login-box" role="form" aria-labelledby="portalTitle">
                <h1 id="portalTitle">AMC – APU Medical Centre Portal</h1>

                <form method="post" action="LoginServlet" autocomplete="off">
                    <label for="username">User ID</label>
                    <input
                        type="text"
                        name="username"
                        id="username"
                        required
                        autocomplete="off"
                        placeholder="Enter your User ID">

                    <label for="password">Password</label>
                    <input
                        type="password"
                        name="password"
                        id="password"
                        required
                        autocomplete="off"
                        placeholder="Enter your password">

                    <input type="submit" value="SIGN IN">
                </form>

                <%
                    String error = (String) request.getAttribute("error");
                    if (error != null) {
                %>
                    <div class="alert error"><%= error %></div>
                <%
                    }
                %>
            </div>
        </div>

        <div class="right-panel" aria-hidden="true">
            <img src="image/Hospital-Login.png" alt="Medical centre illustration">
        </div>
    </div>

</body>
</html>
