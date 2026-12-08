# Inicio de sesión en SauceDemo

## Historia de usuario

**Como** usuario de SauceDemo, **quiero** iniciar sesión con mi nombre de usuario y contraseña, **para** acceder al inventario de productos con una cuenta habilitada.

## Criterios de aceptación

| ID | Condición al pulsar **Login** | Resultado esperado |
|---|---|---|
| **CA-01 · Acceso válido** | Se ingresan `standard_user` y `secret_sauce`. | Se abre el inventario en `https://www.saucedemo.com/inventory.html`. Se muestran el encabezado **Products** y productos del inventario, entre ellos **Sauce Labs Backpack**. |
| **CA-02 · Credenciales inválidas** | Se ingresa un usuario inválido con la contraseña pública válida, o `standard_user` con una contraseña inválida. | En ambas variantes se rechaza el acceso, se mantiene la pantalla de **Login** y se muestra `Epic sadface: Username and password do not match any user in this service`. |
| **CA-03 · Campos obligatorios** | Se deja vacío **Username**, **Password** o ambos campos. | En las tres variantes se rechaza el acceso y se mantiene la pantalla de **Login**. El mensaje esperado depende de los campos vacíos. |
| **CA-04 · Usuario bloqueado** | Se ingresan `locked_out_user` y `secret_sauce`. | Se rechaza el acceso, se mantiene la pantalla de **Login** y se muestra `Epic sadface: Sorry, this user has been locked out.`. |

### Variantes de CA-03

| Campos vacíos | Mensaje observado | Resultado esperado para el proyecto |
|---|---|---|
| Solo **Username** | `Epic sadface: Username is required` | Mostrar ese mensaje. |
| Solo **Password** | `Epic sadface: Password is required` | Mostrar ese mensaje. |
| **Username** y **Password** | `Epic sadface: Username is required` | Mostrar un mensaje que indique que ambos campos son obligatorios. Texto sugerido `Epic sadface: Username and password are required`. |

## Reglas funcionales y alcance de la evidencia

- **Comportamientos observados.** La pantalla inicial muestra **Username**, **Password**, el botón **Login**, las cuentas públicas de prueba y la contraseña publicada por la aplicación. `standard_user` accedió al inventario con las credenciales indicadas en CA-01. Las variantes negativas permanecieron en la pantalla de **Login** y mostraron los mensajes registrados en la [exploración funcional](exploracion-funcional.md).
- **Reglas del proyecto.** El acceso requiere ambos campos y credenciales válidas de una cuenta habilitada. Las credenciales incorrectas muestran un mensaje común de rechazo, y una cuenta bloqueada muestra un mensaje específico. Si ambos campos están vacíos, la validación debe identificar los dos. Este último requisito lo define el mini proyecto, y la redacción en inglés queda como sugerencia.
- **Comportamientos no verificados.** La evidencia corresponde a Google Chrome y a las cuentas y combinaciones exploradas. El comportamiento con otras cuentas o navegadores queda sin verificar y fuera del alcance de esta etapa.

Consulta los [casos de prueba](casos-de-prueba.md) para ver la trazabilidad con los criterios de aceptación.
