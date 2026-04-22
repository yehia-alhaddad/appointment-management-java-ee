<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="model.MyUser"%>

<%
    List<MyUser> staffList = (List<MyUser>) request.getAttribute("staffList");
    String message = (String) request.getAttribute("message");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Team Members</title>
    <link rel="stylesheet" href="css/ManageEmployee.css">
</head>
<body>

    <%@ include file="SideNav/ManagerSideNav.jsp" %>

    <div class="main-content">
        <h2>Team Members</h2>

        <% if (message != null) { %>
            <p class="message"><%= message %></p>
        <% } %>

        <table>
            <thead>
                <tr>
                    <th>Full Name</th>
                    <th>User ID</th>
                    <th>Role</th>
                    <th>Email Address</th>
                    <th>Phone</th>
                    <th>Manage</th>
                </tr>
            </thead>
            <tbody>
            <% if (staffList != null) {
                   for (MyUser user : staffList) { %>
                <tr>
                    <form action="ManageEmployeeServlet" method="post">
                        <td>
                            <input type="text"
                                   name="name"
                                   value="<%= user.getName() %>"
                                   required
                                   placeholder="Enter full name">
                        </td>
                        <td><%= user.getUsername() %></td>
                        <td><%= user.getRole() %></td>
                        <td>
                            <input type="text"
                                   name="email"
                                   value="<%= user.getEmail() %>"
                                   required
                                   placeholder="name@example.com">
                        </td>
                        <td>
                            <input type="text"
                                   name="phone"
                                   value="<%= user.getPhone() %>"
                                   required
                                   placeholder="e.g. 012-3456789">
                        </td>
                        <td class="actions">
                            <input type="hidden" name="userId" value="<%= user.getUserId() %>"/>
                            <!-- Display text is different, submitted values stay the same -->
                            <button type="submit" name="action" value="Update" class="btn update-btn" aria-label="Save changes">Save</button>
                            <button type="submit" name="action" value="Delete" class="btn delete-btn"
                                    onclick="return confirm('Remove this user account? This cannot be undone.');"
                                    aria-label="Remove user">Remove</button>
                        </td>
                    </form>
                </tr>
            <%   }
               } %>
            </tbody>
        </table>
    </div>

</body>
</html>
