package com.trabajoaw.trabajoarquitecturaweb.Interfaces;

import com.trabajoaw.trabajoarquitecturaweb.DTOS.UsuarioAgrupadosCOndominio;
import com.trabajoaw.trabajoarquitecturaweb.DTOS.UusariosPorCondominio;
import com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities.CondominioDTO;
import com.trabajoaw.trabajoarquitecturaweb.Entitites.Condominio;

import java.util.List;

public interface InterfaceCondominio {
    public List<CondominioDTO> GetTodosCondominios();
    public CondominioDTO InsertarCondominio(CondominioDTO condominio);
    public List<UusariosPorCondominio> findallusuarioscondominio(Long idCondominio);
    public List<UsuarioAgrupadosCOndominio> obtenerUsuariosAgrupadosPorCondominio();
     public Condominio FindCondominioById(Long idCondominio);
}
