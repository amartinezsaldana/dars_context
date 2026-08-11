|  |  |  |  |
|---|---|---|---|
|  |  |  |  |
| Definición y Flujo de Estados de Prealtas | Definición y Flujo de Estados de Prealtas | Definición y Flujo de Estados de Prealtas | Definición y Flujo de Estados de Prealtas |
|  |  |  |  |
| **Versión:** | 1.0 |  |  |
| **Fecha:** | 2025/07/10 |  |  |
|  |  |  |  |

**Control del Documento**

**Control de distribución:****	**

| Autor | María Rodera Moreno | 2025/07/10 |
|---|---|---|
| **Revisado por** |  |  |
| **Nombre fichero** | Prealtas_Estados_Flujo_SIGMA_3.0_v1.0.Docx | Prealtas_Estados_Flujo_SIGMA_3.0_v1.0.Docx |
| **********************Nivel de Confidencialidad****** |  |  |
| **Distribución** | Restringida | Restringida |

**Control de**** cambios****:**

| Versión | Fecha actualización | Modificaciones en esta versión |
|---|---|---|
| 1.0 | 2025/07/10 | Versión inicial |

**Contenido**

# INTRODUCCIÓN

## Objetivos

El objetivo del presente objetivo es definir los distintos estados que puede adoptar una petición de Prealtas, así como los distintos casos de uso que conforman el flujo de estados de peticiones Prealtas.

## Ámbito

El ámbito del presente documento es subscribe a la definición actual de Estados y distintos flujos de estado en SIGMA 2.0, de cara a su migración a SIGMA 3.0.

## Exclusiones.

Queda excluido de este documento posibles cambios o implementaciones de flujos no contemplados en la actualidad en SIGMA 2.0.

# Definición de estados de Prealtas

En el presente punto se definen los distintos estados por lo que puede pasar una Prealta, así como los distintos valores que puede adoptar cada uno de estos estados.

## Estados de Prealtas

Los estados por la cuales puede pasar una Prealtas.

Hace referencia a todo el flujo de trabajo de un Prealta: desde que se crea hasta que se cierra.

A continuación, se detallan y definen los distintos estados para el mandamiento establecidos en SIGMA.

### Flujo de Estado

En este diagrama se pueden ver los distintos estados y los actores, estos estados se detallan y definen a continuación más detalladamente.

![image](Prealtas_Estados_Flujo_SIGMA_3.0_v1.0_images/image_rId12.png)

### Pendiente

En este estado se encuentran las peticiones de Prealtas creadas asociadas a una Operadora que no han sido asociadas a una CD y a un MJ, y alguna de las peticiones dentro de ella están en estado Pendiente.

![image](Prealtas_Estados_Flujo_SIGMA_3.0_v1.0_images/image_rId13.png)

### Completa

En este estado se encuentran las peticiones de Prealtas que ya han sido asociadas a una CD y a un MJ, y las peticiones dentro de ella están en estado Generadas.

![image](Prealtas_Estados_Flujo_SIGMA_3.0_v1.0_images/image_rId14.png)

### Rechazada

En este estado se encuentran las peticiones de Prealtas que las peticiones que contienen están en estado rechazada.

![image](Prealtas_Estados_Flujo_SIGMA_3.0_v1.0_images/image_rId15.png)

## Estado de Peticiones de Prealtas

Los estados por la cuales puede pasar una petición de una Prealta.

Hace referencia a todo el flujo de trabajo de una petición de una Prealta: desde que se crea hasta que se cierra.

A continuación, se detallan y definen los distintos estados para el mandamiento establecidos en SIGMA.

### Flujo de Estado

En este diagrama se pueden ver los distintos estados y los actores, estos estados se detallan y definen a continuación más detalladamente.

![image](Prealtas_Estados_Flujo_SIGMA_3.0_v1.0_images/image_rId16.png)

### Generada

En este estado están las peticiones que se han generado conservaciones de datos.

![image](Prealtas_Estados_Flujo_SIGMA_3.0_v1.0_images/image_rId17.png)

### Pendiente

En este estado están las peticiones que no han sido ni rechazadas ni generadas conservaciones de datos.

![image](Prealtas_Estados_Flujo_SIGMA_3.0_v1.0_images/image_rId18.png)

### Rechazada

En este estado están las peticiones que se han rechazado.

![image](Prealtas_Estados_Flujo_SIGMA_3.0_v1.0_images/image_rId19.png)

# Acrónimos y referencias

## Tabla de acrónimos

| Acrónimo | Descripción |
|---|---|
| CD | Conservación de Datos |
| PRE | Prealtas |

# Aprobación

Sign-off de cliente.

| Cliente | Aprobador | Fecha | Firma |
|---|---|---|---|
| CNP | XXX | Xxxx/xx/xx |  |
| GC | XXX | Xxxx/xx/xx |  |

