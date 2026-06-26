package com.trabajoaw.trabajoarquitecturaweb.Controllers;

import com.trabajoaw.trabajoarquitecturaweb.DTOS.CantidadDeAvisosEnPeriodoTiempo;
import com.trabajoaw.trabajoarquitecturaweb.DTOS.ListaAvisosEnPeriodoTiempo;
import com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities.AvisoDTO;
import com.trabajoaw.trabajoarquitecturaweb.Entitites.Aviso;
import com.trabajoaw.trabajoarquitecturaweb.Interfaces.InterfaceAviso;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@RestController
@CrossOrigin(origins = "http://localhost:4200",
        allowCredentials = "true",
        exposedHeaders = "Authorization")
@RequestMapping("/api")
public class ControllerAviso {
    @Autowired
    private InterfaceAviso interfaceAviso;

    @GetMapping("/TodosAvisos")
    public ResponseEntity<List<AvisoDTO>> todosAvisos() {
        log.info("Lista de Avisos");
        return ResponseEntity.ok(interfaceAviso.GetTodosAvisos());
    }

    @PostMapping("/InsertarAviso")
    @PreAuthorize("hasRole('ROLE_USER') or hasRole('ROLE_ADMIN')")
    public ResponseEntity<AvisoDTO> InsertarAviso(@RequestBody AvisoDTO aviso) throws Exception {
        log.info("Insertar aviso {}", aviso.getTitulo() );
        return ResponseEntity.ok(interfaceAviso.InsertarAviso(aviso));
    }

    @GetMapping("/AvisosPeriodoDeTiempo/{fechainicio}/{fechafin}")
    @PreAuthorize("hasRole('ROLE_USER') or hasRole('ROLE_ADMIN')")
    public ResponseEntity<List<CantidadDeAvisosEnPeriodoTiempo>> getavisosenperidodotiempo(@PathVariable("fechainicio") @DateTimeFormat(pattern = "yyyy-mm-dd")LocalDate fechainicio,@PathVariable("fechafin") @DateTimeFormat(pattern = "yyyy-mm-dd")LocalDate fechafin ) throws Exception {
        log.info("Lista de Avisos");
        return ResponseEntity.ok(interfaceAviso.getCantidadDeAvisosEnPeriodoTiempo(fechainicio,fechafin));
    }

    @GetMapping("/ListaAvisosEnPeridoTiempo/{fechainicio}/{fechafin}")
    @PreAuthorize("hasRole('ROLE_USER') or hasRole('ROLE_ADMIN')")
    public ResponseEntity<List<ListaAvisosEnPeriodoTiempo>> getListaavisosPeriodotiempo(@PathVariable("fechainicio") @DateTimeFormat(pattern = "yyyy-mm-dd")LocalDate fechainicio,@PathVariable("fechafin") @DateTimeFormat(pattern = "yyyy-mm-dd")LocalDate fechafin ) throws Exception {
        log.info("Lista de Avisos en Periodo de tiempo {}");
        return ResponseEntity.ok(interfaceAviso.getListaAvisoEnPeriodoTiempo(fechainicio,fechafin));

    }

    @DeleteMapping("/EliminarAviso/{idAviso}")
    @PreAuthorize("hasRole('ROLE_USER') or hasRole('ROLE_ADMIN')")
    public ResponseEntity<String> eliminarAviso(@PathVariable("idAviso") Long idAviso)
    {
        interfaceAviso.eliminarAviso(idAviso);

        return ResponseEntity.ok("Aviso eliminado correctamente");
    }
}
