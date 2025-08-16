package com.literalura.cli;

import com.literalura.util.AutorDTO;
import com.literalura.util.LibroDTO;
import com.literalura.service.ServicioLibros;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;
import java.util.Set;

@Component
public class MenuConsola implements CommandLineRunner {

    private final ServicioLibros servicioLibros;

    public MenuConsola(ServicioLibros servicioLibros) {
        this.servicioLibros = servicioLibros;
    }

    @Override
    public void run(String... args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("\n==== LITERALURA — MENÚ ====\n");
        while (true) {
            mostrarOpciones();
            String opcion = entrada.nextLine().trim();
            switch (opcion) {
                case "1" -> importar(entrada);
                case "2" -> listarTodos();
                case "3" -> buscarPorIdioma(entrada);
                case "4" -> topDescargas();
                case "5" -> autoresVivos(entrada);
                case "0" -> { System.out.println("¡Hasta luego!\n"); return; }
                default -> System.out.println("Opción inválida.\n");
            }
        }
    }

    private void mostrarOpciones() {
        System.out.println("1) Importar desde Gutendex por búsqueda");
        System.out.println("2) Listar todos los libros");
        System.out.println("3) Buscar libros por idioma (ej: 'en', 'es', 'fr')");
        System.out.println("4) Top libros por descargas");
        System.out.println("5) Autores vivos en un año");
        System.out.println("0) Salir");
        System.out.print("Seleccione opción: ");
    }

    private void importar(Scanner entrada) {
        System.out.print("Término de búsqueda: ");
        String busqueda = entrada.nextLine();
        List<LibroDTO> importados = servicioLibros.importarPorBusqueda(busqueda);
        System.out.println("Se importaron/regresaron " + importados.size() + " libros.\n");
    }

    private void listarTodos() {
        List<LibroDTO> libros = servicioLibros.listar(null, null, null);
        imprimirLibros(libros);
    }

    private void buscarPorIdioma(Scanner entrada) {
        System.out.print("Idioma (código ISO, ej: 'en'/'es'): ");
        String idioma = entrada.nextLine();
        List<LibroDTO> libros = servicioLibros.listar(null, null, idioma);
        imprimirLibros(libros);
        Set<String> idiomas = servicioLibros.idiomasEnBase();
        System.out.println("Idiomas en BD: " + String.join(", ", idiomas) + "\n");
    }

    private void topDescargas() {
        List<LibroDTO> top = servicioLibros.topPorDescargas(10);
        imprimirLibros(top);
    }

    private void autoresVivos(Scanner entrada) {
        System.out.print("Año (ej: 1910): ");
        String texto = entrada.nextLine();
        Integer anio = null;
        try { anio = Integer.parseInt(texto); } catch (Exception ignored) {}
        List<AutorDTO> vivos = servicioLibros.autoresVivosEn(anio);
        if (vivos.isEmpty()) {
            System.out.println("(sin resultados)\n");
            return;
        }
        for (AutorDTO a : vivos) {
            System.out.printf("- %s (%s–%s)\n",
                    a.nombre,
                    a.anioNacimiento == null ? "?" : a.anioNacimiento.toString(),
                    a.anioMuerte == null ? "?" : a.anioMuerte.toString());
        }
        System.out.println();
    }

    private void imprimirLibros(List<LibroDTO> libros) {
        if (libros.isEmpty()) {
            System.out.println("(sin resultados)\n");
            return;
        }
        for (LibroDTO l : libros) {
            String autores = String.join(", ", l.autores);
            System.out.printf("- [%d] %s | %s | descargas: %d | autores: %s\n",
                    l.idGutendex,
                    l.titulo,
                    l.idioma,
                    l.descargas == null ? 0 : l.descargas,
                    autores);
        }
        System.out.println();
    }
}
