package controller;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.ejb.EJB;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import model.MyAppointment;
import model.MyAppointmentFacade;
import model.MyUser;
import model.MyUserFacade;

@WebServlet(name = "BookAppointmentServlet", urlPatterns = {"/BookAppointmentServlet"})
public class BookAppointmentServlet extends HttpServlet {

    @EJB
    private MyUserFacade userFacade;

    @EJB
    private MyAppointmentFacade appointmentFacade;

    private static final String VIEW = "BookAppointment.jsp";
    private static final String DOCTOR_ROLE = "doctor";
    private static final String CUSTOMER_ROLE = "customer";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        attachUsersAndForward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String customerIdStr = trim(request.getParameter("customerId"));
        String doctorIdStr   = trim(request.getParameter("doctorId"));
        String apptDate      = trim(request.getParameter("appointmentDate"));
        String apptTime      = trim(request.getParameter("appointmentTime"));

        try {
            if (customerIdStr.isEmpty() || doctorIdStr.isEmpty() || apptDate.isEmpty() || apptTime.isEmpty()) {
                request.setAttribute("error", "All fields are required.");
                attachUsersAndForward(request, response);
                return;
            }

            Long customerId = Long.valueOf(customerIdStr);
            Long doctorId   = Long.valueOf(doctorIdStr);

            MyUser customer = userFacade.find(customerId);
            MyUser doctor   = userFacade.find(doctorId);

            if (customer == null || !CUSTOMER_ROLE.equalsIgnoreCase(customer.getRole())) {
                request.setAttribute("error", "Invalid customer selected.");
                attachUsersAndForward(request, response);
                return;
            }
            if (doctor == null || !DOCTOR_ROLE.equalsIgnoreCase(doctor.getRole())) {
                request.setAttribute("error", "Invalid doctor selected.");
                attachUsersAndForward(request, response);
                return;
            }

            Date appointmentDateTime = parseDateTime(apptDate, apptTime);

            MyAppointment appt = new MyAppointment();
            appt.setCustomer(customer);
            appt.setDoctor(doctor);
            appt.setAppointmentDateTime(appointmentDateTime);
            appt.setStatus(MyAppointment.STATUS_BOOKED);

            appointmentFacade.create(appt);

            request.setAttribute("message", "Appointment booked successfully.");
        } catch (NumberFormatException nfe) {
            request.setAttribute("error", "Invalid selection.");
        } catch (ParseException pe) {
            request.setAttribute("error", "Date or time format is invalid.");
        } catch (Exception ex) {
            request.setAttribute("error", "Failed to book appointment: " + ex.getMessage());
        }

        attachUsersAndForward(request, response);
    }

    private Date parseDateTime(String datePart, String timePart) throws ParseException {
        String iso = datePart + "T" + timePart;
        return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm").parse(iso);
    }

    private void attachUsersAndForward(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<MyUser> doctorList = userFacade.findByRole(DOCTOR_ROLE);
        List<MyUser> customerList = userFacade.findByRole(CUSTOMER_ROLE);
        request.setAttribute("doctorList", doctorList);
        request.setAttribute("customerList", customerList);
        RequestDispatcher rd = request.getRequestDispatcher(VIEW);
        rd.forward(request, response);
    }

    private String trim(String s) {
        return (s == null) ? "" : s.trim();
    }

    @Override
    public String getServletInfo() {
        return "Counter staff assist customers by booking appointments.";
    }
}
