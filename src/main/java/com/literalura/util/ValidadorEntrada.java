package com.literalura.util;

public final class ValidadorEntrada {
    private ValidadorEntrada() {}

    public static void validarNoVacio(String nombreCampo, String valor) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("El campo '" + nombreCampo + "' es obligatorio.");
        }
    }
}
