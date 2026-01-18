package com.school.internship.rest;

import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerResponseContext;
import jakarta.ws.rs.container.ContainerResponseFilter;
import jakarta.ws.rs.ext.Provider;
import java.io.IOException;

/**
 * Filtre CORS (Cross-Origin Resource Sharing) pour permettre les requêtes
 * cross-origin.
 * 
 * <p>
 * Ce filtre ajoute les en-têtes HTTP nécessaires pour autoriser les requêtes
 * provenant d'autres domaines, ce qui est essentiel pour les applications
 * frontend
 * séparées (Angular, React, Vue.js, etc.).
 * </p>
 * 
 * @author Houssam
 * @version 1.0
 * @since 2026-01-18
 */
@Provider
public class CorsFilter implements ContainerResponseFilter {

    /**
     * Ajoute les en-têtes CORS à chaque réponse HTTP.
     * 
     * @param requestContext  Contexte de la requête entrante
     * @param responseContext Contexte de la réponse sortante
     * @throws IOException Si une erreur d'entrée/sortie survient
     */
    @Override
    public void filter(ContainerRequestContext requestContext, ContainerResponseContext responseContext)
            throws IOException {

        // Autoriser toutes les origines (à restreindre en production)
        responseContext.getHeaders().add("Access-Control-Allow-Origin", "*");

        // Autoriser les credentials (cookies, auth headers)
        responseContext.getHeaders().add("Access-Control-Allow-Credentials", "true");

        // Méthodes HTTP autorisées
        responseContext.getHeaders().add("Access-Control-Allow-Methods",
                "GET, POST, PUT, DELETE, OPTIONS, HEAD");

        // En-têtes autorisés dans les requêtes
        responseContext.getHeaders().add("Access-Control-Allow-Headers",
                "Origin, Accept, Content-Type, Authorization, X-Requested-With");

        // Durée de validité du preflight (en secondes)
        responseContext.getHeaders().add("Access-Control-Max-Age", "3600");
    }
}
