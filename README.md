# DS.2E1--Ejercicio-10-Contenedor-de-Estado-Global-y-Auditoria-de-Seguridad

### **Explicación y Razonamiento de la Solución (para documentar)**

&gt; **Razonamiento:** Para construir un auditor central de seguridad de grado empresarial resistente a manipulaciones y duplicaciones, se aplicó el patrón **Singleton** utilizando la estructura de un **enum** **en Java**.

* **Protección Avanzada de Instancia Única (** **enum AuditoriaSeguridad** **):** El uso de `enum` proporciona protección nativa contra la duplicación por reflexión, clonación y deserialización en Java, asegurando que exista exactamente una única instancia global (`INSTANCIA`) en toda la aplicación.
* **Garantía de Orden Cronológico Estricto:** El método `registrar` ajusta dinámicamente las marcas de tiempo (`Instant`) agregando nanosegundos si se detectan eventos simultáneos, garantizando una secuencia inalterable de auditoría.
* **Seguridad Multihilo y Trazabilidad Inmutable:** Todos los accesos a la traza de auditoría están sincronizados (`synchronized`) y la consulta del historial devuelve una copia inmutable (`List.copyOf`), impidiendo que componentes externos alteren los registros almacenados.

* <img width="1280" height="292" alt="captura" src="https://github.com/user-attachments/assets/05c322ac-17e7-4d53-9dfa-27920c2e722a" />
