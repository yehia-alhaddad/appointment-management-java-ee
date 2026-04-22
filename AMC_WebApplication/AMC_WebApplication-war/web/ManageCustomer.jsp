<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="model.MyUser"%>

<%
    List<MyUser> customerList = (List<MyUser>) request.getAttribute("customerList");
    String message = (String) request.getAttribute("message");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Customers</title>
    <link rel="stylesheet" href="css/ManageCustomer.css">
</head>
<body>
    <%@ include file="SideNav/CounterStaffSideNav.jsp" %>

    <div class="main-content">
        <h2>Customers</h2>

        <% if (message != null) { %>
            <p class="success-message"><%= message %></p>
        <% } %>

        <table>
            <thead>
                <tr>
                    <th>User ID</th>
                    <th>Full Name</th>
                    <th>Email Address</th>
                    <th>Phone</th>
                    <th>Manage</th>
                </tr>
            </thead>
            <tbody>
            <% if (customerList != null) {
                   for (MyUser user : customerList) { %>
                <tr>
                    <form action="ManageCustomerServlet" method="post">
                        <td><%= user.getUsername() %></td>
                        <td>
                            <input type="text"
                                   name="name"
                                   value="<%= user.getName() %>"
                                   required
                                   placeholder="Enter full name">
                        </td>
                        <td>
                            <input type="email"
                                   name="email"
                                   value="<%= user.getEmail() %>"
                                   placeholder="name@example.com">
                        </td>
                        <td>
                            <input type="text"
                                   name="phone"
                                   value="<%= user.getPhone() %>"
                                   placeholder="e.g. 012-3456789">
                        </td>
                        <td class="actions">
                            <input type="hidden" name="userId" value="<%= user.getUserId() %>"/>
                            <!-- Show different text but submit the same values expected by your servlet -->
                            <button type="submit" name="action" value="Update" class="btn update-btn" aria-label="Save changes">Save</button>
                            <button type="submit" name="action" value="Delete" class="btn delete-btn"
                                    onclick="return confirm('Remove this customer? This cannot be undone.');"
                                    aria-label="Remove customer">Remove</button>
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
