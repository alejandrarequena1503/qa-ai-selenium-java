# QASD-5 · CP-04 · Validar inicio de sesión con usuario vacío

**Estado en Jira.** Listo.

**Historia principal.** [QASD-1](QASD-1.md).

## Caso de prueba

**Precondiciones comunes a los siete casos.** Google Chrome está disponible, SauceDemo es accesible y el navegador no tiene una sesión activa en la aplicación. Cada caso comienza de forma independiente.

* **Objetivo.** Verificar que se informa la obligatoriedad de **Username** cuando solo ese campo está vacío.
* **Criterio de aceptación.** CA-03.
* **Tipo.** Negativo.
* **Precondiciones.** Aplican las precondiciones comunes.
* **Datos de prueba.** Username vacío, Password `secret_sauce`.
* **Candidato a automatización.** No.

| Paso | Acción | Resultado esperado |
| --- | --- | --- |
| 1 | Abrir `https://www.saucedemo.com/`. | Se muestran los campos **Username** y **Password** y el botón **Login**. |
| 2 | Dejar **Username** vacío e ingresar `secret_sauce` en **Password**. | **Username** queda vacío y **Password** contiene el valor ingresado enmascarado. |
| 3 | Pulsar **Login**. | Se rechaza el acceso, se mantiene la pantalla de **Login** y se muestra `Epic sadface: Username is required`. |

## Registro de ejecución · CP-04 · 08/12/2026

* **Fecha de exploración manual.** 08/12/2026.
* **Fecha de registro de resultados.** 08/12/2026.
* **Caso.** CP-04 (QASD-5).
* **Criterio de aceptación.** CA-03 (QASD-1).
* **Tipo de ejecución.** Manual.
* **Resultado esperado.** Rechazar el acceso con Username vacío y mostrar `Epic sadface: Username is required`.
* **Resultado obtenido.** Se mantuvo Login con Username vacío y el aviso esperado.
* **Estado de ejecución.** PASSED.
* **Evidencias adjuntas.** [Exploracion_Login_Usuario_Vacio_Resultado_recorte.png](../evidencias/Exploracion_Login_Usuario_Vacio_Resultado_recorte.png).
