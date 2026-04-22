package controller;

import java.io.IOException;
import javax.ejb.EJB;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.RequestDispatcher;
import java.util.List;

import model.MyUser;
import model.MyUserFacade;

@WebServlet(name = "ManageCustomerServlet", urlPatterns = {"/ManageCustomerServlet"})
public class ManageCustomerServlet extends HttpServlet {

    @EJB
    private MyUserFacade userFacade;

    private static final String VIEW = "ManageCustomer.jsp";
    private static final String CUSTOMER_ROLE = "customer";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        attachCustomerList(request);
        RequestDispatcher rd = request.getRequestDispatcher(VIEW);
        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = param(request, "action");
        Long userId   = asLong(param(request, "userId"));

        if (userId == null) {
            request.setAttribute("message", "Invalid user id.");
            doGet(request, response);
            return;
        }

        MyUser entity = userFacade.find(userId);
        if (entity == null || !CUSTOMER_ROLE.equalsIgnoreCase(entity.getRole())) {
            request.setAttribute("message", "Customer not found.");
            doGet(request, response);
            return;
        }

        if ("Update".equalsIgnoreCase(action)) {
            entity.setName(param(request, "name"));
            entity.setEmail(param(request, "email"));
            entity.setPhone(param(request, "phone"));
            userFacade.edit(entity);
            request.setAttribute("message", "Customer updated successfully!");
        } else if ("Delete".equalsIgnoreCase(action)) {
            userFacade.remove(entity);
            request.setAttribute("message", "Customer deleted successfully!");
        } else {
            request.setAttribute("message", "Unsupported action.");
        }

        // Refresh list and forward back to the view
        doGet(request, response);
    }

    private void attachCustomerList(HttpServletRequest request) {
        List<MyUser> customers = userFacade.findByRole(CUSTOMER_ROLE);
        request.setAttribute("customerList", customers);
    }

    private String param(HttpServletRequest req, String name) {
        String v = req.getParameter(name);
        return v == null ? "" : v.trim();
    }

    private Long asLong(String s) {
        try { return Long.valueOf(s); } catch (Exception e) { return null; }
    }

    @Override
    public String getServletInfo() {
        return "Manages customer records (update/delete) and lists all customers.";
    }
}
