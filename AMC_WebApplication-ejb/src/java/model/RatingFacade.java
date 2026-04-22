package model;

import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

/** Data access helpers for Rating. */
@Stateless
public class RatingFacade extends AbstractFacade<Rating> {

    @PersistenceContext(unitName = "AMC_WebApplication-ejbPU")
    private EntityManager em;

    public RatingFacade() {
        super(Rating.class);
    }

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    /** Checks if a rating already exists for a given appointment entity. */
    public boolean existsByAppointment(MyAppointment appointment) {
        Long cnt = em.createQuery(
                "SELECT COUNT(r) FROM Rating r WHERE r.appointment = :appt", Long.class)
            .setParameter("appt", appointment)
            .getSingleResult();
        return cnt != null && cnt > 0;
    }

    /** Checks if a rating already exists for an appointment id. */
    public boolean existsByAppointmentId(Long appointmentId) {
        Long cnt = em.createQuery(
                "SELECT COUNT(r) FROM Rating r WHERE r.appointment.appointmentId = :aid", Long.class)
            .setParameter("aid", appointmentId)
            .getSingleResult();
        return cnt != null && cnt > 0;
    }

    /** Returns all ratings for appointments handled by the specified doctor. */
    public List<Rating> findByDoctor(MyUser doctor) {
        return em.createQuery(
                "SELECT r FROM Rating r WHERE r.appointment.doctor = :doc",
                Rating.class)
            .setParameter("doc", doctor)
            .getResultList();
    }

    /** Lists recent ratings with related appointment, doctor, customer, and staff loaded. */
    public List<Rating> findAllLatest() {
        return em.createQuery(
                "SELECT r FROM Rating r " +
                "JOIN FETCH r.appointment a " +
                "JOIN FETCH a.doctor " +
                "JOIN FETCH a.customer " +
                "LEFT JOIN FETCH r.staff " +
                "ORDER BY a.appointmentDateTime DESC, r.ratingId DESC",
                Rating.class)
            .getResultList();
    }
}
