package com.school.internship.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaQuery;
import java.util.List;
import java.util.Optional;

/**
 * Classe abstraite générique implémentant le pattern Data Access Object (DAO).
 * 
 * <p>
 * Cette classe fournit les opérations CRUD de base pour toutes les entités JPA,
 * évitant ainsi la duplication de code dans les DAOs spécifiques.
 * </p>
 * 
 * <p>
 * Les DAOs concrets doivent étendre cette classe en spécifiant le type d'entité
 * :
 * </p>
 * 
 * <pre>
 * {@code
 * @ApplicationScoped
 * public class StudentDAO extends GenericDAO<Student> {
 *     public StudentDAO() {
 *         super(Student.class);
 *     }
 * }
 * }
 * </pre>
 * 
 * @param <T> Le type d'entité JPA géré par ce DAO
 * 
 * @author Houssam
 * @version 1.0
 * @since 2026-01-18
 */
public abstract class GenericDAO<T> {

    /**
     * EntityManager injecté par le conteneur CDI pour les opérations JPA.
     */
    @PersistenceContext(unitName = "InternshipPU")
    protected EntityManager em;

    /**
     * Classe de l'entité gérée par ce DAO.
     */
    private final Class<T> entityClass;

    /**
     * Constructeur protégé pour l'initialisation par les sous-classes.
     * 
     * @param entityClass La classe de l'entité à gérer
     */
    public GenericDAO(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    /**
     * Persiste une nouvelle entité ou met à jour une entité existante.
     * 
     * <p>
     * Utilise {@code EntityManager.merge()} qui gère automatiquement
     * les cas de création et de mise à jour.
     * </p>
     * 
     * @param entity L'entité à sauvegarder
     * @return L'entité gérée (merged) par le contexte de persistance
     */
    public T save(T entity) {
        return em.merge(entity);
    }

    /**
     * Recherche une entité par son identifiant.
     * 
     * @param id L'identifiant de l'entité
     * @return Un Optional contenant l'entité si trouvée, vide sinon
     */
    public Optional<T> findById(Long id) {
        return Optional.ofNullable(em.find(entityClass, id));
    }

    /**
     * Récupère toutes les entités de ce type.
     * 
     * <p>
     * Utilise l'API Criteria pour construire une requête dynamique.
     * </p>
     * 
     * @return Liste de toutes les entités (peut être vide)
     */
    public List<T> findAll() {
        CriteriaQuery<T> cq = em.getCriteriaBuilder().createQuery(entityClass);
        cq.select(cq.from(entityClass));
        return em.createQuery(cq).getResultList();
    }

    /**
     * Supprime une entité de la base de données.
     * 
     * <p>
     * Gère le cas où l'entité est détachée en la rattachant d'abord
     * au contexte de persistance via merge().
     * </p>
     * 
     * @param entity L'entité à supprimer
     */
    public void delete(T entity) {
        em.remove(em.contains(entity) ? entity : em.merge(entity));
    }

    /**
     * Supprime une entité par son identifiant.
     * 
     * <p>
     * Recherche d'abord l'entité, puis la supprime si elle existe.
     * </p>
     * 
     * @param id L'identifiant de l'entité à supprimer
     */
    public void deleteById(Long id) {
        findById(id).ifPresent(this::delete);
    }
}