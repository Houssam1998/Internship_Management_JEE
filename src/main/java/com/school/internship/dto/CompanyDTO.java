package com.school.internship.dto;

import com.school.internship.entity.Company;

/**
 * Data Transfer Object pour les entreprises.
 * 
 * <p>
 * Cette classe fournit une représentation simplifiée d'une entreprise
 * sans les listes de stages imbriquées, adaptée pour les réponses API légères.
 * </p>
 * 
 * @author Houssam
 * @version 1.0
 * @since 2026-01-18
 */
public class CompanyDTO {

    private Long id;
    private String name;
    private String sector;
    private String city;
    private int internshipCount;

    /**
     * Constructeur par défaut.
     */
    public CompanyDTO() {
    }

    /**
     * Constructeur à partir d'une entité Company.
     * 
     * @param company L'entité source
     */
    public CompanyDTO(Company company) {
        this.id = company.getId();
        this.name = company.getName();
        this.sector = company.getSector();
        this.city = company.getCity();
        this.internshipCount = company.getInternships() != null
                ? company.getInternships().size()
                : 0;
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSector() {
        return sector;
    }

    public void setSector(String sector) {
        this.sector = sector;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getInternshipCount() {
        return internshipCount;
    }

    public void setInternshipCount(int internshipCount) {
        this.internshipCount = internshipCount;
    }
}
