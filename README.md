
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
| OCP       |                        |                       |                    |
| LSP       |                        |                       |                    |
| ISP       |                        |                       |                    |
| DIP       |                        |                       |                    |

## 4. Verificación funcional

| Comprobación | Resultado (PASS / FAIL) |
|--------------|-------------------------|
| Compilación y ejecución | |
| Ocho pruebas de regresión originales | |
| Descuento VIP del 20 % | |
| Pago inmediato y diferido | |
| Generación de facturas y notificaciones | |
| Funcionamiento con un repositorio alternativo | |

## 5. Conclusión grupal

Explica brevemente cuál fue la mejora de diseño más significativa
del proyecto y por qué.

Máximo 100 palabras.

## 6. Instrucciones de ejecución

Consultar el archivo GUIA_EJECUCION.md.

Si la refactorización requiere cambios en los comandos de
compilación o ejecución, actualizar dicho archivo.
