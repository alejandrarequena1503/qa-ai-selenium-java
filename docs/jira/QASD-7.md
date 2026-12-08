# QASD-7 · CP-06 · Validar inicio de sesión con ambos campos vacíos

**Estado en Jira.** Listo.

**Historia principal.** [QASD-1](QASD-1.md).

**Defecto relacionado.** [QASD-9](QASD-9.md).

## Caso de prueba

**Precondiciones comunes a los siete casos.** Google Chrome está disponible, SauceDemo es accesible y el navegador no tiene una sesión activa en la aplicación. Cada caso comienza de forma independiente.

* **Objetivo.** Verificar que la validación informa la obligatoriedad de **Username** y **Password** al enviar el formulario vacío.
* **Criterio de aceptación.** CA-03.
* **Tipo.** Negativo.
* **Precondiciones.** Aplican las precondiciones comunes.
* **Datos de prueba.** Username vacío, Password vacío.
* **Candidato a automatización.** No.

| Paso | Acción | Resultado esperado |
| --- | --- | --- |
| 1 | Abrir `https://www.saucedemo.com/`. | Se muestran los campos **Username** y **Password** y el botón **Login**. |
| 2 | Dejar **Username** y **Password** vacíos. | Ambos campos quedan vacíos. |
| 3 | Pulsar **Login**. | Se rechaza el acceso, se mantiene la pantalla de **Login** y se muestra un mensaje que informa que **Username** y **Password** son obligatorios. El texto sugerido es `Epic sadface: Username and password are required`. |

## Registro de ejecución · CP-06 · 08/12/2026

* **Fecha de exploración manual.** 08/12/2026.
* **Fecha de registro de resultados.** 08/12/2026.
* **Caso.** CP-06 (QASD-7).
* **Criterio de aceptación.** CA-03 (QASD-1).
* **Tipo de ejecución.** Manual.
* **Resultado esperado.** Rechazar el acceso en Login e informar que Username y Password son obligatorios. Texto sugerido `Epic sadface: Username and password are required`.
* **Resultado obtenido.** Se rechazó el acceso y ambos campos permanecieron vacíos. El único aviso fue `Epic sadface: Username is required`. La discrepancia corresponde al requisito del mini proyecto. Defecto relacionado: QASD-9.
* **Estado de ejecución.** FAILED.
* **Evidencias adjuntas.** [Exploracion_Login_Ambos_Campos_Vacios_Resultado_recorte.png](../evidencias/Exploracion_Login_Ambos_Campos_Vacios_Resultado_recorte.png).
