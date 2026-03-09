# Reto Técnico QA Automation - Demoblaze E2E

## Requisitos Previos
- Java JDK 17 o superior.
- Apache Maven instalado y configurado en las variables de entorno.
- Navegador Google Chrome.

## Arquitectura del Proyecto
- Lenguaje: Java
- Herramienta E2E: Selenium WebDriver (v4.16.1)
- Framework BDD: Cucumber (v7.15.0)
- Gestor de dependencias: Maven
- Runner de pruebas: JUnit 4
- Gestión de Drivers: WebDriverManager (Bonigarcia)

## Instrucciones de Ejecución
Existen dos formas de ejecutar la suite de pruebas:

Opción 1: Vía Consola (Recomendado)
1. Abrir una terminal en el directorio raíz del proyecto (donde se encuentra el pom.xml).
2. Ejecutar el comando: mvn clean test

Opción 2: Vía IDE (IntelliJ / Eclipse)
1. Navegar a src/test/java/runner/Runner.java.
2. Hacer clic derecho sobre la clase y seleccionar "Run 'Runner'".

## Reportes
Al finalizar la ejecución, Cucumber generará automáticamente un reporte HTML detallado.
Puede encontrarlo en la siguiente ruta:
target/cucumber-reports.html