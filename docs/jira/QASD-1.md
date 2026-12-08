# QASD-1 · Inicio de sesión en SauceDemo

**Estado en Jira.** Por hacer.

## Historia de usuario

**Como** usuario de SauceDemo,  
**quiero** iniciar sesión con mi nombre de usuario y contraseña,  
**para** acceder al inventario de productos con una cuenta habilitada.

## Criterios de aceptación

**CA-01 – Acceso válido**

Al ingresar las credenciales válidas de `standard_user` y presionar Login, se debe acceder al inventario, visualizar el encabezado Products y los productos disponibles, entre ellos Sauce Labs Backpack.

**CA-02 – Credenciales inválidas**

Al ingresar un usuario inválido o una contraseña incorrecta, se debe rechazar el acceso, permanecer en la pantalla de Login y mostrar el mensaje:

Epic sadface: Username and password do not match any user in this service

**CA-03 – Campos obligatorios**

Al intentar iniciar sesión con campos vacíos, se debe rechazar el acceso y mostrar la validación correspondiente:

* Usuario vacío: Epic sadface: Username is required
* Contraseña vacía: Epic sadface: Password is required
* Ambos campos vacíos: se debe informar que ambos campos son obligatorios. Texto sugerido: Epic sadface: Username and password are required.

La última variante corresponde a un requisito definido para este mini proyecto.

**CA-04 – Usuario bloqueado**

Al intentar iniciar sesión con el usuario `locked_out_user` y la contraseña válida, se debe rechazar el acceso y mostrar el mensaje:

Epic sadface: Sorry, this user has been locked out.

## Documentación de referencia

- [Historia y criterios](../inicio-de-sesion.md)
- [Exploración funcional](../exploracion-funcional.md)
- [Casos de prueba](../casos-de-prueba.md)

## Alcance de automatización

Se automatizará únicamente el CP-01, correspondiente al inicio de sesión con credenciales válidas, utilizando Selenium WebDriver, Java, JUnit 5 y Page Object Model.

## Vinculaciones

- Subtareas [QASD-2](QASD-2.md), [QASD-3](QASD-3.md), [QASD-4](QASD-4.md), [QASD-5](QASD-5.md), [QASD-6](QASD-6.md), [QASD-7](QASD-7.md), [QASD-8](QASD-8.md).
- Defecto relacionado [QASD-9](QASD-9.md).

## Comentarios

Jira registraba cero comentarios al consultar este ticket.
