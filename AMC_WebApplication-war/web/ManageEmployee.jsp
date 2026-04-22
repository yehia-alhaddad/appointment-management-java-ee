<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="model.MyUser"%>

<%
    List<MyUser> staffList = (List<MyUser>) request.getAttribute("staffList");
    String message = (String) request.getAttribute("message");
    String search = (String) request.getAttribute("search");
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

        <!-- 🔍 Search Bar (username only) -->
        <form action="ManageEmployeeServlet" method="get" class="search-bar">
            <input type="text" name="search" placeholder="Search by username..."
                   value="<%= (search != null) ? search : "" %>"/>
            <button type="submit">Search</button>
        </form>

        <% if (message != null) { %>
            <p class="message"><%= message %></p>
        <% } %>

        <table>
            <thead>
                <tr>
                    <th>Username</th>
                    <th>Password</th>
                    <th>Full Name</th>
                    <th>Role</th>
                    <th>Email</th>
                    <th>Phone</th>
                    <th>Gender</th>
                    <th>IC</th>
                    <th>Address</th>
                    <th>Manage</th>
                </tr>
            </thead>
            <tbody>
            <% if (staffList != null) {
                   for (MyUser user : staffList) { %>
                <tr>
                    <form action="ManageEmployeeServlet" method="post">
                        <td><input type="text" name="username" value="<%= user.getUsername() %>" required></td>
                        <td><input type="password" name="password" value="<%= user.getPassword() %>" required></td>
                        <td><input type="text" name="name" value="<%= user.getName() %>" required></td>
                        <td>
                            <select name="role" required>
                                <option value="manager" <%= "manager".equalsIgnoreCase(user.getRole())?"selected":"" %>>Manager</option>
                                <option value="staff" <%= "staff".equalsIgnoreCase(user.getRole())?"selected":"" %>>Staff</option>
                                <option value="doctor" <%= "doctor".equalsIgnoreCase(user.getRole())?"selected":"" %>>Doctor</option>
                            </select>
                        </td>
                        <td><input type="email" name="email" value="<%= user.getEmail() %>" required></td>
                        <td><input type="text" name="phone" value="<%= user.getPhone() %>" required></td>
                        <td><input type="text" name="gender" value="<%= user.getGender() %>"></td>
                        <td><input type="text" name="ic" value="<%= user.getIc() %>"></td>
                        <td><input type="text" name="address" value="<%= user.getAddress() %>"></td>
                        <td class="actions">
                            <input type="hidden" name="userId" value="<%= user.getUserId() %>"/>
                            <button type="submit" name="action" value="Update" class="btn update-btn">Save</button>
                            <button type="submit" name="action" value="Delete" class="btn delete-btn"
                                    onclick="return confirm('Remove this user account? This cannot be undone.');">
                                Remove
                            </button>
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
