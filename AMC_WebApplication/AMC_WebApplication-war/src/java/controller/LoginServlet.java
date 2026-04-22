package controller;

import java.io.IOException;
import javax.ejb.EJB;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import model.MyUser;
import model.MyUserFacade;

@WebServlet(name = "LoginServlet", urlPatterns = {"/LoginServlet"})
public class LoginServlet extends HttpServlet {

    @EJB
    private MyUserFacade myUserFacade;

    private static final String LOGIN_VIEW = "Login.jsp";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Show the login page on GET
        request.getRequestDispatcher(LOGIN_VIEW).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Read credentials
        String username = trim(request.getParameter("username"));
        String password = trim(request.getParameter("password"));

        // Authenticate
        MyUser user = myUserFacade.login(username, password);

        if (user == null) {
            request.setAttribute("error", "Invalid username or password.");
            request.getRequestDispatcher(LOGIN_VIEW).forward(request, response);
            return;
        }

        // Create session and store the signed-in user
        HttpSession session = request.getSession(true);
        session.setAttribute("user", user);

        // Route based on role
        String role = (user.getRole() == null) ? "" : user.getRole().toLowerCase();
        switch (role) {
            case "manager":
                response.sendRedirect("ManagerHomeServlet");
                break;
            case "staff":
                response.sendRedirect("BookAppointmentServlet");
                break;
            case "doctor":
                response.sendRedirect("AssignedAppointmentsServlet");
                break;
            case "customer":
                response.sendRedirect("CustomerHistory.jsp");
                break;
            default:
                // Unknown role: clear session and return to login
                session.invalidate();
                request.setAttribute("error", "Your account role is not recognized.");
                request.getRequestDispatcher(LOGIN_VIEW).forward(request, response);
        }
    }

    private String trim(String s) {
        return (s == null) ? "" : s.trim();
    }

    @Override
    public String getServletInfo() {
        return "Authenticates users and redirects them according to their role.";
    }
}
