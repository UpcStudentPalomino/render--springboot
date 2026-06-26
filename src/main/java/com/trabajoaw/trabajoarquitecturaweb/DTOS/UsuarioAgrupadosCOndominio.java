package com.trabajoaw.trabajoarquitecturaweb.DTOS;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioAgrupadosCOndominio {
    private Long idUsuario;
    private String nombre;
    private String apellido;
    private Long idCondominio;
    private String nombreCondominio;
}
