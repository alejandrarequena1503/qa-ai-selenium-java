# QASD-6 · CP-05 · Validar inicio de sesión con contraseña vacía

**Estado en Jira.** Listo.

**Historia principal.** [QASD-1](QASD-1.md).

## Caso de prueba

**Precondiciones comunes a los siete casos.** Google Chrome está disponible, SauceDemo es accesible y el navegador no tiene una sesión activa en la aplicación. Cada caso comienza de forma independiente.

* **Objetivo.** Verificar que se informa la obligatoriedad de **Password** cuando solo ese campo está vacío.
* **Criterio de aceptación.** CA-03.
* **Tipo.** Negativo.
* **Precondiciones.** Aplican las precondiciones comunes. La cuenta pública `standard_user` está habilitada.
* **Datos de prueba.** Username `standard_user`, Password vacío.
* **Candidato a automatización.** No.

| Paso | Acción | Resultado esperado |
| --- | --- | --- |
| 1 | Abrir `https://www.saucedemo.com/`. | Se muestran los campos **Username** y **Password** y el botón **Login**. |
| 2 | Ingresar `standard_user` en **Username** y dejar **Password** vacío. | **Username** muestra `standard_user` y **Password** queda vacío. |
| 3 | Pulsar **Login**. | Se rechaza el acceso, se mantiene la pantalla de **Login** y se muestra `Epic sadface: Password is required`. |

## Registro de ejecución · CP-05 · 08/12/2026

* **Fecha de exploración manual.** 08/12/2026.
* **Fecha de registro de resultados.** 08/12/2026.
* **Caso.** CP-05 (QASD-6).
* **Criterio de aceptación.** CA-03 (QASD-1).
* **Tipo de ejecución.** Manual.
* **Resultado esperado.** Rechazar el acceso con Password vacío y mostrar `Epic sadface: Password is required`.
* **Resultado obtenido.** Se mantuvo Login con Password vacío y el aviso esperado.
* **Estado de ejecución.** PASSED.
* **Evidencias adjuntas.** [Exploracion_Login_Contrasena_Vacia_Resultado_recorte.png](../evidencias/Exploracion_Login_Contrasena_Vacia_Resultado_recorte.png).
