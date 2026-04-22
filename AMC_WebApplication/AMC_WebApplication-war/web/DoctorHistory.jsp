<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
    <title>My Records</title>
    <link rel="stylesheet" href="css/DoctorHistory.css">
    <script>
        // Preserve tab behavior and storage key for continuity
        function showTab(tabId) {
            const tabs = ["appointments", "payments", "ratings"];
            tabs.forEach(id => {
                const el = document.getElementById(id);
                if (el) el.style.display = (id === tabId) ? "block" : "none";
            });
            sessionStorage.setItem("activeDoctorTab", tabId);
        }

        window.onload = function () {
            const activeTab = sessionStorage.getItem("activeDoctorTab") || "appointments";
            showTab(activeTab);
        }
    </script>
</head>
<body>
    <%@ include file="SideNav/DoctorSideNav.jsp" %>

    <div class="main-content">
        <h2>My Records</h2>

        <div class="tabs">
            <button type="button" onclick="showTab('appointments')">Appointments</button>
            <button type="button" onclick="showTab('payments')">Payments</button>
            <button type="button" onclick="showTab('ratings')">Ratings</button>
        </div>

        <!-- Appointments -->
        <div id="appointments" class="tab-content" style="display:none;">
            <h3>Appointments</h3>
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Customer</th>
                        <th>Date/Time</th>
                        <th>Status</th>
                        <th>Notes</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="a" items="${appointments}">
                        <tr>
                            <td>${a.appointmentId}</td>
                            <td>${a.customer.name}</td>
                            <td>${a.appointmentDateTime}</td>
                            <td>${a.status}</td>
                            <td>${a.feedback}</td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>

        <!-- Payments -->
        <div id="payments" class="tab-content" style="display:none;">
            <h3>Payments</h3>
            <table>
                <thead>
                    <tr>
                        <th>Payment ID</th>
                        <th>Customer</th>
                        <th>Amount (RM)</th>
                        <th>Date</th>
                        <th>Status</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="p" items="${payments}">
                        <tr>
                            <td>${p.paymentId}</td>
                            <td>${p.appointment.customer.name}</td>
                            <td>${p.amount}</td>
                            <td>${p.paymentDate}</td>
                            <td>${p.status}</td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>

        <!-- Ratings -->
        <div id="ratings" class="tab-content" style="display:none;">
            <h3>Customer Ratings</h3>
            <table>
                <thead>
                    <tr>
                        <th>Customer</th>
                        <th>Doctor Score</th>
                        <th>Counter Staff Score</th>
                        <th>Comment</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="r" items="${ratings}">
                        <tr>
                            <td>${r.appointment.customer.name}</td>
                            <td>${r.doctorRating}</td>
                            <td>${r.staffRating}</td>
                            <td>${r.comment}</td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
</body>
</html>
