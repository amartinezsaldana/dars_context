|  |  |  |  |
|---|---|---|---|
|  |  |  |  |
| Análisis Funcional Mandamientos Judiciales SIGMA 3.0 | Análisis Funcional Mandamientos Judiciales SIGMA 3.0 | Análisis Funcional Mandamientos Judiciales SIGMA 3.0 | Análisis Funcional Mandamientos Judiciales SIGMA 3.0 |
|  |  |  |  |
| **Versión:** | 1.4 |  |  |
| **Fecha:** | 2025/09/15 |  |  |
|  |  |  |  |

**Control del Documento**

**Control de distribución:****	**

| Autor | María Rodera Moreno | 2025/07/09 |
|---|---|---|
| **Revisado por** | María Rodera | 2025/09/15 |
| **Nombre fichero** | MandamientosJudiciales_AnalisisFuncional_SIGMA_3.0_v1.4.Docx | MandamientosJudiciales_AnalisisFuncional_SIGMA_3.0_v1.4.Docx |
| **********************Nivel de Confidencialidad****** |  |  |
| **Distribución** | Restringida | Restringida |

**Control de**** cambios****:**

| Versión | Fecha actualización | Modificaciones en esta versión |
|---|---|---|
| 1.0 | 2025/07/03 | Versión inicial |
| 1.1 | 2025/07/09 | Modificado por María Rodera Moreno |
| 1.2 | 2025/07/23 | Modificado por María Rodera Moreno |
| 1.3 | 2025/08/04 | Modificado por María Rodera Moreno |
| 1.4 | 2025/09/15 | Modificado por María Rodera Moreno |

**Contenido**

# INTRODUCCIÓN

## Objetivos

Establecer una aproximación básica inicial a los requisitos funcionales para permitir al usuario realizar operaciones y gestión sobre “Mandamientos Judiciales” en el sistema SIGMA 3.0.

## Ámbito

Este documento se establece una aproximación inicial que, una vez aprobado su contenido, será ampliada en posteriores análisis más detallados.

## Asunciones

Este análisis establece una base sobre la que trabajar en el análisis más pormenorizado y en detalle de las operaciones sobre y la gestión de las peticiones de “Mandamientos Judiciales” el sistema SIGMA 3.0.

# Requisitos funcionales

Se detallan los datos e información que se van a requerir para la gestión de los distintos tipos de peticiones de Mandamientos Judiciales (MJ):

* Añadir peticiones de conservación de Datos (CD) e Intervenciones (ILC) a un MJ.
* Marcar MJ original recibido.
* Copiar peticiones de MJ.
* Confirmación de MJ.
* Cambio de prioridad de un MJ.
* Edición, confirmar y rechazar de un MJ.
## RF1.  Formulario del Mandamiento Judicial.

A continuación, se detallan los campos del formulario de un MJ:

1. Provincia: Selección de la provincia del Juzgado campo precargado, no editable.
1. Localidad del juzgado: Selección de la provincia del Juzgado campo precargado, no editable.
1. Juzgado: Selección del Juzgado campo precargado, no editable.
1. Tipo de procedimiento: Selección del procedimiento, campo precargado, no editable.
1. Número de procedimiento: Numero de procedimiento de obligatoria cumplimentación campo precargado, no editable.
1. Operadora: Selección de la operadora, de obligatoria cumplimentación.
1. Código de Grupo (solo visible CNP): Selector del grupo, por defecto, se selecciona el del usuario que está creando la petición, pero se puede modificar. En GC, aunque no sea visible, viene cargado por defecto el grupo al que pertenece el usuario.
1. Sistema de Monitorización: Selección del sistema de monitorización, de obligatoria cumplimentación.
1. Fecha del mandamiento judicial: Fecha del mandamiento, de obligatoria cumplimentación.
1. Archivo del mandamiento judicial: Fichero obligatorio y con formato PDF
1. Original del mandamiento recibido: campo opcional.
CNP

![image](MandamientosJudiciales_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId16.png)

GC

![image](MandamientosJudiciales_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId17.png)

A continuación, se muestran dos listados con Peticiones de CD o ILC y la previsualización del fichero del mandamiento judicial.

![image](MandamientosJudiciales_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId18.png)

![image](MandamientosJudiciales_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId19.png)

![image](MandamientosJudiciales_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId20.png)

# Acciones para la gestión de peticiones de mandamientos judiciales

A continuación, se detallan las distintas acciones que se pueden realizar para la gestión de peticiones de MJ.

## Acciones en los listados de Mandamientos Judiciales.

A continuación, se detallan las acciones sobre peticiones de MJ que se puede realizar desde los distintos listados de peticiones de CD.

### Añadir solicitudes de CD

