# Lista de chequeo y auditoría final - PLAZMO DRIVE

**Corte documental:** 07/12/2026
**Alcance:** revisión documental/técnica a partir de archivos y resultados comunicados; no constituye una auditoría independiente ejecutada en producción.

| Ítem | Criterio | Estado | Evidencia / nota |
|---|---|---|---|
| 1 | Tecnología objetivo conservada | DOCUMENTADO | Java 21, Jakarta EE 10, Payara Micro 6.2025.11, Maven, PostgreSQL 16, HTML/CSS/JS |
| 2 | Versión del proyecto identificada | DOCUMENTADO | Maven declara 1.0.0; etiqueta Git no informada ni verificada |
| 3 | Servicios de usuario documentados | IMPLEMENTADO EN CÓDIGO; API pendiente de evidencia completa | `UsuarioResource`, endpoints CRUD; login separado |
| 4 | Servicios de vehículo documentados | IMPLEMENTADO EN CÓDIGO; API pendiente de evidencia completa | `VehiculoResource`, endpoints CRUD |
| 5 | Servicios de reservas documentados | IMPLEMENTADO EN CÓDIGO; API pendiente de evidencia completa | Listado/filtrado, consulta, creación y cancelación |
| 6 | Reportes documentados | IMPLEMENTADO EN CÓDIGO; GET reportado | Conteos de usuarios, vehículos y estados de reserva |
| 7 | Pruebas Maven | REPORTADO POR EL USUARIO | 15 ejecutadas, 0 fallos, 0 errores, 0 omitidas; BUILD SUCCESS |
| 8 | Cobertura JaCoCo | REPORTADO POR EL USUARIO | 13,51%, 218/1.614 instrucciones; 1.396 no cubiertas; 18 clases |
| 9 | GET de cuatro recursos | REPORTADO; EVIDENCIA PENDIENTE | HTTP 200 comunicado; no adjunta captura/exportación |
| 10 | Casos POST/PUT/DELETE | PENDIENTES | No ejecutar contra la base actual; usar base aislada |
| 11 | Dockerfile y Compose | CONFIGURACIÓN PRESENTE; VALIDACIÓN PENDIENTE | No declarar operativo hasta validar configuración, build y conectividad |
| 12 | Secretos | DOCUMENTADO | Contraseña mediante variable `PLAZMODRIVE_DB_PASSWORD`; no incluir su valor en evidencia |
| 13 | Modelo de datos en PostgreSQL | PRECAUCIÓN DOCUMENTADA | `create-or-extend-tables` puede crear/extender tablas al iniciar |
| 14 | Informe HTML JaCoCo | UBICACIÓN DOCUMENTADA | `backend/target/site/jacoco/index.html`; presencia física a confirmar en entrega |
| 15 | Evidencia de despliegue/operación | PENDIENTE DE SOPORTE | Requiere logs/capturas obtenidos en ejecución real |
| 16 | Acta de entrega firmada | PENDIENTE DE FORMALIZACIÓN | Completar datos institucionales, fecha efectiva y firmas |

## Resultado

La documentación recoge resultados reportados y pendientes sin mezclarlos. La cobertura automatizada es baja y no sustituye pruebas funcionales. Los cuatro GET no se marcan aprobados por falta de soporte adjunto. La configuración Docker no tiene validación de ejecución registrada.

## Condiciones antes de una entrega formal

- Adjuntar evidencia original de las ejecuciones realmente realizadas (salida Maven, reporte JaCoCo y Postman).
- Reproducir GET en el entorno que será mostrado, si se exige evidencia de API.
- Probar escrituras solo en base aislada y con autorización específica.
- Completar las firmas del acta según el formato del centro SENA.
- Confirmar qué elementos exige la rúbrica institucional; este checklist no reemplaza la rúbrica.
