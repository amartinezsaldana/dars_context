|  |  |  |  |
|---|---|---|---|
|  |  |  |  |
| Definición y Flujo de Estados de Conservación de Datos | Definición y Flujo de Estados de Conservación de Datos | Definición y Flujo de Estados de Conservación de Datos | Definición y Flujo de Estados de Conservación de Datos |
|  |  |  |  |
| **Versión:** | 1.4 |  |  |
| **Fecha:** | 2025/08/04 |  |  |
|  |  |  |  |

**Control del Documento**

**Control de distribución:****	**

| Autor | Alberto Briones Saez | 2025/06/25 |
|---|---|---|
| **Revisado por** | María Rodera Moreno | 2025/08/04 |
| **Nombre fichero** | ConservaciónDatos_Estados_SIGMA_3.0_v1.4.Docx | ConservaciónDatos_Estados_SIGMA_3.0_v1.4.Docx |
| **********************Nivel de Confidencialidad****** |  |  |
| **Distribución** | Restringida | Restringida |

**Control de**** cambios****:**

| Versión | Fecha actualización | Modificaciones en esta versión |
|---|---|---|
| 1.0 | 2025/06/16 | Versión inicial |
| 1.1 | 2025/06/25 | Revisado por María Rodera Moreno |
| 1.2 | 2025/07/02 | Revisado por María Rodera Moreno |
| 1.3 | 2025/07/23 | Revisado por María Rodera Moreno |
| 1.4 | 2025/08/04 | Revisado por María Rodera Moreno |

**Contenido**

# INTRODUCCIÓN

## Objetivos

El objetivo del presente objetivo es definir los distintos estados que puede adoptar una petición de CD, así como los distintos casos de uso que conforman el flujo de estados de peticiones CD.

## Ámbito

El ámbito del presente documento es subscribe a la definición actual de Estados y distintos flujos de estado en SIGMA 2.0, de cara a su migración a SIGMA 3.0.

## Exclusiones.

Queda excluido de este documento posibles cambios o implementaciones de flujos no contemplados en la actualidad en SIGMA 2.0.

# Definición de estados de conservación de datos

En el presente punto se definen los distintos estados por lo que puede pasar una Petición de Conservación de Datos (en adelante CD), así como los distintos valores que puede adoptar cada uno de estos estados.

## Estados de Monitorización.

El Estado de Monitorización (en adelante EM) es el estado *“**más general**”* por el que puede transitar una petición CD. Hace referencia a todo el flujo de trabajo de una Petición CD: desde que se crea hasta que se cierra.

A continuación, se detallan y definen los distintos EM establecidos en SIGMA.

### Flujo de Estados de Monitorización

En este diagrama se pueden ver los distintos estados de monitorización y los actores, estos estados se detallan y definen a continuación más detalladamente.

#### Flujo actual

![image](ConservaciónDatos_Estados_SIGMA_3.0_v1.4_images/image_rId12.png)

#### Flujo Futuro

![image](ConservaciónDatos_Estados_SIGMA_3.0_v1.4_images/image_rId13.png)

### Estado de Monitorización: Enviado al Administrador

En este estado se encuentran las peticiones de CD creadas y que todavía no han sido revisadas por un usuario con Rol Administrador.

![image](ConservaciónDatos_Estados_SIGMA_3.0_v1.4_images/image_rId14.png)

### Estado de Monitorización: Visto por Administrador

En este estado se encuentran las peticiones de CD que ya han sido revisadas por un usuario con Rol Administrador.

![image](ConservaciónDatos_Estados_SIGMA_3.0_v1.4_images/image_rId15.png)

### Estado de Monitorización: Rechazado

En este estado se encuentran las peticiones de CD que ya han sido revisadas por un usuario con Rol Administrador y se han rechazado por que se ha encontrado algún defecto.

![image](ConservaciónDatos_Estados_SIGMA_3.0_v1.4_images/image_rId16.png)

### Estado de Monitorización: Confirmado

En este estado se encuentran las peticiones de CD que ya ha sido confirmadas por un usuario con Rol Administrador.

![image](ConservaciónDatos_Estados_SIGMA_3.0_v1.4_images/image_rId17.png)

### Estado de Monitorización: Enviado a la Operadora

En este estado se encuentran las peticiones de CD que han sido enviadas a la Operadora y se ha solicitado a esta la información correspondiente.

![image](ConservaciónDatos_Estados_SIGMA_3.0_v1.4_images/image_rId18.png)

### Estado de Monitorización: Cerrado

En este estado se encuentran las peticiones de CD para las que se han recibido todas las respuestas con los datos solicitados a la Operadora.

![image](ConservaciónDatos_Estados_SIGMA_3.0_v1.4_images/image_rId23.png)

## Estado del flujo

Este estado se corresponde con los valores mostrados en la columna “Estado” de los listados de CD. Hace referencia al estado de las comunicaciones con las operadoras.

### Flujo de Estados de Comunicaciones

En este diagrama se pueden ver los distintos estados de comunicaciones y los actores, estos estados se definen a continuación más detalladamente. Este diagrama se visualizará el envío a las operadoras de TME, VDO y MOS.

![image](ConservaciónDatos_Estados_SIGMA_3.0_v1.4_images/image_rId24.png)

* 
* 
* 
* 
### Estado Editando

Este estado hace referencia a que un usuario está modificando actualmente una petición, por lo que no puede acceder cualquier otro usuario, ya sea operador/administrador a esa petición.

### Estado Borrador

