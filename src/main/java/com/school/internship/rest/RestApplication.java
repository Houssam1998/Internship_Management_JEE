package com.school.internship.rest;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

/**
 * Configuration de l'application JAX-RS.
 * 
 * <p>
 * Cette classe définit le chemin de base de l'API REST.
 * Tous les endpoints seront accessibles sous le préfixe {@code /api}.
 * </p>
 * 
 * <p>
 * Exemple d'URL:
 * {@code http://localhost:8080/internship-management/api/students}
 * </p>
 * 
 * @author Houssam
 * @version 1.0
 * @since 2026-01-18
 */
@ApplicationPath("/api")
public class RestApplication extends Application {
    // Aucune configuration supplémentaire n'est nécessaire
    // JAX-RS découvre automatiquement les ressources annotées
}