<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.MyUser"%>
<%
    MyUser user = (MyUser) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("Login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Counter Staff Dashboard</title>
    <link rel="stylesheet" href="css/CounterStaffHome.css">
</head>
<body>

    <%@ include file="SideNav/CounterStaffSideNav.jsp" %>

    <div class="main-content">
        <h2>Welcome, <%= user.getName() %></h2>

        <div class="dashboard-links">
            <a href="RegisterCustomerServlet" class="card">📝 Add Customer</a>
            <a href="ManageCustomerServlet" class="card">👥 Customers</a>
            <a href="BookAppointmentServlet" class="card">📅 Book Appointment</a>
            <a href="CustomerPaymentServlet" class="card">💳 Payments & Receipts</a>
            <a href="EditProfilestaff.jsp" class="card">👤 My Profile</a>
            <a href="LogoutServlet" class="card logout">🚪 Logout</a>
        </div>
    </div>
</body>
</html>
