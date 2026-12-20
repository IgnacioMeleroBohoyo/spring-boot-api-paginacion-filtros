# API de catálogo con paginación y filtros

Proyecto de práctica y aprendizaje de DAM. API REST pequeña de productos para
consolidar **paginación, filtros y ordenación** en Spring Boot, un paso más
después de la API de tareas, la de biblioteca y la de manejo de errores.

## Qué practica

- `Pageable`, `Page` y parámetros `page`, `size` y `sort` de Spring Data.
- Filtros opcionales combinables (nombre, categoría y precio máximo) con una
  consulta `@Query` que ignora los parámetros nulos.
- DTO de entrada/salida con validación (`@Valid`) para no exponer la entidad.
- Spring Data JPA sobre H2 en memoria, para ejecutarlo sin instalar nada.
- Test unitario del servicio con Mockito.

## Tecnologías

Java 21, Spring Boot 3, Spring Data JPA, H2, Maven, JUnit 5 y Mockito.

## Cómo ejecutarlo

```bash
mvn spring-boot:run
mvn test
```

## Ejemplos de uso

```bash
# Crear un producto
curl -X POST http://localhost:8080/api/productos \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Teclado mecánico","categoria":"perifericos","precio":49.90,"stock":12}'

# Primera página de 2, ordenada por precio ascendente
curl "http://localhost:8080/api/productos?page=0&size=2&sort=precio,asc"

# Filtros combinados: categoría y precio máximo
curl "http://localhost:8080/api/productos?categoria=perifericos&precioMax=60"

# Buscar por parte del nombre (sin distinguir mayúsculas)
curl "http://localhost:8080/api/productos?nombre=teclado"
```

La respuesta paginada incluye `content`, `totalElements`, `totalPages`,
`number` y `size`, que es el formato habitual que consume un frontend.
