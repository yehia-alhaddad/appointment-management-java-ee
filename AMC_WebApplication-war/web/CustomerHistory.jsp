<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
    <title>My Records</title>
    <link rel="stylesheet" href="css/CustomerHistory.css">
    <script>
        function showTab(tabId) {
            const tabs = ["appointments", "payments", "feedbacks", "ratings"];
            tabs.forEach(id => {
                document.getElementById(id).style.display = (id === tabId) ? "block" : "none";
            });
            sessionStorage.setItem("activeTab", tabId);
        }

        window.onload = function () {
            const activeTab = sessionStorage.getItem("activeTab") || "appointments";
            showTab(activeTab);
        }
    </script>
</head>
<body>

    <%@ include file="SideNav/CustomerSideNav.jsp" %>

    <div class="main-content">
        <h2>My Records</h2>

        <div class="tabs">
            <button onclick="showTab('appointments')">Appointments</button>
            <button onclick="showTab('payments')">Payments</button>
            <button onclick="showTab('feedbacks')">Doctor Notes</button>
            <button onclick="showTab('ratings')">Ratings</button>
        </div>

        <!-- Appointments Tab -->
        <div id="appointments" class="tab-content">
            <h3>Appointments</h3>
            <table>
                <tr>
                    <th>ID</th>
                    <th>Date/Time</th>
                    <th>Doctor</th>
                    <th>Customer</th>
                    <th>Status</th>
                </tr>
                <c:forEach var="app" items="${appointments}">
                    <tr>
                        <td>${app.appointmentId}</td>
                        <td>${app.appointmentDateTime}</td>
                        <td>${app.doctor.name}</td>
                        <td>${app.customer.name}</td>
                        <td>${app.status}</td>
                    </tr>
                </c:forEach>
            </table>
        </div>

        <!-- Payments Tab -->
        <div id="payments" class="tab-content" style="display:none;">
            <h3>Payments</h3>
            <table>
                <tr>
                    <th>Payment ID</th>
                    <th>Appointment ID</th>
                    <th>Amount</th>
                    <th>Date</th>
                    <th>Status</th>
                </tr>
                <c:forEach var="pay" items="${payments}">
                    <tr>
                        <td>${pay.paymentId}</td>
                        <td>${pay.appointment.appointmentId}</td>
                        <td>${pay.amount}</td>
                        <td>${pay.paymentDate}</td>
                        <td>${pay.status}</td>
                    </tr>
                </c:forEach>
            </table>
        </div>

        <!-- Doctor Notes Tab -->
        <div id="feedbacks" class="tab-content" style="display:none;">
            <h3>Doctor Notes</h3>
            <table>
                <tr>
                    <th>Appointment ID</th>
                    <th>Date/Time</th>
                    <th>Doctor</th>
                    <th>Notes</th>
                </tr>
                <c:forEach var="app" items="${appointments}">
                    <c:if test="${app.status == 'completed' && not empty app.feedback}">
                        <tr>
                            <td>${app.appointmentId}</td>
                            <td>${app.appointmentDateTime}</td>
                            <td>${app.doctor.name}</td>
                            <td>${app.feedback}</td>
                        </tr>
                    </c:if>
                </c:forEach>
            </table>
        </div>

        <!-- Ratings Tab -->
        <div id="ratings" class="tab-content" style="display:none;">
            <h3>My Ratings</h3>
            <table>
                <tr>
                    <th>Appointment ID</th>
                    <th>Date/Time</th>
                    <th>Doctor</th>
                    <th>Doctor Rating</th>
                    <th>Staff Rating</th>
                    <th>Comment</th>
                </tr>
                <c:forEach var="r" items="${ratings}">
                    <tr>
                        <td>${r.appointment.appointmentId}</td>
                        <td>${r.appointment.appointmentDateTime}</td>
                        <td>${r.appointment.doctor.name}</td>
                        <td>${r.doctorRating}</td>
                        <td>${r.staffRating}</td>
                        <td><c:out value="${r.comment}"/></td>
                    </tr>
                </c:forEach>
            </table>
        </div>
    </div>
</body>
</html>
