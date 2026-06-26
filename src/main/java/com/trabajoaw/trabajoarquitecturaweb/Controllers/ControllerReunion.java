package com.trabajoaw.trabajoarquitecturaweb.Controllers;

import com.trabajoaw.trabajoarquitecturaweb.DTOS.ReunionesPendientes;
import com.trabajoaw.trabajoarquitecturaweb.DTOS.ReunionesSegunFechafineinicio;
import com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities.ReunionDTO;
import com.trabajoaw.trabajoarquitecturaweb.Interfaces.InterfaceReunion;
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
public class ControllerReunion {
    @Autowired
    private InterfaceReunion interfaceReunion;

    @GetMapping("/TodasReuniones")
    public List<ReunionDTO> todasReuniones() {
        return interfaceReunion.GetTodasReuniones();
    }

    @PostMapping("/InsertarReunion")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<ReunionDTO> InsertarReunion(@RequestBody ReunionDTO reunion) {;
        return ResponseEntity.ok(interfaceReunion.InsertarReunion(reunion));
    }

    @GetMapping("/ReunionesEntre/{fechainicio}/{fechafin}")
    @PreAuthorize("hasRole('ROLE_USER') or hasRole('ROLE_ADMIN')")
    public ResponseEntity<List<ReunionesSegunFechafineinicio>> GettodasReuniones(@PathVariable("fechainicio") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechainicio, @PathVariable("fechafin") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechafin)  {
        return ResponseEntity.ok(interfaceReunion.Gettodasreuinonesentreinicioyfin(fechainicio, fechafin));
    }

    @GetMapping("/ReunionesPendientes")
    @PreAuthorize("hasRole('ROLE_USER') or hasRole('ROLE_ADMIN')")
    public ResponseEntity<List<ReunionesPendientes>> Reunionespendientes()   {
        return ResponseEntity.ok(interfaceReunion.Reunionespendientes());
    }

    @DeleteMapping("EliminarReunion/{idReunion}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<String> EliminarReunion(@PathVariable("idReunion") Long idReunion){
        interfaceReunion.EliminarReunion(idReunion);
        return ResponseEntity.ok("Reunion Eliminado");
    }
}
