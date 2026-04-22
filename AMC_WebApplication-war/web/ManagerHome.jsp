<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Manager Dashboard</title>
    <link rel="stylesheet" href="css/ManagerHome.css">

    <!-- Load Google Charts -->
    <script type="text/javascript" src="https://www.gstatic.com/charts/loader.js"></script>
    <script>
        google.charts.load("current", { packages: ["corechart"] });
        google.charts.setOnLoadCallback(init);

        function init() {
            drawChart();
            let t;
            window.addEventListener('resize', function() {
                clearTimeout(t);
                t = setTimeout(drawChart, 150);
            });
        }

        function drawChart() {
            var data = google.visualization.arrayToDataTable([
                ['Role', 'Users', { role: 'style' }],
                ['Manager',  ${managerCount},  '#60A5FA'], // Soft Blue
                ['Doctor',   ${doctorCount},   '#F87171'], // Soft Red
                ['Staff',    ${staffCount},    '#FBBF24'], // Soft Amber
                ['Customer', ${customerCount}, '#34D399']  // Soft Green
            ]);

            var options = {
                title: 'Users by Role',
                animation: { startup: true, duration: 900, easing: 'out' },
                width: '100%',
                height: 420,
                chartArea: { left: 60, top: 50, width: '85%', height: '70%' },
                bar: { groupWidth: '60%' },
                legend: { position: 'none' },
                hAxis: { title: 'Role', textStyle: { fontSize: 13 } },
                vAxis: { title: 'Count', minValue: 0 }
            };

            var chart = new google.visualization.ColumnChart(document.getElementById('roleChart'));
            chart.draw(data, options);
        }
    </script>
</head>
<body>

    <%@ include file="SideNav/ManagerSideNav.jsp" %>

    <div class="main-content">
        <h2>Manager Dashboard</h2>

        <!-- 🔹 Quick Actions -->
        <div class="section">
            <h3>Quick Actions</h3>
            <div class="quick-actions">
                <a href="EditProfilemanager.jsp" class="quick-card">👤 Edit My Profile</a>
                <a href="RegisterUser.jsp" class="quick-card">📝 Add Users</a>
                <a href="ManageEmployeeServlet" class="quick-card">📅 Manage Employees</a>
                <a href="ManagerRatingsServlet" class="quick-card">⭐ View Service Ratings</a>
                <a href="ManagerReportServlet" class="quick-card">📊 Manager Reports</a>
            </div>
        </div>

        <!-- 🔹 Users Breakdown Chart -->
        <div class="section">
            <h3>Users Breakdown</h3>
            <div id="roleChart"></div>
        </div>
    </div>

</body>
</html>
