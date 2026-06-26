package com.trabajoaw.trabajoarquitecturaweb.Controllers;

import com.trabajoaw.trabajoarquitecturaweb.DTOS_Entities.RecordatorioPagosDTO;
import com.trabajoaw.trabajoarquitecturaweb.Interfaces.InterfaceRecordatorioPagos;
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
public class ControllerRecordatorioPagos {
    @Autowired
    private InterfaceRecordatorioPagos interfaceRecordatorioPagos;

    @GetMapping("/TodosRecordatoriosPagos")
    @PreAuthorize("hasRole('ROLE_USER') or hasRole('ROLE_ADMIN')")
    public List<RecordatorioPagosDTO> todosRecordatoriosPagos()  {
        return interfaceRecordatorioPagos.GetTodosRecordatoriosPagos();
    }

    @PostMapping("/InsertarRecordatorioPagos")
    @PreAuthorize("hasRole('ROLE_USER') or hasRole('ROLE_ADMIN')")
    public ResponseEntity<RecordatorioPagosDTO> InsertarRecordatorioPagos(@RequestBody RecordatorioPagosDTO recordatorioPagos)  {
        return ResponseEntity.ok(interfaceRecordatorioPagos.InsertarRecordatorioPagos(recordatorioPagos));
    }
}
