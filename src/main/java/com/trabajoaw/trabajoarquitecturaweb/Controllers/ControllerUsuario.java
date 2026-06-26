package com.trabajoaw.trabajoarquitecturaweb.Controllers;

import com.trabajoaw.trabajoarquitecturaweb.DTOS.UusariosPorCondominio;
import com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities.UsuarioDTO;
import com.trabajoaw.trabajoarquitecturaweb.Entitites.Usuario;
import com.trabajoaw.trabajoarquitecturaweb.Interfaces.InterfaceUsuario;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@CrossOrigin(origins = "http://localhost:4200",
        allowCredentials = "true",
        exposedHeaders = "Authorization")
@RequestMapping("/api")
public class ControllerUsuario {
    @Autowired
    private InterfaceUsuario interfaceVecino;

    @GetMapping("/TodosUsuario")
    public List<UsuarioDTO> todosUsuario() {
        return interfaceVecino.GetTodosUsuarios();
    }

    @PostMapping("/InsertarUsuario")
    public ResponseEntity<UsuarioDTO> InsertarUsuario(@RequestBody UsuarioDTO usuario) {
        return ResponseEntity.ok(interfaceVecino.InsertarUsuario(usuario));
    }

    @PutMapping("/EditarUsuario")
    @PreAuthorize("hasRole('ROLE_USER') or hasRole('ROLE_ADMIN')")
    public ResponseEntity<UsuarioDTO> ActualizarUsuario(@RequestBody UsuarioDTO usuario)
              {
        return ResponseEntity.ok(interfaceVecino.ActualizarUsuario(usuario));
    }

    @GetMapping("/Usuarios/{idCondominio}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<List<UsuarioDTO>> getVecinosXCondominio(@PathVariable("idCondominio") Long idCondominio) {
        return ResponseEntity.ok(interfaceVecino.getVecinosXCondominio(idCondominio));
    }

    @GetMapping("/UsuariosNombre/{nombre}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<List<UsuarioDTO>> vecinosXNombre(@PathVariable("nombre") String nombre) {
        return ResponseEntity.ok(interfaceVecino.vecinosXNombre(nombre));
    }

    @GetMapping("/UsuariosApellido/{apellido}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<List<UsuarioDTO>> vecinosXApellido(@PathVariable("apellido") String apellido) {
        return ResponseEntity.ok(interfaceVecino.vecinosXApellido(apellido));
    }

    @DeleteMapping("/EliminarVecino/{idVecino}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<String> eliminarVecino(@PathVariable("idVecino") Long idVecino) {
        interfaceVecino.eliminar(idVecino);
        return ResponseEntity.ok("Vecino eliminado correctamente");
    }
}
