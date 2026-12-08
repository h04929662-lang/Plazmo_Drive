# Informe de calidad del software - PLAZMO DRIVE

**Fecha de corte:** 07/12/2026
**Versión Maven declarada:** 1.0.0
**Tecnologías:** Java 21, Jakarta EE 10, Payara Micro 6.2025.11, Maven, PostgreSQL 16 y frontend HTML/CSS/JavaScript.

## 1. Propósito y alcance

Este informe resume la calidad conocida a partir del código examinado, documentación y resultados comunicados por el usuario. No se ejecutó una auditoría independiente ni una nueva prueba para elaborarlo. Se cubren usuarios, vehículos, reservas, reportes, resultados Maven/JaCoCo y preparación Docker.

## 2. Pruebas automatizadas

El usuario confirmó 15 pruebas Maven ejecutadas, 0 fallos, 0 errores, 0 omitidas y `BUILD SUCCESS`. También confirmó `mvn -f .\backend\pom.xml verify` exitoso. No se repitieron comandos durante esta elaboración. El resultado indica que la suite existente pasó en esa ejecución; no demuestra que todos los flujos de negocio o integración estén cubiertos.

## 3. Cobertura

| Métrica JaCoCo comunicada | Resultado |
|---|---:|
| Instrucciones cubiertas | 218 |
| Instrucciones no cubiertas | 1.396 |
| Total de instrucciones | 1.614 |
| Cobertura de instrucciones | 13,51% |
| Clases analizadas | 18 |

La cobertura es baja. El porcentaje mide instrucciones y no equivale a porcentaje de funcionalidades probadas ni a una certificación de calidad. La ubicación declarada del HTML es `backend/target/site/jacoco/index.html`; su inclusión física en el paquete debe confirmarse.

## 4. Funcionalidades observables en código

- **Usuarios:** listado, consulta por ID, creación, actualización y eliminación; validación de campos, cédula numérica, fecha de nacimiento no futura, longitudes y duplicados. Las contraseñas se hashean con `PasswordUtil`.
- **Autenticación:** `POST /auth/login`, valida credenciales y responde con datos públicos; el código no devuelve `passwordHash`.
- **Vehículos:** listado, consulta, creación, actualización y eliminación; exige marca/modelo/placa, valida rango de año 1900–2100, unicidad de placa y normaliza placa/estado.
- **Reservas:** listado, filtro por usuario, consulta, creación con fechas e IDs verificados, conflicto con reserva activa y cancelación mediante cambio de estado.
- **Reportes:** conteos de usuarios, vehículos, disponibles, reservas activas y canceladas.

La presencia de endpoints en código no prueba que el despliegue actual esté disponible ni que todas las respuestas se hayan verificado.

## 5. Resultados API conocidos

El usuario comunicó HTTP 200 para `GET /api/vehiculos`, `/api/reservas`, `/api/usuarios` y `/api/reportes`. Se registran como `REPORTADO; EVIDENCIA PENDIENTE`, pues no se aportaron capturas/exportaciones de esas respuestas. POST, PUT y DELETE permanecen pendientes; no se ejecutaron contra la base actual.

## 6. Despliegue y configuración

Se prepararon `Dockerfile` y `compose.yaml` para Java 21, Payara Micro, PostgreSQL 16 y credencial mediante variable de entorno. No se verificó la operación de los contenedores ni la conectividad de la aplicación a PostgreSQL; por ello Docker se considera preparación, no una capacidad aprobada.

El datasource apunta a `localhost:5432` y Compose configura `network_mode: service:postgres` para compartir la red. Esta configuración debe verificarse mediante validación de Compose, construcción y prueba de conectividad en entorno controlado. `persistence.xml` permite `create-or-extend-tables`, por lo que la app no debe apuntarse inadvertidamente a una base con datos que se deban preservar.

## 7. Riesgos y acciones recomendadas

1. **Cobertura limitada:** ampliar pruebas unitarias/integración en un cambio posterior, priorizando validaciones y lógica de reservas.
2. **API sin soporte adjunto:** obtener evidencia Postman reproducible para los GET reportados.
3. **Escrituras no verificadas:** probar CRUD solo con base aislada y datos descartables.
4. **Docker sin validar:** ejecutar `docker compose config`, build y comprobación de salud/conectividad solo con autorización para iniciar contenedores.
5. **DDL automático:** revisar estrategia de esquema antes de un despliegue con datos persistentes.
6. **Evidencia institucional:** contrastar lista final con rúbrica vigente y adjuntar soportes originales.

## 8. Conclusión

Hay una suite Maven reportada como exitosa y métricas JaCoCo documentadas, pero la cobertura de instrucciones es 13,51%. Los GET se han comunicado como exitosos, sin evidencia adjunta; las escrituras API y la operación Docker continúan sin validación registrada. Este estado debe presentarse con esas limitaciones, sin declarar el sistema totalmente probado.
