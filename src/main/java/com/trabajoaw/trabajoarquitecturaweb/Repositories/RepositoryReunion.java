package com.trabajoaw.trabajoarquitecturaweb.Repositories;

import com.trabajoaw.trabajoarquitecturaweb.DTOS.ReunionesPendientes;
import com.trabajoaw.trabajoarquitecturaweb.DTOS.ReunionesSegunFechafineinicio;
import com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities.ReunionDTO;
import com.trabajoaw.trabajoarquitecturaweb.Entitites.Reunion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface RepositoryReunion extends JpaRepository<Reunion, Long> {

    @Query("select new com.trabajoaw.trabajoarquitecturaweb.DTOS.ReunionesSegunFechafineinicio(r.tema, r.fechaReunion, r.descripcion) " +
            "From Reunion r where r.fechaReunion between :fechainicio and :fechafin")
    public List<ReunionesSegunFechafineinicio> Gettodasreuinonesentreinicioyfin( @Param("fechainicio") LocalDate fechainicio, @Param("fechafin") LocalDate fechafin);
    @Query("select new com.trabajoaw.trabajoarquitecturaweb.DTOS.ReunionesPendientes(r.idReunion,r.tema, r.fechaReunion,'pendiente') FROM  Reunion r where r.fechaReunion > CURRENT_DATE")
    public List<ReunionesPendientes> Reunionespendientes();

    @Query("SELECT new com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities.ReunionDTO(r.idReunion, r.tema, r.fechaReunion, r.descripcion) " +
            "FROM Reunion r " +
            "WHERE r.usuario.idUsuario = :idVecino")
    public List<ReunionDTO> reunionesXUsuario(@Param("idVecino") Long idVecino);
}
