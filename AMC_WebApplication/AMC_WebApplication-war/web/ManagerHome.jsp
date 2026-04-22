<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Manager Dashboard</title>
    <link rel="stylesheet" href="css/ManagerHome.css">

    <!-- Google Charts loader -->
    <script type="text/javascript" src="https://www.gstatic.com/charts/loader.js"></script>
    <script>
        // Load and render once the library is ready
        google.charts.load("current", { packages: ["corechart"] });
        google.charts.setOnLoadCallback(init);

        function init() {
            drawChart();
            // Throttle redraw on resize for smoother UX
            let t;
            window.addEventListener('resize', function() {
                clearTimeout(t);
                t = setTimeout(drawChart, 150);
            });
        }

        function drawChart() {
            var data = google.visualization.arrayToDataTable([
                ['Role', 'Count'],
                ['Manager', ${managerCount}],
                ['Doctor', ${doctorCount}],
                ['Staff', ${staffCount}],
                ['Customer', ${customerCount}]
            ]);

            var container = document.getElementById('roleChart');
            var options = {
                title: 'Users by Role',
                pieHole: 0.45,
                width: container.clientWidth,
                height: 420,
                chartArea: { left: 40, top: 50, width: '92%', height: '78%' },
                // Fresh palette to distinguish from the original
                colors: ['#0E7490', '#10B981', '#F59E0B', '#6366F1'],
                legend: { position: 'bottom' }
            };

            var chart = new google.visualization.PieChart(container);
            chart.draw(data, options);
        }
    </script>
</head>
<body>

    <%@ include file="SideNav/ManagerSideNav.jsp" %>

    <div class="main-content">
        <h2>Manager Overview</h2>

        <!-- Summary tiles -->
        <div class="card-container">
            <div class="card">
                <h3>${totalUsers}</h3>
                <p>All Users</p>
            </div>
            <div class="card">
                <h3>${managerCount}</h3>
                <p>Managers</p>
            </div>
            <div class="card">
                <h3>${doctorCount}</h3>
                <p>Doctors</p>
            </div>
            <div class="card">
                <h3>${staffCount}</h3>
                <p>Counter Staff</p>
            </div>
            <div class="card">
                <h3>${customerCount}</h3>
                <p>Customers</p>
            </div>
        </div>

        <!-- Donut chart -->
        <div id="roleChart"></div>
    </div>
</body>
</html>
