package controller;

import java.io.IOException;
import javax.ejb.EJB;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import model.MyUser;
import model.MyUserFacade;

@WebServlet(name = "RegisterCustomerServlet", urlPatterns = {"/RegisterCustomerServlet"})
public class RegisterCustomerServlet extends HttpServlet {

    @EJB
    private MyUserFacade userFacade;

    private static final String VIEW = "RegisterCustomer.jsp";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Show registration form
        forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Read form inputs
        String name     = v(request.getParameter("name"));
        String username = v(request.getParameter("username"));
        String password = v(request.getParameter("password"));
        String email    = v(request.getParameter("email"));
        String phone    = v(request.getParameter("phone"));
        String ic       = v(request.getParameter("ic"));
        String address  = v(request.getParameter("address"));
        String gender   = v(request.getParameter("gender"));

        // Basic checks
        if (name.isEmpty() || username.isEmpty() || password.isEmpty() || gender.isEmpty()) {
            request.setAttribute("message", "Please complete all required fields.");
            forward(request, response);
            return;
        }

        // Unique username
        if (userFacade.findByUsername(username) != null) {
            request.setAttribute("message", "Username already exists.");
            forward(request, response);
            return;
        }

        // Build entity
        MyUser u = new MyUser();
        u.setName(name);
        u.setUsername(username);
        u.setPassword(password);
        u.setEmail(email);
        u.setPhone(phone);
        u.setIc(ic);
        u.setAddress(address);
        u.setGender(gender);
        u.setRole("customer");

        // Persist user
        userFacade.createUser(u);

        request.setAttribute("message", "Customer registered successfully!");
        forward(request, response);
    }

    private void forward(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher rd = request.getRequestDispatcher(VIEW);
        rd.forward(request, response);
    }

    private String v(String s) {
        return (s == null) ? "" : s.trim();
    }

    @Override
    public String getServletInfo() {
        return "Registers a new customer account.";
    }
}
