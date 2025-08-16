package com.literalura.service;

import com.literalura.gutendex.AutorGutendex;
import com.literalura.gutendex.LibroGutendex;
import com.literalura.gutendex.RespuestaGutendex;
import com.literalura.model.Autor;
import com.literalura.model.Libro;
import com.literalura.repository.RepositorioAutor;
import com.literalura.repository.RepositorioLibro;
import com.literalura.util.AutorDTO;
import com.literalura.util.LibroDTO;
import com.literalura.util.MapeadorDTO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class ServicioLibros {

    private final ClienteGutendex clienteGutendex;
    private final RepositorioAutor repositorioAutor;
    private final RepositorioLibro repositorioLibro;

    public ServicioLibros(ClienteGutendex clienteGutendex,
                          RepositorioAutor repositorioAutor,
                          RepositorioLibro repositorioLibro) {
        this.clienteGutendex = clienteGutendex;
        this.repositorioAutor = repositorioAutor;
        this.repositorioLibro = repositorioLibro;
    }

    @Transactional
    public List<LibroDTO> importarPorBusqueda(String busqueda) {
        RespuestaGutendex respuesta = clienteGutendex.buscar(busqueda);
        if (respuesta == null || respuesta.results() == null) return List.of();

        List<LibroDTO> resultado = new ArrayList<>();
        for (LibroGutendex libroGut : respuesta.results()) {
            if (libroGut == null) continue;

            Integer idExterno = libroGut.id();
            Optional<Libro> existente = repositorioLibro.findByIdGutendex(idExterno);
            if (existente.isPresent()) {
                resultado.add(MapeadorDTO.aLibroDTO(existente.get()));
                continue;
            }

            String titulo = Optional.ofNullable(libroGut.title()).orElse("Sin título");
            String idioma = (libroGut.languages() != null && !libroGut.languages().isEmpty())
                    ? libroGut.languages().get(0) : "und";
            Integer descargas = Optional.ofNullable(libroGut.download_count()).orElse(0);

            Libro libro = new Libro(idExterno, titulo, idioma, descargas);
            libro.setAutores(convertirAutores(libroGut.authors()));
            libro = repositorioLibro.save(libro);

            resultado.add(MapeadorDTO.aLibroDTO(libro));
        }
        return resultado;
    }

    public List<LibroDTO> listar(String titulo, String autor, String idioma) {
        List<Libro> libros;
        if (titulo != null && !titulo.isBlank()) {
            libros = repositorioLibro.findByTituloContainingIgnoreCase(titulo);
        } else if (autor != null && !autor.isBlank()) {
            libros = repositorioLibro.findByAutores_NombreContainingIgnoreCase(autor);
        } else if (idioma != null && !idioma.isBlank()) {
            libros = repositorioLibro.findByIdiomaIgnoreCase(idioma);
        } else {
            libros = repositorioLibro.findAll();
        }
        return libros.stream().map(MapeadorDTO::aLibroDTO).collect(Collectors.toList());
    }

    public List<LibroDTO> topPorDescargas(int limite) {
        List<Libro> top = repositorioLibro.findTop10ByOrderByDescargasDesc();
        if (limite < top.size()) {
            top = top.subList(0, limite);
        }
        return top.stream().map(MapeadorDTO::aLibroDTO).collect(Collectors.toList());
    }

    public Set<String> idiomasEnBase() {
        return repositorioLibro.findAll().stream()
                .map(Libro::getIdioma)
                .filter(Objects::nonNull)
                .collect(Collectors.toCollection(java.util.TreeSet::new));
    }

    public List<AutorDTO> autoresVivosEn(Integer anio) {
        return repositorioAutor.buscarVivosEnAnio(anio).stream()
                .map(MapeadorDTO::aAutorDTO)
                .collect(Collectors.toList());
    }

    private Set<Autor> convertirAutores(List<AutorGutendex> autoresExternos) {
        if (autoresExternos == null || autoresExternos.isEmpty()) return java.util.Set.of();
        Set<Autor> autores = new java.util.HashSet<>();
        for (AutorGutendex externo : autoresExternos) {
            if (externo == null || externo.name() == null || externo.name().isBlank()) continue;
            Autor autor = repositorioAutor.findByNombreIgnoreCase(externo.name())
                    .orElseGet(() -> repositorioAutor.save(
                            new Autor(externo.name(), externo.birth_year(), externo.death_year())
                    ));
            autores.add(autor);
        }
        return autores;
    }
}
