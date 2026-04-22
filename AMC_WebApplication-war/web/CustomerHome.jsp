
<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Customer Dashboard</title>
    <link rel="stylesheet" href="css/CustomerHome.css">
</head>
<body>

    <%@ include file="SideNav/CustomerSideNav.jsp" %>

    <div class="main-content">
        <h2>Welcome</h2>

        <div class="dashboard-links">
            <a href="EditProfilecustomer.jsp" class="card" aria-label="Profile">👤 Profile</a>
            <a href="CustomerHistoryServlet" class="card" aria-label="My Records">🗂️ My Records</a>
            <a href="CustomerRatingServlet" class="card" aria-label="Rate Service">⭐ Rate Service</a>
            <a href="LogoutServlet" class="card logout" aria-label="Sign Out">🚪 Sign Out</a>
        </div>
    </div>

</body>
</html>
