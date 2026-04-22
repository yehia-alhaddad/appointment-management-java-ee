package model;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

/**
 * Generic JPA helper used by concrete facades.
 * Encapsulates common CRUD and simple query patterns.
 *
 * @param <T> entity type
 */
public abstract class AbstractFacade<T> {

    private final Class<T> modelType;

    protected AbstractFacade(Class<T> modelType) {
        this.modelType = modelType;
    }

    /** EntityManager to be supplied by subclasses (usually via @PersistenceContext). */
    protected abstract EntityManager getEntityManager();

    /** Persist a new entity instance. */
    public void create(T entity) {
        getEntityManager().persist(entity);
    }

    /** Merge changes for a detached or managed instance. */
    public void edit(T entity) {
        getEntityManager().merge(entity);
    }

    /** Remove an entity (handles both managed and detached instances). */
    public void remove(T entity) {
        EntityManager em = getEntityManager();
        em.remove(em.contains(entity) ? entity : em.merge(entity));
    }

    /** Find by primary key. */
    public T find(Object id) {
        return getEntityManager().find(modelType, id);
    }

    /** Return all rows for the entity. */
    public List<T> findAll() {
        EntityManager em = getEntityManager();
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<T> cq = cb.createQuery(modelType);
        cq.select(cq.from(modelType));
        return em.createQuery(cq).getResultList();
    }

    /**
     * Return a window of rows [start, end] (inclusive) based on zero-based index.
     * Expects an array of size 2: {startIndex, endIndex}.
     */
    public List<T> findRange(int[] range) {
        if (range == null || range.length != 2) {
            throw new IllegalArgumentException("Range must be {start, end}.");
        }
        int start = Math.max(0, range[0]);
        int endInclusive = Math.max(start, range[1]);
        int pageSize = endInclusive - start + 1;

        EntityManager em = getEntityManager();
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<T> cq = cb.createQuery(modelType);
        cq.select(cq.from(modelType));

        TypedQuery<T> q = em.createQuery(cq);
        q.setFirstResult(start);
        q.setMaxResults(pageSize);
        return q.getResultList();
    }

    /** Count all rows for the entity. */
    public int count() {
        EntityManager em = getEntityManager();
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<T> root = cq.from(modelType);
        cq.select(cb.count(root));
        return em.createQuery(cq).getSingleResult().intValue();
    }

    // Optional small helpers (can be used by subclasses if needed)

    /** Force synchronization with the database. */
    protected void flush() {
        getEntityManager().flush();
    }

    /** Clear the persistence context. */
    protected void clear() {
        getEntityManager().clear();
    }

    /** Reload a managed entity from the database. */
    public void refresh(T entity) {
        getEntityManager().refresh(entity);
    }
}
