|  |  |  |  |
|---|---|---|---|
|  |  |  |  |
| Análisis Funcional Evidencias Legales SIGMA 3.0 | Análisis Funcional Evidencias Legales SIGMA 3.0 | Análisis Funcional Evidencias Legales SIGMA 3.0 | Análisis Funcional Evidencias Legales SIGMA 3.0 |
|  |  |  |  |
| **Versión:** | 1.2 |  |  |
| **Fecha:** | 2025/08/11 |  |  |
|  |  |  |  |

**Control del Documento**

**Control de distribución:****	**

| Autor | María Rodera Moreno | 2025/08/11 |
|---|---|---|
| **Revisado por** |  |  |
| **Nombre fichero** | EvidenciaLegal_AnalisisFuncional_SIGMA_3.0_v1.2.Docx | EvidenciaLegal_AnalisisFuncional_SIGMA_3.0_v1.2.Docx |
| **********************Nivel de Confidencialidad****** |  |  |
| **Distribución** | Restringida | Restringida |

**Control de**** cambios****:**

| Versión | Fecha actualización | Modificaciones en esta versión |
|---|---|---|
| 1.0 | 2025/07/17 | Versión inicial |
| 1.1 | 2025/07/28 | Revisado por María Rodera |
| 1.2 | 2025/08/11 | Revisado por María Rodera |

**Contenido**

# INTRODUCCIÓN

## Objetivos

Establecer una aproximación básica inicial a los requisitos funcionales para permitir al usuario realizar operaciones sobre “Evidencias Legales” (EV) y la gestión de las peticiones cerradas de “Conservación de Datos” (CD) y “Lecrim” (LEC) en el sistema SIGMA 3.0.

## Ámbito

Este documento se establece una aproximación inicial que, una vez aprobado su contenido, será ampliada en posteriores análisis más detallados.

## Asunciones

Este análisis establece una base sobre la que trabajar en el análisis más pormenorizado y en detalle de las operaciones sobre EL y la gestión de las peticiones de “CD” y “LEC” en el sistema SIGMA 3.0.

# Requisitos funcionales

Se detallan los datos e información que se van a requerir para la gestión de los distintos tipos de peticiones de CD y LEC sobre una EL:

* Creación de EL
* Descargar EL
* Regenerar EL
## RF1.  Creación Solicitud Evidencia Legal.

A continuación, se detallan los datos requeridos para la creación de un EL. Este formulario se divide en varios bloques:

* Tipo de Evidencia Legal
* Permite seleccionar entre conservación de Datos o Lecrim.
Dependiendo del valor el campo el bloque de búsqueda de peticiones cambia.

* Búsqueda de peticiones
* Conservación de Datos:
* Código del mandamiento: Código del mandamiento, campo opcional.
* Número de procedimiento:  Numero de procedimiento, campo opcional.
* Diligencia Previa: Diligencia previa, campo opcional.
* DR_ID: DR_ID, campo opcional.
* Fecha Inicial Creación petición. campo de obligatorio cumplimiento.
* Fecha Final Creación petición. campo de obligatorio cumplimiento.
* Lecrim
* Código del oficio: Código del mandamiento, campo opcional.
* Número de procedimiento:  Numero de procedimiento, campo opcional.
* Diligencia Previa: Diligencia previa, campo opcional.
* Lecrim_ID: Lecrim_ID, campo opcional.
* Fecha Inicial Creación petición. campo de obligatorio cumplimiento.
* Fecha Final Creación petición. campo de obligatorio cumplimiento.
* Solicitudes de Conservación de Datos
* Se listarán aquellas peticiones que concuerden con los datos introducidos en el formulario de búsqueda de peticiones. Seleccionaremos las que queramos añadir Evidencia Legal.
* Solicitudes de Evidencia Legal
* En el aparecerán las peticiones seleccionadas para añadir una Evidencia Legal.
GC

![image](EvidenciaLegal_AnalisisFuncional_SIGMA_3.0_v1.2_images/image_rId16.png)

CNP

![image](EvidenciaLegal_AnalisisFuncional_SIGMA_3.0_v1.2_images/image_rId17.png)

# Acciones para la gestión de peticiones de Evidencias Legales

A continuación, se detallan las distintas acciones que se pueden realizar para la gestión de peticiones de EL.

## Acciones en los listados de Evidencias Legales.

A continuación, se detallan las acciones sobre peticiones de CD y LEC que se puede realizar desde los distintos listados de peticiones de EL.

### Descargar Evidencia Legal

Esta funcionalidad permite descargar las evidencias de la petición, está activa únicamente cuando:

* el Estado es "Finalizada"
![image](EvidenciaLegal_AnalisisFuncional_SIGMA_3.0_v1.2_images/image_rId18.png)

### Regenerar Evidencia Legal

Esta funcionalidad permite solicitar el regenerar la evidencia legal en la petición, está activa únicamente cuando:

* el Estado es "Error"
![image](EvidenciaLegal_AnalisisFuncional_SIGMA_3.0_v1.2_images/image_rId19.png)

# Acrónimos y referencias

## Tabla de acrónimos

| Acrónimo | Descripción |
|---|---|
| EL | Evidencia Legal |
| CD | Conservación de Datos |
| LEC | Lecrim |

# AProbación

Sign-off de cliente.

| Cliente | Aprobador | Fecha | Firma |
|---|---|---|---|
| CNP |  |  |  |
| GC |  |  |  |

