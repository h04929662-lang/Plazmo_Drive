# Documentación de capacitación - PLAZMO DRIVE

**Duración sugerida:** 60 minutos
**Público:** usuario final y persona responsable de demostración
**Fecha de preparación:** 07/12/2026

## 1. Objetivo de aprendizaje

Al finalizar, el participante podrá reconocer las áreas de usuarios, vehículos, reservas e informes; describir el recorrido de uso; y distinguir una operación visual de una llamada REST. La sesión es un material de capacitación propuesto, no un registro de capacitación ya impartida.

## 2. Agenda sugerida

| Minutos | Tema | Actividad |
|---:|---|---|
| 0–5 | Propósito y límites | Presentar el sistema y los datos de demostración |
| 5–15 | Interfaz | Identificar inicio, acceso y menú |
| 15–25 | Usuarios | Explicar registro, consulta y edición identificados |
| 25–35 | Vehículos | Explicar campos, placa, año y estado disponible |
| 35–45 | Reservas | Explicar fechas, disponibilidad, historial y cancelación |
| 45–52 | Reportes | Interpretar los cinco conteos expuestos por el servicio |
| 52–60 | Repaso y preguntas | Resolver dudas y registrar pendientes |

## 3. Materiales

- Aplicación desplegada en un entorno de demostración, si está disponible.
- Navegador web.
- Cuenta de prueba cuya utilización haya sido autorizada.
- Esta guía y el manual de usuario.
- Datos sintéticos; no emplear información personal ni credenciales productivas.

## 4. Contenido de la sesión

### Usuarios

La API ofrece listado, consulta por ID, creación, actualización y eliminación. La creación exige nombres, apellidos, cédula numérica, fecha de nacimiento no futura y contraseña; rechaza cédulas repetidas. La contraseña se guarda transformada mediante el helper de hash. No demostrar borrados sobre datos reales.

### Vehículos

El servicio registra marca, modelo y placa como obligatorios, valida año entre 1900 y 2100, evita placas duplicadas, normaliza la placa a mayúsculas y usa `DISPONIBLE` como estado inicial si no se envía otro.

### Reservas

Se pueden consultar todas o filtrar por usuario. Para crear una reserva se necesitan IDs existentes de usuario y vehículo y un intervalo válido. Una fecha final anterior a la inicial se rechaza; el servicio también verifica cruces con reservas activas. La cancelación actualiza el estado y conserva el registro en historial.

### Reportes

El endpoint de reportes ofrece conteos de usuarios, vehículos, vehículos disponibles, reservas activas y canceladas. Los valores cambian según los datos; no memorizar resultados de una sesión anterior.

## 5. Práctica guiada segura

1. El facilitador muestra únicamente las pantallas o solicitudes autorizadas.
2. Los participantes identifican campos obligatorios y respuestas esperadas.
3. Las consultas de lectura solo se realizan si el entorno y la autorización lo permiten.
4. No habilitar POST, PUT ni DELETE contra el backend enlazado a datos reales.
5. Si se requiere práctica de escritura, preparar primero una base aislada y datos descartables; el responsable técnico habilita la colección Postman de manera explícita.

## 6. Preguntas de repaso

- ¿Qué diferencia hay entre cancelar y eliminar una reserva? La cancelación conserva el registro y cambia su estado.
- ¿Qué validaciones se aplican al vehículo? Placa/marca/modelo obligatorios, unicidad de placa y año de 1900 a 2100.
- ¿Qué significa `REPORTADO; EVIDENCIA PENDIENTE`? El resultado fue comunicado, pero aún no se adjuntó soporte verificable; no equivale a aprobación.
- ¿Qué debe hacerse antes de probar escrituras? Confirmar el aislamiento de la base y usar únicamente datos de ensayo.

## 7. Evaluación y registro

Utilice una lista de asistencia y evaluación local si se imparte la sesión. Registre fecha, duración, participantes y resultados reales en un documento institucional separado. No se incluyen nombres de asistentes, calificaciones ni firmas porque no se han proporcionado.
