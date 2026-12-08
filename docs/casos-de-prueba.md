# Casos de prueba funcionales del inicio de sesión de SauceDemo

Los siete casos se basan en la historia de usuario y los criterios de aceptación aprobados, así como en la exploración manual en Google Chrome del 8 de diciembre de 2026.

**Precondiciones comunes a los siete casos.** Google Chrome está disponible, SauceDemo es accesible y el navegador no tiene una sesión activa en la aplicación. Cada caso comienza de forma independiente.

## CP-01 · Validar inicio de sesión con credenciales válidas

- **Objetivo.** Verificar que una cuenta habilitada con credenciales válidas accede al inventario.
- **Criterio de aceptación.** CA-01.
- **Tipo.** Positivo.
- **Precondiciones.** Aplican las precondiciones comunes. La cuenta pública `standard_user` está habilitada.
- **Datos de prueba.** Username `standard_user`, Password `secret_sauce`.
- **Candidato a automatización.** Sí, con Selenium, Java y JUnit.

| Paso | Acción | Resultado esperado |
|---|---|---|
| 1 | Abrir `https://www.saucedemo.com/`. | Se muestran los campos **Username** y **Password** y el botón **Login**. |
| 2 | Ingresar `standard_user` en **Username** y `secret_sauce` en **Password**. | **Username** muestra `standard_user` y **Password** contiene el valor ingresado enmascarado. |
| 3 | Pulsar **Login**. | Se abre `https://www.saucedemo.com/inventory.html`. Se muestran el encabezado **Products** y productos del inventario, entre ellos **Sauce Labs Backpack**. |

## CP-02 · Validar inicio de sesión con usuario inválido

- **Objetivo.** Verificar que un usuario inválido es rechazado aunque se ingrese la contraseña pública válida.
- **Criterio de aceptación.** CA-02.
- **Tipo.** Negativo.
- **Precondiciones.** Aplican las precondiciones comunes.
- **Datos de prueba.** Username `invalid_user`, Password `secret_sauce`.
- **Candidato a automatización.** No.

| Paso | Acción | Resultado esperado |
|---|---|---|
| 1 | Abrir `https://www.saucedemo.com/`. | Se muestran los campos **Username** y **Password** y el botón **Login**. |
| 2 | Ingresar `invalid_user` en **Username** y `secret_sauce` en **Password**. | **Username** muestra `invalid_user` y **Password** contiene el valor ingresado enmascarado. |
| 3 | Pulsar **Login**. | Se rechaza el acceso, se mantiene la pantalla de **Login** y se muestra `Epic sadface: Username and password do not match any user in this service`. |

## CP-03 · Validar inicio de sesión con contraseña inválida

- **Objetivo.** Verificar que una cuenta habilitada es rechazada cuando se ingresa una contraseña inválida.
- **Criterio de aceptación.** CA-02.
- **Tipo.** Negativo.
- **Precondiciones.** Aplican las precondiciones comunes. La cuenta pública `standard_user` está habilitada.
- **Datos de prueba.** Username `standard_user`, Password `invalid_password` como valor de prueba inválido.
- **Candidato a automatización.** No.

| Paso | Acción | Resultado esperado |
|---|---|---|
| 1 | Abrir `https://www.saucedemo.com/`. | Se muestran los campos **Username** y **Password** y el botón **Login**. |
| 2 | Ingresar `standard_user` en **Username** e `invalid_password` en **Password**. | **Username** muestra `standard_user` y **Password** contiene el valor ingresado enmascarado. |
| 3 | Pulsar **Login**. | Se rechaza el acceso, se mantiene la pantalla de **Login** y se muestra `Epic sadface: Username and password do not match any user in this service`. |

## CP-04 · Validar inicio de sesión con usuario vacío

