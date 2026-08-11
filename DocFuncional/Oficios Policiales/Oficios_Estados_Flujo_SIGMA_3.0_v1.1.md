|  |  |  |  |
|---|---|---|---|
|  |  |  |  |
| Definición y Flujo de Estados de Oficios | Definición y Flujo de Estados de Oficios | Definición y Flujo de Estados de Oficios | Definición y Flujo de Estados de Oficios |
|  |  |  |  |
| **Versión:** | 1.1 |  |  |
| **Fecha:** | 2025/08/04 |  |  |
|  |  |  |  |

**Control del Documento**

**Control de distribución:****	**

| Autor | María Rodera Moreno | 2025/07/14 |
|---|---|---|
| **Revisado por** | María Rodera | 2025/08/04 |
| **Nombre fichero** | Oficios_Estados_Flujo_SIGMA_3.0_v1.1.Docx | Oficios_Estados_Flujo_SIGMA_3.0_v1.1.Docx |
| **********************Nivel de Confidencialidad****** |  |  |
| **Distribución** | Restringida | Restringida |

**Control de**** cambios****:**

| Versión | Fecha actualización | Modificaciones en esta versión |
|---|---|---|
| 1.0 | 2025/07/14 | Versión inicial |
| 1.1 | 2025/08/04 | Revisado por María Rodera |

**Contenido**

# INTRODUCCIÓN

## Objetivos

El objetivo del presente objetivo es definir los distintos estados que puede adoptar una petición de Oficios (OF), así como los distintos casos de uso que conforman el flujo de estados de peticiones Lecrim.

## Ámbito

El ámbito del presente documento es subscribe a la definición actual de Estados y distintos flujos de estado en SIGMA 2.0, de cara a su migración a SIGMA 3.0.

## Exclusiones.

Queda excluido de este documento posibles cambios o implementaciones de flujos no contemplados en la actualidad en SIGMA 2.0.

# Definición de estados de Oficios

En el presente punto se definen los distintos estados por lo que puede pasar una OF, así como los distintos valores que puede adoptar cada uno de estos estados.

## Estados de OF

Los estados por la cuales puede pasar un Oficio.

Hace referencia a todo el flujo de trabajo de un Oficio: desde que se crea hasta que se cierra.

A continuación, se detallan y definen los distintos estados para el mandamiento establecidos en SIGMA.

### Flujo de Estado

En este diagrama se pueden ver los distintos estados y los actores, estos estados se detallan y definen a continuación más detalladamente.

![image](Oficios_Estados_Flujo_SIGMA_3.0_v1.1_images/image_rId12.png)

### Acuerdo de los estados en CNP y GC

Según el documento con lo que se definieron los estados correspondientes a las LEC y SLV dentro de los OF, varia de una aplicación a otra, a continuación, se adjunta la parte referente a los OF.

![image](Oficios_Estados_Flujo_SIGMA_3.0_v1.1_images/image_rId13.png)

### Pendiente

En este estado se encuentran los OF:

* GC: Ninguna de las peticiones del OF está Rechazada.
* CNP: Alguna petición del mandamiento está Pendiente.
![image](Oficios_Estados_Flujo_SIGMA_3.0_v1.1_images/image_rId14.png)

![image](Oficios_Estados_Flujo_SIGMA_3.0_v1.1_images/image_rId15.png)

### Tramitado

En este estado se encuentran los OF:

* GC: Todas las peticiones están confirmadas/enviada al CSP.
* CNP: Todas las peticiones están confirmadas/enviada al CSP.
![image](Oficios_Estados_Flujo_SIGMA_3.0_v1.1_images/image_rId16.png)

![image](Oficios_Estados_Flujo_SIGMA_3.0_v1.1_images/image_rId17.png)

### Pte. Por Rechazo

En este estado se encuentran los OF:

* GC: Alguna de las peticiones del OF está rechazada.
* CNP: Todas las peticiones del OF están rechazadas o confirmadas.
![image](Oficios_Estados_Flujo_SIGMA_3.0_v1.1_images/image_rId18.png)

![image](Oficios_Estados_Flujo_SIGMA_3.0_v1.1_images/image_rId19.png)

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
| CNP | XXX | Xxxx/xx/xx |  |
| GC | XXX | Xxxx/xx/xx |  |

