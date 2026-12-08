# Manual técnico e instalación - PLAZMO DRIVE

**Versión declarada en Maven:** 1.0.0
**Fecha de preparación:** 07/12/2026

## 1. Arquitectura y componentes

- Backend: Java 21, Jakarta EE 10, servicios Jakarta REST, JPA/EclipseLink y Maven.
- Servidor: Payara Micro 6.2025.11 (versión indicada para el proyecto).
- Persistencia: PostgreSQL 16 mediante el JNDI `java:app/jdbc/plazmodrive`.
- Frontend: HTML, CSS y JavaScript en `frontend/`; además existe una vista JSP de vehículos en el backend.
- API base documentada: `http://localhost:8081/plazmodrive/api`.

## 2. Requisitos

Instale Java 21, Maven compatible, PostgreSQL 16 y Payara Micro 6.2025.11. Para la alternativa de contenedores se requiere Docker Engine y Docker Compose v2. La disponibilidad de cada requisito debe comprobarse en el equipo de instalación.

## 3. Configuración de PostgreSQL para instalación local

La clase `backend/src/main/java/com/plazmodrive/api/DataSourceConfig.java` declara un `PGSimpleDataSource`, base `plazmodrive`, usuario `postgres`, host `localhost`, puerto `5432` y la referencia de entorno Payara `${ENV=PLAZMODRIVE_DB_PASSWORD}`. Defina `PLAZMODRIVE_DB_PASSWORD` en el entorno del proceso Payara; no guarde el secreto en código, Postman ni documentación.

`backend/src/main/resources/META-INF/persistence.xml` enlaza la unidad `plazmoPU` al JNDI anterior. Tiene `eclipselink.ddl-generation=create-or-extend-tables`, indicado en el mismo archivo como configuración de desarrollo: al iniciar podría crear o extender tablas. No apunte esta configuración a una base con datos que se deban preservar sin revisión y respaldo adecuados.

## 4. Compilación, pruebas y empaquetado

Desde la raíz del repositorio, en PowerShell:

```powershell
mvn -f .\backend\pom.xml test
mvn -f .\backend\pom.xml clean package
mvn -f .\backend\pom.xml clean verify
```

`test` ejecuta pruebas automatizadas; `package` empaqueta el WAR; `verify` incluye el reporte JaCoCo configurado en Maven. Resultados previamente comunicados por el usuario: 15 pruebas, 0 fallos, 0 errores y 0 omitidas (`BUILD SUCCESS`); JaCoCo 13,51% (218 de 1.614 instrucciones, 1.396 no cubiertas, 18 clases analizadas). Estos resultados son históricos/reportados, no una nueva ejecución de este manual.

Artefactos esperados según la configuración documentada:

- WAR: `backend\target\plazmodrive.war`
- Informe JaCoCo: `backend\target\site\jacoco\index.html`
- Payara Micro: `backend\payara-micro.jar`

## 5. Inicio local

Inicie PostgreSQL con la base y el usuario configurados; establezca la variable secreta solo en la sesión que iniciará Payara. Ejecute Payara Micro con el WAR y el puerto 8081, usando los argumentos compatibles con el JAR disponible, por ejemplo:

```powershell
java -jar .\backend\payara-micro.jar --deploy .\backend\target\plazmodrive.war --port 8081
```

La sintaxis exacta debe verificarse contra el JAR y la instalación. No se afirma que el comando se haya ejecutado durante la preparación de este documento. Compruebe los logs de despliegue y pruebe una solicitud GET autorizada antes de declarar el entorno operativo.

## 6. Docker Compose preparado

El `Dockerfile` usa `eclipse-temurin:21-jdk`, copia los dos artefactos locales señalados y ejecuta Payara con `--port 8081`. `EXPOSE 8081` corresponde al puerto declarado en el comando.

El `compose.yaml` declara `postgres:16`, publica PostgreSQL en `127.0.0.1:${PLAZMODRIVE_PG_PORT:-5433}:5432`, exige `PLAZMODRIVE_DB_PASSWORD`, y publica `127.0.0.1:8081:8081`. El servicio `app` usa `network_mode: "service:postgres"`: por tanto, comparte la interfaz de red del contenedor PostgreSQL. Esto permite que la configuración actual del datasource, que apunta a `localhost:5432`, se dirija al PostgreSQL de ese contenedor, mientras la API comparte la publicación del puerto 8081.

La configuración es una propuesta preparada y no se declara funcional sin validación. No se inició ningún servicio ni se probó la conectividad Docker durante la elaboración de este documento. Además, `persistence.xml` puede crear/extender tablas dentro del volumen aislado de Compose. No conecte el Compose a la base local o productiva.

Pasos de verificación, solo cuando se autorice iniciar contenedores:

1. Desde la raíz, revisar configuración con `docker compose config`.
2. Construir la imagen con `docker compose build`.
3. Definir un secreto exclusivo para pruebas y arrancar en un entorno aislado.
4. Confirmar logs Payara, estado del healthcheck y respuesta GET.
5. Detener y limpiar el entorno solo conforme a la política acordada, preservando los datos que deban conservarse.

## 7. Puertos

La documentación de despliegue de este proyecto utiliza backend 8081, distinto al puerto por defecto 8080. Docker Compose configura 8081 en el host para HTTP y 5433 por defecto para PostgreSQL expuesto al host. El mapeo Compose no prueba por sí solo que el contenedor escuche ni que la aplicación se despliegue.

## 8. Publicación de frontend y API

El frontend se encuentra en `frontend/`; el mecanismo de publicación debe elegirse para el entorno real (servidor estático o infraestructura adoptada). Los servicios REST se despliegan dentro del WAR. La ruta base reportada para llamadas es `http://localhost:8081/plazmodrive/api`. Mantenga alineados el host, puerto y contexto de despliegue con el cliente.

## 9. Diagnóstico

- Error de autenticación PostgreSQL: comprobar que el proceso Payara hereda `PLAZMODRIVE_DB_PASSWORD`, sin imprimir su valor.
- Error de conexión: revisar estado de PostgreSQL, host, puerto, base, credenciales y JNDI.
- `Deployed: []` o fallo de WAR: revisar logs de Payara y el WAR realmente empaquetado.
- Puerto ocupado: verificar qué proceso escucha antes de cambiar la configuración.
- No use datos reales para pruebas destructivas.

## 10. Evidencia y limitaciones

La colección Postman y el registro de Semana 6 documentan GET informados y operaciones pendientes. No se reportan pruebas de despliegue Docker ni una prueba de integración reproducible asociada a esta guía. La etiqueta Git para la versión 1.0.0 no está confirmada; 1.0.0 es la versión declarada en Maven.
