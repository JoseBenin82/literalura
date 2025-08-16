package com.literalura.repository;

import com.literalura.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface RepositorioAutor extends JpaRepository<Autor, Long> {

    Optional<Autor> findByNombreIgnoreCase(String nombre);

    @Query("""
        SELECT a FROM Autor a
        WHERE (:anio IS NULL)
           OR ( (a.anioNacimiento IS NULL OR a.anioNacimiento <= :anio)
             AND (a.anioMuerte IS NULL OR a.anioMuerte >= :anio) )
    """)
    List<Autor> buscarVivosEnAnio(Integer anio);
}
