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
import model.RatingFacade;

@WebServlet(name = "CustomerHistoryServlet", urlPatterns = {"/CustomerHistoryServlet"})
public class CustomerHistoryServlet extends HttpServlet {

    @EJB
    private MyAppointmentFacade apptRepo;

    @EJB
    private PaymentFacade payRepo;

    // Kept for consistency with the existing application (not used here directly)
    @EJB
    private RatingFacade ratingRepo;

    private static final String VIEW = "CustomerHistory.jsp";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        MyUser signedIn = currentUser(request.getSession(false));
        if (signedIn == null) {
            response.sendRedirect("Login.jsp");
            return;
        }

        // Appointments and payments tied to this user
        List<MyAppointment> appointments = apptRepo.findByUser(signedIn);
        List<Payment> payments = payRepo.findByUser(signedIn);

        request.setAttribute("appointments", appointments);
        request.setAttribute("payments", payments);

        RequestDispatcher rd = request.getRequestDispatcher(VIEW);
        rd.forward(request, response);
    }

    // POST not used for mutations here; route to the same view
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    private MyUser currentUser(HttpSession session) {
        return (session == null) ? null : (MyUser) session.getAttribute("user");
    }

    @Override
    public String getServletInfo() {
        return "Displays a customer's appointments and related payments.";
    }
}
