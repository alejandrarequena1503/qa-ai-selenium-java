# QASD-8 · CP-07 · Validar inicio de sesión con usuario bloqueado

**Estado en Jira.** Listo.

**Historia principal.** [QASD-1](QASD-1.md).

## Caso de prueba

**Precondiciones comunes a los siete casos.** Google Chrome está disponible, SauceDemo es accesible y el navegador no tiene una sesión activa en la aplicación. Cada caso comienza de forma independiente.

* **Objetivo.** Verificar que una cuenta bloqueada es rechazada con el mensaje específico de bloqueo, aunque se ingrese la contraseña pública válida.
* **Criterio de aceptación.** CA-04.
* **Tipo.** Negativo.
* **Precondiciones.** Aplican las precondiciones comunes. La cuenta pública `locked_out_user` está bloqueada.
* **Datos de prueba.** Username `locked_out_user`, Password `secret_sauce`.
* **Candidato a automatización.** No.

| Paso | Acción | Resultado esperado |
| --- | --- | --- |
| 1 | Abrir `https://www.saucedemo.com/`. | Se muestran los campos **Username** y **Password** y el botón **Login**. |
| 2 | Ingresar `locked_out_user` en **Username** y `secret_sauce` en **Password**. | **Username** muestra `locked_out_user` y **Password** contiene el valor ingresado enmascarado. |
| 3 | Pulsar **Login**. | Se rechaza el acceso, se mantiene la pantalla de **Login** y se muestra `Epic sadface: Sorry, this user has been locked out.`. |

## Registro de ejecución · CP-07 · 08/12/2026

* **Fecha de exploración manual.** 08/12/2026.
* **Fecha de registro de resultados.** 08/12/2026.
* **Caso.** CP-07 (QASD-8).
* **Criterio de aceptación.** CA-04 (QASD-1).
* **Tipo de ejecución.** Manual.
* **Resultado esperado.** Rechazar al usuario bloqueado y mostrar `Epic sadface: Sorry, this user has been locked out.`
* **Resultado obtenido.** El formulario conservó `locked_out_user` y mostró el aviso de bloqueo esperado.
* **Estado de ejecución.** PASSED.
* **Evidencias adjuntas.** [Exploracion_Login_Usuario_Bloqueado_Resultado_recorte.png](../evidencias/Exploracion_Login_Usuario_Bloqueado_Resultado_recorte.png).
