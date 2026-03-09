# Reto Técnico QA Automation - Monorepo (UI & API)

## Descripción
Este proyecto contiene la automatización de pruebas para dos plataformas:
1. UI: Flujo de compra E2E en Demoblaze (Selenium + Cucumber).
2. API: CRUD completo de usuarios en PetStore (Karate DSL).

## Requisitos
- Java JDK 17
- Maven 3.8+
- Google Chrome (para pruebas UI)

## Ejecución de Pruebas

### Pruebas de Interfaz (UI - Demoblaze)
Comando: mvn clean test -Dtest=Runner
Descripción: Automatiza la navegación, selección de 2 productos, validación de carrito y compra exitosa.

### Pruebas de Servicios (API - PetStore)
Comando: mvn clean test -Dtest=ApiRunner
Descripción: Ejecuta un flujo CRUD (POST, GET, PUT, DELETE) identificando entradas y capturando salidas.

## Reportes
- Reporte Cucumber (UI): target/cucumber-reports.html
- Reporte Karate (API): target/karate-reports/karate-summary.html