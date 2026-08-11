|  |  |  |  |
|---|---|---|---|
|  |  |  |  |
| Análisis Funcional OFICIOS SIGMA 3.0 | Análisis Funcional OFICIOS SIGMA 3.0 | Análisis Funcional OFICIOS SIGMA 3.0 | Análisis Funcional OFICIOS SIGMA 3.0 |
|  |  |  |  |
| **Versión:** | 1.3 |  |  |
| **Fecha:** | 2025/08/04 |  |  |
|  |  |  |  |

**Control del Documento**

**Control de distribución:****	**

| Autor | María Rodera Moreno | 2025/07/16 |
|---|---|---|
| **Revisado por** | María Rodera | 2025/08/04 |
| **Nombre fichero** | Oficios_AnalisisFuncional_SIGMA_3.0_v1.3.Docx | Oficios_AnalisisFuncional_SIGMA_3.0_v1.3.Docx |
| **************Nivel de Confidencialidad****** |  |  |
| **Distribución** | Restringida | Restringida |

**Control de cambios:**

| Versión | Fecha actualización | Modificaciones en esta versión |
|---|---|---|
| 1.0 | 2025/07/14 | Versión inicial |
| 1.1 | 2025/07/16 | Revisado por María Rodera |
| 1.2 | 2025/07/23 | Revisado por María Rodera |
| 1.3 | 2025/08/04 | Revisado por María Rodera |

**Contenido**

# INTRODUCCIÓN

## Objetivos

Establecer una aproximación básica inicial a los requisitos funcionales para permitir al usuario realizar operaciones sobre “Oficios” (OF)en el sistema SIGMA 3.0.

## Ámbito

Este documento se establece una aproximación inicial que, una vez aprobado su contenido, será ampliada en posteriores análisis más detallados.

## Asunciones

Este análisis establece una base sobre la que trabajar en el análisis más pormenorizado y en detalle de las operaciones sobre “Oficios” en el sistema SIGMA 3.0.

# Requisitos funcionales

Se detallan los datos e información que se van a requerir para la gestión de los distintos tipos de peticiones de Oficios:

* Creación de Oficios.
## RF1 Datos del Oficio.

A continuación, se detallan los datos requeridos para la visualización de un Oficio, se dividen en los siguientes bloques:

* Datos del Oficio Policial:
* Provincia: Selección del Juzgado de la provincia, precargado con el valor, no editable.
* Ciudad: Selección del Juzgado de la Ciudad, precargado con el valor, no editable.
* Juzgado: Selección del Juzgado, precargado con el valor, no editable.
* Tipo de procedimiento: Selección del procedimiento, precargado con el valor, no editable.
* Número de procedimiento:  Numero de procedimiento, precargado con el valor, no editable.
* Grupo (solo visible CNP): Selector del grupo, por defecto, se selecciona el del usuario que está creando la petición, precargado con el valor, no editable. En GC, aunque no sea visible, viene cargado por defecto el grupo al que pertenece el usuario.
* Centro de Monitorización: Selección del sistema de monitorización, precargado con el valor, no editable.
* Fecha del oficio: Fecha del oficio, precargado con el valor, no editable.
* NIV: Se añade el campo para las investigaciones.
* Operadora del Oficio Policial:
* Operadora: Selección de la operadora, precargado con el valor, no editable.
* Lecrim:
* Peticiones: Aparecen las peticiones LEC asociadas al Oficio.
GC

![image](Oficios_AnalisisFuncional_SIGMA_3.0_v1.3_images/image_rId15.png)

CNP

![image](Oficios_AnalisisFuncional_SIGMA_3.0_v1.3_images/image_rId16.png)

# Acciones para la gestión de peticiones de Oficios

A continuación, se detallan las distintas acciones que se pueden realizar para la gestión de peticiones de Oficios.

## Acciones en los listados de Oficios

