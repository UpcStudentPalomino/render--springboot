package com.trabajoaw.trabajoarquitecturaweb.Interfaces;

import com.trabajoaw.trabajoarquitecturaweb.DTOS.CantidadDeAvisosEnPeriodoTiempo;
import com.trabajoaw.trabajoarquitecturaweb.DTOS.ListaAvisosEnPeriodoTiempo;
import com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities.AvisoDTO;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface InterfaceAviso {
    public List<AvisoDTO> GetTodosAvisos();
    public AvisoDTO InsertarAviso(AvisoDTO aviso);
    public List<CantidadDeAvisosEnPeriodoTiempo> getCantidadDeAvisosEnPeriodoTiempo( LocalDate fechainicio, LocalDate fechafin);
    public List<ListaAvisosEnPeriodoTiempo> getListaAvisoEnPeriodoTiempo( LocalDate fechainicio, LocalDate fechafin);
    public List<AvisoDTO> AvisosXUsuario(Long idUsuario);
    public void eliminarAviso(Long idAviso);
}
