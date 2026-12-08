# Matriz de casos de prueba - PLAZMO DRIVE

## Convenciones

- Estado inicial: NO EJECUTADO, salvo los casos con resultado de QA indicado abajo.
- APROBADO: respuesta y persistencia coinciden con lo esperado.
- FALLIDO: no coincide con lo esperado o genera un error no previsto.
- BLOQUEADO: no fue posible ejecutar por dependencias no verificadas.
- REPORTADO; EVIDENCIA PENDIENTE: resultado comunicado por el usuario, sin captura/exportación adjunta; no equivale a APROBADO.
- APROBADO (QA; resultado informado por el usuario): ejecución comunicada en una base QA independiente; no implica que se haya adjuntado captura o exportación.

## Datos generales

| Parámetro | Valor |
|---|---|
| Base REST | `http://127.0.0.1:8081/plazmodrive/api` (referencia del entorno local); QA aislado ejecutado por el usuario |
| Método de acceso al backend | HTTP/JSON |
| Motor de base de datos objetivo | PostgreSQL 16 |
| Navegador frontend | Por registrar durante la ejecución manual |
| Estado | QA funcional reportado por el usuario el 07/12/2026; no se ejecutó en esta actualización documental |

## Usuarios

| ID | Tipo | Operación | Datos de entrada | Resultado esperado | Criterio de aprobación | Estado |
|---|---|---|---|---|---|---|
| USR-01 | REST GET | Listar usuarios | Ninguno | `200`; arreglo JSON de usuarios | HTTP 200 informado; contenido y ausencia de `passwordHash` no detallados | EJECUTADO (QA; HTTP 200 informado; verificación del cuerpo pendiente) |
| USR-02 | REST GET | Consultar usuario | ID existente | `200`; datos públicos del usuario | Usuario coincide con el ID solicitado | NO EJECUTADO |
| USR-03 | REST GET | Consultar usuario inexistente | ID no existente | `404` | No devuelve datos ni un cuerpo con éxito | NO EJECUTADO |
| USR-04 | REST POST | Registrar usuario válido | Datos QA nuevos | `201`; usuario QA ID 1 | Creación informada en base QA; exposición del hash en respuesta no informada | EJECUTADO (QA; HTTP 201 e ID 1 informados; revisar cuerpo de respuesta) |
| USR-05 | REST POST | Registrar usuario incompleto | Falta un campo obligatorio | `400` | Devuelve mensaje de campos obligatorios | NO EJECUTADO |
| USR-06 | REST POST | Registrar cédula duplicada | Cédula ya existente | `409` | No crea un usuario adicional | NO EJECUTADO |
| USR-07 | REST POST | Registrar cédula no numérica | Cédula que contenga letras o signos | `400` | Rechaza la cédula sin crear usuario | NO EJECUTADO |
| USR-08 | REST POST | Registrar nacimiento futuro | Fecha posterior a hoy | `400` | Rechaza la fecha | NO EJECUTADO |
| USR-09 | REST PUT | Actualizar usuario válido | ID existente y datos nuevos parciales | `200`; usuario actualizado | Los cambios solicitados quedan persistidos | NO EJECUTADO |
| USR-10 | REST PUT | Actualizar cédula duplicada | Cédula perteneciente a otro usuario | `409` | Conserva los datos previos | NO EJECUTADO |
| USR-11 | REST PUT | Actualizar con cuerpo nulo | JSON `null` | `400` | Respuesta controlada, no error `500` | NO EJECUTADO |
| USR-12 | REST PUT | Cambiar contraseña | ID existente y `password` nuevo | `200` | El nuevo inicio de sesión usa la contraseña nueva y el anterior falla | NO EJECUTADO |
| USR-13 | REST PUT | Actualizar usuario inexistente | ID no existente | `404` | No se modifica ningún registro | NO EJECUTADO |
| USR-14 | REST DELETE | Eliminar usuario existente | Usuario QA desechable ID 2 | `204` | HTTP 204 informado para registro desechable; consulta posterior no informada | EJECUTADO (QA; HTTP 204 informado; verificación posterior pendiente) |
| USR-15 | REST DELETE | Eliminar usuario inexistente | ID no existente en base de pruebas | `404` | No se elimina otro registro | NO EJECUTADO |
| USR-16 | Seguridad funcional | Inicio de sesión válido | Cédula y contraseña de prueba existentes | `200`; datos públicos y mensaje exitoso | No devuelve `passwordHash` | NO EJECUTADO |
| USR-17 | Seguridad funcional | Inicio de sesión inválido | Contraseña incorrecta | `401` | No inicia sesión ni expone datos privados | NO EJECUTADO |

## Vehículos