A continuación, se detallan las acciones sobre peticiones de Oficios que se puede realizar desde los listados.

### Confirmación de Oficios oficiales

Esta funcionalidad permite confirmar los OF. Solo habilitada para rol Administrador, está activa únicamente cuando:

* El Estado debe ser "Pendiente" para CNP y “Pte. Por Rechazo (siempre que alguna petición no este rechazada)” o “Pendiente” en GC.
![image](Oficios_AnalisisFuncional_SIGMA_3.0_v1.3_images/image_rId18.png)

### Cambiar prioridad

Esta funcionalidad permite cambiar la prioridad del Oficio, solo habilitada para rol Administrador está activa únicamente cuando:

* el Estado es “Pendiente” y “Pte. Por Rechazo”
![image](Oficios_AnalisisFuncional_SIGMA_3.0_v1.3_images/image_rId19.png)

Aparecerá una modal para poder seleccionar el tipo de prioridad.

![image](Oficios_AnalisisFuncional_SIGMA_3.0_v1.3_images/image_rId20.png)

Una vez aceptado aparecerá un mensaje de confirmación.

![image](Oficios_AnalisisFuncional_SIGMA_3.0_v1.3_images/image_rId21.png)

## Acciones incluidas en el formulario de Oficios.

### Confirmar peticiones

Esta funcionalidad sirve para confirmar las peticiones, solo para rol Administrador, está activa únicamente cuando:

El **estado del Oficio** tiene que ser "__Pendiente__" para CNP y “__P____te. Por Rechazo__ (siempre que alguna petición no esté rechazada)” o “__Pendiente__” en GC.

* el Estado de monitorización es "Visto por administrador", “Enviado al Administrador”
* el Estado de Flujo es “Borrador”
![image](Oficios_AnalisisFuncional_SIGMA_3.0_v1.3_images/image_rId22.png)

Aparecerá un mensaje de confirmación.

![image](Oficios_AnalisisFuncional_SIGMA_3.0_v1.3_images/image_rId23.png)

Visualizaremos el estado en el listado.

![image](Oficios_AnalisisFuncional_SIGMA_3.0_v1.3_images/image_rId24.png)

### Rechazar peticiones

Esta funcionalidad permite rechazar peticiones asociadas a las Oficios, solo para rol Administrador, está activa únicamente cuando:

El **estado del Oficio** tiene que ser "__Pendiente__" para CNP y “__Pte. Por ____Rechazo__ (siempre que alguna petición no este rechazada)” o “__Pendiente__” en GC.

* el Estado de monitorización es "Visto por administrador", “Enviado al Administrador”
* el Estado de Flujo es “Borrador”
![image](Oficios_AnalisisFuncional_SIGMA_3.0_v1.3_images/image_rId25.png)

Al clicar en el botón se nos abrirá el formulario para informar el rechazo y confirmarlo.

![image](Oficios_AnalisisFuncional_SIGMA_3.0_v1.3_images/image_rId26.png)

A continuación, visualizaremos el cambio de estado en la petición del oficio.

![image](Oficios_AnalisisFuncional_SIGMA_3.0_v1.3_images/image_rId27.png)

### Crear Incidencias

Esta funcionalidad permite crear incidencias de LEC dentro de OF, está activa únicamente cuando:

El **estado del Oficio** puede ser en cualquier estado.

El **estado de la petición** puede ser en cualquier estado.

![image](Oficios_AnalisisFuncional_SIGMA_3.0_v1.3_images/image_rId28.png)

Al clicar en el botón se nos abrirá el formulario para crear la incidencia.

# Acrónimos y referencias

## Tabla de acrónimos

| Acrónimo | Descripción |
|---|---|
| OF | Oficios |
| LEC | Lecrim |

# Aprobación

Sign-off de cliente.

| Cliente | Aprobador | Fecha | Firma |
|---|---|---|---|
| CNP |  |  |  |
| GC |  |  |  |

