package com.trabajoaw.trabajoarquitecturaweb.Services;

import com.trabajoaw.trabajoarquitecturaweb.DTOS.UusariosPorCondominio;
import com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities.AvisoDTO;
import com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities.RecordatorioPagosDTO;
import com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities.ReunionDTO;
import com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities.UsuarioDTO;
import com.trabajoaw.trabajoarquitecturaweb.Entitites.Aviso;
import com.trabajoaw.trabajoarquitecturaweb.Entitites.RecordatorioPagos;
import com.trabajoaw.trabajoarquitecturaweb.Entitites.Reunion;
import com.trabajoaw.trabajoarquitecturaweb.Entitites.Usuario;
import com.trabajoaw.trabajoarquitecturaweb.Interfaces.InterfaceUsuario;
import com.trabajoaw.trabajoarquitecturaweb.Repositories.RepositoryAviso;
import com.trabajoaw.trabajoarquitecturaweb.Repositories.RepositoryRecordatorioPagos;
import com.trabajoaw.trabajoarquitecturaweb.Repositories.RepositoryReunion;
import com.trabajoaw.trabajoarquitecturaweb.Repositories.RepositoryUsuario;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class ServiceUsuario implements InterfaceUsuario {
    @Autowired
    private RepositoryUsuario repoVecino;
    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private RepositoryAviso avisoRepository;
    @Autowired
    private RepositoryReunion reunionRepository;
    @Autowired
    private RepositoryRecordatorioPagos recordatorioPagosRepository;
    @Override
    public List<UsuarioDTO> GetTodosUsuarios() {
        return repoVecino.findAll().stream().map(usuario -> modelMapper.map(usuario, UsuarioDTO.class)).collect(Collectors.toList());
    }

    @Override
    public UsuarioDTO InsertarUsuario(UsuarioDTO usuario) {
        Usuario usuario1 = modelMapper.map(usuario, Usuario.class);
        Usuario usuario2 = repoVecino.save(usuario1);
        return modelMapper.map(usuario2, UsuarioDTO.class);
    }

    @Override
    public UsuarioDTO ActualizarUsuario(UsuarioDTO usuario) {
        if (repoVecino.findById(usuario.getIdUsuario()).isPresent()) {
            Usuario usuario1 = modelMapper.map(usuario, Usuario.class);
            Usuario usuario2 = repoVecino.save(usuario1);
            return modelMapper.map(usuario2, UsuarioDTO.class);
        }
        return null;
    }
//nuevooooooooooo
    @Override
    public List<UsuarioDTO> getVecinosXCondominio(Long idCondominio) {
        return repoVecino.getVecinosXCondominio(idCondominio);
    }

    @Override
    public List<UsuarioDTO> vecinosXNombre(String nombre) {
        return repoVecino.buscarVecinosPorNombre(nombre);
    }

    @Override
    public List<UsuarioDTO> vecinosXApellido(String Apellido) {
        return repoVecino.buscarVecinosPorApellido(Apellido);
    }

    @Override
    public void eliminar(Long idVecino) {

        if(repoVecino.existsById(idVecino)){

            List<AvisoDTO> avisosDtos = avisoRepository.AvisosXUsuario(idVecino);
            List<Aviso> avisos = avisosDtos.stream()
                    .map(dto -> avisoRepository.findById(dto.getIdAviso()).orElse(null))
                    .filter(Objects::nonNull)
                    .collect(Collectors.toList());
            avisoRepository.deleteAll(avisos);


            List<ReunionDTO> reunionesDtos = reunionRepository.reunionesXUsuario(idVecino);

            List<Reunion> reuniones = reunionesDtos.stream()
                    .map(dto -> reunionRepository.findById(dto.getIdReunion()).orElse(null))
                    .filter(Objects::nonNull)
                    .collect(Collectors.toList());

            reunionRepository.deleteAll(reuniones);


            List<RecordatorioPagosDTO> recordatoriosDtos = recordatorioPagosRepository.RecordatorioPagosXUsuario(idVecino);

            List<RecordatorioPagos> recordatorios = recordatoriosDtos.stream()
                    .map(dto -> recordatorioPagosRepository.findById(dto.getIdRecordatorioPagos()).orElse(null))
                    .filter(Objects::nonNull)
                    .collect(Collectors.toList());

            recordatorioPagosRepository.deleteAll(recordatorios);
        }



        repoVecino.deleteById(idVecino);
    }


}
