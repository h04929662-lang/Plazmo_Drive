# Evidencias QA - Semana 6

Proyecto: PLAZMO DRIVE
Autor: Hamilton Alexis Casas Ríos

## Contenido

- `matriz-casos-prueba.md`: casos de prueba funcionales y REST.
- `Plazmo_Drive_Postman.postman_collection.json`: colección para ejecutar los servicios REST implementados.
- `datos-prueba.csv`: datos de entrada sugeridos para ejecutar las pruebas manuales.
- `registro-resultados.md`: formato para registrar únicamente resultados obtenidos durante una ejecución real.

## Resultados QA funcionales reportados

El usuario informó que el 07/12/2026 ejecutó pruebas REST sobre una base de datos QA independiente, no sobre producción ni la base original. Se reportaron:

- POST de usuario, vehículo y reserva: HTTP 201; cada registro creado tuvo ID 1.
- GET de usuarios, vehículos, reservas y reportes: HTTP 200.
- Fecha final anterior a la inicial: HTTP 400.
- Reserva con fechas cruzadas para el mismo vehículo: HTTP 409.
- PUT de vehículo (color y modelo) y cancelación de reserva: correctos; no se comunicó el código HTTP.
- DELETE de usuario QA desechable ID 2 y vehículo QA desechable ID 2: HTTP 204.
- Reporte QA: 1 usuario, 1 vehículo, 1 vehículo disponible, 0 reservas activas y 1 cancelada.

Estos resultados funcionales se mantienen separados de Maven/JaCoCo. La reserva QA ID 1 se conserva cancelada en el historial. No se adjuntaron capturas ni exportaciones Postman en esta actualización, así que los resultados se documentan como informados por el usuario.

Siguen pendientes los casos no reportados: campos vacíos, números, caracteres especiales/longitudes, duplicidad de cédula/placa y otros casos de la matriz. Consulta `matriz-casos-prueba.md` y `registro-resultados.md` para los estados por caso.

## Resultados automatizados previamente confirmados

- Maven: 15 pruebas ejecutadas, 0 fallos, 0 errores y 0 omitidas; `BUILD SUCCESS` (resultado confirmado por el usuario).
- Empaquetado WAR: `BUILD SUCCESS` (resultado confirmado por el usuario).
- JaCoCo: 13,51% de cobertura de instrucciones; 218 cubiertas de 1.614, 1.396 no cubiertas y 18 clases analizadas (resultado confirmado por el usuario).
- Informe HTML esperado: `backend\target\site\jacoco\index.html`.

Estos son resultados automatizados reportados y se mantienen separados de las pruebas funcionales API QA. La cobertura no es del 100% y es baja.

## Alcance

Esta carpeta contiene los casos y datos de QA, la colección de Postman y el registro de resultados. Los resultados deben distinguirse entre ejecuciones reproducidas y resultados informados por el usuario.

Las pruebas unitarias Maven existentes pueden ejecutarse con:

```powershell
mvn -f .\backend\pom.xml test
```

La colección de Postman utiliza como puerto predeterminado el configurado por el proyecto:

```text
http://127.0.0.1:8081/plazmodrive/api
```

El puerto `8080` no debe utilizarse para los servicios actuales.

## Importante

- Los resultados no deben marcarse como aprobados antes de ejecutar las solicitudes.
- Los datos incluidos son ejemplos y deben adaptarse a la base de datos disponible.
- La colección bloquea POST, PUT y DELETE hasta que `testDatabaseConfirmed` se establezca explícitamente en `true`.
- DELETE requiere además `allowDelete=true` y valores de ID que correspondan a datos desechables.
- No habilitar escrituras sin confirmar por separado que Payara apunta a una base de pruebas aislada.
- Toda validación de persistencia debe realizarse sobre una copia o base de pruebas.
- Ninguna captura, respuesta HTTP o registro PostgreSQL debe considerarse evidencia hasta que haya sido obtenido realmente.
- Las variables `usuarioId`, `vehiculoId` y `reservaId` no traen IDs preseleccionados para evitar operaciones accidentales sobre registros reales.
- Configurar `qaCedula`, `qaPassword` y `qaPlaca` con datos exclusivos de prueba antes de ejecutar sus solicitudes.
