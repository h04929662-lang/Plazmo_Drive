# Sustentación final - PLAZMO DRIVE

**Alternativa de presentación**
**Fecha de preparación:** 07/12/2026
**Versión declarada en Maven:** 1.0.0 (sin etiqueta Git confirmada)

> Archivo de contenido para exposición. No constituye un video ni un guion de video. Si se requiere un PPTX, debe generarse y validarse con una herramienta disponible.

## Diapositiva 1 — Portada

**PLAZMO DRIVE**
Sistema web para gestión de usuarios, vehículos, reservas y reportes.
Tecnologías: Java 21, Jakarta EE 10, Payara Micro, PostgreSQL 16 y HTML/CSS/JavaScript.

## Diapositiva 2 — Problema y necesidad

La aplicación organiza en un sistema web las operaciones identificadas para usuarios, vehículos, reservas y consultas de indicadores. El proyecto responde a la necesidad de centralizar estas operaciones mediante una API REST y una interfaz web.

## Diapositiva 3 — Objetivos

- Gestionar información de usuarios y autenticación.
- Administrar el inventario de vehículos.
- Registrar y consultar reservas, con validación de fechas y cruces.
- Consultar indicadores agregados del sistema.

## Diapositiva 4 — Tecnologías

- Backend: Java 21 y Jakarta EE 10.
- Servicios REST con Jakarta REST.
- Persistencia JPA/EclipseLink.
- Payara Micro 6.2025.11 y Maven.
- PostgreSQL 16.
- Frontend HTML, CSS y JavaScript.

## Diapositiva 5 — Arquitectura

El navegador usa páginas web; el cliente consume servicios JSON desplegados en el WAR de Payara; los recursos REST acceden mediante JPA al datasource JNDI `java:app/jdbc/plazmodrive`; PostgreSQL almacena los datos. El puerto documentado para API local es 8081.

## Diapositiva 6 — Módulos

- Usuarios: consulta, alta, actualización, eliminación y autenticación.
- Vehículos: listado y operaciones CRUD con validaciones de placa y año.
- Reservas: listado/filtro, consulta, creación y cancelación.
- Reportes: conteos de usuarios, vehículos disponibles y reservas por estado.

## Diapositiva 7 — Validaciones y datos

La implementación valida campos obligatorios, formato numérico de cédula, fecha de nacimiento no futura, longitudes, unicidad de cédula/placa, rango de año y fechas de reserva. La cancelación de reserva conserva el registro y cambia su estado.

## Diapositiva 8 — Pruebas

El usuario confirmó `mvn test`: 15 pruebas, 0 fallos, 0 errores, 0 omitidas, `BUILD SUCCESS`. También informó empaquetado WAR exitoso y `mvn verify` exitoso. Los cuatro GET se reportaron HTTP 200; no tienen evidencia adjunta en el registro. POST, PUT y DELETE siguen pendientes.

## Diapositiva 9 — Resultados y limitaciones

JaCoCo: 218 de 1.614 instrucciones cubiertas (13,51%), 1.396 no cubiertas, 18 clases analizadas. La cobertura es baja y no equivale a validación funcional completa. La configuración Docker existe, pero no se ha probado como despliegue funcional.

## Diapositiva 10 — Conclusiones y próximos pasos

PLAZMO DRIVE mantiene la arquitectura tecnológica acordada y ofrece recursos REST para sus módulos principales. Para cerrar la evidencia, adjuntar salida Maven/JaCoCo y soportes Postman; ejecutar escrituras solo en base aislada; validar Docker sin apuntar a datos reales; y completar la recepción institucional con el instructor.
