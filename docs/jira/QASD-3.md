# QASD-3 · CP-02 · Validar inicio de sesión con usuario inválido

**Estado en Jira.** Listo.

**Historia principal.** [QASD-1](QASD-1.md).

## Caso de prueba

**Precondiciones comunes a los siete casos.** Google Chrome está disponible, SauceDemo es accesible y el navegador no tiene una sesión activa en la aplicación. Cada caso comienza de forma independiente.

* **Objetivo.** Verificar que un usuario inválido es rechazado aunque se ingrese la contraseña pública válida.
* **Criterio de aceptación.** CA-02.
* **Tipo.** Negativo.
* **Precondiciones.** Aplican las precondiciones comunes.
* **Datos de prueba.** Username `invalid_user`, Password `secret_sauce`.
* **Candidato a automatización.** No.

| Paso | Acción | Resultado esperado |
| --- | --- | --- |
| 1 | Abrir `https://www.saucedemo.com/`. | Se muestran los campos **Username** y **Password** y el botón **Login**. |
| 2 | Ingresar `invalid_user` en **Username** y `secret_sauce` en **Password**. | **Username** muestra `invalid_user` y **Password** contiene el valor ingresado enmascarado. |
| 3 | Pulsar **Login**. | Se rechaza el acceso, se mantiene la pantalla de **Login** y se muestra `Epic sadface: Username and password do not match any user in this service`. |

## Registro de ejecución · CP-02 · 08/12/2026

* **Fecha de exploración manual.** 08/12/2026.
* **Fecha de registro de resultados.** 08/12/2026.
* **Caso.** CP-02 (QASD-3).
* **Criterio de aceptación.** CA-02 (QASD-1).
* **Tipo de ejecución.** Manual.
* **Resultado esperado.** Rechazar el usuario inválido y mostrar `Epic sadface: Username and password do not match any user in this service` en Login.
* **Resultado obtenido.** El formulario conservó `invalid_user` y mostró el aviso esperado.
* **Estado de ejecución.** PASSED.
* **Evidencias adjuntas.** [Exploracion_Login_Usuario_Invalido_Datos_recorte.png](../evidencias/Exploracion_Login_Usuario_Invalido_Datos_recorte.png), [Exploracion_Login_Usuario_Invalido_Resultado_recorte.png](../evidencias/Exploracion_Login_Usuario_Invalido_Resultado_recorte.png).
