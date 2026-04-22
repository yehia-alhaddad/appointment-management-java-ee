package model;

import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

/**
 * Data access for MyAppointment with a few convenience finders used by the app.
 */
@Stateless
public class MyAppointmentFacade extends AbstractFacade<MyAppointment> {

    @PersistenceContext(unitName = "AMC_WebApplication-ejbPU")
    private EntityManager em;

    public MyAppointmentFacade() {
        super(MyAppointment.class);
    }

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    /** Appointments where a user is either the customer or the doctor. */
    public List<MyAppointment> findByUser(MyUser user) {
        return em.createQuery(
                "SELECT a FROM MyAppointment a " +
                "WHERE a.customer = :u OR a.doctor = :u " +
                "ORDER BY a.appointmentDateTime DESC",
                MyAppointment.class)
            .setParameter("u", user)
            .getResultList();
    }

    /** Upcoming items assigned to a doctor that are still booked. */
    public List<MyAppointment> findBookedAppointments(MyUser doctor) {
        return em.createQuery(
                "SELECT a FROM MyAppointment a " +
                "WHERE a.doctor = :d AND LOWER(a.status) = :st " +
                "ORDER BY a.appointmentDateTime ASC",
                MyAppointment.class)
            .setParameter("d", doctor)
            .setParameter("st", MyAppointment.STATUS_BOOKED)
            .getResultList();
    }

    /** Completed visits for a given customer. */
    public List<MyAppointment> findCompletedAppointmentsByCustomer(MyUser customer) {
        return em.createQuery(
                "SELECT a FROM MyAppointment a " +
                "WHERE a.customer = :c AND LOWER(a.status) = :st " +
                "ORDER BY a.appointmentDateTime DESC",
                MyAppointment.class)
            .setParameter("c", customer)
            .setParameter("st", MyAppointment.STATUS_COMPLETED)
            .getResultList();
    }

    /** Completed visits for a customer that have not been rated at all. */
    public List<MyAppointment> findCompletedAppointmentsNotRated(MyUser customer) {
        return em.createQuery(
                "SELECT a FROM MyAppointment a " +
                "WHERE a.customer = :c " +
                "  AND LOWER(a.status) = :st " +
                "  AND a.appointmentId NOT IN (" +
                "       SELECT r.appointment.appointmentId FROM Rating r)" +
                "ORDER BY a.appointmentDateTime DESC",
                MyAppointment.class)
            .setParameter("c", customer)
            .setParameter("st", MyAppointment.STATUS_COMPLETED)
            .getResultList();
    }

    /**
     * Completed and paid visits for a customer that still have no rating.
     * Used by the rating flow to only show eligible rows.
     */
    public List<MyAppointment> findCompletedPaidWithoutRating(MyUser customer) {
        return em.createQuery(
                "SELECT a FROM MyAppointment a " +
                "WHERE a.customer = :c " +
                "  AND LOWER(a.status) = :st " +
                "  AND EXISTS (SELECT p FROM Payment p " +
                "              WHERE p.appointment = a AND LOWER(p.status) = 'paid') " +
                "  AND NOT EXISTS (SELECT r FROM Rating r WHERE r.appointment = a) " +
                "ORDER BY a.appointmentDateTime DESC",
                MyAppointment.class)
            .setParameter("c", customer)
            .setParameter("st", MyAppointment.STATUS_COMPLETED)
            .getResultList();
    }

    /** Completed visits performed by a certain doctor. */
    public List<MyAppointment> findCompletedByDoctor(MyUser doctor) {
        return em.createQuery(
                "SELECT a FROM MyAppointment a " +
                "WHERE a.doctor = :d AND LOWER(a.status) = :st " +
                "ORDER BY a.appointmentDateTime DESC",
                MyAppointment.class)
            .setParameter("d", doctor)
            .setParameter("st", MyAppointment.STATUS_COMPLETED)
            .getResultList();
    }

    /**
     * Completed visits that do not yet have a PAID record attached.
     * A payment could exist in other states (e.g. pending).
     */
    public List<MyAppointment> findCompletedNotPaid() {
        return em.createQuery(
                "SELECT a FROM MyAppointment a " +
                "WHERE LOWER(a.status) = :st " +
                "  AND NOT EXISTS (" +
                "        SELECT p FROM Payment p " +
                "        WHERE p.appointment = a AND LOWER(p.status) = 'paid') " +
                "ORDER BY a.appointmentDateTime DESC",
                MyAppointment.class)
            .setParameter("st", MyAppointment.STATUS_COMPLETED)
            .getResultList();
    }

    /** Completed visits that already have a pending payment entry. */
    public List<MyAppointment> findCompletedWithPendingPayment() {
        return em.createQuery(
                "SELECT a FROM MyAppointment a " +
                "JOIN Payment p ON p.appointment = a " +
                "WHERE LOWER(a.status) = :st AND LOWER(p.status) = 'pending' " +
                "ORDER BY a.appointmentDateTime DESC",
                MyAppointment.class)
            .setParameter("st", MyAppointment.STATUS_COMPLETED)
            .getResultList();
    }
}
