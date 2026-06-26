package com.trabajoaw.trabajoarquitecturaweb.Repositories;

import com.trabajoaw.trabajoarquitecturaweb.DTOS.UsuarioAgrupadosCOndominio;
import com.trabajoaw.trabajoarquitecturaweb.DTOS.UusariosPorCondominio;
import com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities.UsuarioDTO;
import com.trabajoaw.trabajoarquitecturaweb.Entitites.Condominio;
import com.trabajoaw.trabajoarquitecturaweb.Entitites.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface RepositoryCondominio extends JpaRepository<Condominio, Long> {
    @Query("select new com.trabajoaw.trabajoarquitecturaweb.DTOS.UusariosPorCondominio(u.idUsuario, u.nombre, u.apellido, u.nroDepartamento) " +
            "from Usuario u where u.bloque.condominio.idCondominio =?1")
    List<UusariosPorCondominio> findallusuarioscondominio(Long idCondominio);

    @Query("SELECT new com.trabajoaw.trabajoarquitecturaweb.DTOS.UsuarioAgrupadosCOndominio(" +
            "u.idUsuario, u.nombre, u.apellido, " +
            "u.bloque.condominio.idCondominio, u.bloque.condominio.nombre) " +
            "FROM Usuario u " +
            "ORDER BY u.bloque.condominio.nombre, u.apellido")
    List<UsuarioAgrupadosCOndominio> obtenerUsuariosAgrupadosPorCondominio();


}
