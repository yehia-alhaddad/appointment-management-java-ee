<%-- Side navigation: Customer --%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<link rel="stylesheet" href="css/SideNav.css">

<div class="sidebar" role="navigation" aria-label="Customer menu">
    <div class="logo">AMC • APU Medical Centre</div>
    <ul class="nav-links">
        <li><a href="CustomerHistoryServlet" onclick="showTab('appointments')">Appointments</a></li>
        <li><a href="CustomerHistoryServlet" onclick="showTab('payments')">Payments</a></li>
        <li><a href="CustomerHistoryServlet" onclick="showTab('feedbacks')">Doctor Notes</a></li>
        <li><a href="CustomerRatingServlet">Rate Service</a></li>
        <li><a href="EditProfileServlet">Profile</a></li>
        <li><a href="LogoutServlet">Sign Out</a></li>
    </ul>
</div>
