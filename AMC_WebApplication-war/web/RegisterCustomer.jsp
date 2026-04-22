<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Add Customer</title>
    <link rel="stylesheet" href="css/RegisterCustomer.css">
</head>
<body>

    <%@ include file="SideNav/CounterStaffSideNav.jsp" %>

    <div class="main-content">
        <h2>Add Customer</h2>

        <form action="RegisterCustomerServlet" method="post" class="register-form" autocomplete="off">
            <label for="name">Full Name</label>
            <input type="text" name="name" id="name" required placeholder="Enter full name">

            <label for="username">User ID</label>
            <input type="text" name="username" id="username" required autocomplete="off" placeholder="Unique ID for login">

            <label for="password">Set Password</label>
            <input type="password" name="password" id="password" required autocomplete="off" placeholder="Create a strong password">

            <label for="email">Email Address</label>
            <input type="email" name="email" id="email" placeholder="name@example.com">

            <label for="phone">Phone</label>
            <input type="text" name="phone" id="phone" placeholder="e.g. 012-3456789">

            <label for="ic">IC</label>
            <input type="text" name="ic" id="ic" placeholder="Identification number">

            <label for="address">Home Address</label>
            <input type="text" name="address" id="address" placeholder="Street, city, postcode">

            <label for="gender">Gender</label>
            <select name="gender" id="gender" required>
                <option value="male">Male</option>
                <option value="female">Female</option>
            </select>

            <input type="submit" value="ADD CUSTOMER" class="submit-btn">
        </form>

        <%
            String message = (String) request.getAttribute("message");
            if (message != null) {
        %>
            <p class="success-message"><%= message %></p>
        <%
            }
        %>
    </div>

</body>
</html>
