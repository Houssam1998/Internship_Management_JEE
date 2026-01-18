package com.school.internship.service;

import com.school.internship.dao.CompanyDAO;
import com.school.internship.entity.Company;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;

/**
 * Service métier pour la gestion des entreprises partenaires.
 * 
 * <p>
 * Cette classe encapsule la logique métier relative aux entreprises
 * et fournit les opérations CRUD nécessaires.
 * </p>
 * 
 * @author Houssam
 * @version 1.0
 * @since 2026-01-18
 */
@ApplicationScoped
@Transactional
public class CompanyService {

    /**
     * DAO pour l'accès aux données des entreprises.
     */
    @Inject
    private CompanyDAO companyDAO;

    /**
     * Crée une nouvelle entreprise dans le système.
     * 
     * @param company L'entreprise à créer
     * @return L'entreprise créée avec son ID généré
     */
    public Company createCompany(Company company) {
        return companyDAO.save(company);
    }

    /**
     * Récupère une entreprise par son identifiant.
     * 
     * @param id L'identifiant de l'entreprise
     * @return Un Optional contenant l'entreprise si trouvée
     */
    public Optional<Company> getCompanyById(Long id) {
        return companyDAO.findById(id);
    }

    /**
     * Récupère la liste de toutes les entreprises.
     * 
     * @return Liste de toutes les entreprises (peut être vide)
     */
    public List<Company> getAllCompanies() {
        return companyDAO.findAll();
    }

    /**
     * Met à jour les informations d'une entreprise existante.
     * 
     * @param id      L'identifiant de l'entreprise à modifier
     * @param updated Les nouvelles données de l'entreprise
     * @return L'entreprise mise à jour
     * @throws IllegalArgumentException si l'entreprise n'existe pas
     */
    public Company updateCompany(Long id, Company updated) {
        Company existing = companyDAO.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Entreprise introuvable"));

        existing.setName(updated.getName());
        existing.setSector(updated.getSector());
        existing.setCity(updated.getCity());

        return companyDAO.save(existing);
    }

    /**
     * Supprime une entreprise par son identifiant.
     * 
     * @param id L'identifiant de l'entreprise à supprimer
     */
    public void deleteCompany(Long id) {
        companyDAO.deleteById(id);
    }
}