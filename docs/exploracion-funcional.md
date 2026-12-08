# Exploración funcional manual de SauceDemo

La persona responsable del proyecto realizó la exploración manualmente en Google Chrome el 8 de diciembre de 2026, con asistencia de IA para el análisis y la documentación. Los resultados fueron comunicados por esa persona y respaldados mediante capturas de pantalla. Codex no ejecutó la exploración.

## Resultados observados

| Condición | Resultado observado | Mensaje exacto |
|---|---|---|
| Abrir la pantalla inicial. | Se muestran los campos **Username** y **Password**, el botón **Login**, los usuarios públicos de prueba y la contraseña publicada por la aplicación. | |
| Enviar `standard_user` y `secret_sauce`. | Se accede a `https://www.saucedemo.com/inventory.html`. Se muestran el encabezado **Products** y productos del inventario, entre ellos **Sauce Labs Backpack**. | |
| Enviar `invalid_user` con la contraseña pública válida. | Se rechaza el acceso y se mantiene la pantalla de **Login**. | `Epic sadface: Username and password do not match any user in this service` |
| Enviar `standard_user` con una contraseña inválida. | Se rechaza el acceso y se mantiene la pantalla de **Login**. | `Epic sadface: Username and password do not match any user in this service` |
| Enviar **Username** vacío con la contraseña pública válida. | Se rechaza el acceso y se mantiene la pantalla de **Login**. | `Epic sadface: Username is required` |
| Enviar `standard_user` con **Password** vacío. | Se rechaza el acceso y se mantiene la pantalla de **Login**. | `Epic sadface: Password is required` |
| Enviar **Username** y **Password** vacíos. | Se rechaza el acceso, se mantiene la pantalla de **Login** y solo se informa la obligatoriedad de **Username**. | `Epic sadface: Username is required` |
| Enviar `locked_out_user` y `secret_sauce`. | Se rechaza el acceso y se mantiene la pantalla de **Login**. | `Epic sadface: Sorry, this user has been locked out.` |

## Hallazgo asociado a CP-06

- **Observado.** Al enviar ambos campos vacíos, el mensaje identifica únicamente **Username**.
- **Esperado según CA-03.** El mensaje debe informar que **Username** y **Password** son obligatorios. El texto sugerido es `Epic sadface: Username and password are required`. Este requisito fue definido para el mini proyecto.
- **Severidad.** Baja, documentada en la descripción del defecto.
- **Prioridad.** Baja.

El hallazgo se registró en Jira como [QASD-9](https://alejandra1503.atlassian.net/browse/QASD-9) y se vinculó con el caso CP-06 ([QASD-7](https://alejandra1503.atlassian.net/browse/QASD-7)) y la historia de usuario [QASD-1](https://alejandra1503.atlassian.net/browse/QASD-1). El defecto corresponde al incumplimiento de CA-03 tal como se definió para el mini proyecto.
