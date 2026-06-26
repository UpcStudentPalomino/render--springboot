package com.trabajoaw.trabajoarquitecturaweb.Entitites;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "usuarios")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "usuario_id")
    private Long idUsuario;
    private String nombre;
    private String apellido;
    @Column(name = "numero_telefono")
    private Long numeroTelefono;
    @Column(unique = true)
    private String correo;
    @Column(name = "numero_departamento")
    private Long nroDepartamento;
    @ManyToOne
    @JoinColumn(name = "bloque_id")
    private Bloque bloque;
    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;



}

