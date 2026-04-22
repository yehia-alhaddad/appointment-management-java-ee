package controller;

import java.io.IOException;
import java.util.List;
import javax.ejb.EJB;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import model.MyUser;
import model.Rating;
import model.MyAppointment;
import model.RatingFacade;
import model.MyAppointmentFacade;

@WebServlet(name = "ManagerRatingsServlet", urlPatterns = {"/ManagerRatingsServlet"})
public class ManagerRatingsServlet extends HttpServlet {

    @EJB
    private RatingFacade ratingFacade;

    @EJB
    private MyAppointmentFacade appointmentFacade;

    private static final String VIEW = "ManagerRatings.jsp";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        MyUser user = (session == null) ? null : (MyUser) session.getAttribute("user");
        if (user == null) {
            response.sendRedirect("Login.jsp");
            return;
        }

        // Load both appointments and ratings
        List<MyAppointment> appointments = appointmentFacade.findAll();
        List<Rating> ratings = ratingFacade.findAllLatest();

        request.setAttribute("appointments", appointments);
        request.setAttribute("ratings", ratings);

        RequestDispatcher rd = request.getRequestDispatcher(VIEW);
        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Displays all appointments and customer feedback for manager review.";
    }
}
