package com.trabajoaw.trabajoarquitecturaweb.DTOS;

import com.trabajoaw.trabajoarquitecturaweb.Entitites.Usuario;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class ListaAvisosEnPeriodoTiempo {
    private Long idAviso;
    private String titulo;
    private String descripcion;
    private String urlImangen;
    private LocalDate fechaPublicacion;
    private Usuario usuario;
}
