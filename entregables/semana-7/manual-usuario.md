# Manual de usuario - PLAZMO DRIVE

**Proyecto:** PLAZMO DRIVE
**Versión declarada en Maven:** 1.0.0
**Fecha de preparación:** 07/12/2026

## 1. Propósito

Este manual describe las pantallas y operaciones de usuario identificadas en el frontend y los servicios REST existentes. No afirma que todos los flujos hayan sido validados en una ejecución reciente.

## 2. Requisitos de uso

- Un navegador web moderno.
- La aplicación debe haber sido iniciada por una persona responsable de la instalación.
- Para las funciones respaldadas por la API, el backend debe estar disponible en el entorno configurado. La dirección local documentada es `http://localhost:8081/plazmodrive/api`.
- Se requiere una cuenta existente para iniciar sesión. No se incluyen credenciales en este manual.

## 3. Pantallas identificadas

El frontend contiene páginas para inicio y menú, autenticación, registro y edición de usuarios, registro y edición de vehículos, creación e historial de reservas, reportes, detalle de vehículo, recuperación y error. Los nombres de archivo incluyen `inicio.html`, `home.html`, `login.html`, `registro.html`, `usuarios.html`, `vehiculos.html`, `registrar-vehiculo.html`, `editar-usuario.html`, `editar-vehiculo.html`, `crear-reserva.html`, `historial-reservas.html` y `reportes.html`.

La disponibilidad y navegación entre páginas depende de cómo se sirva el frontend en el despliegue. No se presupone que una pantalla sea accesible desde una URL concreta sin verificar el entorno.

## 4. Flujos de uso

### 4.1 Inicio de sesión

1. Abra la pantalla de inicio de sesión.
2. Ingrese la cédula y contraseña de una cuenta registrada.
3. Envíe el formulario.
4. Si el acceso es rechazado, compruebe los datos con el responsable del sistema. El servicio REST responde `400` ante campos vacíos y `401` si las credenciales no coinciden.

El endpoint implementado es `POST /auth/login`. Su respuesta satisfactoria incluye datos públicos del usuario y no devuelve el hash de contraseña. El flujo debe probarse con una cuenta de ensayo antes de presentarlo como validado en un entorno concreto.

### 4.2 Usuarios

La API permite listar y consultar usuarios, registrar, actualizar y eliminar. Para registrar se requieren nombres, apellidos, cédula, fecha de nacimiento y contraseña. La cédula debe contener dígitos; la fecha de nacimiento no puede ser futura; la cédula duplicada se rechaza. La contraseña se transforma mediante `PasswordUtil` antes de persistirse.

La eliminación es irreversible desde el endpoint. Úsela solo cuando la política del entorno lo autorice y tras verificar que se trabaja con datos de prueba. No se afirma que la interfaz exponga todas las operaciones de la API.

### 4.3 Vehículos

La API permite listar, consultar, registrar, actualizar y eliminar vehículos. El registro requiere placa, marca y modelo; valida año entre 1900 y 2100 y rechaza placas duplicadas. La placa se normaliza a mayúsculas y el estado inicial predeterminado es `DISPONIBLE`.

Confirme la placa y los datos antes de guardar. La eliminación de un vehículo debe reservarse para datos desechables autorizados.

### 4.4 Reservas

La API permite listar reservas, filtrar por `usuarioId`, consultar una reserva, crearla y cancelarla. Crear una reserva requiere identificadores existentes de usuario y vehículo, y fechas. La fecha final no puede ser anterior a la inicial. Se rechazan cruces con reservas activas del mismo vehículo. La cancelación cambia el estado a `CANCELADA` y conserva la reserva en el historial.

Antes de enviar una reserva, confirme las fechas y los identificadores. No cree ni cancele datos reales para una demostración sin autorización.

### 4.5 Reportes

`GET /reportes` entrega los conteos de usuarios, vehículos, vehículos disponibles, reservas activas y canceladas. Los valores son dinámicos y dependen de la base conectada. Los valores comunicados en una prueba anterior no deben interpretarse como valores actuales.

## 5. Cuidado de datos y seguridad

- No comparta contraseñas ni datos personales de producción en capturas o documentos.
- Use datos ficticios únicamente en una base aislada de pruebas.
- No habilite operaciones POST, PUT o DELETE en Postman hasta confirmar que se apunta a una base de pruebas.
- Revise los datos antes de confirmar cualquier operación de escritura.
- Informe errores al responsable técnico con hora, pantalla y mensaje; oculte credenciales y datos sensibles.

## 6. Estado de validación conocido

El usuario informó HTTP 200 para los GET de usuarios, vehículos, reservas y reportes; la matriz los conserva como `REPORTADO; EVIDENCIA PENDIENTE`, no como aprobados. Los casos de escritura de la matriz siguen pendientes. Consulte el registro de Semana 6 para el estado documentado y no atribuya al manual resultados adicionales.
