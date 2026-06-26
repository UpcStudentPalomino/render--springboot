package com.trabajoaw.trabajoarquitecturaweb.DTOS;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ReunionesPendientes {
    private Long idReunion;
    private String nombreReunion;
    private LocalDate fechaReunion;
    private String pendiente;
}
