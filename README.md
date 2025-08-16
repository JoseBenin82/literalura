# Literalura — Clean Code (Java + Spring Boot + JPA)

Aplicación que consulta la API pública de **Gutendex** (Proyecto Gutenberg), permite **importar libros**, **persistirlos** con **Spring Data JPA** y **consultarlos** por medio de **endpoints REST** y un **menú de consola**.

## Principios aplicados (Clean Code)
- **Nombres descriptivos en español** para clases, métodos y variables.
- **Funciones cortas** y con una sola responsabilidad.
- **Capas separadas**: controlador ↔ servicio ↔ repositorio.
- **DTOs** para no exponer entidades JPA y evitar ciclos de serialización.
- **Manejo centralizado de errores** con `@RestControllerAdvice`.
- **Validaciones simples** de entrada.
- **Comentarios breves y útiles**, preferimos código legible.

## Tecnologías
- Java 17
- Spring Boot (Web, Data JPA)
- H2 Database (persistencia en archivo local `./data/literalura`)
- Maven
- Jackson
- HttpClient (Java 11+)

## Estructura
```
literalura-clean/
 ├─ src/main/java/com/literalura
 │   ├─ controller/        # Controladores REST
 │   ├─ cli/               # Menú por consola (CommandLineRunner)
 │   ├─ gutendex/          # DTOs de la API Gutendex
 │   ├─ model/             # Entidades JPA
 │   ├─ repository/        # Repositorios Spring Data
 │   ├─ service/           # Lógica de negocio + cliente HTTP
 │   ├─ util/              # Utilidades (JSON, validaciones, mapeos)
 │   └─ error/             # Excepciones y manejador global
 ├─ src/main/resources/
 │   └─ application.properties
 └─ pom.xml
```

## Cómo ejecutar
```bash
mvn clean package
java -jar target/literalura-clean-1.0.0.jar
```
- Servidor REST: `http://localhost:8080`
- Consola H2 (opcional): `http://localhost:8080/h2`  
  - JDBC URL: `jdbc:h2:file:./data/literalura`  
  - Usuario: `sa` — sin contraseña

## Endpoints REST
- `POST /api/libros/importar?busqueda=don%20quijote` — Importa y guarda resultados desde Gutendex.
- `GET  /api/libros` — Lista libros (filtros opcionales: `titulo`, `autor`, `idioma`).
- `GET  /api/libros/top?limite=10` — Top N por descargas.
- `GET  /api/autores/vivos?anio=1910` — Autores vivos en ese año.
- `GET  /api/idiomas` — Idiomas presentes en la base de datos.

## Menú de consola
1. Importar desde Gutendex por término de búsqueda
2. Listar todos los libros
3. Buscar libros por idioma (código ISO)
4. Top libros por descargas
5. Autores vivos en un año
0. Salir

## Tips del Challenge
- Crea tu repositorio en GitHub y añade un **README** con capturas.
- Publica un video corto del proyecto en LinkedIn y etiqueta **#Oracle** y **#AluraLatam**.
- Usa Trello para organizar tareas y aprendizajes.

¡A programar! 🚀
