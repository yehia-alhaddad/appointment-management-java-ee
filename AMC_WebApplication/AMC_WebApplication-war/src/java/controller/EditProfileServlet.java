package controller;

import java.io.IOException;
import javax.ejb.EJB;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import model.MyUser;
import model.MyUserFacade;

@WebServlet(name = "EditProfileServlet", urlPatterns = {"/EditProfileServlet"})
public class EditProfileServlet extends HttpServlet {

    @EJB
    private MyUserFacade myUserFacade;

    private static final String CUSTOMER_PAGE = "EditProfileCustomer.jsp";
    private static final String DOCTOR_PAGE   = "EditProfileDoctor.jsp";
    private static final String MANAGER_PAGE  = "EditProfileManager.jsp";
    private static final String STAFF_PAGE    = "EditProfileCounterStaff.jsp";
    private static final String FALLBACK_PAGE = "EditProfile.jsp";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        MyUser user = (session == null) ? null : (MyUser) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect("Login.jsp");
            return;
        }

        request.setAttribute("user", user);
        forwardToRolePage(user.getRole(), request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        MyUser user = (session == null) ? null : (MyUser) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect("Login.jsp");
            return;
        }

        // Read form fields
        String name    = trim(request.getParameter("name"));
        String email   = trim(request.getParameter("email"));
        String phone   = trim(request.getParameter("phone"));
        String address = trim(request.getParameter("address"));

        // Update entity
        user.setName(name);
        user.setEmail(email);
        user.setPhone(phone);
        user.setAddress(address);

        // Persist changes
        myUserFacade.edit(user);

        // Keep attributes for the view
        request.setAttribute("user", user);
        request.setAttribute("message", "Profile updated successfully!");

        forwardToRolePage(user.getRole(), request, response);
    }

    private void forwardToRolePage(String role, HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String page = resolvePage(role);
        RequestDispatcher rd = request.getRequestDispatcher(page);
        rd.forward(request, response);
    }

    private String resolvePage(String role) {
        if (role == null) return FALLBACK_PAGE;
        switch (role.toLowerCase()) {
            case "customer": return CUSTOMER_PAGE;
            case "doctor":   return DOCTOR_PAGE;
            case "manager":  return MANAGER_PAGE;
            case "staff":    return STAFF_PAGE; // counter staff page
            default:         return FALLBACK_PAGE;
        }
    }

    private String trim(String s) {
        return (s == null) ? "" : s.trim();
    }

    @Override
    public String getServletInfo() {
        return "Loads and updates the signed-in user's profile.";
    }
}
