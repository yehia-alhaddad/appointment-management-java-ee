package controller;

import java.io.IOException;
import java.util.*;
import javax.ejb.EJB;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import model.*;

@WebServlet(name = "ManagerReportServlet", urlPatterns = {"/ManagerReportServlet"})
public class ManagerReportServlet extends HttpServlet {

    @EJB
    private MyUserFacade userFacade;

    @EJB
    private MyAppointmentFacade appointmentFacade;

    @EJB
    private PaymentFacade paymentFacade;

    @EJB
    private RatingFacade ratingFacade;

    private static final String VIEW = "ManagerReport.jsp";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        MyUser user = (session == null) ? null : (MyUser) session.getAttribute("user");
        if (user == null || !"manager".equalsIgnoreCase(user.getRole())) {
            response.sendRedirect("Login.jsp");
            return;
        }

        // === 1. User Statistics ===
        long managerCount = userFacade.countByRole("manager");
        long doctorCount = userFacade.countByRole("doctor");
        long staffCount   = userFacade.countByRole("staff");
        long customerCount= userFacade.countByRole("customer");
        long totalUsers   = managerCount + doctorCount + staffCount + customerCount;

        request.setAttribute("managerCount", managerCount);
        request.setAttribute("doctorCount", doctorCount);
        request.setAttribute("staffCount", staffCount);
        request.setAttribute("customerCount", customerCount);
        request.setAttribute("totalUsers", totalUsers);

        // === 2. Appointment Stats ===
        List<MyAppointment> allAppointments = appointmentFacade.findAll();
        long totalAppointments   = allAppointments.size();
        long completedAppointments = allAppointments.stream().filter(MyAppointment::isCompleted).count();
        long bookedAppointments    = allAppointments.stream().filter(MyAppointment::isBooked).count();

        request.setAttribute("totalAppointments", totalAppointments);
        request.setAttribute("completedAppointments", completedAppointments);
        request.setAttribute("bookedAppointments", bookedAppointments);

        // === 3. Payment Stats ===
        List<Payment> allPayments = paymentFacade.findAll();
        double totalRevenue = allPayments.stream()
                .filter(p -> "paid".equalsIgnoreCase(p.getStatus()))
                .mapToDouble(p -> p.getAmount() == null ? 0.0 : p.getAmount())
                .sum();

        long paidPayments = allPayments.stream()
                .filter(p -> "paid".equalsIgnoreCase(p.getStatus()))
                .count();
        long pendingPayments = allPayments.stream()
                .filter(p -> "pending".equalsIgnoreCase(p.getStatus()))
                .count();

        request.setAttribute("totalRevenue", totalRevenue);
        request.setAttribute("paidPayments", paidPayments);
        request.setAttribute("pendingPayments", pendingPayments);

        // === 4. Ratings & Feedback ===
        List<Rating> ratings = ratingFacade.findAllLatest();
        double avgDoctorScore = ratings.stream()
                .mapToInt(Rating::getDoctorRating)
                .average().orElse(0.0);
        double avgStaffScore = ratings.stream()
                .mapToInt(Rating::getStaffRating)
                .average().orElse(0.0);

        request.setAttribute("ratings", ratings);
        request.setAttribute("avgDoctorScore", avgDoctorScore);
        request.setAttribute("avgStaffScore", avgStaffScore);

        // Forward to JSP
        RequestDispatcher rd = request.getRequestDispatcher(VIEW);
        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
