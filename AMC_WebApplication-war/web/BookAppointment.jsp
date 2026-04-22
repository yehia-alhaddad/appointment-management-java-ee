<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="model.MyUser" %>
<%
    List<MyUser> doctorList = (List<MyUser>) request.getAttribute("doctorList");
    List<MyUser> customerList = (List<MyUser>) request.getAttribute("customerList");
    String message = (String) request.getAttribute("message");
    String error   = (String) request.getAttribute("error");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Book Appointment</title>
    <link rel="stylesheet" href="css/BookAppointment.css">
</head>
<body>
    <%@ include file="SideNav/CounterStaffSideNav.jsp" %>

    <div class="main-content">
        <h2>Book Appointment</h2>

        <% if (message != null) { %>
            <p class="success"><%= message %></p>
        <% } else if (error != null) { %>
            <p class="error"><%= error %></p>
        <% } %>

        <form method="post" action="BookAppointmentServlet">
            <label for="customerId">Customer</label>
            <select id="customerId" name="customerId" required>
                <option value="">-- Select Customer --</option>
                <% for (MyUser c : customerList) { %>
                    <option value="<%= c.getUserId() %>"><%= c.getName() %> (<%= c.getUsername() %>)</option>
                <% } %>
            </select>

            <label for="doctorId">Doctor</label>
            <select id="doctorId" name="doctorId" required>
                <option value="">-- Select Doctor --</option>
                <% for (MyUser d : doctorList) { %>
                    <option value="<%= d.getUserId() %>"><%= d.getName() %></option>
                <% } %>
            </select>

            <label for="appointmentDate">Date</label>
            <input type="date" id="appointmentDate" name="appointmentDate" required />

            <label for="appointmentTime">Time</label>
            <input type="time" id="appointmentTime" name="appointmentTime" required />

            <input type="submit" value="Book Appointment" class="submit-btn" />
        </form>
    </div>
</body>
</html>
