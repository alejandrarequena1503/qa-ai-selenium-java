# QASD-9 · [CP-06] El login solo informa que Username es obligatorio cuando ambos campos están vacíos

**Estado en Jira.** Por hacer.

**Prioridad en Jira.** Baja.

## Descripción

Al enviar el formulario vacío, SauceDemo rechaza el acceso e informa únicamente que falta **Username**. La discrepancia corresponde al criterio **CA-03** del mini proyecto. Los requisitos originales de SauceDemo quedan fuera del alcance de este reporte.

## Precondiciones

Google Chrome disponible, SauceDemo accesible y sin sesión activa en la aplicación.

## Pasos para reproducir

1. Abrir https://www.saucedemo.com/.
2. Dejar **Username** y **Password** vacíos.
3. Pulsar **Login**.

## Resultado esperado

Se rechaza el acceso, se permanece en Login y se informa que ambos campos son obligatorios. Texto sugerido `Epic sadface: Username and password are required`.

## Resultado obtenido

Se rechaza el acceso y se permanece en Login. El único aviso es `Epic sadface: Username is required`.

**Severidad.** Baja. El acceso se rechaza correctamente y la discrepancia afecta al contenido del aviso.
**Trazabilidad.** CP-06 (QASD-7) · CA-03 (QASD-1).

## Vinculaciones y evidencia

- [QASD-1](QASD-1.md) · Historia que contiene CA-03.
- [QASD-7](QASD-7.md) · Caso CP-06, que detectó la discrepancia.
- [Exploracion_Login_Ambos_Campos_Vacios_Resultado_recorte.png](../evidencias/Exploracion_Login_Ambos_Campos_Vacios_Resultado_recorte.png).

## Comentarios

Jira registraba cero comentarios al consultar este ticket.
