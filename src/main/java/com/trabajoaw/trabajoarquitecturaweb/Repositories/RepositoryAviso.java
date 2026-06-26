package com.trabajoaw.trabajoarquitecturaweb.Repositories;

import com.trabajoaw.trabajoarquitecturaweb.DTOS.CantidadDeAvisosEnPeriodoTiempo;
import com.trabajoaw.trabajoarquitecturaweb.DTOS.ListaAvisosEnPeriodoTiempo;
import com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities.AvisoDTO;
import com.trabajoaw.trabajoarquitecturaweb.Entitites.Aviso;
import com.trabajoaw.trabajoarquitecturaweb.Entitites.Usuario;
import org.apache.catalina.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface RepositoryAviso extends JpaRepository<Aviso, Long> {

    @Query("select new com.trabajoaw.trabajoarquitecturaweb.DTOS.CantidadDeAvisosEnPeriodoTiempo(COUNT(a)) FROM Aviso a where a.fechaPublicacion between :fechainicio and :fechafin")
    public List<CantidadDeAvisosEnPeriodoTiempo> getCantidadDeAvisosEnPeriodoTiempo(@Param("fechainicio") LocalDate fechainicio, @Param("fechafin") LocalDate fechafin);

    @Query("select new com.trabajoaw.trabajoarquitecturaweb.DTOS.ListaAvisosEnPeriodoTiempo(a.idAviso, a.titulo, a.descripcion, a.urlImangen, a.fechaPublicacion, a.usuario) FROM Aviso a where a.fechaPublicacion between :fechainicio and :fechafin")
    public List<ListaAvisosEnPeriodoTiempo> getListaAvisoEnPeriodoTiempo(@Param("fechainicio") LocalDate fechainicio, @Param("fechafin") LocalDate fechafin);

    @Query("SELECT new com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities.AvisoDTO(a.idAviso, a.titulo, a.descripcion, a.urlImangen, a.fechaPublicacion, a.usuario) " +
            "FROM Aviso a " +
            "WHERE a.usuario.idUsuario = :idUsuario")
    public List<AvisoDTO> AvisosXUsuario(@Param("idUsuario") Long idUsuario);



}
