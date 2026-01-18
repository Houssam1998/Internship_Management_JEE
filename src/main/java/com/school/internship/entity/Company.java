package com.school.internship.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;

/**
 * Entité JPA représentant une entreprise partenaire pour les stages.
 * 
 * <p>
 * Cette classe mappe la table "company" de la base de données et contient
 * les informations de l'entreprise ainsi que les stages qu'elle propose.
 * </p>
 * 
 * @author Houssam
 * @version 1.0
 * @since 2026-01-18
 */
@Entity
@Table(name = "company")
public class Company {

    /**
     * Identifiant unique de l'entreprise (clé primaire auto-générée).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nom de l'entreprise.
     */
    @NotBlank(message = "Le nom de l'entreprise est obligatoire")
    @Column(nullable = false, length = 150)
    private String name;

    /**
     * Secteur d'activité de l'entreprise (ex: "Informatique", "Finance").
     */
    @Column(length = 100)
    private String sector;

    /**
     * Ville où est située l'entreprise.
     */
    @Column(length = 100)
    private String city;

    /**
     * Liste des stages proposés par l'entreprise.
     * Relation OneToMany avec cascade complète.
     */
    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL)
    @JsonManagedReference(value = "company-internship")
    private List<Internship> internships = new ArrayList<>();

    /**
     * Constructeur par défaut requis par JPA.
     */
    public Company() {
    }

    /**
     * Constructeur avec paramètres.
     * 
     * @param name   Nom de l'entreprise
     * @param sector Secteur d'activité
     * @param city   Ville de l'entreprise
     */
    public Company(String name, String sector, String city) {
        this.name = name;
        this.sector = sector;
        this.city = city;
    }

    // Getters & Setters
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

    public List<Internship> getInternships() {
        return internships;
    }

    public void setInternships(List<Internship> internships) {
        this.internships = internships;
    }
}