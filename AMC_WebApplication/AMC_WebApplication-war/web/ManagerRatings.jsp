<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt"  prefix="fmt"%>
<!DOCTYPE html>
<html>
<head>
    <title>Service Ratings</title>
    <link rel="stylesheet" href="css/ManagerRatings.css">
</head>
<body>

    <%@ include file="SideNav/ManagerSideNav.jsp" %>

    <div class="main-content">
        <h2>Service Ratings</h2>

        <c:choose>
            <c:when test="${empty ratings}">
                <p class="notice">No ratings available.</p>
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
                                <th>Counter Staff</th>
                                <th>Doctor Score</th>
                                <th>Counter Staff Score</th>
                                <th>Notes</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="r" items="${ratings}" varStatus="i">
                                <tr>
                                    <td>${i.count}</td>
                                    <td>
                                        <fmt:formatDate value="${r.appointment.appointmentDateTime}"
                                                        pattern="yyyy-MM-dd HH:mm"/>
                                    </td>
                                    <td>${r.appointment.appointmentId}</td>
                                    <td>${r.appointment.customer.name}</td>
                                    <td>${r.appointment.doctor.name}</td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${r.staff != null}">
                                                ${r.staff.name}
                                            </c:when>
                                            <c:otherwise>—</c:otherwise>
                                        </c:choose>
                                    </td>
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
</body>
</html>