Esta funcionalidad permite añadir peticiones de CD a un MJ, está activa únicamente cuando:

* el Estado es “Pendiente”, “Tramitado” y “Pte. de Rechazo”.
![image](MandamientosJudiciales_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId21.png)

Esta funcionalidad podrá crear una Solicitud de CD, pero con los datos precargados del MJ al que se quiere adjuntar la petición.

![image](MandamientosJudiciales_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId22.png)

### Añadir solicitudes de ILC

Esta funcionalidad permite añadir ILC a un MJ está activa únicamente cuando:

* Estado es “Pendiente”, “Tramitado” y “Pte. de Rechazo”.
![image](MandamientosJudiciales_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId23.png)

Esta funcionalidad podrá crear una Solicitud de ILC, pero con los datos precargados del MJ al que se quiere adjuntar la petición.

![image](MandamientosJudiciales_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId24.png)

### Marcar Mandamiento original recibido

Esta funcionalidad permite marcar como original el fichero adjunto al MJ con fecha y hora, solo es visible para usuarios con Rol Administrador, está activa únicamente cuando:

* el Estado es “Pendiente”, “Tramitado” y “Pendiente por rechazo”.
![image](MandamientosJudiciales_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId25.png)

![image](MandamientosJudiciales_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId26.png)

### Copiar petición

Esta funcionalidad sirve para copiar un MJ y las peticiones asociadas a este, está activa únicamente cuando:

* el Estado es "Pendiente" o “Tramitado”.
* 
### Confirmación de Mandamientos

Esta funcionalidad sirve para realizar la confirmación sobre los MJ, solo será visible para el Rol Administrador, está activa únicamente cuando:

* el Estado es "Pendiente" o “Pte. Por Rechazo”.
![image](MandamientosJudiciales_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId28.png)

### Cambio de prioridad

Esta funcionalidad sirve para realizar la confirmación sobre los MJ, solo será visible para el Rol Administrador, está activa únicamente cuando:

* el Estado es "Pendiente" o “Pte. Por Rechazo”.
![image](MandamientosJudiciales_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId29.png)

Aparecerá el siguiente modal:

![image](MandamientosJudiciales_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId30.png)

Se visualizará un mensaje de confirmación, con la modificación de la prioridad del MJ.

## Acciones incluidas en el formulario de Mandamientos Judiciales.

### Visualización de un MJ

Esta funcionalidad permite visualizar los datos del MJ, así como las peticiones asignadas de CD y ILC de ese mandamiento judicial. Para poder visualizar esos datos tendremos que hacer doble clic en el mandamiento que queramos visualizar.

![image](MandamientosJudiciales_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId31.png)

Al clicar en el botón se nos abrirá el formulario para la visualización del MJ.

![image](MandamientosJudiciales_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId32.png)

### Confirmar Petición

Esta funcionalidad sirve para confirmar la petición de CD o ILC asignada al MJ, solo para el rol Administrador.

![image](MandamientosJudiciales_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId33.png)

Una vez confirmada, la petición pasara a estado “Confirmado” y se enviará a la CSP una vez que todas las peticiones de ese MJ hayan sido confirmadas.

![image](MandamientosJudiciales_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId34.png)

### Rechazar Petición

Esta funcionalidad sirve para rechazar la petición de CD o ILC asignada al MJ, solo para el rol Administrador.

![image](MandamientosJudiciales_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId35.png)

Al Rechazar la petición, tendremos que indicar el motivo del rechazo.

![image](MandamientosJudiciales_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId36.png)

### Crear Incidencia sobre una CD o ILC

Esta funcionalidad permite crear incidencias sobre una CD o ILC asociada a un MJ y a todas las peticiones asociadas a ese Mandamiento.

![image](MandamientosJudiciales_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId37.png)

### Editar Petición

La acción se habilita cuando la petición MJ solo en estado “Pendiente” o “Pendiente por rechazo” y que todas las peticiones del MJ no hayan sido confirmadas:

![image](MandamientosJudiciales_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId38.png)

Para editar el Mandamiento haremos clic sobre el botón de *“Editar”* y ya podremos modificar todos los campos del Mandamiento Judicial excepto el campo de la “*Operadora*” y “Centro de monitorización”.

![image](MandamientosJudiciales_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId39.png)

# Acrónimos y referencias

## Tabla de acrónimos

| Acrónimo | Descripción |
|---|---|
| MJ | Mandamiento Judicial |
| CD | Conservación de Datos |
| ILC | Intervenciones |

# Aprobación

Sign-off de cliente.

| Cliente | Aprobador | Fecha | Firma |
|---|---|---|---|
| CNP |  |  |  |
| GC |  |  |  |

