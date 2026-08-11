|  |  |  |  |
|---|---|---|---|
|  |  |  |  |
|  |  |  |  |
|  |  |  |  |
| **Versión:** | 1.4 |  |  |
| **Fecha:** | 2025/08/04 |  |  |
|  |  |  |  |

**Control del Documento**

**Control de distribución:****	**

| Autor | María Rodera Moreno | 2025/07/16 |
|---|---|---|
| **Revisado por** | María Rodera | 2025/08/04 |
| **Nombre fichero** |  |  |
| **************Nivel de Confidencialidad****** |  |  |
| **Distribución** | Restringida | Restringida |

**Control de**** cambios****:**

| Versión | Fecha actualización | Modificaciones en esta versión |
|---|---|---|
| 1.0 | 2025/07/14 | Versión inicial |
| 1.1 | 2025/07/16 | Revisado por María Rodera |
| 1.2 | 2025/07/21 | Revisado por María Rodera |
| 1.3 | 2025/07/23 | Revisado por María Rodera |
| 1.4 | 2025/08/04 | Revisado por María Rodera |

**Contenido**

# INTRODUCCIÓN

## Objetivos

El objetivo del presente objetivo es definir los distintos estados que puede adoptar una petición de Lecrim (LEC), así como los distintos casos de uso que conforman el flujo de estados de peticiones LEC.

## Ámbito

El ámbito del presente documento es subscribe a la definición actual de Estados y distintos flujos de estado en SIGMA 2.0, de cara a su migración a SIGMA 3.0.

## Exclusiones.

Queda excluido de este documento posibles cambios o implementaciones de flujos no contemplados en la actualidad en SIGMA 2.0.

# Definición de estados de Lecrim

En el presente punto se definen los distintos estados por lo que puede pasar una Petición de Lecrim (en adelante LEC), así como los distintos valores que puede adoptar cada uno de estos estados.

## Estados de Monitorización.

El Estado de Monitorización (en adelante EM) es el estado *“**más general**”* por el que puede transitar una petición LEC. Hace referencia a todo el flujo de trabajo de una Petición LEC: desde que se crea hasta que se cierra.

A continuación, se detallan y definen los distintos EM establecidos en SIGMA.

### Flujo de Estados de Monitorización

En este diagrama se pueden ver los distintos estados de monitorización y los actores, estos estados se detallan y definen a continuación más detalladamente.

* 
* 
* 
* 
#### Flujo Actual

![image](Lecrim_EstadosFlujo_SIGMA_3.0_v1.4_images/image_rId12.png)

#### Flujo Futuro

![image](Lecrim_EstadosFlujo_SIGMA_3.0_v1.4_images/image_rId13.png)

### Estado de Monitorización: Enviado al Administrador

En este estado se encuentran las peticiones de LEC creadas y que todavía no han sido revisadas por un usuario con Rol Administrador.

![image](Lecrim_EstadosFlujo_SIGMA_3.0_v1.4_images/image_rId14.png)

### Estado de Monitorización: Visto por Administrador

En este estado se encuentran las peticiones de LEC que ya han sido revisadas por un usuario con Rol Administrador.

![image](Lecrim_EstadosFlujo_SIGMA_3.0_v1.4_images/image_rId15.png)

### Estado de Monitorización: Rechazado

En este estado se encuentran las peticiones de LEC que ya han sido revisadas por un usuario con Rol Administrador y se han rechazado por que se ha encontrado algún defecto.

![image](Lecrim_EstadosFlujo_SIGMA_3.0_v1.4_images/image_rId16.png)

### Estado de Monitorización: Confirmado

En este estado se encuentran las peticiones de LEC que ya ha sido confirmadas por un usuario con Rol Administrador.

![image](Lecrim_EstadosFlujo_SIGMA_3.0_v1.4_images/image_rId17.png)

### Estado de Monitorización: Enviado a la Operadora

En este estado se encuentran las peticiones de LEC que han sido enviadas a la Operadora y se ha solicitado a esta la información correspondiente.

![image](Lecrim_EstadosFlujo_SIGMA_3.0_v1.4_images/image_rId18.png)

### Estado de Monitorización: Cerrado

En este estado se encuentran las peticiones de LEC que para las que se han recibido todas las respuestas con los datos solicitados a la Operadora.

![image](Lecrim_EstadosFlujo_SIGMA_3.0_v1.4_images/image_rId23.png)

## Estado del flujo

Este estado se corresponde con los valores mostrados en la columna “Estado” de los listados de LEC. Hace referencia al estado de las comunicaciones con las operadoras.

### Flujo de Estados de Comunicaciones

En este diagrama se pueden ver los distintos estados de comunicaciones y los actores, estos estados se definen a continuación más detalladamente. Este diagrama se visualizará el envío a las operadoras de TME, VDO y MOS.

![image](Lecrim_EstadosFlujo_SIGMA_3.0_v1.4_images/image_rId24.png)

### Estado Editando

Este estado hace referencia a que un usuario este modificando la petición y esa petición aparece bloqueada para cualquier otro usuario ya sea Administrador/Operador.

### Estado Borrador

