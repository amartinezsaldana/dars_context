# Convenciones de Nombres para Bloques de Formulario

Este documento describe las reglas y convenciones para nombrar componentes, carpetas y selectores dentro de la librería de bloques de formulario.

---

## 1. Idioma base

- El idioma base para los nombres técnicos es **inglés**.
- Se utilizan términos en inglés para sufijos, prefijos y palabras técnicas comunes:  
  - `BlockComponent`  
  - `Form`  
  - `Service`  
  - `Utils`  

---

## 2. Términos de dominio

- Los términos específicos del dominio legal, administrativo, fiscal o muy localizados se mantienen en **español** para preservar su significado preciso.
- Ejemplos típicos:  
  - `Mandamiento Administrativo`  
  - `Licencia de Funcionamiento`  
  - `Registro Catastral`

---

## 3. Estructura de nombres

- El nombre de un componente será la combinación del término del dominio + sufijo técnico en inglés.  
  Ejemplo:  
  - `MandamientoAdministrativoBlockComponent`  
  - `EmploymentDataBlockComponent`

- Los selectores deben ser en **kebab-case**, prefijados por el contexto del formulario:  
  - `form-mandamiento-administrativo`  
  - `form-employment-data`

- Las carpetas deben reflejar el nombre del término de dominio en **kebab-case** y estar dentro de la carpeta `form/blocks/`.  
  Ejemplo:  
  - `form/blocks/mandamiento-administrativo/`  
  - `form/blocks/employment-data/`

---

## 4. Consistencia y coherencia

- Se debe ser consistente en toda la librería con las reglas anteriores.
- No se debe mezclar arbitrariamente idiomas dentro de un mismo nombre (evitar nombres como `AdministrativeMandamientoComponent`).
- Documentar nuevos términos de dominio en este archivo para futuras referencias.

---

## 5. Ejemplos

| Componente                         | Selector                   | Carpeta                          |
|-----------------------------------|----------------------------|---------------------------------|
| `MandamientoAdministrativoBlockComponent` | `form-mandamiento-administrativo` | `form/blocks/mandamiento-administrativo/` |
| `LicenciaFuncionamientoBlockComponent`    | `form-licencia-funcionamiento`     | `form/blocks/licencia-funcionamiento/`    |
| `UserInfoBlockComponent`                    | `form-user-info`                   | `form/blocks/user-info/`                   |
| `EmploymentDataBlockComponent`               | `form-employment-data`             | `form/blocks/employment-data/`             |

---

## 6. Preguntas o dudas

Para cualquier duda sobre esta convención o para proponer nuevos términos, contactar al equipo responsable o abrir un issue en el repositorio.
