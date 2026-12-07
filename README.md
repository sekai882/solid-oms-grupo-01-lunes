
# Order Management System – Aplicación de SOLID

## 1. Información del equipo

- Grupo: 1
- Integrantes:
  - Josue Mullo
  - Thais Rojas 
  - Eduardo Andrade
  - 

## 2. Objetivo

Mejorar el diseño del proyecto Order Management System mediante
la aplicación de los cinco principios SOLID, conservando su
comportamiento funcional.

## 3. Aplicación de los principios SOLID

| Principio | Violación identificada | Solución implementada | Beneficio obtenido |
|-----------|------------------------|-----------------------|--------------------|
| SRP | OrderService mezclaba la coordinación del procesamiento de pedidos con la generación de facturas y el armado/envío de notificaciones de confirmación. | Se extrajo la generación de facturas a `InvoiceGenerator` y el envío de notificaciones de confirmación a `OrderNotifier`, dejando en `OrderService` únicamente la coordinación del pedido. | El formato de las facturas y el contenido o canal de las notificaciones pueden modificarse de forma independiente sin afectar a `OrderService`. |
| OCP | `DiscountCalculator` contenía decisiones por tipo de cliente, por lo que añadir un descuento requería modificar su lógica. | Se delega el cálculo en implementaciones de `DiscountPolicy`, registradas por tipo en un `Map`; una política por defecto cubre tipos desconocidos. | Se agregan o reemplazan descuentos mediante registro de políticas, sin modificar la lógica estable de cálculo. |
| LSP | El contrato original de `Payment` exigía cobrar el monto completo de inmediato, lo que contradecía a `DeferredPayment` (cobro inmediato `0`) y obligaba a `OrderService` a usar `instanceof DeferredPayment` como tratamiento especial. | Se definió en `Payment` un contrato común y coherente (precondición `amountCents >= 0` con `IllegalArgumentException`, postcondición `0 <= collected <= amountCents` sin `UnsupportedOperationException`), implementado uniformemente por `CreditCardPayment` y `DeferredPayment`, y se eliminó `instanceof` en `OrderService` para invocar `payment.pay(amount)` polimórficamente. | `CreditCardPayment` y `DeferredPayment` son completamente sustituibles como `Payment` sin condicionales por tipo concreto, permitiendo incorporar nuevas modalidades de pago sin modificar `OrderService`. |
| ISP | La interfaz monolítica `NotificationService` agrupaba `sendEmail`, `sendSMS` y `sendPush`, acoplando a los clientes a canales innecesarios y obligando a `EmailNotification` a implementar `sendSMS` y `sendPush` lanzando `UnsupportedOperationException`. | Se segregó `NotificationService` en contratos independientes por capacidad (`EmailNotificationService`, `SmsNotificationService` y `PushNotificationService`), `EmailNotification` implementó únicamente `EmailNotificationService` sin métodos ajenos y `OrderNotifier` pasó a depender solo de `EmailNotificationService`. | `OrderNotifier` y `EmailNotification` dependen exclusivamente de la capacidad de correo electrónico, evitando métodos artificiales y permitiendo evolucionar canales SMS o Push sin impactar al flujo de correo. |
| DIP       |                        |                       |                    |

## 4. Verificación funcional

| Comprobación | Resultado (PASS / FAIL) |
|--------------|-------------------------|
| Compilación y ejecución | PASS |
| Ocho pruebas de regresión originales | PASS |
| Descuento VIP del 20 % | PASS |
| Pago inmediato y diferido | PASS |
| Generación de facturas y notificaciones | PASS |
| Funcionamiento con un repositorio alternativo | |

## 5. Conclusión grupal

Explica brevemente cuál fue la mejora de diseño más significativa
del proyecto y por qué.

Máximo 100 palabras.

## 6. Instrucciones de ejecución

Consultar el archivo GUIA_EJECUCION.md.

Si la refactorización requiere cambios en los comandos de
compilación o ejecución, actualizar dicho archivo.
