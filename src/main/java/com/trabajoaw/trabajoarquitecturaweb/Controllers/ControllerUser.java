package com.trabajoaw.trabajoarquitecturaweb.Controllers;

import com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities.UserDTO;
import com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities.UsuarioDTO;
import com.trabajoaw.trabajoarquitecturaweb.Entitites.User;
import com.trabajoaw.trabajoarquitecturaweb.Interfaces.InterfaceReunion;
import com.trabajoaw.trabajoarquitecturaweb.Interfaces.InterfaceUser;
import com.trabajoaw.trabajoarquitecturaweb.Services.ServiceUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200",
        allowCredentials = "true",
        exposedHeaders = "Authorization")
@RequestMapping("/api")
public class ControllerUser {

    @Autowired
    private InterfaceUser interfaceUser;

    @Autowired
    private PasswordEncoder bcrypt;

    @PostMapping("/InsertarUser")
    public UserDTO createUser(@RequestBody UserDTO user) {
        String bcryptPassword = bcrypt.encode(user.getPassword());
        user.setPassword(bcryptPassword);
        return interfaceUser.insertUser(user);
    }

    @GetMapping("/TodosUser")
    public List<UserDTO> todosuser() {
        return interfaceUser.Getuser();
    }

    @PostMapping("/save/{user_id}/{rol_id}")
    public Integer saveUseRol(@PathVariable("user_id") Long user_id,
                                              @PathVariable("rol_id") Long rol_id){
        return interfaceUser.insertUserRol(user_id, rol_id);
    }

    @PutMapping("/EditarUser")
    public ResponseEntity<UserDTO> ActualizarUser(@RequestBody UserDTO User)
    {
        return ResponseEntity.ok(interfaceUser.ActualizarUser(User));
    }

    @GetMapping("/RolPorUserId/{user_id}")
    public Long RoleIdPorUserId(@PathVariable("user_id") Long user_id)
    {
        return interfaceUser.RolePoridUser(user_id);
    }

}
