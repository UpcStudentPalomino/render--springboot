package com.trabajoaw.trabajoarquitecturaweb.Repositories;

import com.trabajoaw.trabajoarquitecturaweb.DTOS.CantidadBloquesPorIdCondominio;
import com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities.BloqueDTO;
import com.trabajoaw.trabajoarquitecturaweb.Entitites.Bloque;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.repository.support.Repositories;

import java.util.List;

public interface RepositoryBloque extends JpaRepository<Bloque, Long> {
    @Query("SELECT new com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities.BloqueDTO(b.idBloque, b.letraBloque, b.condominio) " +
            "FROM Bloque b " +
            "WHERE b.condominio.idCondominio = :idCondominio")
    public List<BloqueDTO> bloquesXCondominio(@Param("idCondominio") Long idCondominio);

    @Query("SELECT COUNT(b) FROM Bloque b WHERE b.condominio.idCondominio = :idCondominio")
     public    Long cantidadBloquesPorIdCondominio(@Param("idCondominio") Long idCondominio);

}
