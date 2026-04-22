package model;

import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;

/** Persistence operations for Payment. */
@Stateless
public class PaymentFacade extends AbstractFacade<Payment> {

    @PersistenceContext(unitName = "AMC_WebApplication-ejbPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public PaymentFacade() {
        super(Payment.class);
    }

    /** All payments where the given user was either the customer or the doctor. */
    public List<Payment> findByUser(MyUser user) {
        return em.createQuery(
                "SELECT p FROM Payment p " +
                "WHERE p.appointment.customer = :usr OR p.appointment.doctor = :usr",
                Payment.class)
            .setParameter("usr", user)
            .getResultList();
    }

    /** All payments for appointments handled by a specific doctor. */
    public List<Payment> findByDoctor(MyUser doctor) {
        return em.createQuery(
                "SELECT p FROM Payment p WHERE p.appointment.doctor = :doc",
                Payment.class)
            .setParameter("doc", doctor)
            .getResultList();
    }

    /** Single payment for an appointment with a specific status (e.g., 'pending', 'paid'). */
    public Payment findByAppointmentIdAndStatus(Long appointmentId, String status) {
        try {
            return em.createQuery(
                    "SELECT p FROM Payment p " +
                    "WHERE p.appointment.appointmentId = :aid AND p.status = :st",
                    Payment.class)
                .setParameter("aid", appointmentId)
                .setParameter("st", status)
                .getSingleResult();
        } catch (NoResultException ex) {
            return null;
        }
    }
}
