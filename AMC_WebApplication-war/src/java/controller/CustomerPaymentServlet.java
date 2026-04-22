package controller;

import java.io.IOException;
import java.util.Date;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.ejb.EJB;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import model.MyAppointment;
import model.MyAppointmentFacade;
import model.Payment;
import model.PaymentFacade;

@WebServlet(name = "CustomerPaymentServlet", urlPatterns = {"/CustomerPaymentServlet"})
public class CustomerPaymentServlet extends HttpServlet {

    @EJB
    private PaymentFacade paymentFacade;

    @EJB
    private MyAppointmentFacade myAppointmentFacade;

    private static final String LIST_VIEW = "CustomerPayment.jsp";
    private static final String RECEIPT_VIEW = "Receipt.jsp";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Completed appointments that still have a pending payment
        List<MyAppointment> completed = myAppointmentFacade.findCompletedNotPaid();

        Map<Long, Payment> paymentMap = new HashMap<>();
        List<MyAppointment> toShow = new ArrayList<>();

        for (MyAppointment app : completed) {
            Payment p = paymentFacade.findByAppointmentIdAndStatus(app.getAppointmentId(), "pending");
            if (p != null) {
                toShow.add(app);
                paymentMap.put(app.getAppointmentId(), p);
            }
        }

        request.setAttribute("appointments", toShow);
        request.setAttribute("paymentMap", paymentMap);
        request.getRequestDispatcher(LIST_VIEW).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = trim(request.getParameter("appointmentId"));
        if (idParam == null || idParam.isEmpty()) {
            request.setAttribute("message", "No appointment selected.");
            doGet(request, response);
            return;
        }

        try {
            Long appointmentId = Long.valueOf(idParam);
            MyAppointment appointment = myAppointmentFacade.find(appointmentId);
            if (appointment == null) {
                request.setAttribute("message", "Appointment not found.");
                doGet(request, response);
                return;
            }

            Payment payment = paymentFacade.findByAppointmentIdAndStatus(appointmentId, "pending");
            if (payment == null) {
                request.setAttribute("message", "No pending payment found.");
                doGet(request, response);
                return;
            }

            // Update payment status
            payment.setStatus("paid");
            payment.setPaymentDate(new Date());
            paymentFacade.edit(payment);

            // Forward to a simple receipt page (printable)
            request.setAttribute("receiptAppointment", appointment);
            request.setAttribute("receiptPayment", payment);
            request.getRequestDispatcher(RECEIPT_VIEW).forward(request, response);

        } catch (NumberFormatException nfe) {
            request.setAttribute("message", "Invalid appointment id.");
            doGet(request, response);
        } catch (Exception ex) {
            request.setAttribute("message", "Error: " + ex.getMessage());
            doGet(request, response);
        }
    }

    private static String trim(String s) {
        return (s == null) ? null : s.trim();
    }

    @Override
    public String getServletInfo() {
        return "Handles customer payments and shows a printable receipt.";
    }
}
