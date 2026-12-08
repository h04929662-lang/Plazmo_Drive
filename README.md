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

## Cobertura de pruebas

Generar las pruebas, el WAR y el informe JaCoCo con:

```powershell
mvn -f .\backend\pom.xml clean verify
```

El informe HTML se genera en `backend\target\site\jacoco\index.html`. El siguiente resultado corresponde a la última medición informada.

Resultado medido por el usuario con `mvn -f .\backend\pom.xml verify`:

- BUILD SUCCESS.
- 15 pruebas: 0 fallos, 0 errores y 0 omitidas.
- 13.51% de cobertura de instrucciones: 218 cubiertas de 1614; 1396 no cubiertas.
- 18 clases analizadas.

La cobertura medida es baja; no debe interpretarse como cobertura alta. El informe detallado está en `backend\target\site\jacoco\index.html`.

## Preparar el entorno Docker

Requisitos: Docker Engine/Desktop con Docker Compose v2 y una sesión de PowerShell.

1. Construir el WAR desde la raíz del proyecto:

   ```powershell
   mvn -f .\backend\pom.xml clean package
   ```

2. Definir `PLAZMODRIVE_DB_PASSWORD` en el entorno de la sesión de PowerShell sin incluir el valor en el código ni en un archivo versionado.
3. Desde la raíz, preparar/iniciar el entorno con:

   ```powershell
   docker compose up --build
   ```

La aplicación usa el WAR `backend\target\plazmodrive.war` y el Payara Micro existente en `backend\payara-micro.jar`. Compose usa PostgreSQL 16 con una base y volumen separados de la instalación local. Publica el backend en `localhost:8081`; el puerto PostgreSQL del host es `5433` por defecto y puede cambiarse con `PLAZMODRIVE_PG_PORT`.

**Compatibilidad de red:** el datasource actual fija `serverName = "localhost"` y el puerto `5432` en `DataSourceConfig.java`. Para no modificar código Java, el servicio `app` comparte el namespace de red del servicio PostgreSQL (`network_mode: service:postgres`). Por ello, Compose publica los puertos 8081 y 5432 desde el servicio `postgres`; el contenedor PostgreSQL no cambia de versión ni se conecta a la base PostgreSQL local.

`persistence.xml` tiene habilitado `create-or-extend-tables`; al iniciar la app puede crear o extender tablas en la base aislada del volumen de Compose. No apuntar esta configuración a una base de datos con datos que se deban preservar.

## API local

http://localhost:8081/plazmodrive/api

## Swagger UI

Swagger UI se integra en el WAR y utiliza el OpenAPI que Payara Micro genera de forma nativa en `/openapi?format=json`.

- QA/local: `http://localhost:18081/plazmodrive/swagger-ui.html` (si el entorno QA está activo en ese puerto).
- OpenAPI JSON: `http://localhost:18081/openapi?format=json`.
- La interfaz carga Swagger UI 5.17.14 desde jsDelivr; el navegador requiere acceso a Internet para descargar sus recursos.
- “Try it out” está habilitado únicamente para solicitudes GET desde esta interfaz. Esto no bloquea métodos POST, PUT o DELETE en la API para otros clientes.
- No habilitar ni exponer la consola a Internet antes de revisar la autorización de los endpoints GET, los datos personales devueltos y los controles de acceso a operaciones de escritura.
- Al publicar el servicio, las URLs usarán el host real de Payara/Render; no se ha desplegado el proyecto en Render.

## Documentación

Consultar docs/DOCUMENTACION_SERVICIOS_API.md.

## Autor

Hamilton Alexis Casas Ríos


