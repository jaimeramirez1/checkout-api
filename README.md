# Checkout Service

Servicio de checkout en Spring Boot (Java 17) que calcula subtotal, aplica promociones por producto o por umbral de carrito, descuentos por medio de pago y entrega un desglose claro del total.

## Requisitos
- Java 17
- No se requiere Gradle instalado: usa el wrapper incluido (`./gradlew`).

## Cómo ejecutar
1. Instala Java 17 y asegúrate que `java` está en tu `PATH`.
2. En la raíz del proyecto:
   ```bash
   ./gradlew bootRun
   ```
3. La API queda en `http://localhost:8080`.

## Probar con curl
Usa el ejemplo incluido en `cart-example.json`:
```bash
curl -X POST http://localhost:8080/api/checkout \
  -H "Content-Type: application/json" \
  -d @cart-example.json
```

Ejemplo de respuesta:
```json
{
  "items": [
    {"productId": "SKU-RED-WINE", "name": "Vino Tinto", "unitPrice": 50.0, "quantity": 2, "lineTotal": 100.0},
    {"productId": "BREAD", "name": "Pan integral", "unitPrice": 20.0, "quantity": 1, "lineTotal": 20.0}
  ],
  "discounts": [
    {"label": "10% off en vino tinto", "amount": 10.0, "type": "PROMOTION"},
    {"label": "5% off por superar $100", "amount": 6.0, "type": "PROMOTION"},
    {"label": "Descuento por debit", "amount": 10.4, "type": "PAYMENT"}
  ],
  "subtotal": 120.0,
  "totalDiscount": 26.4,
  "total": 93.6
}
```

## Lógica de negocio
- **Promociones configuradas** (ver `PromotionConfig`):
  - 10% para el SKU `SKU-RED-WINE`.
  - 5% sobre el subtotal si el carrito supera $100.
- **Descuentos por medio de pago** (`PaymentDiscountService`):
  - Débito 10%, efectivo 5%, billetera digital 3%.
- El descuento por medio de pago se aplica después de las promociones, sobre el subtotal neto.
- El desglose incluye cada promoción aplicada y el descuento por pago.

## Extensibilidad
- Nuevas promociones: implementar `PromotionRule` y agregarlas al `PromotionEngine` en la configuración.
- Nuevos medios de pago: agregar al enum `PaymentMethod` y mapear porcentaje en `PaymentDiscountService`.

## Pruebas
```bash
./gradlew test
```

## Decisiones y trade-offs
- Se usa `BigDecimal` con redondeo HALF_UP para cálculos monetarios y se centraliza el redondeo en `CheckoutSummary`.
- Las promociones son reglas puras (sin estado) para facilitar pruebas y extensibilidad.
- No se persiste estado ni se integra con pasarelas de pago reales; la confirmación es simulada.