Este estado hace referencia a que todavía no se ha realizado ningún envío o comunicación con la operadora. Este estado solo es compatible con los siguientes estados de monitorización:

* Enviado Administrador, Visto por Administrador, Rechazado y Confirmado.
![image](ConservaciónDatos_Estados_SIGMA_3.0_v1.4_images/image_rId25.png)

### Estado Enviado

En este estado se encuentran las peticiones para que se ha enviado el fichero “rqmsg” a la operadora solicitando la información asociada a la petición de CD. Este estado es solo compatible con el Estado de Monitorización “Enviado al CSP”.

![image](ConservaciónDatos_Estados_SIGMA_3.0_v1.4_images/image_rId26.png)

### Estado Activo

En este estado se encuentran las peticiones de las que se ha recibido el fichero “rqAck” de la operadora confirmando que han recibido la solicitud de información asociada a la petición de CD.

Este estado solo es compatible con el Estado de Monitorización “Enviado al CSP”.

![image](ConservaciónDatos_Estados_SIGMA_3.0_v1.4_images/image_rId27.png)

### Estado Respuesta Incompleta Recibida

En este estado se encuentran las peticiones de las que se ha recibido un fichero “rpMsg” de respuesta de la operadora incompleto, es decir, todavía quedan otros ficheros “rpMsg” pendientes de ser enviados con datos asociados a la petición. Este estado es solo compatible con el Estado de Monitorización “Enviado al CSP”.

![image](ConservaciónDatos_Estados_SIGMA_3.0_v1.4_images/image_rId28.png)

### Estado Respuesta Completa Recibida

En este estado se encuentran las peticiones de las que se han recibido todos los ficheros “rpMsg” de respuesta de la operadora con datos asociados a la petición. Es un estado transitivo, utilizado para añadir información al histórico de la petición. Inmediatamente después de pasar por este estado la petición queda en estado **CERRADO**, de manera que no deberían aparecer peticiones en este estado en el listado de peticiones CD. Este estado es solo compatible con el Estado de Monitorización “Enviado al CSP”.

### Estado Respuesta Cerrado

Se encuentran en este estado las peticiones de las que se han recibido todos los ficheros de respuesta de la operadora. Este estado es solo compatible con el Estado de Monitorización “Enviado al CSP”.

![image](ConservaciónDatos_Estados_SIGMA_3.0_v1.4_images/image_rId29.png)

### Estado Cancel Enviado

En este estado se encuentran las peticiones para que se ha enviado el fichero “ccMsg” a la operadora solicitando la cancelación de información asociada a la petición, con el objetivo de que no se envíen más datos por parte de la operadora.

Este estado es solo compatible con los Estados de Monitorización:

* “Enviado al CSP” y Respuesta Incompleta Recibida
![image](ConservaciónDatos_Estados_SIGMA_3.0_v1.4_images/image_rId30.png)

### Estado Cerrado (Cancelado)

En este estado se encuentran las peticiones de las que se ha recibido un fichero “cclack” de respuesta de la operadora, es decir, se ha recibido la respuesta de confirmación de la cancelación por parte de la operadora.

![image](ConservaciónDatos_Estados_SIGMA_3.0_v1.4_images/image_rId31.png)

### Estado Cerrado (Error)

En este estado se encuentran las peticiones para las que la operadora ha respondido con un fichero “errMsg”, es decir, La operadora ha detectado un error en la estructura del fichero recibido y ha contestado con un mensaje de error.

![image](ConservaciónDatos_Estados_SIGMA_3.0_v1.4_images/image_rId32.png)

### Estado Cerrado (Rechazado)

En este estado se encuentran las peticiones para las que la operadora ha respondido con un fichero “rpMsg status: failed”, es decir, la operadora detecta que lo que se solicita no es lo que está definido en el mandamiento, contesta con un error administrativo y el sistema cierra la petición.

![image](ConservaciónDatos_Estados_SIGMA_3.0_v1.4_images/image_rId33.png)

### Estado Error

En este estado se encuentran las peticiones para que se ha enviado el fichero “errMsg” a la operadora, es decir, el sistema ha detectado un error en la estructura del fichero recibido y ha enviado a la operadora con un mensaje de error.

![image](ConservaciónDatos_Estados_SIGMA_3.0_v1.4_images/image_rId34.png)

### Estado Cerrado y exportado a SILC

El estado se define una vez la petición de CD está en estado cerrado y la LEA que pertenece el grupo investigador tenga asociado como centro de monitorización SILC.

Este estado es solo compatible con el Estado de Monitorización “Enviado al CSP”.

![image](ConservaciónDatos_Estados_SIGMA_3.0_v1.4_images/image_rId35.png)

## Flujo de envió de ficheros a Operadoras

Los tipos de envió de ficheros a una operadora, depende de la operadora, hay 3 tipos diferentes que los visualizaremos en los siguientes puntos.

### Flujo para las CSP Actual

![image](ConservaciónDatos_Estados_SIGMA_3.0_v1.4_images/image_rId36.png)

# Acrónimos y referencias

## Tabla de acrónimos

| Acrónimo | Descripción |
|---|---|
| CD | Conservación de Datos |
| EM | Estado de Monitorización |
| TME | CSP Movistar |
| VOD | CSP Vodafone |
| MSO | CSP Mas Orange |
| CSP | Operadora |
| DGS | CSP Digimovil |

# Aprobación

Sign-off de cliente.

| Cliente | Aprobador | Fecha | Firma |
|---|---|---|---|
| CNP |  |  |  |
| GC |  |  |  |

