
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.MyAppointment"%>
<%@page import="model.Payment"%>
<%@page import="java.util.*"%>

<!DOCTYPE html>
<html>
<head>
    <title>Payments — Collect & Receipt</title>
    <link rel="stylesheet" href="css/CustomerPayment.css">
</head>
<body>

<%@ include file="SideNav/CounterStaffSideNav.jsp" %>

<div class="main-content">
    <h2>Payments — Collect &amp; Receipt</h2>

    <%
        Map<Long, Payment> paymentMap = (Map<Long, Payment>) request.getAttribute("paymentMap");
        List<MyAppointment> appointments = (List<MyAppointment>) request.getAttribute("appointments");

        if (appointments != null && !appointments.isEmpty()) {
    %>

    <table>
        <thead>
            <tr>
                <th>Appointment ID</th>
                <th>Customer</th>
                <th>Doctor</th>
                <th>Date/Time</th>
                <th>Amount (RM)</th>
                <th>Collect</th>
            </tr>
        </thead>
        <tbody>
            <% for (MyAppointment app : appointments) { %>
                <!-- keep one form per row so your servlet logic stays the same -->
                <form action="CustomerPaymentServlet" method="post">
                    <input type="hidden" name="appointmentId" value="<%= app.getAppointmentId() %>">
                    <tr>
                        <td><%= app.getAppointmentId() %></td>
                        <td><%= app.getCustomer().getName() %></td>
                        <td><%= app.getDoctor().getName() %></td>
                        <td><%= app.getAppointmentDateTime() %></td>
                        <td>
                            <%
                                Payment p = paymentMap.get(app.getAppointmentId());
                                out.print(p != null ? "RM " + p.getAmount() : "RM 0.00");
                            %>
                        </td>
                        <td>
                            <button type="submit">COLLECT &amp; PRINT RECEIPT</button>
                        </td>
                    </tr>
                </form>
            <% } %>
        </tbody>
    </table>

    <%
        } else {
    %>
        <p class="no-data">No completed appointments awaiting payment.</p>
    <%
        }
    %>

</div>

</body>
</html>
