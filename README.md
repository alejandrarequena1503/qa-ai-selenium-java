# qa-ai-selenium-java

Mini proyecto para aplicar prácticas de QA funcional, automatización y gestión de defectos con asistencia de inteligencia artificial. La aplicación bajo prueba es [SauceDemo](https://www.saucedemo.com/).

## Alcance funcional

El proyecto cubre el inicio de sesión en Google Chrome. La historia [QASD-1](docs/jira/QASD-1.md) reúne cuatro criterios de aceptación y siete casos. El único caso automatizado es **CP-01** ([QASD-2](docs/jira/QASD-2.md), **CA-01**). Verifica que una cuenta habilitada con credenciales públicas válidas accede a la URL del inventario y que se muestran **Products** y **Sauce Labs Backpack**. Los otros seis escenarios se ejecutaron manualmente.

## Tecnologías y requisitos

La automatización usa **Java 17**, **Selenium WebDriver**, **JUnit 5** y **Maven**, con **Surefire** para ejecutar la prueba y generar reportes. El proyecto utiliza Google Chrome, IntelliJ IDEA, Git y GitHub, y gestiona la trazabilidad en Jira mediante el MCP de Atlassian.

Para ejecutar la prueba se requiere JDK 17, Maven 3.9.x configurado para usar ese JDK, Google Chrome instalado y acceso a SauceDemo. La resolución inicial de dependencias y del controlador puede requerir acceso de red. IntelliJ IDEA es opcional para ejecutar desde la terminal.

## Estructura del proyecto

```text
.
├── pom.xml
├── docs/
│   ├── inicio-de-sesion.md
│   ├── exploracion-funcional.md
│   ├── casos-de-prueba.md
│   ├── resultados-ejecucion.md
│   ├── jira/
│   ├── evidencias/
│   └── reportes/surefire/
└── src/test/java/com/qaaiselenium/
    ├── pages/
    │   ├── LoginPage.java
    │   └── InventoryPage.java
    └── tests/
        └── LoginTest.java
```

El patrón **Page Object Model (POM)** mantiene los localizadores y las acciones de cada página en su propia clase. `LoginPage` gestiona el formulario y el envío de credenciales. `InventoryPage` consulta la URL, el encabezado y los productos. `LoginTest` inicia y cierra Chrome, ejecuta el flujo y concentra las aserciones de JUnit. Los Page Objects usan esperas explícitas con `WebDriverWait`.

## Ejecución y evidencias

Desde la raíz del repositorio, ejecutar:

```sh
mvn test
```

Surefire ejecuta una prueba. Selenium usa `TakesScreenshot` antes de cerrar Chrome y guarda las capturas en `target/screenshots/`. Los nombres siguen el formato `CP-01_QASD-2_<PASSED|FAILED>_<fecha-hora>.png`. Tras las aserciones exitosas se captura el inventario. Ante un fallo se intenta capturar el estado del navegador si hay una sesión activa. Un error al capturar se registra y se conserva el resultado original de la prueba.

La captura automática **PASSED** se verificó. La ruta **FAILED** está implementada y queda pendiente de validación mediante una ejecución fallida. Los reportes de texto y XML de Surefire se generan en `target/surefire-reports/`. Ambos directorios contienen artefactos locales de ejecución y quedan fuera del repositorio.

## Jira y participación de la IA

La analista QA realizó la exploración manual en Chrome, aportó las capturas y revisó y aprobó las propuestas y los resultados. Codex asistió en la redacción de la historia y los criterios, el diseño de casos, la implementación y ejecución de CP-01, la revisión de evidencias, la gestión del defecto y la documentación final.

Con las aprobaciones de la analista, Codex utilizó el MCP de Atlassian para consultar y registrar la historia y sus subtareas, comentar los resultados, adjuntar evidencias, actualizar estados y vincular el defecto con el caso y la historia. Las pautas del trabajo por etapas están en [AGENTS.md](AGENTS.md).

## Resultados finales

Se documentaron **1 historia**, **4 criterios** y **7 casos diseñados y ejecutados**. De los siete casos, **6 fueron manuales** y **1 automatizado**. Hubo **6 PASSED (85,71 %)** y **1 FAILED (14,29 %)**. En Jira se registraron **10 adjuntos** y **1 defecto**, [QASD-9](docs/jira/QASD-9.md), por el incumplimiento de **CA-03** en CP-06. El hallazgo se evalúa contra el requisito del mini proyecto. Los requisitos originales de SauceDemo quedan fuera del alcance de esa evaluación.

## Documentación

- [Historia de usuario y criterios de aceptación](docs/inicio-de-sesion.md)
- [Exploración funcional manual](docs/exploracion-funcional.md)
- [Casos de prueba funcionales](docs/casos-de-prueba.md)
- [Resultados de ejecución y evidencias](docs/resultados-ejecucion.md)
- [Respaldo de Jira con historia, casos, comentarios y defecto](docs/jira/README.md)
- [Capturas por caso de prueba](docs/evidencias/README.md)
- Surefire · [Reporte de texto](docs/reportes/surefire/com.qaaiselenium.tests.LoginTest.txt) y [reporte XML depurado](docs/reportes/surefire/TEST-com.qaaiselenium.tests.LoginTest.xml). El XML conserva el caso, los contadores y los tiempos de la ejecución. Las propiedades del equipo y los logs se reservaron en el reporte local.
- Código fuente · [LoginPage](src/test/java/com/qaaiselenium/pages/LoginPage.java), [InventoryPage](src/test/java/com/qaaiselenium/pages/InventoryPage.java) y [LoginTest](src/test/java/com/qaaiselenium/tests/LoginTest.java).
