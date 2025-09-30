package com.bank.tipocambio.controller;

import com.bank.tipocambio.dto.TipoCambioResponse;
import com.bank.tipocambio.service.TipoCambioService;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/tipo-cambio")
@Produces(MediaType.APPLICATION_JSON)
public class TipoCambioResource {

    @Inject
    TipoCambioService service;

    @GET
    public Response consultar(@QueryParam("dni") String dni) {
        if (dni == null || dni.isBlank()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(new ErrorMessage("El campo dni es obligatorio"))
                    .build();
        }

        try {
            TipoCambioResponse response = service.consultar(dni.trim());
            return Response.ok(response).build();
        } catch (IllegalStateException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(new ErrorMessage(e.getMessage()))
                    .build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_GATEWAY)
                    .entity(new ErrorMessage("No se pudo obtener el tipo de cambio"))
                    .build();
        }
    }

    public record ErrorMessage(String message) {}
}
