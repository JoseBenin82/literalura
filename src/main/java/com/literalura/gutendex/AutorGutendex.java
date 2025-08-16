package com.literalura.gutendex;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record AutorGutendex(String name, Integer birth_year, Integer death_year) {}
