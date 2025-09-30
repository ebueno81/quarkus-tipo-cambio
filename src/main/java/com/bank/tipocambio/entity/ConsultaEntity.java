package com.bank.tipocambio.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "consulta")
public class ConsultaEntity extends PanacheEntity {

    @Column(nullable = false)
    public String dni;

    @Column(nullable = false)
    public LocalDateTime fechaConsulta;
}
