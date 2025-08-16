package com.literalura.service;

import com.literalura.error.ExcepcionAplicacion;
import com.literalura.gutendex.RespuestaGutendex;
import com.literalura.util.ConversorJson;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import org.springframework.stereotype.Component;

@Component
public class ClienteGutendex {

    private static final String BASE = "https://gutendex.com/books/";
    private final HttpClient http = HttpClient.newHttpClient();

    public RespuestaGutendex buscar(String busqueda) {
        String url = BASE + "?search=" + URLEncoder.encode(busqueda, StandardCharsets.UTF_8);
        HttpRequest solicitud = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
        try {
            HttpResponse<String> respuesta = http.send(solicitud, HttpResponse.BodyHandlers.ofString());
            if (respuesta.statusCode() >= 200 && respuesta.statusCode() < 300) {
                return ConversorJson.desdeJson(respuesta.body(), RespuestaGutendex.class);
            }
            throw new ExcepcionAplicacion("Respuesta HTTP no exitosa: " + respuesta.statusCode());
        } catch (IOException | InterruptedException e) {
            throw new ExcepcionAplicacion("Error al consultar Gutendex.", e);
        }
    }
}
