# Resultados de ejecución

## Alcance y ambiente

El 8 de diciembre de 2026 se documentaron los resultados de los siete casos de inicio de sesión de SauceDemo asociados a [QASD-1](https://alejandra1503.atlassian.net/browse/QASD-1). Se registraron seis ejecuciones manuales de la exploración en Google Chrome y una ejecución automatizada de **CP-01**. La automatización se ejecutó en Windows con Google Chrome 155, Java 17, Selenium WebDriver, JUnit 5 y Maven Surefire. Se utilizaron datos públicos de prueba.

La analista QA realizó la exploración manual en Chrome, aportó las evidencias y aprobó los casos, los resultados y el registro del defecto. Codex asistió en el diseño, implementó y ejecutó CP-01 con autorización, contrastó las capturas con los resultados esperados y registró y verificó los resultados, las evidencias y las vinculaciones mediante el MCP de Atlassian.

## Resultados por caso

Los nombres de la última columna corresponden a los archivos adjuntos en los tickets Jira. Las capturas manuales se adjuntaron como copias recortadas del área de SauceDemo, con los originales intactos. Las descripciones completas de los pasos y resultados esperados están en los [casos de prueba](casos-de-prueba.md).

| Caso | Ticket Jira | Criterio | Ejecución | Resultado esperado | Resultado obtenido | Estado | Evidencia adjunta |
|---|---|---|---|---|---|---|---|
| CP-01 | [QASD-2](https://alejandra1503.atlassian.net/browse/QASD-2) | CA-01 | Automatizada | Abrir `/inventory.html` y mostrar **Products** y **Sauce Labs Backpack**. | Las aserciones confirmaron la URL, el encabezado y el producto. El encabezado y el producto se ven en la captura. | PASSED | `CP-01_QASD-2_PASSED_20261208-171605-113945300.png` |
| CP-02 | [QASD-3](https://alejandra1503.atlassian.net/browse/QASD-3) | CA-02 | Manual | Rechazar el usuario inválido, permanecer en Login y mostrar `Epic sadface: Username and password do not match any user in this service`. | El formulario mantuvo `invalid_user` y mostró el aviso esperado. | PASSED | `Exploracion_Login_Usuario_Invalido_Datos_recorte.png` y `Exploracion_Login_Usuario_Invalido_Resultado_recorte.png` |
| CP-03 | [QASD-4](https://alejandra1503.atlassian.net/browse/QASD-4) | CA-02 | Manual | Rechazar la contraseña inválida, permanecer en Login y mostrar `Epic sadface: Username and password do not match any user in this service`. | El formulario mantuvo `standard_user` y mostró el aviso esperado. | PASSED | `Exploracion_Login_Contrasena_Invalida_Datos_recorte.png` y `Exploracion_Login_Contrasena_Invalida_Resultado_recorte.png` |
| CP-04 | [QASD-5](https://alejandra1503.atlassian.net/browse/QASD-5) | CA-03 | Manual | Rechazar el acceso, permanecer en Login y mostrar `Epic sadface: Username is required`. | Username permaneció vacío y se mostró el aviso esperado. | PASSED | `Exploracion_Login_Usuario_Vacio_Resultado_recorte.png` |
| CP-05 | [QASD-6](https://alejandra1503.atlassian.net/browse/QASD-6) | CA-03 | Manual | Rechazar el acceso, permanecer en Login y mostrar `Epic sadface: Password is required`. | Password permaneció vacío y se mostró el aviso esperado. | PASSED | `Exploracion_Login_Contrasena_Vacia_Resultado_recorte.png` |
| CP-06 | [QASD-7](https://alejandra1503.atlassian.net/browse/QASD-7) | CA-03 | Manual | Rechazar el acceso, permanecer en Login e informar que **Username** y **Password** son obligatorios. | Se rechazó el acceso. Ambos campos permanecieron vacíos y el único aviso fue `Epic sadface: Username is required`. | **FAILED** | `Exploracion_Login_Ambos_Campos_Vacios_Resultado_recorte.png` |
| CP-07 | [QASD-8](https://alejandra1503.atlassian.net/browse/QASD-8) | CA-04 | Manual | Rechazar el acceso y mostrar `Epic sadface: Sorry, this user has been locked out.`. | El formulario mantuvo `locked_out_user` y mostró el aviso de bloqueo esperado. | PASSED | `Exploracion_Login_Usuario_Bloqueado_Resultado_recorte.png` |

## Automatización de CP-01

La ejecución de `mvn test` con captura habilitada finalizó el **8 de diciembre de 2026** con **BUILD SUCCESS**. JUnit verificó los valores ingresados y el enmascaramiento de Password antes del envío. Después del envío comprobó la URL completa `https://www.saucedemo.com/inventory.html`, el encabezado **Products** y la presencia visible de **Sauce Labs Backpack**.

| Ejecutadas | Exitosas | Fallidas | Con errores | Omitidas | Duración de la prueba |
|---:|---:|---:|---:|---:|---:|
| 1 | 1 | 0 | 0 | 0 | 2,571 s |

Surefire generó `com.qaaiselenium.tests.LoginTest.txt` y `TEST-com.qaaiselenium.tests.LoginTest.xml` en `target/surefire-reports/`. La captura **PASSED** se verificó como PNG válido y se inspeccionó visualmente. Se generó en `target/screenshots/` después de las aserciones y antes de cerrar Chrome. La captura **FAILED** está implementada para una sesión activa y queda pendiente de validación mediante una ejecución fallida. Estas rutas contienen artefactos locales y quedan fuera del repositorio.

## Defecto y trazabilidad en Jira

[QASD-9](https://alejandra1503.atlassian.net/browse/QASD-9) registra que el aviso identifica únicamente **Username** al enviar ambos campos vacíos. Se vinculó con [QASD-7](https://alejandra1503.atlassian.net/browse/QASD-7), caso que detectó el resultado, y con [QASD-1](https://alejandra1503.atlassian.net/browse/QASD-1), historia que contiene CA-03. El defecto quedó **Por hacer**, con prioridad **Baja** y severidad **Baja** consignada en la descripción. Incluye una copia de la evidencia de CP-06.

La discrepancia se refiere al incumplimiento del **CA-03 definido para el mini proyecto**. Los requisitos originales de SauceDemo quedan fuera del alcance de esta evaluación. Las siete subtareas quedaron en **Listo** tras registrar su ejecución y conservan su veredicto en el comentario correspondiente. La historia permanece **Por hacer**.

## Limitaciones e inconvenientes

- La ejecución se limitó a los datos y escenarios aprobados de inicio de sesión en Google Chrome. Las capturas manuales con contraseñas enmascaradas permiten comprobar que el campo contiene un valor. El valor exacto introducido consta en el registro de la exploración. En CP-02 y CP-03, el aviso aparece parcialmente recortado en sus bordes y su texto se contrastó con la [exploración funcional](exploracion-funcional.md).
- El primer intento de Maven desde el entorno restringido se detuvo por falta de acceso al repositorio local de dependencias. El reintento autorizado completó la ejecución. Selenium informó que no encontró una implementación de CDP compatible con Chrome 155. La prueba y la captura se completaron mediante WebDriver.
- La red del entorno restringido impidió la primera conexión a Atlassian Media. La carga se completó con autorización de red y se verificaron los identificadores de los adjuntos en Jira.

## Métricas finales

| Métrica | Total |
|---|---:|
| Historias de usuario | 1 |
| Criterios de aceptación | 4 |
| Casos diseñados | 7 |
| Casos ejecutados | 7 |
| Casos manuales | 6 |
| Casos automatizados | 1 |
| Casos PASSED | 6 |
| Casos FAILED | 1 |
| Porcentaje de éxito | 85,71 % |
| Porcentaje de fallo | 14,29 % |
| Defectos registrados | 1 |
| Adjuntos registrados en Jira | 10 |

Los porcentajes se calcularon sobre los siete casos ejecutados. Los diez adjuntos se distribuyen entre nueve en los casos y uno en el defecto.

## Conclusiones

CP-01 confirma el acceso al inventario con credenciales válidas. Los escenarios negativos rechazaron el acceso y cinco cumplieron la validación esperada. CP-06 identificó una diferencia concreta en el mensaje de campos obligatorios y quedó trazado desde CA-03 hasta el defecto y su evidencia. La revisión y aprobación de la analista respaldan el registro final de cada caso.
