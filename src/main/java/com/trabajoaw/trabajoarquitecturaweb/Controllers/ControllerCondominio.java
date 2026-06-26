package com.trabajoaw.trabajoarquitecturaweb.Controllers;

import com.trabajoaw.trabajoarquitecturaweb.DTOS.UsuarioAgrupadosCOndominio;
import com.trabajoaw.trabajoarquitecturaweb.DTOS.UusariosPorCondominio;
import com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities.CondominioDTO;
import com.trabajoaw.trabajoarquitecturaweb.Entitites.Condominio;
import com.trabajoaw.trabajoarquitecturaweb.Interfaces.InterfaceCondominio;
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
public class ControllerCondominio {
    @Autowired
    private InterfaceCondominio interfaceCondominio;

    @GetMapping("/TodosCondominios")
    public List<CondominioDTO> todosCondominios() {
        return interfaceCondominio.GetTodosCondominios();
    }

    @PostMapping("/InsertarCondominio")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<CondominioDTO> InsertarCondominio(@RequestBody CondominioDTO condominio)   {
        return ResponseEntity.ok(interfaceCondominio.InsertarCondominio(condominio));
    }
    @GetMapping("/TodoslosvecinosPorCondominio/{idcondominio}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<List<UusariosPorCondominio>> ListarVecniosporcondominio(@PathVariable("idcondominio") Long id)  {
        return ResponseEntity.ok(interfaceCondominio.findallusuarioscondominio(id));
    }

    @GetMapping("/TodosVecinosAgupadoPOrcondominio")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<List<UsuarioAgrupadosCOndominio>> AllUsuariosPorCondominio(){
        return ResponseEntity.ok(interfaceCondominio.obtenerUsuariosAgrupadosPorCondominio());
    }

    @GetMapping("/EncontrarCondominio/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Condominio> encontrarCondominio(@PathVariable("id") Long id)  {
        return ResponseEntity.ok(interfaceCondominio.FindCondominioById(id));
    }
}
