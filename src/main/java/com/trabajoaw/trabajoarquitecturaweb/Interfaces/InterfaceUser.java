package com.trabajoaw.trabajoarquitecturaweb.Interfaces;

import com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities.UserDTO;
import com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities.UsuarioDTO;
import com.trabajoaw.trabajoarquitecturaweb.Entitites.User;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface InterfaceUser {
    public List<UserDTO> Getuser();
    public UserDTO insertUser(UserDTO user);
    public Integer insertUserRol(Long user_id, Long rol_id);
    public UserDTO ActualizarUser(UserDTO User);
    public Long RolePoridUser(Long idUser);
}
