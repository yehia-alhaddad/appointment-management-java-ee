<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.MyUser"%>

<%
    MyUser user = (MyUser) request.getAttribute("user");
    String message = (String) request.getAttribute("message");
%>

<!DOCTYPE html>
<html>
<head>
    <title>My Profile</title>
    <link rel="stylesheet" href="css/EditProfile.css">
</head>
<body>

    <%@ include file="SideNav/CounterStaffSideNav.jsp" %>

    <div class="main-content">
        <h2>Update Your Details</h2>

        <% if (message != null) { %>
            <p class="success-message"><%= message %></p>
        <% } %>

        <form method="post" action="EditProfileServlet" class="profile-form" novalidate>
            <label for="name">Full Name</label>
            <input
                type="text"
                id="name"
                name="name"
                value="<%= user != null ? user.getName() : "" %>"
                required
                autocomplete="name"
                placeholder="Enter your full name" />

            <label for="email">Email Address</label>
            <input
                type="email"
                id="email"
                name="email"
                value="<%= user != null ? user.getEmail() : "" %>"
                required
                autocomplete="email"
                placeholder="name@example.com" />

            <label for="phone">Phone</label>
            <input
                type="text"
                id="phone"
                name="phone"
                value="<%= user != null ? user.getPhone() : "" %>"
                autocomplete="tel"
                placeholder="e.g. 012-3456789" />

            <label for="address">Work/Correspondence Address</label>
            <input
                type="text"
                id="address"
                name="address"
                value="<%= user != null ? user.getAddress() : "" %>"
                autocomplete="street-address"
                placeholder="Street, city, postcode" />

            <div class="form-actions">
                <input type="submit" value="Save Changes" class="submit-btn" />
            </div>
        </form>
    </div>

</body>
</html>
