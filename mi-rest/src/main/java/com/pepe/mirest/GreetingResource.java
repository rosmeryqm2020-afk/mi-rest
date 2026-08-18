package com.pepe.mirest;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
@Path("/saludo")
public class GreetingResource {
    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String saludo(@QueryParam("nombre") String nombre) {

        if (nombre == null || nombre.isBlank()) {
            return "Hola ciudadano";
        }
        return "Hola " + nombre;
    }
}