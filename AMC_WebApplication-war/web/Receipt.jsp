<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.MyAppointment,model.Payment"%>
<%
    MyAppointment appt = (MyAppointment) request.getAttribute("receiptAppointment");
    Payment pay = (Payment) request.getAttribute("receiptPayment");
    if (appt == null || pay == null) {
%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Receipt</title></head>
<body>
    <p>Receipt data is not available.</p>
    <p><a href="CustomerPaymentServlet">Back</a></p>
</body>
</html>
<%
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Receipt</title>
    <style>
        body { font-family: Arial, sans-serif; background:#f7f9fb; margin:0; padding:24px; }
        .wrap { max-width: 720px; margin: 0 auto; background:#fff; border:1px solid #e5e7eb; border-radius:8px; padding:24px; }
        h1 { margin: 0 0 16px 0; font-size: 22px; }
        .meta { margin: 6px 0; }
        .line { height:1px; background:#e5e7eb; margin:16px 0; border:0; }
        .btns { display:flex; gap:10px; margin-top:16px; }
        .btn { padding:10px 14px; border:1px solid #cbd5e1; background:#f8fafc; border-radius:6px; cursor:pointer; }
        .btn:hover { background:#eef2f7; }
        .key { color:#475569; width:170px; display:inline-block; }
        .val { color:#0f172a; }
    </style>
</head>
<body>
<div class="wrap">
    <h1>AMC Medical Centre — Receipt</h1>
    <div class="meta"><span class="key">Customer:</span> <span class="val"><%= appt.getCustomer().getName() %></span></div>
    <div class="meta"><span class="key">Appointment ID:</span> <span class="val"><%= appt.getAppointmentId() %></span></div>
    <div class="meta"><span class="key">Doctor:</span> <span class="val">Dr. <%= appt.getDoctor().getName() %></span></div>
    <div class="meta"><span class="key">Appointment Date:</span> <span class="val"><%= appt.getAppointmentDateTime() %></span></div>

    <hr class="line"/>

    <div class="meta"><span class="key">Amount Paid:</span> 
        <span class="val">RM <%= (pay.getAmount() == null ? "0.00" : pay.getAmount()) %></span></div>
    <div class="meta"><span class="key">Payment Date:</span> 
        <span class="val"><%= pay.getPaymentDate() %></span></div>
    <div class="meta"><span class="key">Status:</span> 
        <span class="val"><%= pay.getStatus() %></span></div>

    <hr class="line"/>
    <p>Thank you for visiting AMC Medical Centre.</p>

    <div class="btns">
        <button onclick="window.print()" class="btn">Print</button>
        <a href="CustomerPaymentServlet" class="btn" style="text-decoration:none;display:inline-block;">Back</a>
    </div>
</div>
</body>
</html>
