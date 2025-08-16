package com.literalura.repository;

import com.literalura.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RepositorioLibro extends JpaRepository<Libro, Long> {
    Optional<Libro> findByIdGutendex(Integer idGutendex);
    List<Libro> findByTituloContainingIgnoreCase(String titulo);
    List<Libro> findByAutores_NombreContainingIgnoreCase(String nombreAutor);
    List<Libro> findByIdiomaIgnoreCase(String idioma);
    List<Libro> findTop10ByOrderByDescargasDesc();
}
