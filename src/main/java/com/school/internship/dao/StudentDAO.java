package com.school.internship.dao;

import com.school.internship.entity.Student;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.TypedQuery;
import java.util.Optional;

/**
 * DAO spécifique pour l'entité Student.
 * 
 * <p>
 * Étend {@link GenericDAO} avec des méthodes de recherche spécifiques
 * aux étudiants, notamment la recherche par email.
 * </p>
 * 
 * @author Houssam
 * @version 1.0
 * @since 2026-01-18
 */
@ApplicationScoped
public class StudentDAO extends GenericDAO<Student> {

    /**
     * Constructeur initialisant le DAO avec la classe Student.
     */
    public StudentDAO() {
        super(Student.class);
    }

    /**
     * Recherche un étudiant par son adresse email.
     * 
     * <p>
     * Utilisé notamment pour vérifier l'unicité de l'email lors
     * de la création d'un nouvel étudiant.
     * </p>
     * 
     * @param email L'adresse email à rechercher
     * @return Un Optional contenant l'étudiant si trouvé, vide sinon
     */
    public Optional<Student> findByEmail(String email) {
        TypedQuery<Student> query = em.createQuery(
                "SELECT s FROM Student s WHERE s.email = :email", Student.class);
        query.setParameter("email", email);
        return query.getResultStream().findFirst();
    }
}