package controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import javax.ejb.EJB;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import model.MyUser;
import model.MyUserFacade;

@WebServlet(name = "ManageEmployeeServlet", urlPatterns = {"/ManageEmployeeServlet"})
public class ManageEmployeeServlet extends HttpServlet {

    @EJB
    private MyUserFacade userRepo;

    private static final String VIEW_PAGE = "ManageEmployee.jsp";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Build a combined list of manager/doctor/staff
        List<MyUser> staff = new ArrayList<>();
        staff.addAll(userRepo.findByRole("manager"));
        staff.addAll(userRepo.findByRole("doctor"));
        staff.addAll(userRepo.findByRole("staff"));

        // Deduplicate in case roles overlap
        staff = uniqueById(staff);

        request.setAttribute("staffList", staff);
        request.getRequestDispatcher(VIEW_PAGE).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = val(request.getParameter("action"));
        Long userId   = asLong(val(request.getParameter("userId")));

        if (userId == null) {
            request.setAttribute("message", "Invalid user id.");
            doGet(request, response);
            return;
        }

        MyUser target = userRepo.find(userId);
        if (target == null || !isStaffRole(target.getRole())) {
            request.setAttribute("message", "User not found or not an employee.");
            doGet(request, response);
            return;
        }

        if ("Update".equalsIgnoreCase(action)) {
            target.setName(val(request.getParameter("name")));
            target.setEmail(val(request.getParameter("email")));
            target.setPhone(val(request.getParameter("phone")));
            userRepo.edit(target);
            request.setAttribute("message", "User updated successfully!");
        } else if ("Delete".equalsIgnoreCase(action)) {
            userRepo.remove(target);
            request.setAttribute("message", "User deleted successfully!");
        } else {
            request.setAttribute("message", "Unsupported action.");
        }

        // Refresh table
        doGet(request, response);
    }

    private static boolean isStaffRole(String role) {
        if (role == null) return false;
        String r = role.toLowerCase(Locale.ROOT);
        return r.equals("manager") || r.equals("doctor") || r.equals("staff");
    }

    private static String val(String s) {
        return (s == null) ? "" : s.trim();
    }

    private static Long asLong(String s) {
        try { return Long.valueOf(s); } catch (Exception e) { return null; }
    }

    private static List<MyUser> uniqueById(List<MyUser> list) {
        Set<Long> seen = new HashSet<>();
        List<MyUser> out = new ArrayList<>();
        for (MyUser u : list) {
            if (u == null || u.getUserId() == null) continue;
            if (seen.add(u.getUserId())) out.add(u);
        }
        return out;
        }
}
