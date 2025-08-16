# 📚 Literalura — Plantilla de README (para tu repositorio)

> **Sugerencia:** Duplica este archivo como `README.md` o usa esta plantilla para mejorar el README principal.

![Banner del proyecto](docs/capturas/banner.png "Coloca aquí tu banner (opcional)")

## 🧭 Índice
- [Descripción](#-descripción)
- [Demostración](#-demostración)
- [Tecnologías](#-tecnologías)
- [Arquitectura](#-arquitectura)
- [Instalación y ejecución](#-instalación-y-ejecución)
- [Configuración](#-configuración)
- [Uso (REST y Consola)](#-uso-rest-y-consola)
- [Capturas](#-capturas)
- [Endpoints](#-endpoints)
- [Estructura del proyecto](#-estructura-del-proyecto)
- [Próximos pasos](#-próximos-pasos)
- [Créditos](#-créditos)

## 📝 Descripción
Aplicación **Literalura** que consulta la API pública de **Gutendex** (Proyecto Gutenberg), permite **importar libros**, **persistirlos** con **Spring Data JPA** y **consultarlos** por medio de **endpoints REST** y un **menú de consola**.

> Incluye prácticas de **Clean Code**: nombres descriptivos en español, DTOs, capas separadas, manejo global de errores, y funciones con responsabilidad única.

## 🎥 Demostración
- **Video (YouTube/Drive/LinkedIn):** _Pega aquí el enlace a tu demo en video._  
- **Post de LinkedIn:** _Enlace al post etiquetando_ **#Oracle** y **#AluraLatam**.

## 🧰 Tecnologías
- Java 17
- Spring Boot (Web, Data JPA)
- H2 Database (persistencia en archivo `./data/literalura`)
- Maven
- Jackson
- HttpClient (Java 11+)

## 🏛️ Arquitectura
```
controlador ↔ servicio ↔ repositorio ↔ base de datos
         ↑           |
       mapeador DTO  |— cliente HTTP → Gutendex
```

![Diagrama simple](docs/capturas/arquitectura.png "Sube una imagen con tu diagrama")

## 🛠️ Instalación y ejecución
```bash
# Clonar
git clone https://github.com/<tu-usuario>/<tu-repo>.git
cd <tu-repo>

# Compilar
mvn clean package

# Ejecutar
java -jar target/literalura-clean-1.0.0.jar
```
- REST: `http://localhost:8080`  
- Consola H2: `http://localhost:8080/h2` (JDBC: `jdbc:h2:file:./data/literalura`, usuario: `sa`, sin contraseña)

## ⚙️ Configuración
Opcionalmente, ajusta `src/main/resources/application.properties` (puerto, modo H2, etc.).
Si decides usar otra base (PostgreSQL/MySQL), cambia el `spring.datasource.url`, driver y credenciales.

## 🧪 Uso (REST y Consola)

### REST (ejemplos con `curl`):
```bash
# Importar por búsqueda
curl -X POST "http://localhost:8080/api/libros/importar?busqueda=don%20quijote"

# Listar por idioma
curl "http://localhost:8080/api/libros?idioma=es"

# Top descargas
curl "http://localhost:8080/api/libros/top?limite=5"

# Autores vivos en un año
curl "http://localhost:8080/api/autores/vivos?anio=1910"
```

### Menú por consola
Al arrancar el JAR se muestra el menú interactivo con las opciones del reto.

## 🖼️ Capturas
Coloca tus imágenes en `docs/capturas/` y referencia aquí:
![Menú consola](docs/capturas/menu.png "Menú por consola")
![H2 consola](docs/capturas/h2.png "Consola H2 mostrando tablas")
![Prueba REST](docs/capturas/rest.png "Prueba de endpoints con Postman/Insomnia")

## 🔗 Endpoints
- `POST /api/libros/importar?busqueda=...`
- `GET  /api/libros?titulo=...&autor=...&idioma=...`
- `GET  /api/libros/top?limite=N`
- `GET  /api/autores/vivos?anio=YYYY`
- `GET  /api/idiomas`

## 🗂️ Estructura del proyecto
```
src/main/java/com/literalura
 ├─ controller/         # Controladores REST
 ├─ cli/                # Menú por consola (CommandLineRunner)
 ├─ gutendex/           # DTOs de la API Gutendex
 ├─ model/              # Entidades JPA (Autor, Libro)
 ├─ repository/         # Repositorios Spring Data
 ├─ service/            # Lógica de negocio + cliente HTTP
 ├─ util/               # DTOs, mapeador y utilidades
 └─ error/              # Excepciones y manejador global
```

## 🚀 Próximos pasos
- Paginación en importación y listados.
- Pruebas unitarias e integración (JUnit + Spring Boot Test).
- Migrar a PostgreSQL/MySQL y contenedores Docker.
- Documentación OpenAPI/Swagger.

## 🙌 Créditos
- API: [Gutendex](https://gutendex.com/)
- Inspirado en el reto: **#Oracle** & **#AluraLatam**
