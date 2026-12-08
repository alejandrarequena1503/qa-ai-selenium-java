# QASD-2 · CP-01 · Validar inicio de sesión con credenciales válidas

**Estado en Jira.** Listo.

**Historia principal.** [QASD-1](QASD-1.md).

## Caso de prueba

**Precondiciones comunes a los siete casos.** Google Chrome está disponible, SauceDemo es accesible y el navegador no tiene una sesión activa en la aplicación. Cada caso comienza de forma independiente.

* **Objetivo.** Verificar que una cuenta habilitada con credenciales válidas accede al inventario.
* **Criterio de aceptación.** CA-01.
* **Tipo.** Positivo.
* **Precondiciones.** Aplican las precondiciones comunes. La cuenta pública `standard_user` está habilitada.
* **Datos de prueba.** Username `standard_user`, Password `secret_sauce`.
* **Candidato a automatización.** Sí, con Selenium, Java y JUnit.

| Paso | Acción | Resultado esperado |
| --- | --- | --- |
| 1 | Abrir `https://www.saucedemo.com/`. | Se muestran los campos **Username** y **Password** y el botón **Login**. |
| 2 | Ingresar `standard_user` en **Username** y `secret_sauce` en **Password**. | **Username** muestra `standard_user` y **Password** contiene el valor ingresado enmascarado. |
| 3 | Pulsar **Login**. | Se abre `https://www.saucedemo.com/inventory.html`. Se muestran el encabezado **Products** y productos del inventario, entre ellos **Sauce Labs Backpack**. |

## Registro de ejecución · CP-01 · 08/12/2026

* **Fecha de ejecución.** 08/12/2026 a las 17:16 (hora local).
* **Fecha de registro de resultados.** 08/12/2026.
* **Caso.** CP-01 (QASD-2).
* **Criterio de aceptación.** CA-01 (QASD-1).
* **Tipo de ejecución.** Automatizada.
* **Resultado esperado.** Abrir `/inventory.html` y mostrar **Products** y **Sauce Labs Backpack**.
* **Resultado obtenido.** La prueba verificó la URL del inventario y la captura muestra **Products** y **Sauce Labs Backpack**.
* **Estado de ejecución.** PASSED.
* **Evidencias adjuntas.** [CP-01_QASD-2_PASSED_20261208-171605-113945300.png](../evidencias/CP-01_QASD-2_PASSED_20261208-171605-113945300.png).
* **Maven Surefire.** `BUILD SUCCESS`, 1 prueba ejecutada, 1 exitosa, 0 fallos, 0 errores y 0 omitidas (2,571 s).

[Reporte Surefire en texto](../reportes/surefire/com.qaaiselenium.tests.LoginTest.txt) · [Reporte Surefire en XML](../reportes/surefire/TEST-com.qaaiselenium.tests.LoginTest.xml)
