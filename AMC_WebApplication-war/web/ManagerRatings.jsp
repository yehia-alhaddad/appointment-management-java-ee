<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<!DOCTYPE html>
<html>
<head>
    <title>Service Ratings</title>
    <link rel="stylesheet" href="css/ManagerRatings.css">
    <script>
        function showTab(tabId) {
            const tabs = ["appointmentsTab", "feedbackTab"];
            tabs.forEach(id => {
                document.getElementById(id).style.display = (id === tabId) ? "block" : "none";
            });
            sessionStorage.setItem("activeManagerRatingsTab", tabId);
        }

        window.onload = function () {
            const activeTab = sessionStorage.getItem("activeManagerRatingsTab") || "appointmentsTab";
            showTab(activeTab);
        }
    </script>
</head>
<body>

    <%@ include file="SideNav/ManagerSideNav.jsp" %>

    <div class="main-content">
        <h2>Appointments & Feedback</h2>

        <!-- Tab buttons -->
        <div class="tabs">
            <button type="button" onclick="showTab('appointmentsTab')">Appointments</button>
            <button type="button" onclick="showTab('feedbackTab')">Feedback</button>
        </div>

        <!-- Appointments Tab -->
        <div id="appointmentsTab" class="tab-content" style="display:none;">
            <c:choose>
                <c:when test="${empty appointments}">
                    <p class="notice">No appointments available.</p>
                </c:when>
                <c:otherwise>
                    <div class="table-wrap">
                        <table>
                            <thead>
                                <tr>
                                    <th>#</th>
                                    <th>ID</th>
                                    <th>Date/Time</th>
                                    <th>Customer</th>
                                    <th>Doctor</th>
                                    <th>Status</th>
                                    <th>Notes</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="a" items="${appointments}" varStatus="i">
                                    <tr>
                                        <td>${i.count}</td>
                                        <td>${a.appointmentId}</td>
                                        <td><fmt:formatDate value="${a.appointmentDateTime}" pattern="yyyy-MM-dd HH:mm"/></td>
                                        <td>${a.customer.name}</td>
                                        <td>${a.doctor.name}</td>
                                        <td>${a.status}</td>
                                        <td class="wrap">${a.feedback}</td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>
                </c:otherwise>
            </c:choose>
        </div>

        <!-- Feedback Tab -->
        <div id="feedbackTab" class="tab-content" style="display:none;">
            <c:choose>
                <c:when test="${empty ratings}">
                    <p class="notice">No feedback available.</p>
                </c:when>
                <c:otherwise>
                    <div class="table-wrap">
                        <table>
                            <thead>
                                <tr>
                                    <th>#</th>
                                    <th>Visit Date/Time</th>
                                    <th>Appointment</th>
                                    <th>Customer</th>
                                    <th>Doctor</th>
                                    <th>Doctor Score</th>
                                    <th>Staff Score</th>
                                    <th>Comment</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="r" items="${ratings}" varStatus="i">
                                    <tr>
                                        <td>${i.count}</td>
                                        <td><fmt:formatDate value="${r.appointment.appointmentDateTime}" pattern="yyyy-MM-dd HH:mm"/></td>
                                        <td>${r.appointment.appointmentId}</td>
                                        <td>${r.appointment.customer.name}</td>
                                        <td>${r.appointment.doctor.name}</td>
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
