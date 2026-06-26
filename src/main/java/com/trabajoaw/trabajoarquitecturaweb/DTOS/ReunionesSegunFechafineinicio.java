package com.trabajoaw.trabajoarquitecturaweb.DTOS;

import lombok.*;

import java.time.LocalDate;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ReunionesSegunFechafineinicio {
    private String tema;
    private LocalDate fechaReunion;
    private String descripcion;

}
