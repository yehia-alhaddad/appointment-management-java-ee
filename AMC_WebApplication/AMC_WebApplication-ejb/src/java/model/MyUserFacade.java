package model;

import java.util.List;
import java.util.Locale;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;

/** Data access helpers for MyUser. */
@Stateless
public class MyUserFacade extends AbstractFacade<MyUser> {

    @PersistenceContext(unitName = "AMC_WebApplication-ejbPU")
    private EntityManager em;

    public MyUserFacade() {
        super(MyUser.class);
    }

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    /** Username/password lookup for sign-in. */
    public MyUser login(String username, String password) {
        if (username == null || password == null) return null;
        try {
            return em.createQuery(
                    "SELECT u FROM MyUser u " +
                    "WHERE LOWER(u.username) = :u AND u.password = :p",
                    MyUser.class)
                .setParameter("u", username.trim().toLowerCase(Locale.ROOT))
                .setParameter("p", password.trim())
                .getSingleResult();
        } catch (NoResultException ex) {
            return null;
        }
    }

    /** Persist a new user. */
    public void createUser(MyUser user) {
        em.persist(user);
    }

    /** Find by username (case-insensitive). */
    public MyUser findByUsername(String username) {
        if (username == null) return null;
        try {
            return em.createQuery(
                    "SELECT u FROM MyUser u WHERE LOWER(u.username) = :u",
                    MyUser.class)
                .setParameter("u", username.trim().toLowerCase(Locale.ROOT))
                .getSingleResult();
        } catch (NoResultException ex) {
            return null;
        }
    }

    /** List users by role (case-insensitive). */
    public List<MyUser> findByRole(String role) {
        String r = role == null ? "" : role.trim().toLowerCase(Locale.ROOT);
        return em.createQuery(
                "SELECT u FROM MyUser u " +
                "WHERE LOWER(u.role) = :r ORDER BY u.name",
                MyUser.class)
            .setParameter("r", r)
            .getResultList();
    }

    /** Backward-compatible alias. */
    public List<MyUser> findUsersByRole(String role) {
        return findByRole(role);
    }

    /** Convenience for staff listing. */
    public List<MyUser> findAllStaff() {
        return findByRole("staff");
    }

    /** Count users for a role. */
    public Long countByRole(String role) {
        String r = role == null ? "" : role.trim().toLowerCase(Locale.ROOT);
        return em.createQuery(
                "SELECT COUNT(u) FROM MyUser u WHERE LOWER(u.role) = :r",
                Long.class)
            .setParameter("r", r)
            .getSingleResult();
    }

    /** Update user. */
    @Override
    public void edit(MyUser user) {
        em.merge(user);
    }

    /** Remove user. */
    @Override
    public void remove(MyUser user) {
        em.remove(em.merge(user));
    }
}
