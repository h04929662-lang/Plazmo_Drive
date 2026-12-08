# Lecciones aprendidas - PLAZMO DRIVE

**Fecha:** 07/12/2026

## Aprendizajes técnicos

1. **Separar contrato y evidencia.** Un endpoint implementado o un resultado comunicado no sustituye una respuesta reproducible y adjunta. Por eso se diferencian los GET reportados de los casos API aprobados.
2. **Proteger datos durante QA.** Las operaciones POST, PUT y DELETE pueden alterar persistencia. La colección Postman debe mantenerse protegida hasta confirmar una base aislada y IDs desechables.
3. **No exponer secretos.** La contraseña de PostgreSQL se configura mediante `PLAZMODRIVE_DB_PASSWORD`, no debe registrarse en código, capturas ni archivos entregables.
4. **Medir cobertura con contexto.** JaCoCo reportó 13,51% de instrucciones; la cifra permite identificar trabajo pendiente, pero no mide por sí sola la calidad funcional.
5. **Documentar restricciones de infraestructura.** El datasource usa `localhost:5432`; Compose comparte la red del servicio PostgreSQL para acomodar ese valor. Las rutas de red no deben declararse validadas sin prueba real.
6. **Distinguir preparación de operación.** Tener Dockerfile y Compose no significa que la imagen haya construido o que la app haya conectado a PostgreSQL.
7. **Evitar cambios innecesarios de tecnología.** Mantener Java 21, Jakarta EE 10, Payara Micro, PostgreSQL y el frontend actual reduce riesgos y conserva la arquitectura acordada.
8. **Registrar versiones con precisión.** Maven declara 1.0.0, pero no hay evidencia de etiqueta Git; ambas cosas no deben confundirse.

## Prácticas para la siguiente iteración

- Guardar salida y fecha de cada prueba automatizada.
- Adjuntar exportaciones/capturas de Postman sin datos sensibles.
- Mantener datos QA ficticios, repetibles y eliminables.
- Preparar un entorno aislado antes de cualquier prueba destructiva.
- Resolver la estrategia de DDL para ambientes persistentes.
- Revisar cobertura a partir de clases y flujos relevantes, no perseguir únicamente un porcentaje.
- Confirmar la rúbrica del SENA antes de declarar completa la entrega académica.

## Alcance de estas lecciones

Son recomendaciones derivadas del trabajo y estado documentado del proyecto. No se presentan como una evaluación independiente ni como evidencia de incidentes no reportados.
