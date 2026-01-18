package com.school.internship.dto;

import com.school.internship.entity.Student;

/**
 * Data Transfer Object pour les étudiants.
 * 
 * <p>
 * Cette classe fournit une représentation simplifiée d'un étudiant
 * sans les listes de stages imbriquées, adaptée pour les réponses API légères.
 * </p>
 * 
 * @author Houssam
 * @version 1.0
 * @since 2026-01-18
 */
public class StudentDTO {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String promotion;
    private int internshipCount;

    /**
     * Constructeur par défaut.
     */
    public StudentDTO() {
    }

    /**
     * Constructeur à partir d'une entité Student.
     * 
     * @param student L'entité source
     */
    public StudentDTO(Student student) {
        this.id = student.getId();
        this.firstName = student.getFirstName();
        this.lastName = student.getLastName();
        this.email = student.getEmail();
        this.promotion = student.getPromotion();
        this.internshipCount = student.getInternships() != null
                ? student.getInternships().size()
                : 0;
    }

    // Getters et Setters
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

    public int getInternshipCount() {
        return internshipCount;
    }

    public void setInternshipCount(int internshipCount) {
        this.internshipCount = internshipCount;
    }
}
