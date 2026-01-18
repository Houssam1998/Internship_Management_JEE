package com.school.internship.service;

import com.school.internship.dao.StudentDAO;
import com.school.internship.entity.Student;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;

/**
 * Service métier pour la gestion des étudiants.
 * 
 * <p>
 * Cette classe encapsule la logique métier relative aux étudiants,
 * notamment la validation des données et les règles de gestion
 * (ex: unicité de l'email).
 * </p>
 * 
 * <p>
 * Toutes les méthodes sont transactionnelles grâce à l'annotation
 * {@code @Transactional} au niveau de la classe.
 * </p>
 * 
 * @author Houssam
 * @version 1.0
 * @since 2026-01-18
 */
@ApplicationScoped
@Transactional
public class StudentService {

    /**
     * DAO pour l'accès aux données des étudiants.
     */
    @Inject
    private StudentDAO studentDAO;

    /**
     * Crée un nouvel étudiant dans le système.
     * 
     * <p>
     * Vérifie d'abord que l'email n'est pas déjà utilisé par un autre étudiant.
     * </p>
     * 
     * @param student L'étudiant à créer
     * @return L'étudiant créé avec son ID généré
     * @throws IllegalArgumentException si un étudiant avec le même email existe
     *                                  déjà
     */
    public Student createStudent(Student student) {
        if (studentDAO.findByEmail(student.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Un étudiant avec cet email existe déjà");
        }
        return studentDAO.save(student);
    }

    /**
     * Récupère un étudiant par son identifiant.
     * 
     * @param id L'identifiant de l'étudiant
     * @return Un Optional contenant l'étudiant si trouvé
     */
    public Optional<Student> getStudentById(Long id) {
        return studentDAO.findById(id);
    }

    /**
     * Récupère la liste de tous les étudiants.
     * 
     * @return Liste de tous les étudiants (peut être vide)
     */
    public List<Student> getAllStudents() {
        return studentDAO.findAll();
    }

    /**
     * Met à jour les informations d'un étudiant existant.
     * 
     * @param id             L'identifiant de l'étudiant à modifier
     * @param updatedStudent Les nouvelles données de l'étudiant
     * @return L'étudiant mis à jour
     * @throws IllegalArgumentException si l'étudiant n'existe pas
     */
    public Student updateStudent(Long id, Student updatedStudent) {
        Student existing = studentDAO.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Étudiant introuvable"));

        existing.setFirstName(updatedStudent.getFirstName());
        existing.setLastName(updatedStudent.getLastName());
        existing.setEmail(updatedStudent.getEmail());
        existing.setPromotion(updatedStudent.getPromotion());

        return studentDAO.save(existing);
    }

    /**
     * Supprime un étudiant par son identifiant.
     * 
     * <p>
     * Supprime également tous les stages associés grâce au
     * {@code CascadeType.ALL} configuré sur l'entité.
     * </p>
     * 
     * @param id L'identifiant de l'étudiant à supprimer
     */
    public void deleteStudent(Long id) {
        studentDAO.deleteById(id);
    }
}