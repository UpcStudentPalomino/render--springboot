package com.trabajoaw.trabajoarquitecturaweb.Controllers;

import com.trabajoaw.trabajoarquitecturaweb.DTOS.CantidadBloquesPorIdCondominio;
import com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities.BloqueDTO;
import com.trabajoaw.trabajoarquitecturaweb.Interfaces.InterfaceBloque;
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
public class ControllerBloque {
    @Autowired
    private InterfaceBloque interfaceBloque;

    @GetMapping("/TodosBloques")
    public ResponseEntity<List<BloqueDTO>> todosBloques() throws Exception {
        return ResponseEntity.ok(interfaceBloque.GetTodosBloques());
    }

    @PostMapping("/InsertarBloque")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<BloqueDTO> InsertarBloque(@RequestBody BloqueDTO bloque)  {
        return ResponseEntity.ok(interfaceBloque.InsertarBloque(bloque));
    }

    @GetMapping("/Bloques/{idCondominio}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<List<BloqueDTO>> bloquesXCondominio(@PathVariable Long idCondominio) {
        return ResponseEntity.ok(interfaceBloque.bloquesXCondominio(idCondominio));
    }

    @GetMapping("/CantidadBloquePorIdCondominio/{idCondominio}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Long> cantidadBloquesPorIdCondominio(@PathVariable Long idCondominio) {
        return ResponseEntity.ok(interfaceBloque.cantidadBloquesPorIdCondominio(idCondominio));
    }
}