Este estado hace referencia a que todavía no se ha realizado ningún envío o comunicación con la operadora. Este estado solo es compatible con los siguientes estados de monitorización:

* Enviado Administrador, Visto por Administrador, Rechazado y Confirmado
![image](Lecrim_EstadosFlujo_SIGMA_3.0_v1.4_images/image_rId25.png)

### Estado Enviado

En este estado se encuentran las peticiones para que se ha enviado el fichero “rqmsg” a la operadora solicitando la información asociada a la petición de LEC.

Este estado es solo compatible con el Estado de Monitorización “Enviado al CSP”.

![image](Lecrim_EstadosFlujo_SIGMA_3.0_v1.4_images/image_rId26.png)

### Estado Activo

En este estado se encuentran las peticiones de las que se ha recibido el fichero “rqAck” de la operadora confirmando que han recibido la solicitud de información asociada a la petición de LEC.

Este estado solo es compatible con el Estado de Monitorización “Enviado al CSP”.

![image](Lecrim_EstadosFlujo_SIGMA_3.0_v1.4_images/image_rId27.png)

### Estado Respuesta Incompleta Recibida

En este estado se encuentran las peticiones de las que se ha recibido un fichero “rpMsg” de respuesta de la operadora incompleto, es decir, todavía quedan otros ficheros “rpMsg” pendientes de ser enviados con datos asociados a la petición.

Este estado es solo compatible con el Estado de Monitorización “Enviado al CSP”.

![image](Lecrim_EstadosFlujo_SIGMA_3.0_v1.4_images/image_rId28.png)

### Estado Respuesta Completa Recibida

En este estado se encuentran las peticiones de las que se han recibido todos los ficheros “rpMsg” de respuesta de la operadora con datos asociados a la petición.

Es un estado transitivo, utilizado para añadir información al histórico de la petición. Inmediatamente después de pasar por este estado la petición queda en estado **CERRADO**, de manera que no deberían aparecer peticiones en este estado en el listado de peticiones LEC. Este estado es solo compatible con el Estado de Monitorización “Enviado al CSP”.

### Estado Respuesta Cerrado

Se encuentran en este estado las peticiones de las que se han recibido todos los ficheros de respuesta de la operadora. Este estado es solo compatible con el Estado de Monitorización “Enviado al CSP”

![image](Lecrim_EstadosFlujo_SIGMA_3.0_v1.4_images/image_rId29.png)

### Estado Cancel Enviado

En este estado se encuentran las peticiones para que se ha enviado el fichero “ccMsg” a la operadora solicitando la cancelación de información asociada a la petición, con el objetivo de que no se envíen más datos por parte de la operadora.

Este estado es solo compatible con los Estados de Monitorización:

* “Enviado al CSP” y “Respuesta Incompleta Recibida”.
![image](Lecrim_EstadosFlujo_SIGMA_3.0_v1.4_images/image_rId30.png)

### Estado Cerrado (Cancelado)

En este estado se encuentran las peticiones de las que se ha recibido un fichero “cclack” de respuesta de la operadora, es decir, se ha recibido la respuesta de confirmación de la cancelación por parte de la operadora.

![image](Lecrim_EstadosFlujo_SIGMA_3.0_v1.4_images/image_rId31.png)

### Estado Cerrado (Error)

En este estado se encuentran las peticiones para las que la operadora ha respondido con un fichero “errMsg”, es decir, La operadora ha detectado un error en la estructura del fichero recibido y ha contestado con un mensaje de error.

![image](Lecrim_EstadosFlujo_SIGMA_3.0_v1.4_images/image_rId32.png)

### Estado Cerrado (Rechazado)

En este estado se encuentran las peticiones para las que la operadora ha respondido con un fichero “rpMsgstatus: failed”, es decir, la operadora detecta que lo que se solicita no es lo que esta definido en el mandamiento, contesta con un error administrativo y el sistema cierra la petición.

![image](Lecrim_EstadosFlujo_SIGMA_3.0_v1.4_images/image_rId33.png)

### Estado Error

En este estado se encuentran las peticiones para que se ha enviado el fichero “errMsg” a la operadora, es decir, el sistema ha detectado un error en la estructura del fichero recibido y ha enviado a la operadora con un mensaje de error.

## Flujo de envió de ficheros a Operadoras

Los tipos de envió de ficheros a una operadora, depende de la operadora, hay 3 tipos diferentes que los visualizaremos en los siguientes puntos.

### Flujo para las CSP Actual

![image](Lecrim_EstadosFlujo_SIGMA_3.0_v1.4_images/image_rId34.png)

# Acrónimos y referencias

## Tabla de acrónimos

| Acrónimo | Descripción |
|---|---|
| LEC | Lecrim |
| EM | Estado de Monitorización |
| TME | CSP Movistar |
| VOD | CSP Vodafone |
| MSO | CSP Mas Orange |
| CSP | Operadora |
| DGS | CSP DigiMovil |

# Aprobación

Sign-off de cliente.

| Cliente | Aprobador | Fecha | Firma |
|---|---|---|---|
| CNP |  |  |  |
| GC |  |  |  |

