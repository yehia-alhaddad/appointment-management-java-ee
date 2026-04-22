package controller;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;
import javax.ejb.EJB;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.RequestDispatcher;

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

        String search = request.getParameter("search");
        List<MyUser> customers = userFacade.findByRole(CUSTOMER_ROLE);

        if (search != null && !search.trim().isEmpty()) {
            String term = search.toLowerCase();
            customers = customers.stream()
                    .filter(u -> u.getUsername() != null && u.getUsername().toLowerCase().contains(term))
                    .collect(Collectors.toList());
            request.setAttribute("search", search);
        }

        request.setAttribute("customerList", customers);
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
            entity.setUsername(param(request, "username"));
            entity.setPassword(param(request, "password"));
            entity.setName(param(request, "name"));
            entity.setEmail(param(request, "email"));
            entity.setPhone(param(request, "phone"));
            entity.setGender(param(request, "gender"));
            entity.setIc(param(request, "ic"));
            entity.setAddress(param(request, "address"));
            userFacade.edit(entity);
            request.setAttribute("message", "Customer updated successfully!");
        } else if ("Delete".equalsIgnoreCase(action)) {
            userFacade.remove(entity);
            request.setAttribute("message", "Customer deleted successfully!");
        } else {
            request.setAttribute("message", "Unsupported action.");
        }

        doGet(request, response);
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
        return "Manages customer records (update/delete/search by username only) and lists all customers.";
    }
}
