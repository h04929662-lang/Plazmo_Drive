# Plazmo Drive

## Descripción

Plazmo Drive es un sistema web para gestionar usuarios, vehículos y reservas de parqueadero, con consulta de historial y reportes.

## Tecnologías

- Java 21
- Jakarta EE 10
- Payara Micro 6
- Maven
- PostgreSQL 16
- HTML, CSS y JavaScript
- JUnit 5

## Estructura

- backend/: servicios y lógica del sistema.
- frontend/: páginas e interfaz web.
- docs/: documentación de los servicios API.

## Configuración

Configurar PostgreSQL y definir la variable de entorno PLAZMODRIVE_DB_PASSWORD con la clave de la base de datos.

## Compilar

Ejecutar desde la carpeta principal:

mvn -f .\backend\pom.xml clean package

## Pruebas

Ejecutar las pruebas unitarias con:

mvn -f .\backend\pom.xml test

## API local

http://localhost:8081/plazmodrive/api

## Documentación

Consultar docs/DOCUMENTACION_SERVICIOS_API.md.

## Autor

Hamilton Alexis Casas Ríos


