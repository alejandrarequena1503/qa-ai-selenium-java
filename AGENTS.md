# qa-ai-selenium-java

## Contexto

Mini proyecto de automatización de pruebas funcionales para demostrar la aplicación práctica de conocimientos de QA y el uso responsable de la inteligencia artificial como apoyo. La aplicación bajo prueba es SauceDemo (https://www.saucedemo.com/).

## Alcance

- Limitar las pruebas a la funcionalidad de inicio de sesión.
- Crear una historia de usuario y diseñar casos de prueba funcionales.
- Automatizar un único caso de prueba, el inicio de sesión con credenciales válidas.
- Gestionar la historia, los casos de prueba y los defectos en Jira, si corresponde.
- Crear y documentar el repositorio en Git y GitHub.

## Tecnologías

Java 17, Selenium WebDriver, JUnit 5, Page Object Model (POM), Maven, Google Chrome, IntelliJ IDEA, Git, GitHub y Jira.

## Buenas prácticas de automatización

- Separar los localizadores y las acciones de cada página de la lógica de las pruebas mediante POM.
- Usar esperas explícitas con `WebDriverWait` y evitar esperas estáticas con `Thread.sleep`.
- Verificar los resultados esperados con aserciones de JUnit.
- Inicializar el navegador antes de la prueba y garantizar su cierre al finalizar, incluso ante fallos.
- Mantener una estructura sencilla, legible y mantenible, sin dependencias ni funcionalidades innecesarias.

## Uso responsable de IA y flujo de trabajo

- Utilizar exclusivamente información pública y datos de prueba. No acceder a información confidencial, credenciales privadas ni archivos ajenos al proyecto.
- No almacenar ni publicar información sensible.
- Solicitar aprobación del usuario antes de crear o modificar archivos, ejecutar comandos o interactuar con servicios externos.
- Trabajar por etapas y esperar la aprobación del usuario antes de avanzar a la siguiente.
- Explicar en español cada acción, comando y decisión técnica.
- No inventar resultados de pruebas ni reportes de defectos. Someter los resultados generados a revisión y validación humana.
- Mantener el alcance acordado y evitar funcionalidades que no se hayan solicitado.
