package controller;

import java.io.IOException;
import java.util.Date;
import java.util.List;
import javax.ejb.EJB;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import model.MyAppointment;
import model.MyAppointmentFacade;
import model.MyUser;
import model.Payment;
import model.PaymentFacade;

@WebServlet(name = "AssignedAppointmentsServlet", urlPatterns = {"/AssignedAppointmentsServlet"})
public class AssignedAppointmentsServlet extends HttpServlet {

    @EJB
    private MyAppointmentFacade appointmentFacade;

    @EJB
    private PaymentFacade paymentFacade;

    private static final String VIEW = "AssignedAppointments.jsp";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Obtain the signed-in doctor from session
        HttpSession session = request.getSession(false);
        MyUser doctor = (session != null) ? (MyUser) session.getAttribute("user") : null;

        if (doctor == null) {
            response.sendRedirect("Login.jsp");
            return;
        }

        // Fetch all booked appointments assigned to this doctor
        List<MyAppointment> items = appointmentFacade.findBookedAppointments(doctor);
        request.setAttribute("appointments", items);

        RequestDispatcher rd = request.getRequestDispatcher(VIEW);
        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Expect one appointment submission per POST (button carries the id)
        String idParam = request.getParameter("appointmentId");
        if (idParam == null || idParam.isEmpty()) {
            response.sendRedirect("AssignedAppointmentsServlet?error=missingId");
            return;
        }

        try {
            Long apptId = Long.parseLong(idParam);
            String amountParam = request.getParameter("amount_" + apptId);
            String feedbackParam = request.getParameter("feedback_" + apptId);

            // Parse amount
            double amount = Double.parseDouble(amountParam);

            // Load and update appointment
            MyAppointment appt = appointmentFacade.find(apptId);
            appt.setStatus("completed");
            appt.setFeedback((feedbackParam != null && !feedbackParam.trim().isEmpty()) ? feedbackParam.trim() : null);
            appointmentFacade.edit(appt);

            // Create a pending payment record for counter staff to collect
            Payment pay = new Payment();
            pay.setAppointment(appt);
            pay.setAmount(amount);
            pay.setStatus("pending");
            pay.setPaymentDate(new Date());
            paymentFacade.create(pay);

            response.sendRedirect("AssignedAppointmentsServlet?success=1");
        } catch (NumberFormatException nfe) {
            response.sendRedirect("AssignedAppointmentsServlet?error=badNumber");
        } catch (Exception ex) {
            // Any persistence or unexpected errors are handled with a generic flag
            response.sendRedirect("AssignedAppointmentsServlet?error=1");
        }
    }

    @Override
    public String getServletInfo() {
        return "Lists assigned appointments to a doctor and records charges/feedback for completion.";
    }
}
