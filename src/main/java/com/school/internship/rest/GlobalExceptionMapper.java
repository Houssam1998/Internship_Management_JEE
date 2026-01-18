package com.school.internship.rest;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import java.util.HashMap;
import java.util.Map;

/**
 * Gestionnaire global d'exceptions pour l'API REST.
 * 
 * <p>
 * Ce mapper intercepte toutes les exceptions non gérées et les convertit
 * en réponses JSON cohérentes, évitant ainsi l'exposition des stack traces
 * et assurant une expérience utilisateur uniforme.
 * </p>
 * 
 * @author Houssam
 * @version 1.0
 * @since 2026-01-18
 */
@Provider
public class GlobalExceptionMapper implements ExceptionMapper<Exception> {

    /**
     * Convertit une exception en réponse HTTP JSON.
     * 
     * @param exception L'exception interceptée
     * @return Réponse HTTP avec le détail de l'erreur au format JSON
     */
    @Override
    public Response toResponse(Exception exception) {
        Map<String, Object> errorResponse = new HashMap<>();

        // Déterminer le code HTTP selon le type d'exception
        Response.Status status = determineStatus(exception);

        errorResponse.put("error", status.getReasonPhrase());
        errorResponse.put("status", status.getStatusCode());
        errorResponse.put("message", exception.getMessage() != null
                ? exception.getMessage()
                : "Une erreur inattendue s'est produite");
        errorResponse.put("timestamp", System.currentTimeMillis());

        return Response.status(status)
                .entity(errorResponse)
                .type(MediaType.APPLICATION_JSON)
                .build();
    }

    /**
     * Détermine le code de statut HTTP approprié selon le type d'exception.
     * 
     * @param exception L'exception à analyser
     * @return Le statut HTTP correspondant
     */
    private Response.Status determineStatus(Exception exception) {
        if (exception instanceof IllegalArgumentException) {
            return Response.Status.BAD_REQUEST;
        } else if (exception instanceof jakarta.persistence.EntityNotFoundException) {
            return Response.Status.NOT_FOUND;
        } else if (exception instanceof SecurityException) {
            return Response.Status.FORBIDDEN;
        } else if (exception instanceof jakarta.validation.ValidationException) {
            return Response.Status.BAD_REQUEST;
        }
        return Response.Status.INTERNAL_SERVER_ERROR;
    }
}
