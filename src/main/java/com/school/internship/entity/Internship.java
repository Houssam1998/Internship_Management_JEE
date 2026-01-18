package com.school.internship.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

/**
 * Entité JPA représentant un stage dans le système de gestion.
 * 
 * <p>
 * Cette classe mappe la table "internship" de la base de données et établit
 * les relations entre un étudiant et une entreprise pour un stage donné.
 * </p>
 * 
 * @author Houssam
 * @version 1.0
 * @since 2026-01-18
 */
@Entity
@Table(name = "internship")
public class Internship {

    /**
     * Identifiant unique du stage (clé primaire auto-générée).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Titre/intitulé du stage.
     */
    @NotBlank(message = "Le titre est obligatoire")
    @Column(nullable = false, length = 200)
    private String title;

    /**
     * Date de début du stage.
     */
    @NotNull(message = "La date de début est obligatoire")
    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    /**
     * Date de fin du stage.
     */
    @NotNull(message = "La date de fin est obligatoire")
    @Column(name = "end_date", nullable = false)
    private LocalDate endDate;

    /**
     * Description détaillée des missions du stage.
     */
    @Column(columnDefinition = "TEXT")
    private String description;

    /**
     * Étudiant effectuant le stage.
     * Relation ManyToOne obligatoire avec chargement différé.
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "student_id", nullable = false)
    @JsonBackReference(value = "student-internship")
    private Student student;

    /**
     * Entreprise d'accueil du stage.
     * Relation ManyToOne obligatoire avec chargement différé.
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "company_id", nullable = false)
    @JsonBackReference(value = "company-internship")
    private Company company;

    /**
     * Constructeur par défaut requis par JPA.
     */
    public Internship() {
    }

    /**
     * Constructeur avec paramètres.
     * 
     * @param title       Titre du stage
     * @param startDate   Date de début
     * @param endDate     Date de fin
     * @param description Description des missions
     */
    public Internship(String title, LocalDate startDate, LocalDate endDate, String description) {
        this.title = title;
        this.startDate = startDate;
        this.endDate = endDate;
        this.description = description;
    }

    // Getters & Setters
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

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }
}