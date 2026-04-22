<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Add User</title>
    <link rel="stylesheet" href="css/RegisterUser.css">
</head>
<body>

    <%@ include file="SideNav/ManagerSideNav.jsp" %>

    <div class="main-content">
        <h2>Add User</h2>

        <form action="RegisterUserServlet" method="post" class="register-form" autocomplete="off">
            <label for="name">Full Name</label>
            <input type="text" name="name" id="name" required placeholder="Enter full name">

            <label for="username">User ID</label>
            <input type="text" name="username" id="username" required placeholder="Unique ID for login">

            <label for="password">Set Password</label>
            <input type="password" name="password" id="password" required placeholder="Create a strong password">

            <label for="email">Email Address</label>
            <input type="email" name="email" id="email" placeholder="name@example.com">

            <label for="phone">Phone</label>
            <input type="text" name="phone" id="phone" placeholder="e.g. 012-3456789">

            <label for="ic">IC</label>
            <input type="text" name="ic" id="ic" placeholder="Identification number">

            <label for="address">Address</label>
            <input type="text" name="address" id="address" placeholder="Street, city, postcode">

            <label for="gender">Gender</label>
            <select name="gender" id="gender" required>
                <option value="male">Male</option>
                <option value="female">Female</option>
            </select>

            <label for="role">Role</label>
            <select name="role" id="role" required>
                <option value="manager">Manager</option>
                <option value="staff">Staff</option>
                <option value="doctor">Doctor</option>
            </select>

            <input type="submit" value="ADD USER" class="submit-btn">
        </form>

        <%
            String message = (String) request.getAttribute("message");
            if (message != null) {
        %>
            <p class="message"><%= message %></p>
        <%
            }
        %>
    </div>

</body>
</html>
