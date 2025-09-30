package com.bank.tipocambio.service;

import com.bank.tipocambio.dto.TipoCambioResponse;
import com.bank.tipocambio.entity.ConsultaEntity;
import com.bank.tipocambio.repository.ConsultaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.time.LocalDateTime;

@ApplicationScoped
public class TipoCambioService {

    private static final int LIMITE_DIARIO = 10;

    @Inject
    ConsultaRepository consultaRepository;

    @Inject
    @RestClient
    ExternalApiService externalApiService;

    @Transactional
    public TipoCambioResponse consultar(String dni) {
        long consultasHoy = consultaRepository.countConsultasHoy(dni);

        if (consultasHoy >= LIMITE_DIARIO) {
            throw new IllegalStateException("Has superado el límite de 10 consultas por día");
        }

        // Llamar API externa
        TipoCambioResponse response = externalApiService.obtenerTipoCambio();

        // Registrar en BD
        ConsultaEntity entity = new ConsultaEntity();
        entity.dni = dni;
        entity.fechaConsulta = LocalDateTime.now();
        consultaRepository.persist(entity);

        return response;
    }
}
