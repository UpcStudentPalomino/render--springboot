package com.trabajoaw.trabajoarquitecturaweb.Repositories;

import com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities.RecordatorioPagosDTO;
import com.trabajoaw.trabajoarquitecturaweb.Entitites.RecordatorioPagos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface RepositoryRecordatorioPagos extends JpaRepository<RecordatorioPagos, Long> {
    @Query("SELECT new com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities.RecordatorioPagosDTO(rp.idRecordatorioPagos, rp.fechaLuz, rp.fechaAgua, rp.fechaInternet, rp.fechaGas, rp.usuario)" +
            "FROM RecordatorioPagos rp " +
            "WHERE rp.usuario.idUsuario = :idUsuario")
    public List<RecordatorioPagosDTO> RecordatorioPagosXUsuario(@Param("idUsuario") Long idUsuario);

}
