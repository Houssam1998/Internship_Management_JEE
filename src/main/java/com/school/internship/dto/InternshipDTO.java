package com.school.internship.dto;

import com.school.internship.entity.Internship;
import java.time.LocalDate;

/**
 * Data Transfer Object pour les stages.
 * 
 * <p>
 * Cette classe fournit une représentation plate d'un stage sans références
 * circulaires, adaptée pour la sérialisation JSON dans les réponses API.
 * </p>
 * 
 * @author Houssam
 * @version 1.0
 * @since 2026-01-18
 */
public class InternshipDTO {

    private Long id;
    private String title;
    private LocalDate startDate;
    private LocalDate endDate;
    private String description;

    // Informations de l'étudiant (données plates)
    private Long studentId;
    private String studentFirstName;
    private String studentLastName;
    private String studentEmail;

    // Informations de l'entreprise (données plates)
    private Long companyId;
    private String companyName;
    private String companySector;
    private String companyCity;

    /**
     * Constructeur par défaut.
     */
    public InternshipDTO() {
    }

    /**
     * Constructeur à partir d'une entité Internship.
     * 
     * @param internship L'entité source
     */
    public InternshipDTO(Internship internship) {
        this.id = internship.getId();
        this.title = internship.getTitle();
        this.startDate = internship.getStartDate();
        this.endDate = internship.getEndDate();
        this.description = internship.getDescription();

        if (internship.getStudent() != null) {
            this.studentId = internship.getStudent().getId();
            this.studentFirstName = internship.getStudent().getFirstName();
            this.studentLastName = internship.getStudent().getLastName();
            this.studentEmail = internship.getStudent().getEmail();
        }

        if (internship.getCompany() != null) {
            this.companyId = internship.getCompany().getId();
            this.companyName = internship.getCompany().getName();
            this.companySector = internship.getCompany().getSector();
            this.companyCity = internship.getCompany().getCity();
        }
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public String getStudentFirstName() {
        return studentFirstName;
    }

    public void setStudentFirstName(String studentFirstName) {
        this.studentFirstName = studentFirstName;
    }

    public String getStudentLastName() {
        return studentLastName;
    }

    public void setStudentLastName(String studentLastName) {
        this.studentLastName = studentLastName;
    }

    public String getStudentEmail() {
        return studentEmail;
    }

    public void setStudentEmail(String studentEmail) {
        this.studentEmail = studentEmail;
    }

    public Long getCompanyId() {
        return companyId;
    }

    public void setCompanyId(Long companyId) {
        this.companyId = companyId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getCompanySector() {
        return companySector;
    }

    public void setCompanySector(String companySector) {
        this.companySector = companySector;
    }

    public String getCompanyCity() {
        return companyCity;
    }

    public void setCompanyCity(String companyCity) {
        this.companyCity = companyCity;
    }
}
