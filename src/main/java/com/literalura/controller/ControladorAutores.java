package com.literalura.controller;

import com.literalura.service.ServicioLibros;
import com.literalura.util.AutorDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ControladorAutores {

    private final ServicioLibros servicioLibros;

    public ControladorAutores(ServicioLibros servicioLibros) {
        this.servicioLibros = servicioLibros;
    }

    @GetMapping("/autores/vivos")
    public ResponseEntity<List<AutorDTO>> vivos(@RequestParam Integer anio) {
        return ResponseEntity.ok(servicioLibros.autoresVivosEn(anio));
    }
}
