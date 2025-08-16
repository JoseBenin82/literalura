package com.literalura.controller;

import com.literalura.service.ServicioLibros;
import com.literalura.util.LibroDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api")
public class ControladorLibros {

    private final ServicioLibros servicioLibros;

    public ControladorLibros(ServicioLibros servicioLibros) {
        this.servicioLibros = servicioLibros;
    }

    @PostMapping("/libros/importar")
    public ResponseEntity<List<LibroDTO>> importar(@RequestParam String busqueda) {
        return ResponseEntity.ok(servicioLibros.importarPorBusqueda(busqueda));
    }

    @GetMapping("/libros")
    public ResponseEntity<List<LibroDTO>> listar(
            @RequestParam(required = false) String titulo,
            @RequestParam(required = false) String autor,
            @RequestParam(required = false) String idioma
    ) {
        return ResponseEntity.ok(servicioLibros.listar(titulo, autor, idioma));
    }

    @GetMapping("/libros/top")
    public ResponseEntity<List<LibroDTO>> top(@RequestParam(defaultValue = "10") int limite) {
        return ResponseEntity.ok(servicioLibros.topPorDescargas(limite));
    }

    @GetMapping("/idiomas")
    public ResponseEntity<Set<String>> idiomas() {
        return ResponseEntity.ok(servicioLibros.idiomasEnBase());
    }
}
