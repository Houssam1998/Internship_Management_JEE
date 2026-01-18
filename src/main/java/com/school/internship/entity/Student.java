package com.school.internship.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Entité JPA représentant un étudiant dans le système de gestion des stages.
 * 
 * <p>
 * Cette classe mappe la table "student" de la base de données et contient
 * les informations personnelles de l'étudiant ainsi que ses stages associés.
 * </p>
 * 
 * @author Houssam
 * @version 1.0
 * @since 2026-01-18
 */
@Entity
@Table(name = "student")
public class Student {

    /**
     * Identifiant unique de l'étudiant (clé primaire auto-générée).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Prénom de l'étudiant.
     */
    @NotBlank(message = "Le prénom est obligatoire")
    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    /**
     * Nom de famille de l'étudiant.
     */
    @NotBlank(message = "Le nom est obligatoire")
    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;

    /**
     * Adresse email unique de l'étudiant.
     */
    @Email(message = "Email invalide")
    @NotBlank(message = "L'email est obligatoire")
    @Column(unique = true, nullable = false)
    private String email;

    /**
     * Promotion/année d'études de l'étudiant (ex: "2024-2025").
     */
    @NotBlank(message = "La promotion est obligatoire")
    @Column(length = 50)
    private String promotion;

    /**
     * Liste des stages effectués par l'étudiant.
     * Relation OneToMany avec cascade complète et suppression des orphelins.
     */
    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference(value = "student-internship")
    private List<Internship> internships = new ArrayList<>();

    // Constructeur vide (OBLIGATOIRE pour JPA)
    public Student() {
    }

    // Constructeur avec paramètres (pratique)
    public Student(String firstName, String lastName, String email, String promotion) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.promotion = promotion;
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPromotion() {
        return promotion;
    }

    public void setPromotion(String promotion) {
        this.promotion = promotion;
    }

    public List<Internship> getInternships() {
        return internships;
    }

    public void setInternships(List<Internship> internships) {
        this.internships = internships;
    }
}