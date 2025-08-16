package com.literalura.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

public final class ConversorJson {
    private static final ObjectMapper mapeador = new ObjectMapper()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    private ConversorJson() {}

    public static <T> T desdeJson(String json, Class<T> tipo) {
        try {
            return mapeador.readValue(json, tipo);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("No fue posible interpretar la respuesta JSON.", e);
        }
    }
}
