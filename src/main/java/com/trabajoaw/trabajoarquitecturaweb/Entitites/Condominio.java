package com.trabajoaw.trabajoarquitecturaweb.Entitites;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "condominios")
public class Condominio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "condominio_id")
    private Long idCondominio;
    @Column(unique = true)
    private String nombre;
    @Column(name = "url_imagen")
    private String urlImagen;
    @Column(unique = true, nullable = false)
    private String direccion;

}
