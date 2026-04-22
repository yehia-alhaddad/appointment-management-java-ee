package controller;

import java.io.IOException;
import javax.ejb.EJB;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import model.MyUser;
import model.MyUserFacade;

@WebServlet(name = "ManagerHomeServlet", urlPatterns = {"/ManagerHomeServlet"})
public class ManagerHomeServlet extends HttpServlet {

    @EJB
    private MyUserFacade userFacade;

    private static final String VIEW = "ManagerHome.jsp";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Optional sign-in check (keeps behavior consistent with other pages)
        HttpSession session = request.getSession(false);
        MyUser user = (session == null) ? null : (MyUser) session.getAttribute("user");
        if (user == null) {
            response.sendRedirect("Login.jsp");
            return;
        }

        long managers  = userFacade.countByRole("manager");
        long doctors   = userFacade.countByRole("doctor");
        long staff     = userFacade.countByRole("staff");
        long customers = userFacade.countByRole("customer");
        long total     = userFacade.findAll().size();

        request.setAttribute("managerCount", managers);
        request.setAttribute("doctorCount", doctors);
        request.setAttribute("staffCount", staff);
        request.setAttribute("customerCount", customers);
        request.setAttribute("totalUsers", total);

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
        return "Manager dashboard: aggregates user counts for charts and cards.";
    }
}
