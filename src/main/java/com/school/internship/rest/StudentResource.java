package com.school.internship.rest;

import com.school.internship.entity.Student;
import com.school.internship.service.StudentService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/students") // Sera accessible via /api/students
@Produces(MediaType.APPLICATION_JSON) // Répond en JSON
@Consumes(MediaType.APPLICATION_JSON) // Accepte du JSON
public class StudentResource {

    @Inject
    private StudentService studentService;

    @POST
    public Response createStudent(@Valid Student student) {
        try {
            Student created = studentService.createStudent(student);
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(new ErrorResponse(e.getMessage())).build();
        }
    }

    @GET
    public Response getAllStudents() {
        List<Student> students = studentService.getAllStudents();
        return Response.ok(students).build();
    }

    @GET
    @Path("/{id}") // /api/students/1
    public Response getStudentById(@PathParam("id") Long id) {
        return studentService.getStudentById(id)
                .map(student -> Response.ok(student).build())
                .orElse(Response.status(Response.Status.NOT_FOUND)
                        .entity(new ErrorResponse("Étudiant introuvable")).build());
    }

    @PUT
    @Path("/{id}") // /api/students/1
    public Response updateStudent(@PathParam("id") Long id, @Valid Student student) {
        try {
            Student updated = studentService.updateStudent(id, student);
            return Response.ok(updated).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(new ErrorResponse(e.getMessage())).build();
        }
    }

    @DELETE
    @Path("/{id}") // /api/students/1
    public Response deleteStudent(@PathParam("id") Long id) {
        studentService.deleteStudent(id);
        return Response.noContent().build(); // HTTP 204
    }

    // Classe interne simple pour les messages d'erreur JSON
    public static class ErrorResponse {
        public String message;
        public ErrorResponse(String message) {
            this.message = message;
        }
    }
}