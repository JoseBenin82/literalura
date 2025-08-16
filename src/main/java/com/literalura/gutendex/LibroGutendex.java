package com.literalura.gutendex;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;
import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public record LibroGutendex(
        Integer id,
        String title,
        List<AutorGutendex> authors,
        List<String> languages,
        Integer download_count,
        Map<String, String> formats
) {}
