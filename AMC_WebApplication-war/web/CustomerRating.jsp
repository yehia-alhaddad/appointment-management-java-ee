<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
    <title>Feedback & Ratings</title>
    <link rel="stylesheet" href="css/CustomerRating.css">
</head>
<body>

    <%-- Customer navigation panel --%>
    <%@ include file="SideNav/CustomerSideNav.jsp" %>

    <div class="main-content">
        <h2>Share Your Experience</h2>

        <%-- Display any server-sent notice --%>
        <c:if test="${not empty message}">
            <div class="notification success">
                <c:out value="${message}"/>
            </div>
            <br/>
        </c:if>

        <c:choose>
            <c:when test="${empty appointments}">
                <div class="notification">You currently have no past appointments to review.</div>
            </c:when>

            <c:otherwise>
                <%-- Render each appointment that can be rated --%>
                <c:forEach var="a" items="${appointments}">
                    <div class="rating-card">
                        <div class="rating-header">
                            <span class="chip chip-blue">ID: <c:out value="${a.appointmentId}"/></span>
                            <span class="chip chip-green"><c:out value="${a.appointmentDateTime}"/></span>
                        </div>

                        <div class="row">
                            <div><strong>Doctor:</strong> <c:out value="${a.doctor.name}"/></div>
                            <div class="muted">Customer: <c:out value="${a.customer.name}"/></div>
                        </div>

                        <form action="CustomerRatingServlet" method="post">
                            <input type="hidden" name="appointmentId" value="${a.appointmentId}"/>

                            <%-- Optional: associate a counter staff record if provided --%>
                            <c:if test="${not empty staffList}">
                                <label for="staff_${a.appointmentId}">Choose Counter Staff (optional):</label>
                                <select id="staff_${a.appointmentId}" name="staffId">
                                    <option value="">-- Select --</option>
                                    <c:forEach var="s" items="${staffList}">
                                        <option value="${s.userId}"><c:out value="${s.name}"/></option>
                                    </c:forEach>
                                </select>
                            </c:if>

                            <%-- Doctor score: radio buttons (5..1) --%>
                            <fieldset class="fieldset">
                                <legend>Doctor Score</legend>
                                <div class="score-group" role="radiogroup" aria-label="Doctor Score">
                                    <label class="score-option" for="dr5_${a.appointmentId}">
                                        <input id="dr5_${a.appointmentId}" type="radio" name="doctorRating" value="5" required>
                                        <span>5 • Outstanding</span>
                                    </label>
                                    <label class="score-option" for="dr4_${a.appointmentId}">
                                        <input id="dr4_${a.appointmentId}" type="radio" name="doctorRating" value="4">
                                        <span>4 • Very Good</span>
                                    </label>
                                    <label class="score-option" for="dr3_${a.appointmentId}">
                                        <input id="dr3_${a.appointmentId}" type="radio" name="doctorRating" value="3">
                                        <span>3 • Satisfactory</span>
                                    </label>
                                    <label class="score-option" for="dr2_${a.appointmentId}">
                                        <input id="dr2_${a.appointmentId}" type="radio" name="doctorRating" value="2">
                                        <span>2 • Needs Improvement</span>
                                    </label>
                                    <label class="score-option" for="dr1_${a.appointmentId}">
                                        <input id="dr1_${a.appointmentId}" type="radio" name="doctorRating" value="1">
                                        <span>1 • Poor</span>
                                    </label>
                                </div>
                            </fieldset>

                            <%-- Counter Staff score: radio buttons (5..1) --%>
                            <fieldset class="fieldset">
                                <legend>Counter Staff Score</legend>
                                <div class="score-group" role="radiogroup" aria-label="Counter Staff Score">
                                    <label class="score-option" for="sr5_${a.appointmentId}">
                                        <input id="sr5_${a.appointmentId}" type="radio" name="staffRating" value="5" required>
                                        <span>5 • Excellent</span>
                                    </label>
                                    <label class="score-option" for="sr4_${a.appointmentId}">
                                        <input id="sr4_${a.appointmentId}" type="radio" name="staffRating" value="4">
                                        <span>4 • Good</span>
                                    </label>
                                    <label class="score-option" for="sr3_${a.appointmentId}">
                                        <input id="sr3_${a.appointmentId}" type="radio" name="staffRating" value="3">
                                        <span>3 • Average</span>
                                    </label>
                                    <label class="score-option" for="sr2_${a.appointmentId}">
                                        <input id="sr2_${a.appointmentId}" type="radio" name="staffRating" value="2">
                                        <span>2 • Below Average</span>
                                    </label>
                                    <label class="score-option" for="sr1_${a.appointmentId}">
                                        <input id="sr1_${a.appointmentId}" type="radio" name="staffRating" value="1">
                                        <span>1 • Unsatisfactory</span>
                                    </label>
                                </div>
                            </fieldset>

                            <label for="comment_${a.appointmentId}">Additional Comments (optional)</label>
                            <textarea id="comment_${a.appointmentId}" name="comment" rows="3"
                                      placeholder="Describe your visit or suggest improvements..."></textarea>

                            <div class="actions">
                                <button type="submit">Send Feedback</button>
                            </div>
                        </form>
                    </div>
                </c:forEach>
            </c:otherwise>
        </c:choose>
    </div>
</body>
</html>
