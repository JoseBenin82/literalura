package com.literalura.util;

import com.literalura.model.Autor;
import com.literalura.model.Libro;

import java.util.List;
import java.util.stream.Collectors;

public final class MapeadorDTO {

    private MapeadorDTO() {}

    public static LibroDTO aLibroDTO(Libro libro) {
        LibroDTO dto = new LibroDTO();
        dto.id = libro.getId();
        dto.idGutendex = libro.getIdGutendex();
        dto.titulo = libro.getTitulo();
        dto.idioma = libro.getIdioma();
        dto.descargas = libro.getDescargas();
        dto.autores = libro.getAutores()
                .stream()
                .map(Autor::getNombre)
                .sorted()
                .collect(Collectors.toList());
        return dto;
    }

    public static AutorDTO aAutorDTO(Autor autor) {
        AutorDTO dto = new AutorDTO();
        dto.id = autor.getId();
        dto.nombre = autor.getNombre();
        dto.anioNacimiento = autor.getAnioNacimiento();
        dto.anioMuerte = autor.getAnioMuerte();
        return dto;
    }
}
