
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="model.MyAppointment" %>
<%@ page import="java.util.List" %>

<!DOCTYPE html>
<html>
<head>
    <title>My Assigned Appointments — Charges & Notes</title>
    <link rel="stylesheet" href="css/AssignedAppointments.css">
</head>
<body>
    <%@ include file="SideNav/DoctorSideNav.jsp" %>

    <div class="main-content">
        <h2>My Assigned Appointments — Charges &amp; Notes</h2>

        <%
            List<MyAppointment> appointments = (List<MyAppointment>) request.getAttribute("appointments");
            if (appointments == null || appointments.isEmpty()) {
        %>
            <p class="no-appointments">No pending appointments requiring charges.</p>
        <%
            } else {
        %>

        <!-- Keep your original POST target and field names so the servlet continues to work -->
        <form action="AssignedAppointmentsServlet" method="post">
            <table class="appointments-table">
                <tr>
                    <th>Customer</th>
                    <th>Date &amp; Time</th>
                    <th>Charge (RM)</th>
                    <th>Doctor Notes</th>
                    <th>Save</th>
                </tr>

                <%
                    for (MyAppointment a : appointments) {
                %>
                <tr>
                    <td><%= a.getCustomer().getName() %></td>
                    <td><%= a.getAppointmentDateTime() %></td>
                    <td>
                        <input
                            type="number"
                            step="0.01"
                            min="0"
                            max="100000"
                            name="amount_<%= a.getAppointmentId() %>"
                            placeholder="0.00"
                            required
                        >
                    </td>
                    <td>
                        <textarea
                            name="feedback_<%= a.getAppointmentId() %>"
                            rows="2"
                            placeholder="Add brief notes (optional)">
                        </textarea>
                    </td>
                    <td>
                        <!-- same name/value pattern so your servlet picks up which row was saved -->
                        <button type="submit"
                                name="appointmentId"
                                value="<%= a.getAppointmentId() %>"
                                class="submit-btn">
                            SAVE
                        </button>
                    </td>
                </tr>
                <%
                    }
                %>
            </table>
        </form>
        <%
            }
        %>
    </div>
</body>
</html>
