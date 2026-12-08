# Registro de resultados - Semana 6

Complete una fila solamente después de ejecutar la prueba indicada. No registre respuestas simuladas ni marque aprobaciones anticipadamente.

## Pruebas automatizadas Maven

Resultado confirmado por el usuario; no se volvió a ejecutar durante esta actualización documental.

| Verificación | Comando/artefacto | Ejecutadas | Fallos | Errores | Omitidas | Resultado | Estado de evidencia |
|---|---|---:|---:|---:|---:|---|---|
| Pruebas automatizadas | `mvn -f .\backend\pom.xml test` | 15 | 0 | 0 | 0 | `BUILD SUCCESS` | Confirmado por el usuario |
| Empaquetado WAR | Empaquetado Maven | — | — | — | — | `BUILD SUCCESS` | Confirmado por el usuario; comando y fecha de ejecución no informados |
| Verificación y cobertura JaCoCo | `mvn -f .\backend\pom.xml verify` | 15 | 0 | 0 | 0 | `BUILD SUCCESS` | Resultado y métricas confirmados por el usuario |

### Resultado de cobertura JaCoCo

| Métrica | Resultado |
|---|---:|
| Instrucciones cubiertas | 218 |
| Instrucciones no cubiertas | 1396 |
| Total de instrucciones | 1614 |
| Cobertura de instrucciones | 13.51% |
| Clases analizadas | 18 |
| Informe HTML | `backend\target\site\jacoco\index.html` |

La cobertura medida es baja; estos datos no representan una cobertura alta ni un criterio de aprobación funcional.

## Pruebas funcionales API - base QA independiente

Resultados de la ejecución del 07/12/2026 comunicados por el usuario. Se reportan como ejecutados exclusivamente contra la base QA independiente, no contra producción ni la base original. No se repitieron solicitudes durante esta actualización documental ni se adjuntaron capturas/exportaciones de Postman.

| Grupo | Caso/operación | Resultado comunicado | Estado documental |
|---|---|---|---|
| POST | Crear usuario QA | HTTP 201; ID 1 | EJECUTADO (QA; respuesta informada por el usuario; cuerpo no adjunto) |
| POST | Crear vehículo QA | HTTP 201; ID 1 | EJECUTADO (QA; respuesta informada por el usuario) |
| POST | Crear reserva QA | HTTP 201; ID 1 | EJECUTADO (QA; respuesta informada por el usuario) |
| GET | Listar usuarios | HTTP 200 | EJECUTADO (QA; cuerpo/ausencia de `passwordHash` pendientes de verificar) |
| GET | Listar vehículos | HTTP 200 | EJECUTADO (QA; cuerpo no adjunto) |
| GET | Listar reservas | HTTP 200 | EJECUTADO (QA; cuerpo/relaciones no adjuntos) |
| GET | Consultar reportes | HTTP 200 | EJECUTADO (QA; resultado informado por el usuario) |
| Validación | Fecha final anterior a fecha inicial | HTTP 400 | EJECUTADO (QA; resultado informado por el usuario) |
| Validación | Reserva con fechas cruzadas para el mismo vehículo | HTTP 409 | EJECUTADO (QA; resultado informado por el usuario) |
| PUT | Actualizar color y modelo del vehículo QA | Actualización correcta; código HTTP no informado | EJECUTADO (QA; resultado informado por el usuario) |
| PUT | Cancelar reserva QA | Actualización correcta; estado final `CANCELADA`; código HTTP no informado | EJECUTADO (QA; resultado informado por el usuario) |
| Reportes | Usuarios 1; vehículos 1; disponibles 1; reservas activas 0; canceladas 1 | Conteos reportados en QA | EJECUTADO (QA; valores informados por el usuario) |
| DELETE | Eliminar usuario QA desechable ID 2 | HTTP 204 | EJECUTADO (QA; resultado informado; GET posterior no reportado) |
| DELETE | Eliminar vehículo QA desechable ID 2 | HTTP 204 | EJECUTADO (QA; resultado informado; GET posterior no reportado) |

Los DELETE se reportan solo para los registros QA desechables ID 2. La reserva QA ID 1 permanece en el historial con estado `CANCELADA`; no se reporta su eliminación.

### Validaciones y casos aún pendientes

No se proporcionó resultado para campos vacíos, validación numérica, caracteres especiales/longitudes, duplicidad de cédula o placa, consultas por ID ni autenticación. Estos casos conservan el estado NO EJECUTADO en la matriz. No se crearon capturas ni archivos de respuesta; se requiere adjuntarlos si la evidencia del SENA los exige.

## Separación de tipos de prueba

- **Unitarias Maven:** 15 ejecutadas, 0 fallos, 0 errores, 0 omitidas; `BUILD SUCCESS`, informado previamente por el usuario.
- **Cobertura JaCoCo:** 13.51% de instrucciones (218/1614), 1396 no cubiertas y 18 clases analizadas; informado previamente por el usuario.
- **Funcionales API QA:** operaciones y resultados de la tabla anterior; ejecución aislada informada por el usuario, diferenciada de las pruebas unitarias.

## Resumen de ejecución

- Fecha de actualización del registro: 07/12/2026
- Responsable: Hamilton Alexis Casas Ríos
- Versión Maven declarada en el proyecto: 1.0.0; etiqueta Git probada: no informada ni verificada
- Backend: Java 21 / Jakarta EE 10 / Payara Micro 6.2025.11
- PostgreSQL: versión 16; conexión informada previamente por el usuario
- Pruebas Maven: 15 ejecutadas, 15 aprobadas, 0 fallos, 0 errores, 0 omitidas (`BUILD SUCCESS`, confirmado por el usuario)
- JaCoCo: 13.51% de instrucciones cubiertas (218 de 1614); 1396 no cubiertas; 18 clases analizadas
- Informe JaCoCo: `backend\target\site\jacoco\index.html`
- Empaquetado WAR: `BUILD SUCCESS` (confirmado por el usuario)
- Pruebas funcionales QA informadas: 14 filas de resultados, incluyendo los conteos de reportes asociados al GET; HTTP reportados para 3 POST, 4 GET, 2 validaciones y 2 DELETE. Los PUT se informaron correctos sin código HTTP.
- POST, GET, PUT y DELETE funcionales reportados en QA aislado; no ejecutados contra producción ni contra la base original. Los códigos HTTP informados coinciden con los esperados en los casos aplicables.
- Evidencia adjunta de Postman/capturas: no proporcionada en esta actualización
- Casos no reportados (campos vacíos, números, caracteres especiales, duplicados y otros casos de matriz): pendientes
- Resultados funcionales fallidos: no informados
- Cobertura de código: medida por el usuario; 13.51% de instrucciones
- Pendiente: adjuntar evidencia original de Postman si la rúbrica lo requiere y ejecutar las validaciones todavía no reportadas