| ID | Tipo | Operación | Datos de entrada | Resultado esperado | Criterio de aprobación | Estado |
|---|---|---|---|---|---|---|
| VEH-01 | REST GET | Listar vehículos | Ninguno | `200`; arreglo JSON de vehículos | HTTP 200 informado; contenido no detallado | EJECUTADO (QA; HTTP 200 informado; verificación del cuerpo pendiente) |
| VEH-02 | REST GET | Consultar vehículo | ID existente | `200`; datos del vehículo | Vehículo coincide con el ID solicitado | NO EJECUTADO |
| VEH-03 | REST GET | Consultar vehículo inexistente | ID no existente | `404` | No devuelve un registro | NO EJECUTADO |
| VEH-04 | REST POST | Registrar vehículo válido | Datos de vehículo QA nuevos | `201`; vehículo QA ID 1 | Registro QA informado | EJECUTADO (QA; HTTP 201 e ID 1 informados) |
| VEH-05 | REST POST | Registrar vehículo incompleto | Falta placa, marca o modelo | `400` | No crea el vehículo | NO EJECUTADO |
| VEH-06 | REST POST | Registrar placa duplicada | Placa ya existente | `409` | No crea un vehículo adicional | NO EJECUTADO |
| VEH-07 | REST POST | Año fuera de rango | Año menor que 1900 o mayor que 2100 | `400` | No crea el vehículo | NO EJECUTADO |
| VEH-08 | REST PUT | Actualizar vehículo válido | Vehículo QA; actualización de color y modelo | Actualización correcta | Cambios de color y modelo aplicados al registro QA | APROBADO (QA; resultado informado por el usuario; código HTTP no informado) |
| VEH-09 | REST PUT | Actualizar placa duplicada | Placa perteneciente a otro vehículo | `409` | Conserva los datos previos | NO EJECUTADO |
| VEH-10 | REST PUT | Actualizar con cuerpo nulo | JSON `null` | `400` | Respuesta controlada, no error `500` | NO EJECUTADO |
| VEH-11 | REST PUT | Actualizar vehículo inexistente | ID no existente | `404` | No modifica ningún registro | NO EJECUTADO |
| VEH-12 | REST DELETE | Eliminar vehículo existente | Vehículo QA desechable ID 2 | `204` | HTTP 204 informado para registro desechable; consulta posterior no informada | EJECUTADO (QA; HTTP 204 informado; verificación posterior pendiente) |
| VEH-13 | REST DELETE | Eliminar vehículo inexistente | ID no existente en base de pruebas | `404` | No elimina otro registro | NO EJECUTADO |

## Reservas

| ID | Tipo | Operación | Datos de entrada | Resultado esperado | Criterio de aprobación | Estado |
|---|---|---|---|---|---|---|
| RES-01 | REST GET | Listar reservas | Ninguno | `200`; arreglo JSON de reservas | HTTP 200 informado; contenido/relaciones no detallados | EJECUTADO (QA; HTTP 200 informado; verificación del cuerpo pendiente) |
| RES-02 | REST GET | Filtrar reservas por usuario | `usuarioId` existente | `200`; reservas del usuario | Ninguna reserva pertenece a otro usuario | NO EJECUTADO |
| RES-03 | REST GET | Consultar reserva existente | ID existente | `200`; datos de reserva | Reserva coincide con el ID solicitado | NO EJECUTADO |
| RES-04 | REST GET | Consultar reserva inexistente | ID no existente | `404` | No devuelve una reserva | NO EJECUTADO |
| RES-05 | REST POST | Crear reserva válida | Usuario y vehículo QA existentes; fechas válidas y sin cruce | `201`; reserva QA ID 1 | Reserva QA creada según resultado informado | EJECUTADO (QA; HTTP 201 e ID 1 informados) |
| RES-06 | REST POST | Crear reserva incompleta | Falta un dato obligatorio | `400` | No crea la reserva | NO EJECUTADO |
| RES-07 | REST POST | Crear reserva con fechas invertidas | Fecha final anterior a inicial | `400` | No crea la reserva | APROBADO (QA; HTTP 400 informado por el usuario) |
| RES-08 | REST POST | Crear reserva con usuario inexistente | Usuario ID no encontrado | `404` | No crea la reserva | NO EJECUTADO |
| RES-09 | REST POST | Crear reserva con vehículo inexistente | Vehículo ID no encontrado | `404` | No crea la reserva | NO EJECUTADO |
| RES-10 | REST POST | Crear reserva con cruce activo | Mismo vehículo QA y fechas cruzadas | `409` | No crea la reserva conflictiva | APROBADO (QA; HTTP 409 informado por el usuario) |
| RES-11 | REST POST | Reserva de un día | Inicio y fin iguales; usuario/vehículo válidos | `201` | Se crea la reserva con ambas fechas iguales | NO EJECUTADO |
| RES-12 | REST PUT | Cancelar reserva activa | Reserva QA ID 1 | Actualización correcta; estado final `CANCELADA` | Conserva la reserva cancelada en el historial | APROBADO (QA; estado final informado por el usuario; código HTTP no informado) |
| RES-13 | REST PUT | Cancelar reserva inexistente | ID no existente | `404` | No modifica otra reserva | NO EJECUTADO |

## Reportes

| ID | Tipo | Operación | Datos de entrada | Resultado esperado | Criterio de aprobación | Estado |
|---|---|---|---|---|---|---|
| REP-01 | REST GET | Consultar resumen | Ninguno | `200`; usuarios=1, vehículos=1, disponibles=1, reservas activas=0, canceladas=1 (ejecución QA) | HTTP 200 y conteos informados para la base QA | EJECUTADO (QA; HTTP 200 y valores informados por el usuario) |

## Alcance no cubierto por esta ejecución QA

Se mantienen NO EJECUTADO los casos de campos vacíos, cédula no numérica, nacimiento futuro, longitudes/caracteres especiales, duplicidad de cédula o placa, consultas por ID, inicio de sesión y demás casos que no aparecen como aprobados arriba. No se adjuntó captura/exportación de Postman en esta actualización; los resultados QA consignados fueron comunicados por el usuario.

## Criterios generales de aprobación

1. El resultado HTTP coincide con el esperado.
2. El cuerpo JSON es válido y no expone datos protegidos.
3. Las operaciones de escritura producen o conservan exactamente el dato previsto.
4. Las operaciones incorrectas no generan registros adicionales.
5. Los resultados de PostgreSQL se verifican por separado antes de marcar una prueba como aprobada.
6. Cada ejecución registra fecha, entorno, datos usados y evidencia obtenida.
7. Las pruebas POST, PUT y DELETE requieren una base de pruebas aislada; nunca se habilitan contra la base real.
8. Las pruebas DELETE se ejecutan únicamente sobre registros de prueba desechables y con autorización específica.
