<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="model.MyUser" %>
<!DOCTYPE html>
<html>
<head>
    <title>Doctor Home</title>
    <link rel="stylesheet" href="css/DoctorHome.css">
</head>
<body>
    <%@ include file="SideNav/DoctorSideNav.jsp" %>

    <div class="main-content">
        <h2>Welcome, Doctor</h2>

        <%
            MyUser user = (MyUser) session.getAttribute("user");
            if (user != null) {
        %>
            <p class="welcome-msg">
                Hello <strong><%= user.getName() %></strong>!  
                You are logged in as <em><%= user.getRole() %></em>.
            </p>
        <% } %>

        <div class="cards">
            <div class="card">
                <h3>📅 Assigned Appointments</h3>
                <p>View and update all appointments that are assigned to you.  
                   You can add notes and feedback for each customer here.</p>
                <a href="AssignedAppointmentsServlet" class="btn">Go to Appointments</a>
            </div>

            <div class="card">
                <h3>📝 Appointment History</h3>
                <p>See the history of all your completed appointments with patients.  
                   Useful for reviewing past cases and follow-ups.</p>
                <a href="DoctorHistory.jsp" class="btn">View History</a>
            </div>

            <div class="card">
                <h3>⚙️ Edit Profile</h3>
                <p>Update your personal details, specialization, and other information  
                   shown to customers when booking appointments.</p>
                <a href="EditProfiledoctor.jsp" class="btn">Edit Profile</a>
            </div>
        </div>
    </div>
</body>
</html>
