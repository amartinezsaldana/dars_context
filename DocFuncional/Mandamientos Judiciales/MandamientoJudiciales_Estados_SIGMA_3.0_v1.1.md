|  |  |  |  |
|---|---|---|---|
|  |  |  |  |
| Definición y Flujo de Estados de Mandamientos Judiciales | Definición y Flujo de Estados de Mandamientos Judiciales | Definición y Flujo de Estados de Mandamientos Judiciales | Definición y Flujo de Estados de Mandamientos Judiciales |
|  |  |  |  |
| **Versión:** | 1.1 |  |  |
| **Fecha:** | 2025/08/04 |  |  |
|  |  |  |  |

**Control del Documento**

**Control de distribución:****	**

| Autor | María Rodera Moreno | 2025/07/03 |
|---|---|---|
| **Revisado por** | María Rodera | 2025/08/04 |
| **Nombre fichero** | MandamientoJudiciales_Estados_SIGMA_3.0_v1.1.Docx | MandamientoJudiciales_Estados_SIGMA_3.0_v1.1.Docx |
| **********************Nivel de Confidencialidad****** |  |  |
| **Distribución** | Restringida | Restringida |

**Control de**** cambios****:**

| Versión | Fecha actualización | Modificaciones en esta versión |
|---|---|---|
| 1.0 | 2025/07/03 | Versión inicial |
| 1.1 | 2025/08/04 | Revisado por María Rodera |

**Contenido**

# INTRODUCCIÓN

## Objetivos

El objetivo del presente objetivo es definir los distintos estados que puede adoptar una petición de MJ, así como los distintos casos de uso que conforman el flujo de estados de peticiones MJ.

## Ámbito

El ámbito del presente documento es subscribe a la definición actual de Estados y distintos flujos de estado en SIGMA 2.0, de cara a su migración a SIGMA 3.0.

## Exclusiones.

Queda excluido de este documento posibles cambios o implementaciones de flujos no contemplados en la actualidad en SIGMA 2.0.

# Definición de estados de Procedimientos Judiciales

En el presente punto se definen los distintos estados por lo que puede pasar una Petición de Mandamientos Judiciales (en adelante MJ), así como los distintos valores que puede adoptar cada uno de estos estados.

## Estados de Mandamiento

Los estados del mandamiento por el cual puede pasar un Mandamiento Judicial.

Hace referencia a todo el flujo de trabajo de un MJ: desde que se crea hasta que se cierra.

A continuación, se detallan y definen los distintos estados para el mandamiento establecidos en SIGMA.

### Flujo de Estado

En este diagrama se pueden ver los distintos estados y los actores, estos estados se detallan y definen a continuación más detalladamente.

![image](MandamientoJudiciales_Estados_SIGMA_3.0_v1.1_images/image_rId12.png)

### Acuerdo de los estados en CNP y GC

Según el documento con lo que se definieron los estados correspondientes a las CD y ILC dentro de los MJ, varia de una aplicación a otra, a continuación, se adjunta la parte referente a los MJ.

![image](MandamientoJudiciales_Estados_SIGMA_3.0_v1.1_images/image_rId13.png)

### Pendiente

En este estado se encuentran los MJ:

* GC: Ninguna de las peticiones del MJ está Rechazada.
* CNP: Alguna petición del mandamiento está Pendiente.
![image](MandamientoJudiciales_Estados_SIGMA_3.0_v1.1_images/image_rId14.png)

Dentro del MJ las peticiones asociadas a CD.

![image](MandamientoJudiciales_Estados_SIGMA_3.0_v1.1_images/image_rId15.png)

### Pte. Por Rechazo

En este estado se encuentran los MJ:

* GC: Alguna de las peticiones del MJ está rechazada.
* CNP: Todas las peticiones del MJ están rechazadas o confirmadas o enviadas.
![image](MandamientoJudiciales_Estados_SIGMA_3.0_v1.1_images/image_rId16.png)

Dentro del MJ las peticiones asociadas a ILC.

![image](MandamientoJudiciales_Estados_SIGMA_3.0_v1.1_images/image_rId17.png)

### Tramitado

En este estado se encuentran los MJ:

* GC: Todas las peticiones del MJ están confirmadas o enviadas.
* CNP: Todas las peticiones del MJ están confirmadas o enviadas.
![image](MandamientoJudiciales_Estados_SIGMA_3.0_v1.1_images/image_rId18.png)

Dentro del MJ las peticiones asociadas a ILC.

![image](MandamientoJudiciales_Estados_SIGMA_3.0_v1.1_images/image_rId19.png)

# Acrónimos y referencias

## Tabla de acrónimos

| Acrónimo | Descripción |
|---|---|
| MJ | Mandamiento Judicial |

# Aprobación

Sign-off de cliente.

| Cliente | Aprobador | Fecha | Firma |
|---|---|---|---|
| CNP | XXX | Xxxx/xx/xx |  |
| GC | XXX | Xxxx/xx/xx |  |

