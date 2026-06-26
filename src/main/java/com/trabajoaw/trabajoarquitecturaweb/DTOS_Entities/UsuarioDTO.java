package com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities;

import com.trabajoaw.trabajoarquitecturaweb.Entitites.Bloque;
import com.trabajoaw.trabajoarquitecturaweb.Entitites.User;
import lombok.*;

import java.io.Serializable;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioDTO implements Serializable {
    private Long idUsuario;
    private String nombre;
    private String apellido;
    private Long numeroTelefono;
    private String correo;
    private Long nroDepartamento;
    private Bloque bloque;
    private User user;
}
