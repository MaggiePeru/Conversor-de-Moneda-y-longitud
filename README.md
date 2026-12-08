# Conversor de Moneda y Longitud

[![CI](https://github.com/MaggiePeru/Conversor-de-Moneda-y-longitud/actions/workflows/ci.yml/badge.svg)](https://github.com/MaggiePeru/Conversor-de-Moneda-y-longitud/actions)
![Java 17](https://img.shields.io/badge/Java-17-orange)

Aplicación de escritorio en **Java (Swing)** que convierte monedas y unidades de longitud. Proyecto del bootcamp **Alura**.

> **English summary:** Java 17 Swing desktop app that converts currencies (PEN ⇄ USD, EUR, GBP, JPY, KRW) and lengths (km, m, cm). Built with Maven; conversion logic is separated from the UI and covered by JUnit 5 tests. Exchange rates are fixed values, not live data.

## Demo

[![Video del conversor](https://img.youtube.com/vi/6uzC-awjncw/0.jpg)](https://www.youtube.com/watch?v=6uzC-awjncw)

| | |
|---|---|
| ![Menú](docs/convertor-1.png) | ![Opciones](docs/convertor-2.png) |
| ![Monto](docs/convertor-3.png) | ![Resultado](docs/convertor-4.png) |

## Funciones

- **Monedas** (ida y vuelta): Soles ⇄ Dólares, Euros, Libras Esterlinas, Yen japonés y Won sul-coreano.
- **Longitud**: kilómetros, metros y centímetros.
- Validación de datos: acepta punto o coma decimal y avisa si el texto no es un número.
- Las tasas son **valores fijos** definidos en `Conversiones.java` (no se consultan en línea).

## Cómo ejecutarlo

Requisitos: JDK 17+ y Maven.

```bash
mvn package
java -jar target/conversor-1.0.0.jar
```

## Pruebas

```bash
mvn test
```

Se prueban las tasas, que cada par de monedas sea inverso y la lectura de números inválidos.

## Estructura

```
src/main/java/conversor/
├── ClasePrincipal.java     # Ventana de inicio (menú)
├── ConversorMonedas.java   # Ventanas de monedas
├── ConvertorLongitud.java  # Ventanas de longitud
├── Conversion.java         # Una conversión: etiqueta + factor
└── Conversiones.java       # Catálogo de conversiones y lectura de números
src/test/java/conversor/    # Pruebas JUnit 5
```

## Qué aprendí

Programación orientada a objetos, interfaces gráficas con Swing, manejo de errores de entrada, separación de la lógica y la interfaz, pruebas unitarias con JUnit y Maven.

## Autora

Madeleine — [@MaggiePeru](https://github.com/MaggiePeru)
