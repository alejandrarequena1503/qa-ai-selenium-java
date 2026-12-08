# QASD-4 · CP-03 · Validar inicio de sesión con contraseña inválida

**Estado en Jira.** Listo.

**Historia principal.** [QASD-1](QASD-1.md).

## Caso de prueba

**Precondiciones comunes a los siete casos.** Google Chrome está disponible, SauceDemo es accesible y el navegador no tiene una sesión activa en la aplicación. Cada caso comienza de forma independiente.

* **Objetivo.** Verificar que una cuenta habilitada es rechazada cuando se ingresa una contraseña inválida.
* **Criterio de aceptación.** CA-02.
* **Tipo.** Negativo.
* **Precondiciones.** Aplican las precondiciones comunes. La cuenta pública `standard_user` está habilitada.
* **Datos de prueba.** Username `standard_user`, Password `invalid_password` como valor de prueba inválido.
* **Candidato a automatización.** No.

| Paso | Acción | Resultado esperado |
| --- | --- | --- |
| 1 | Abrir `https://www.saucedemo.com/`. | Se muestran los campos **Username** y **Password** y el botón **Login**. |
| 2 | Ingresar `standard_user` en **Username** e `invalid_password` en **Password**. | **Username** muestra `standard_user` y **Password** contiene el valor ingresado enmascarado. |
| 3 | Pulsar **Login**. | Se rechaza el acceso, se mantiene la pantalla de **Login** y se muestra `Epic sadface: Username and password do not match any user in this service`. |

## Registro de ejecución · CP-03 · 08/12/2026

* **Fecha de exploración manual.** 08/12/2026.
* **Fecha de registro de resultados.** 08/12/2026.
* **Caso.** CP-03 (QASD-4).
* **Criterio de aceptación.** CA-02 (QASD-1).
* **Tipo de ejecución.** Manual.
* **Resultado esperado.** Rechazar la contraseña inválida y mostrar `Epic sadface: Username and password do not match any user in this service` en Login.
* **Resultado obtenido.** El formulario conservó `standard_user` y mostró el aviso esperado.
* **Estado de ejecución.** PASSED.
* **Evidencias adjuntas.** [Exploracion_Login_Contrasena_Invalida_Datos_recorte.png](../evidencias/Exploracion_Login_Contrasena_Invalida_Datos_recorte.png), [Exploracion_Login_Contrasena_Invalida_Resultado_recorte.png](../evidencias/Exploracion_Login_Contrasena_Invalida_Resultado_recorte.png).
