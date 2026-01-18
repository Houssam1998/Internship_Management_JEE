package com.school.internship.dao;

import com.school.internship.entity.Internship;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.TypedQuery;
import java.util.List;

/**
 * DAO spécifique pour l'entité Internship.
 * 
 * <p>
 * Étend {@link GenericDAO} avec des méthodes de recherche spécifiques
 * aux stages, notamment la recherche par étudiant.
 * </p>
 * 
 * @author Houssam
 * @version 1.0
 * @since 2026-01-18
 */
@ApplicationScoped
public class InternshipDAO extends GenericDAO<Internship> {

    /**
     * Constructeur initialisant le DAO avec la classe Internship.
     */
    public InternshipDAO() {
        super(Internship.class);
    }

    /**
     * Recherche tous les stages d'un étudiant donné.
     * 
     * <p>
     * Utilise un JOIN FETCH pour charger eagerly l'entreprise associée
     * et éviter les problèmes de lazy loading dans la couche REST.
     * </p>
     * 
     * @param studentId L'identifiant de l'étudiant
     * @return Liste des stages de l'étudiant (peut être vide)
     */
    public List<Internship> findByStudentId(Long studentId) {
        TypedQuery<Internship> query = em.createQuery(
                "SELECT i FROM Internship i JOIN FETCH i.company WHERE i.student.id = :studentId",
                Internship.class);
        query.setParameter("studentId", studentId);
        return query.getResultList();
    }
}