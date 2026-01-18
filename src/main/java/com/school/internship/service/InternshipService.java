package com.school.internship.service;

import com.school.internship.dao.CompanyDAO;
import com.school.internship.dao.InternshipDAO;
import com.school.internship.dao.StudentDAO;
import com.school.internship.entity.Company;
import com.school.internship.entity.Internship;
import com.school.internship.entity.Student;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;

/**
 * Service métier pour la gestion des stages.
 * 
 * <p>
 * Cette classe encapsule la logique métier relative aux stages,
 * incluant la validation des dates et l'association avec les étudiants
 * et les entreprises.
 * </p>
 * 
 * @author Houssam
 * @version 1.0
 * @since 2026-01-18
 */
@ApplicationScoped
@Transactional
public class InternshipService {

    /**
     * DAO pour l'accès aux données des stages.
     */
    @Inject
    private InternshipDAO internshipDAO;

    /**
     * DAO pour l'accès aux données des étudiants.
     */
    @Inject
    private StudentDAO studentDAO;

    /**
     * DAO pour l'accès aux données des entreprises.
     */
    @Inject
    private CompanyDAO companyDAO;

    /**
     * Crée un nouveau stage dans le système.
     * 
     * <p>
     * Valide que la date de fin est postérieure à la date de début,
     * puis associe le stage à l'étudiant et à l'entreprise spécifiés.
     * </p>
     * 
     * @param internship Le stage à créer (sans associations)
     * @param studentId  L'identifiant de l'étudiant effectuant le stage
     * @param companyId  L'identifiant de l'entreprise d'accueil
     * @return Le stage créé avec ses associations
     * @throws IllegalArgumentException si les dates sont invalides ou si
     *                                  l'étudiant/entreprise n'existe pas
     */
    public Internship createInternship(Internship internship, Long studentId, Long companyId) {
        // Validation dates
        if (internship.getEndDate().isBefore(internship.getStartDate())) {
            throw new IllegalArgumentException("La date de fin doit être après la date de début");
        }

        Student student = studentDAO.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Étudiant introuvable"));

        Company company = companyDAO.findById(companyId)
                .orElseThrow(() -> new IllegalArgumentException("Entreprise introuvable"));

        internship.setStudent(student);
        internship.setCompany(company);

        return internshipDAO.save(internship);
    }

    /**
     * Récupère un stage par son identifiant.
     * 
     * @param id L'identifiant du stage
     * @return Un Optional contenant le stage si trouvé
     */
    public Optional<Internship> getInternshipById(Long id) {
        return internshipDAO.findById(id);
    }

    /**
     * Récupère la liste de tous les stages.
     * 
     * @return Liste de tous les stages (peut être vide)
     */
    public List<Internship> getAllInternships() {
        return internshipDAO.findAll();
    }

    /**
     * Récupère tous les stages d'un étudiant donné.
     * 
     * @param studentId L'identifiant de l'étudiant
     * @return Liste des stages de l'étudiant (peut être vide)
     */
    public List<Internship> getInternshipsByStudent(Long studentId) {
        return internshipDAO.findByStudentId(studentId);
    }

    /**
     * Met à jour les informations d'un stage existant.
     * 
     * <p>
     * Seuls le titre, les dates et la description peuvent être modifiés.
     * Les associations étudiant/entreprise ne sont pas modifiables.
     * </p>
     * 
     * @param id      L'identifiant du stage à modifier
     * @param updated Les nouvelles données du stage
     * @return Le stage mis à jour
     * @throws IllegalArgumentException si le stage n'existe pas
     */
    public Internship updateInternship(Long id, Internship updated) {
        Internship existing = internshipDAO.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Stage introuvable"));

        existing.setTitle(updated.getTitle());
        existing.setStartDate(updated.getStartDate());
        existing.setEndDate(updated.getEndDate());
        existing.setDescription(updated.getDescription());

        return internshipDAO.save(existing);
    }

    /**
     * Supprime un stage par son identifiant.
     * 
     * @param id L'identifiant du stage à supprimer
     */
    public void deleteInternship(Long id) {
        internshipDAO.deleteById(id);
    }
}