- **Objetivo.** Verificar que se informa la obligatoriedad de **Username** cuando solo ese campo está vacío.
- **Criterio de aceptación.** CA-03.
- **Tipo.** Negativo.
- **Precondiciones.** Aplican las precondiciones comunes.
- **Datos de prueba.** Username vacío, Password `secret_sauce`.
- **Candidato a automatización.** No.

| Paso | Acción | Resultado esperado |
|---|---|---|
| 1 | Abrir `https://www.saucedemo.com/`. | Se muestran los campos **Username** y **Password** y el botón **Login**. |
| 2 | Dejar **Username** vacío e ingresar `secret_sauce` en **Password**. | **Username** queda vacío y **Password** contiene el valor ingresado enmascarado. |
| 3 | Pulsar **Login**. | Se rechaza el acceso, se mantiene la pantalla de **Login** y se muestra `Epic sadface: Username is required`. |

## CP-05 · Validar inicio de sesión con contraseña vacía

- **Objetivo.** Verificar que se informa la obligatoriedad de **Password** cuando solo ese campo está vacío.
- **Criterio de aceptación.** CA-03.
- **Tipo.** Negativo.
- **Precondiciones.** Aplican las precondiciones comunes. La cuenta pública `standard_user` está habilitada.
- **Datos de prueba.** Username `standard_user`, Password vacío.
- **Candidato a automatización.** No.

| Paso | Acción | Resultado esperado |
|---|---|---|
| 1 | Abrir `https://www.saucedemo.com/`. | Se muestran los campos **Username** y **Password** y el botón **Login**. |
| 2 | Ingresar `standard_user` en **Username** y dejar **Password** vacío. | **Username** muestra `standard_user` y **Password** queda vacío. |
| 3 | Pulsar **Login**. | Se rechaza el acceso, se mantiene la pantalla de **Login** y se muestra `Epic sadface: Password is required`. |

## CP-06 · Validar inicio de sesión con ambos campos vacíos

- **Objetivo.** Verificar que la validación informa la obligatoriedad de **Username** y **Password** al enviar el formulario vacío.
- **Criterio de aceptación.** CA-03.
- **Tipo.** Negativo.
- **Precondiciones.** Aplican las precondiciones comunes.
- **Datos de prueba.** Username vacío, Password vacío.
- **Candidato a automatización.** No.

| Paso | Acción | Resultado esperado |
|---|---|---|
| 1 | Abrir `https://www.saucedemo.com/`. | Se muestran los campos **Username** y **Password** y el botón **Login**. |
| 2 | Dejar **Username** y **Password** vacíos. | Ambos campos quedan vacíos. |
| 3 | Pulsar **Login**. | Se rechaza el acceso, se mantiene la pantalla de **Login** y se muestra un mensaje que informa que **Username** y **Password** son obligatorios. El texto sugerido es `Epic sadface: Username and password are required`. |

## CP-07 · Validar inicio de sesión con usuario bloqueado

- **Objetivo.** Verificar que una cuenta bloqueada es rechazada con el mensaje específico de bloqueo, aunque se ingrese la contraseña pública válida.
- **Criterio de aceptación.** CA-04.
- **Tipo.** Negativo.
- **Precondiciones.** Aplican las precondiciones comunes. La cuenta pública `locked_out_user` está bloqueada.
- **Datos de prueba.** Username `locked_out_user`, Password `secret_sauce`.
- **Candidato a automatización.** No.

| Paso | Acción | Resultado esperado |
|---|---|---|
| 1 | Abrir `https://www.saucedemo.com/`. | Se muestran los campos **Username** y **Password** y el botón **Login**. |
| 2 | Ingresar `locked_out_user` en **Username** y `secret_sauce` en **Password**. | **Username** muestra `locked_out_user` y **Password** contiene el valor ingresado enmascarado. |
| 3 | Pulsar **Login**. | Se rechaza el acceso, se mantiene la pantalla de **Login** y se muestra `Epic sadface: Sorry, this user has been locked out.`. |
