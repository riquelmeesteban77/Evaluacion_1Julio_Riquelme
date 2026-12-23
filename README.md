# Evaluacion_1Julio_Riquelme

Aplicación Android en **Kotlin** (Views / `ConstraintLayout`) para calcular la cuenta de una mesa con subtotales por plato, propina sugerida del 10 % y formato monetario en pesos chilenos (`es-CL`).

## Clases principales
- `ItemMenu`: define `nombre` y `precio` (`String`) junto con `obtenerPrecioNumerico(): Int` para parseo seguro (`toIntOrNull() ?: 0`).
- `ItemMesa`: asocia `ItemMenu` y `cantidad` (`Int`), calculando el subtotal por ítem.
- `CuentaMesa`: gestiona los ítems de la mesa, el interruptor de propina (`aceptaPropina`), el redondeo (`roundToInt()`) y los totales.
- `MainActivity`: enlaza `activity_main.xml`, escucha cambios en cantidades y propina, y refresca la vista.

## Estructura relevante
```text
app/src/main/
├── java/com/example/evaluacion_1julio_riquelme/
│   ├── ItemMenu.kt
│   ├── ItemMesa.kt
│   ├── CuentaMesa.kt
│   └── MainActivity.kt
└── res/layout/
    └── activity_main.xml
