package controller;

import java.io.IOException;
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
import model.Rating;
import model.RatingFacade;

@WebServlet(name = "DoctorHistoryServlet", urlPatterns = {"/DoctorHistoryServlet"})
public class DoctorHistoryServlet extends HttpServlet {

    @EJB
    private RatingFacade ratingRepo;

    @EJB
    private PaymentFacade paymentRepo;

    @EJB
    private MyAppointmentFacade appointmentRepo;

    private static final String VIEW = "DoctorHistory.jsp";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get current user from the session
        HttpSession session = request.getSession(false);
        MyUser doctor = (session == null) ? null : (MyUser) session.getAttribute("user");

        if (doctor == null) {
            response.sendRedirect("Login.jsp");
            return;
        }

        // Load completed appointments, related payments, and received ratings
        List<MyAppointment> appointments = appointmentRepo.findCompletedByDoctor(doctor);
        List<Payment> payments = paymentRepo.findByDoctor(doctor);
        List<Rating> ratings = ratingRepo.findByDoctor(doctor);

        request.setAttribute("appointments", appointments);
        request.setAttribute("payments", payments);
        request.setAttribute("ratings", ratings);

        RequestDispatcher rd = request.getRequestDispatcher(VIEW);
        rd.forward(request, response);
    }

    // POST is not used for data changes here; reuse GET to show the history
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Displays a doctor's completed appointments, payments, and ratings.";
    }
}
