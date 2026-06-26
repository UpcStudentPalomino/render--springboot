package com.trabajoaw.trabajoarquitecturaweb.Services;

import com.trabajoaw.trabajoarquitecturaweb.DTOS.CantidadDeAvisosEnPeriodoTiempo;
import com.trabajoaw.trabajoarquitecturaweb.DTOS.ListaAvisosEnPeriodoTiempo;
import com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities.AvisoDTO;
import com.trabajoaw.trabajoarquitecturaweb.Entitites.Aviso;
import com.trabajoaw.trabajoarquitecturaweb.Interfaces.InterfaceAviso;
import com.trabajoaw.trabajoarquitecturaweb.Repositories.RepositoryAviso;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ServiceAviso implements InterfaceAviso {
    @Autowired
    private RepositoryAviso repoAviso;
    @Autowired
    private ModelMapper modelMapper;
    @Override
    public List<AvisoDTO> GetTodosAvisos() {
        return repoAviso.findAll().stream().map(x -> modelMapper.map(x, AvisoDTO.class)).collect(Collectors.toList());
    }

    @Override
    public AvisoDTO InsertarAviso(AvisoDTO aviso) {
        Aviso aviso1 = modelMapper.map(aviso, Aviso.class);
        Aviso aviso2 = repoAviso.save(aviso1);
        return modelMapper.map(aviso2, AvisoDTO.class);


    }

    @Override
    public List<CantidadDeAvisosEnPeriodoTiempo> getCantidadDeAvisosEnPeriodoTiempo(LocalDate fechainicio, LocalDate fechafin) {
        return modelMapper.map(repoAviso.getCantidadDeAvisosEnPeriodoTiempo(fechainicio, fechafin), List.class);
    }

    @Override
    public List<ListaAvisosEnPeriodoTiempo> getListaAvisoEnPeriodoTiempo(LocalDate fechainicio, LocalDate fechafin) {
        return modelMapper.map(repoAviso.getListaAvisoEnPeriodoTiempo(fechainicio, fechafin), List.class);

    }

    @Override
    public List<AvisoDTO> AvisosXUsuario(Long idUsuario) {
        return repoAviso.AvisosXUsuario(idUsuario);
    }


    @Override
    public void eliminarAviso(Long idAviso) {
        if(repoAviso.existsById(idAviso))
        {
            repoAviso.deleteById(idAviso);
        }
    }


}
