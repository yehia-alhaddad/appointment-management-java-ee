<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
    <title>Manager Report</title>
    <link rel="stylesheet" href="css/ManagerReport.css">
</head>
<body>

    <%@ include file="SideNav/ManagerSideNav.jsp" %>

    <div class="main-content">
        <h2>📊 Manager Reports</h2>

        <!-- 🔹 KPI Section -->
        <div class="kpi-container">
            <div class="kpi-card">
                <h3>${totalUsers}</h3>
                <p>Total Users</p>
            </div>
            <div class="kpi-card">
                <h3>${doctorCount}</h3>
                <p>Doctors</p>
            </div>
            <div class="kpi-card">
                <h3>${staffCount}</h3>
                <p>Staff</p>
            </div>
            <div class="kpi-card">
                <h3>${customerCount}</h3>
                <p>Customers</p>
            </div>
        </div>

        <!-- 🔹 Appointment Report -->
        <div class="section">
            <h3>Appointments Summary</h3>
            <ul class="stats-list">
                <li>Total Appointments: <strong>${totalAppointments}</strong></li>
                <li>Completed: <strong>${completedAppointments}</strong></li>
                <li>Booked: <strong>${bookedAppointments}</strong></li>
            </ul>
        </div>

        <!-- 🔹 Payment Report -->
        <div class="section">
            <h3>Payments Summary</h3>
            <ul class="stats-list">
                <li>Total Revenue: <strong>RM ${totalRevenue}</strong></li>
                <li>Paid Payments: <strong>${paidPayments}</strong></li>
                <li>Pending Payments: <strong>${pendingPayments}</strong></li>
            </ul>
        </div>

        <!-- 🔹 Ratings Report -->
        <div class="section">
            <h3>Feedback & Ratings</h3>
            <ul class="stats-list">
                <li>Average Doctor Score: <strong><fmt:formatNumber value="${avgDoctorScore}" maxFractionDigits="2"/></strong></li>
                <li>Average Staff Score: <strong><fmt:formatNumber value="${avgStaffScore}" maxFractionDigits="2"/></strong></li>
            </ul>

            <c:choose>
                <c:when test="${empty ratings}">
                    <div class="notification">No ratings submitted yet.</div>
                </c:when>
                <c:otherwise>
                    <div class="table-wrap">
                        <table class="report-table">
                            <thead>
                                <tr>
                                    <th>Date</th>
                                    <th>Customer</th>
                                    <th>Doctor</th>
                                    <th>Staff</th>
                                    <th>Doctor Rating</th>
                                    <th>Staff Rating</th>
                                    <th>Comment</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="r" items="${ratings}">
                                    <tr>
                                        <td>${r.appointment.appointmentDateTime}</td>
                                        <td>${r.appointment.customer.name}</td>
                                        <td>${r.appointment.doctor.name}</td>
                                        <td><c:out value="${r.staff != null ? r.staff.name : '—'}"/></td>
                                        <td>${r.doctorRating}</td>
                                        <td>${r.staffRating}</td>
                                        <td class="wrap">${r.comment}</td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>
                </c:otherwise>
            </c:choose>
        </div>
    </div>

</body>
</html>
