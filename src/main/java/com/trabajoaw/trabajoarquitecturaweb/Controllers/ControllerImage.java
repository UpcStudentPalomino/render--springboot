package com.trabajoaw.trabajoarquitecturaweb.Controllers;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@CrossOrigin(origins = "http://localhost:4200",
        allowCredentials = "true",
        exposedHeaders = "Authorization")
@RequestMapping("/api")
public class ControllerImage {

        @PostMapping("/upload")
        public ResponseEntity<Map<String, String>> uploadFile(@RequestParam("image") MultipartFile file) {
            Map<String, String> response = new HashMap<>();
            try {
                // Ruta donde se guardará (puedes ajustar)
                Path path = Paths.get("uploads/" + file.getOriginalFilename());
                Files.write(path, file.getBytes());

                response.put("message", "Archivo subido correctamente");
                return ResponseEntity.ok(response);
            } catch (IOException e) {
                response.put("error", "Error al subir el archivo");
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
            }
        }

}
