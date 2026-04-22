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
import model.MyUserFacade;
import model.Rating;
import model.RatingFacade;

@WebServlet(name = "CustomerRatingServlet", urlPatterns = {"/CustomerRatingServlet"})
public class CustomerRatingServlet extends HttpServlet {

    @EJB
    private RatingFacade ratingFacade;

    @EJB
    private MyUserFacade userFacade;

    @EJB
    private MyAppointmentFacade appointmentFacade;

    private static final String VIEW = "CustomerRating.jsp";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        MyUser customer = currentUser(req.getSession(false));
        if (customer == null) {
            resp.sendRedirect("Login.jsp");
            return;
        }

        // Appointments eligible to rate (completed, paid, no rating yet)
        List<MyAppointment> toRate = appointmentFacade.findCompletedPaidWithoutRating(customer);

        // Optional: staff list to attribute a staff rating (may be null in the view)
        List<MyUser> staffList = userFacade.findAllStaff();

        // Expose under both keys for JSP compatibility
        req.setAttribute("appointmentsToRate", toRate);
        req.setAttribute("appointments", toRate);
        req.setAttribute("staffList", staffList);

        RequestDispatcher rd = req.getRequestDispatcher(VIEW);
        rd.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        MyUser customer = currentUser(req.getSession(false));
        if (customer == null) {
            resp.sendRedirect("Login.jsp");
            return;
        }

        Long appointmentId = asLong(req.getParameter("appointmentId"));
        Integer doctorRating = asInt(req.getParameter("doctorRating"));
        Integer staffRating  = asInt(req.getParameter("staffRating"));
        String comment       = trim(req.getParameter("comment"));
        String staffIdParam  = trim(req.getParameter("staffId")); // may be empty

        if (appointmentId == null || doctorRating == null || staffRating == null) {
            resp.sendRedirect("CustomerRatingServlet"); // missing fields
            return;
        }

        // Accept 1–5 (works with star/radio UIs)
        if (!inRange(doctorRating, 1, 5) || !inRange(staffRating, 1, 5)) {
            resp.sendRedirect("CustomerRatingServlet");
            return;
        }

        // Avoid duplicate submission per appointment
        if (ratingFacade.existsByAppointmentId(appointmentId)) {
            resp.sendRedirect("CustomerRatingServlet");
            return;
        }

        MyAppointment appt = appointmentFacade.find(appointmentId);
        if (appt == null || appt.getCustomer() == null ||
            !appt.getCustomer().getUserId().equals(customer.getUserId())) {
            resp.sendRedirect("CustomerRatingServlet");
            return;
        }

        // Staff selection is optional
        MyUser staff = null;
        if (!staffIdParam.isEmpty()) {
            Long staffId = asLong(staffIdParam);
            if (staffId != null) {
                staff = userFacade.find(staffId);
            }
        }

        // Persist rating
        Rating r = new Rating();
        r.setAppointment(appt);
        r.setDoctorRating(doctorRating);
        r.setStaffRating(staffRating);
        r.setComment(comment);
        r.setStaff(staff);
        ratingFacade.create(r);

        resp.sendRedirect("CustomerRatingServlet?success=1");
    }

    private MyUser currentUser(HttpSession session) {
        return (session == null) ? null : (MyUser) session.getAttribute("user");
    }

    private String trim(String s) {
        return (s == null) ? "" : s.trim();
    }

    private Integer asInt(String s) {
        try { return Integer.valueOf(s); } catch (Exception e) { return null; }
    }

    private Long asLong(String s) {
        try { return Long.valueOf(s); } catch (Exception e) { return null; }
    }

    private boolean inRange(int v, int min, int max) {
        return v >= min && v <= max;
    }

    @Override
    public String getServletInfo() {
        return "Captures customer ratings for completed, paid appointments.";
    }
}
