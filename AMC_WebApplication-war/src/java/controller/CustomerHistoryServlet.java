package controller;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;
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

@WebServlet(name = "CustomerHistoryServlet", urlPatterns = {"/CustomerHistoryServlet"})
public class CustomerHistoryServlet extends HttpServlet {

    @EJB
    private MyAppointmentFacade apptRepo;

    @EJB
    private PaymentFacade payRepo;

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

        // 1. Appointments for this customer
        List<MyAppointment> appointments = apptRepo.findByUser(signedIn);

        // 2. Payments for this customer
        List<Payment> payments = payRepo.findByUser(signedIn);

        // 3. Ratings authored by this customer (filter from all ratings)
        List<Rating> ratings = ratingRepo.findAllLatest()
                .stream()
                .filter(r -> r.getAppointment() != null
                          && r.getAppointment().getCustomer() != null
                          && r.getAppointment().getCustomer().getUserId()
                                 .equals(signedIn.getUserId()))
                .collect(Collectors.toList());

        // Put into request scope
        request.setAttribute("appointments", appointments);
        request.setAttribute("payments", payments);
        request.setAttribute("ratings", ratings);

        RequestDispatcher rd = request.getRequestDispatcher(VIEW);
        rd.forward(request, response);
    }

    // POST just calls GET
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
        return "Displays a customer's appointments, payments, and past ratings.";
    }
}
