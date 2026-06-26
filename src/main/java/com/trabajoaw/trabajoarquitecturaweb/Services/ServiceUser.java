package com.trabajoaw.trabajoarquitecturaweb.Services;

import com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities.ReunionDTO;
import com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities.UserDTO;
import com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities.UsuarioDTO;
import com.trabajoaw.trabajoarquitecturaweb.Entitites.User;
import com.trabajoaw.trabajoarquitecturaweb.Entitites.Usuario;
import com.trabajoaw.trabajoarquitecturaweb.Interfaces.InterfaceUser;
import com.trabajoaw.trabajoarquitecturaweb.Repositories.RepositoryUser;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ServiceUser implements InterfaceUser {
    @Autowired
    private RepositoryUser repositoryUser;
    @Autowired
    private ModelMapper modelMapper;


    @Override
    public List<UserDTO> Getuser() {
        return  repositoryUser.findAll().stream().map(x -> modelMapper.map(x, UserDTO.class)).collect(Collectors.toList());
    }

    @Override
    public UserDTO insertUser(UserDTO user) {
    User user1 = modelMapper.map(user, User.class);
    User user2 = repositoryUser.save(user1);
    return modelMapper.map(user2, UserDTO.class);
    }

    @Override
    public Integer insertUserRol(Long user_id, Long rol_id) {
        Integer result = 0;
        repositoryUser.insertUserRol(user_id, rol_id);
        return 1;
    }

    @Override
    public UserDTO ActualizarUser(UserDTO user) {
        if (repositoryUser.findById(user.getId()).isPresent()) {
            User usuario1 = modelMapper.map(user, User.class);
            User usuario2 = repositoryUser.save(usuario1);
            return modelMapper.map(usuario2, UserDTO.class);
        }
        return null;
    }

    @Override
    public Long RolePoridUser(Long idUser) {
        return repositoryUser.idRolPorIdUser(idUser);
    }

    public List<com.trabajoaw.trabajoarquitecturaweb.Entitites.User> findAllUsers() {
        return repositoryUser.findAll();
    }
}
