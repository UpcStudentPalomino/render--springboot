package com.trabajoaw.trabajoarquitecturaweb.Entitites;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "recordatorio_pagos")
public class RecordatorioPagos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "recordatoriopagos_id")
    private Long idRecordatorioPagos;

    @Column(name = "fecha_luz")
    private LocalDate fechaLuz;

    @Column(name = "fecha_agua")
    private LocalDate fechaAgua;

    @Column(name = "fecha_internet")
    private LocalDate fechaInternet;

    @Column(name = "fecha_gas")
    private LocalDate fechaGas;
    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;


}
