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
        attachDoctorsAndForward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String customerUsername = trim(request.getParameter("customerUsername"));
        String doctorIdStr       = trim(request.getParameter("doctorId"));
        String apptDate          = trim(request.getParameter("appointmentDate"));
        String apptTime          = trim(request.getParameter("appointmentTime"));

        try {
            // Basic parameter checks
            if (customerUsername.isEmpty() || doctorIdStr.isEmpty() || apptDate.isEmpty() || apptTime.isEmpty()) {
                request.setAttribute("error", "All fields are required.");
                attachDoctorsAndForward(request, response);
                return;
            }

            Long doctorId = Long.valueOf(doctorIdStr);

            // Lookup users
            MyUser customer = userFacade.findByUsername(customerUsername);
            MyUser doctor   = userFacade.find(doctorId);

            // Role & existence validation
            if (customer == null || !CUSTOMER_ROLE.equalsIgnoreCase(customer.getRole())) {
                request.setAttribute("error", "Invalid customer username.");
                attachDoctorsAndForward(request, response);
                return;
            }
            if (doctor == null || !DOCTOR_ROLE.equalsIgnoreCase(doctor.getRole())) {
                request.setAttribute("error", "Invalid doctor selection.");
                attachDoctorsAndForward(request, response);
                return;
            }

            // Parse combined date/time
            Date appointmentDateTime = parseDateTime(apptDate, apptTime);

            // Persist appointment
            MyAppointment appt = new MyAppointment();
            appt.setCustomer(customer);
            appt.setDoctor(doctor);
            appt.setAppointmentDateTime(appointmentDateTime);
            appt.setStatus("booked");

            appointmentFacade.create(appt);

            request.setAttribute("message", "Appointment booked successfully.");
        } catch (NumberFormatException nfe) {
            request.setAttribute("error", "Doctor selection is invalid.");
        } catch (ParseException pe) {
            request.setAttribute("error", "Date or time format is invalid.");
        } catch (Exception ex) {
            request.setAttribute("error", "Failed to book appointment: " + ex.getMessage());
        }

        attachDoctorsAndForward(request, response);
    }

    // Combine date and time into a single Date object (expects 24h format)
    private Date parseDateTime(String datePart, String timePart) throws ParseException {
        String iso = datePart + "T" + timePart;
        return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm").parse(iso);
    }

    // Utility to refresh the doctor list and forward to the booking page
    private void attachDoctorsAndForward(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<MyUser> doctorList = userFacade.findByRole(DOCTOR_ROLE);
        request.setAttribute("doctorList", doctorList);
        RequestDispatcher rd = request.getRequestDispatcher(VIEW);
        rd.forward(request, response);
    }

    private String trim(String s) {
        return (s == null) ? "" : s.trim();
    }

    @Override
    public String getServletInfo() {
        return "Creates booked appointments for customers with selected doctors.";
    }
}
