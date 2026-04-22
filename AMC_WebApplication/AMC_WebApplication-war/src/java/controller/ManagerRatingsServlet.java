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
import model.RatingFacade;

@WebServlet(name = "ManagerRatingsServlet", urlPatterns = {"/ManagerRatingsServlet"})
public class ManagerRatingsServlet extends HttpServlet {

    @EJB
    private RatingFacade ratingFacade;

    private static final String VIEW = "ManagerRatings.jsp";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Ensure user is signed in (aligns with other pages)
        HttpSession session = request.getSession(false);
        MyUser user = (session == null) ? null : (MyUser) session.getAttribute("user");
        if (user == null) {
            response.sendRedirect("Login.jsp");
            return;
        }

        // Load latest ratings list for display
        List<Rating> ratings = ratingFacade.findAllLatest();
        request.setAttribute("ratings", ratings);

        RequestDispatcher rd = request.getRequestDispatcher(VIEW);
        rd.forward(request, response);
    }

    // No mutations on POST; reuse the listing
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Displays customer ratings for manager review.";
    }
}
