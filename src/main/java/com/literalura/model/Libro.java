package com.literalura.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "libros", indexes = {
        @Index(name = "idx_libros_titulo", columnList = "titulo"),
        @Index(name = "idx_libros_idioma", columnList = "idioma")
})
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private Integer idGutendex;

    @Column(nullable = false)
    private String titulo;

    private String idioma;

    private Integer descargas;

    @ManyToMany
    @JoinTable(
            name = "libros_autores",
            joinColumns = @JoinColumn(name = "libro_id"),
            inverseJoinColumns = @JoinColumn(name = "autor_id")
    )
    private Set<Autor> autores = new HashSet<>();

    public Libro() {}

    public Libro(Integer idGutendex, String titulo, String idioma, Integer descargas) {
        this.idGutendex = idGutendex;
        this.titulo = titulo;
        this.idioma = idioma;
        this.descargas = descargas;
    }

    public Long getId() { return id; }
    public Integer getIdGutendex() { return idGutendex; }
    public void setIdGutendex(Integer idGutendex) { this.idGutendex = idGutendex; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getIdioma() { return idioma; }
    public void setIdioma(String idioma) { this.idioma = idioma; }
    public Integer getDescargas() { return descargas; }
    public void setDescargas(Integer descargas) { this.descargas = descargas; }
    public Set<Autor> getAutores() { return autores; }
    public void setAutores(Set<Autor> autores) { this.autores = autores; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Libro)) return false;
        Libro libro = (Libro) o;
        return Objects.equals(idGutendex, libro.idGutendex);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idGutendex);
    }
}
