package com.trabajoaw.trabajoarquitecturaweb.Interfaces;

import com.trabajoaw.trabajoarquitecturaweb.DTOS.UusariosPorCondominio;
import com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities.UsuarioDTO;
import com.trabajoaw.trabajoarquitecturaweb.Entitites.Usuario;

import java.util.List;

public interface InterfaceUsuario {
    public List<UsuarioDTO> GetTodosUsuarios();
    public UsuarioDTO InsertarUsuario(UsuarioDTO usuario);
    public UsuarioDTO ActualizarUsuario(UsuarioDTO usuario);
    public List<UsuarioDTO> getVecinosXCondominio(Long idCondominio);
    public List<UsuarioDTO> vecinosXNombre(String nombre);
    public List<UsuarioDTO> vecinosXApellido(String Apellido);
    public void eliminar(Long idVecino);
}
