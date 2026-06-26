package com.trabajoaw.trabajoarquitecturaweb.Repositories;

import com.trabajoaw.trabajoarquitecturaweb.DTOS.UusariosPorCondominio;
import com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities.UsuarioDTO;
import com.trabajoaw.trabajoarquitecturaweb.Entitites.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface RepositoryUsuario extends JpaRepository<Usuario, Long> {
    @Query("SELECT new com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities.UsuarioDTO(u.idUsuario, u.nombre, u.apellido, u.numeroTelefono, u.correo, u.nroDepartamento, u.bloque, u.user) " +
            "FROM Usuario u " +
            "WHERE u.bloque.condominio.idCondominio = :idCondominio")
    List<UsuarioDTO> getVecinosXCondominio(@Param("idCondominio") Long idCondominio);

    @Query("SELECT new com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities.UsuarioDTO(u.idUsuario, u.nombre, u.apellido, u.numeroTelefono, u.correo, u.nroDepartamento, u.bloque, u.user) " +
            "FROM Usuario u " +
            "WHERE LOWER(u.nombre) LIKE LOWER(CONCAT('%', :nombre, '%'))")
    List<UsuarioDTO> buscarVecinosPorNombre(@Param("nombre") String nombre);

    @Query("SELECT new com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities.UsuarioDTO(u.idUsuario, u.nombre, u.apellido, u.numeroTelefono, u.correo, u.nroDepartamento, u.bloque, u.user) " +
            "FROM Usuario u " +
            "WHERE LOWER(u.apellido) LIKE LOWER(CONCAT('%', :apellido, '%'))")
    List<UsuarioDTO> buscarVecinosPorApellido(@Param("apellido") String apellido);

}
