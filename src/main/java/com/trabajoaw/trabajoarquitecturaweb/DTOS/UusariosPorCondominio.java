package com.trabajoaw.trabajoarquitecturaweb.DTOS;


import lombok.*;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UusariosPorCondominio {
    private Long idUsuario;
    private String nombre;
    private String apellido;
    private Long nroDepartamento;
}
