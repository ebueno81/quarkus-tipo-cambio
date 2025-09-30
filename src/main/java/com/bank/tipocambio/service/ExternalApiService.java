package com.bank.tipocambio.service;

import com.bank.tipocambio.dto.TipoCambioResponse;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/tipo-cambio")
@RegisterRestClient(configKey = "com.bank.tipocambio.ExternalApiService")
public interface ExternalApiService {

    @GET
    @Path("/today.json")
    @Produces(MediaType.APPLICATION_JSON)
    TipoCambioResponse obtenerTipoCambio();
}
