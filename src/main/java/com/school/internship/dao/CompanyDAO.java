package com.school.internship.dao;

import com.school.internship.entity.Company;
import jakarta.enterprise.context.ApplicationScoped;

/**
 * DAO spécifique pour l'entité Company.
 * 
 * <p>
 * Hérite des opérations CRUD de base de {@link GenericDAO}.
 * Peut être étendu avec des méthodes de recherche spécifiques
 * (par secteur, par ville, etc.) selon les besoins.
 * </p>
 * 
 * @author Houssam
 * @version 1.0
 * @since 2026-01-18
 */
@ApplicationScoped
public class CompanyDAO extends GenericDAO<Company> {

    /**
     * Constructeur initialisant le DAO avec la classe Company.
     */
    public CompanyDAO() {
        super(Company.class);
    }
}