package com.bank.tipocambio.repository;

import com.bank.tipocambio.entity.ConsultaEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.time.LocalDate;

@ApplicationScoped
public class ConsultaRepository implements PanacheRepository<ConsultaEntity> {

    public long countConsultasHoy(String dni) {
        var hoy = LocalDate.now();
        return find("dni = ?1 and fechaConsulta between ?2 and ?3",
                dni,
                hoy.atStartOfDay(),
                hoy.atTime(23, 59, 59)).count();
    }
}
