|  |  |  |  |
|---|---|---|---|
|  |  |  |  |
| Análisis Funcional Nodo Portabilidad | Análisis Funcional Nodo Portabilidad | Análisis Funcional Nodo Portabilidad | Análisis Funcional Nodo Portabilidad |
|  |  |  |  |
| **Versión:** | 1.3 |  |  |
| **Fecha:** | 2026/02/12 |  |  |
|  |  |  |  |

**Control del Documento**

**Control de distribución:****	**

| Autor | María Rodera Moreno | 2026/01/16 |
|---|---|---|
| **Revisado por** | María Rodera Moreno | 2026/02/12 |
| **Nombre fichero** | AnalisisFuncional_NodoPortabilidad_SIGMA_3.0_v1.3.docx | AnalisisFuncional_NodoPortabilidad_SIGMA_3.0_v1.3.docx |
| **************Nivel de Confidencialidad****** |  |  |
| **Distribución** | Restringida | Restringida |

**Control de**** cambios****:**

| Versión | Fecha actualización | Modificaciones en esta versión |
|---|---|---|
| 1.0 | 2026/01/16 | Versión inicial |
| 1.1 | 2026/01/21 | Se añade los listados a consultar |
| 1.2 | 2026/01/28 | Se añaden imágenes de la aplicación |
| 1.3 | 2026/02/12 | Se modifican los puntos 2.1 y 2.2 por solicitud de los cuerpos. |

**Contenido**

# INTRODUCCIÓN

## Objetivos

Establecer los requisitos funcionales para el nodo de portabilidad para la consulta de números móviles y fijos en el sistema SIGMA 3.0.

Se establece este documento inicial de propuesta que se implementara en dos fases.

Las imágenes que aparecen en este documento son orientativas no es el frontal de la aplicación.

## Ámbito

Este documento se establece una aproximación inicial que, una vez aprobado su contenido, será implementado y desarrollado.

# Requisitos funcionales

Esta funcionalidad permite realizar consultas de números móviles y fijos nacionales, para obtener la información de a que operadoras están asignadas ese número, en un periodo de tiempo determinado (no superior a dos años desde la fecha actual).

Se utilizará el servicio web proporcionado por Inetum para llamar al nodo central de portabilidades. Hay dos tipos de llamadas al nodo central: “Consulta de una única numeración” y “Consulta de múltiples numeraciones mediante fichero”.

A continuación, proponemos dos opciones que serán implementadas en diferentes versiones:

## Punto de menú Nodo Portabilidades

Se creará un nuevo punto de menú, en el cual se podrán hacer consultas de uno o varias numeraciones a través de el botón Nuevo y un listado de las consultas realizadas ya por el grupo.

El punto de menú tendrá un formulario que contendrá el listado de las consultas realizadas y un botón de Nuevo.

Aparecerá un literal antes del listado de las consultas ya realizadas por el grupo indicando el siguiente mensaje: “Solo se podrán realizar consultas al nodo de portabilidad de números nacionales”

El listado de las consultas realizadas tendrá las siguientes columnas:

* Numeración
* Fecha inicio
* Fecha fin
* Respuesta del nodo
* Portabilidades con las fechas y la operadora a la que pertenece
* Icono para descargar el PDF generado con la información de las operadoras.
![image](AnalisisFuncional_NodoPortabilidad_SIGMA_3.0_v1.3_images/image_rId12.png)

1. Ventana principal del nodo de portabilidad
Al pinchar el botón de Nuevo, se mostrará una modal con el siguiente formulario:

* Fecha inicio
* Campo obligatorio.
* Formato fecha “DD-MM-YYYY” para la validación en el frontal, a la hora de enviarlo al servicio web se cambiará al “YYYY-MM-DD” que solicita el nodo central.
* No podrá ser anterior a dos años desde la fecha actual.
* Fecha fin
* Campo obligatorio.
* Formato fecha “DD-MM-YYYY” para la validación en el frontal, a la hora de enviarlo al servicio web se cambiará al “YYYY-MM-DD” que solicita el nodo central.
* No podrá ser superior a la fecha actual.
* Numero de referencia
* Campo obligatorio.
* Precargado por defecto y no editable
* Formato:
* LEA_NP000000(auto secuencial) _AAAAMMDD
* NIV (Campo Diligencia en el sevicio del nodo de portabilidad)
* Campo obligatorio (para ambos roles) en el frontal solo para CNP, GC no lo va a visualizar en el frontal (campo opcional en el nodo de portabilidad).
* Formato que se tiene que validar en la parte frontal:
* Longitud de 10 caracteres.
* El primer carácter es una letra.
* El segundo carácter es una letra o una “/”.
* Los siguientes 5 caracteres son numéricos.
* El siguiente carácter es siempre una “/”.
* Los dos últimos caracteres son dígitos y corresponden al año en curso.
* Formato que se tiene que validar en la parte que se envía al nodo de portabilidad:
* El nodo de portabilidad no contempla el carácter “/” será sustituido por el carácter “-”.
* Id Agente
* Campo opcional.
* Formato String máximo 80 caracteres, quedan excluidos los siguientes caracteres (/ \ ¨ * @ # ¡ ! ¿ ? () & % ª º ^ [] {}; , ‘)
* Hace referencia al cuerpo que realiza la petición “CNP” o “GC”.
**Se pueden seleccionar una de las siguientes opciones****:**

* Numeración
* Campo obligatorio.
* Formato 9 dígitos.
* Fichero entrada
* Campo obligatorio conteniendo la lista de números de teléfono a consultar
* Formato:
* .txt
* Cada numeración tiene que ser 9 dígitos.
* Cada numeración separada por “,”.
* Solo se permiten 50 numeraciones por fichero. (Esto generara el csv para mandar al servicio del nodo de portabilidad)
* 
![image](AnalisisFuncional_NodoPortabilidad_SIGMA_3.0_v1.3_images/image_rId13.png)

1. Formulario de consulta para el nodo de portabilidad
### Resultados posibles de la realización de la consulta

* 
* 
* 
* 
#### No se obtiene información del nodo de portabilidad por las siguientes causas:

* La entidad ha superado el cupo de consultas de numeraciones (cupo actual establecido con un máximo de consultas, de 500 (número parametrizado) numeraciones por entidad y día) aparecerá un aviso con una ventana modal indicando el siguiente mensaje: “La consulta supera el cupo diario de consultas de numeración. Puede realizar consultas a partir de mañana”.
![image](AnalisisFuncional_NodoPortabilidad_SIGMA_3.0_v1.3_images/image_rId14.png)

1. Ventana de aviso de que se ha superado las consultas al nodo de portabilidad
* Si el servicio de portabilidad no está disponible en ese momento, aparecerá un aviso con una ventana modal indicando el siguiente mensaje: “El nodo de portabilidad por problemas ajenos a SITEL no está disponible actualmente, inténtelo de nuevo más tarde”.
![image](AnalisisFuncional_NodoPortabilidad_SIGMA_3.0_v1.3_images/image_rId15.png)

1. Ventana de aviso de problemas al consultar el nodo de portabilidad
* La consulta al nodo solo no devuelva ningún resultado en ese periodo de fecha establecido, es decir, no se encuentre la numeración en el nodo de portabilidad de las operadoras, aparecerá el siguiente mensaje: “En el periodo de fecha consultado la numeración no está asignada a ningún operador”. Esta opción generara un pdf, pendiente de que los cuerpos nos definan el formato para poder descargarlo en el sistema.
![image](AnalisisFuncional_NodoPortabilidad_SIGMA_3.0_v1.3_images/image_rId16.png)

1. Ventana de aviso de que no hay resultados al nodo de portabilidad
#### Se ha obtenido la información correctamente:

Se visualizará la información en una ventana modal y opción de descargar un fichero con la información en el siguiente formato:

* Numeración para consultar:
* Información de Portabilidad del Número de teléfono <123456789>
* Periodo 1: Desde <Fecha A> hasta <Fecha B> Operadora A
* Periodo 2: Desde <Fecha B> hasta <Fecha C> Operadora B
* Periodo 3: Desde <Fecha C> hasta <Fecha D> Operadora C
* Información de Portabilidad del Número de teléfono <987654321>
* Periodo 1: Desde <Fecha A> hasta <Fecha B> Operadora A
* Periodo 2: Desde <Fecha B> hasta <Fecha C> Operadora B
![image](AnalisisFuncional_NodoPortabilidad_SIGMA_3.0_v1.3_images/image_rId17.png)

1. Ventana de resultados de la consulta al nodo de portabilidad
## Consulta en peticiones individuales

En las peticiones nuevas que se vayan creando, al seleccionar las peticiones de tipo servicio de “*T**elefonía*”, tipo de dato aportado: “*Teléfono Fijo*” y “*Teléfono Móvil*”. Al introducir la numeración se hará automáticamente una consulta al nodo de portabilidad, para ello se tiene que haber rellenado los campos de *Fecha **inicial *y* Fecha final** *del bloque “*Datos de petición*”, se pueden dar los siguientes casos:

### Solo devuelva un resultado para esa numeración:

* El funcionamiento es diferente dependiendo del Cuerpo:
* GC  La consulta al nodo solo devuelva una portabilidad en ese periodo de fecha establecido, es decir, el sistema marcara automáticamente la Operadora en el combo “Operadora”, deshabilitando el campo y solo dejando crear la petición a la operadora de la numeración.
* CNP  La consulta al nodo solo devuelva una portabilidad en ese periodo de fecha establecido, es decir, el sistema marcara automáticamente la Operadora en el combo “Operadora”, no se deshabilitará el campo, permitiendo al usuario seleccionar otra operadora.
* Si el usuario selecciona otra operadora que no sea la devuelta por el nodo de portabilidad aparecerá un aviso con el siguiente mensaje “La operadora seleccionada no es la que propietaria de la numeración en el periodo indicado, en caso de continuar es posible que reciba una respuesta negativa del operador seleccionado” que tendrá que aceptar para poder realizar la petición.
* 
1. Ventana de aviso de que se va a realizar una petición diferente al resultado del nodo de portabilidad.
### Devuelva más de un resultado para esa numeración:

* El funcionamiento es diferente dependiendo del Cuerpo:
* GC
* La consulta al nodo solo devuelva varias portabilidades en ese periodo de fecha establecido, aparecerá una ventana modal con la información de la siguiente manera, y podrá ser descargada en pdf por el usuario:
* Numeración para consultar:
* Información de Portabilidad del Número de teléfono <123456789>
* Periodo 1: Desde <Fecha A> hasta <Fecha B> Operadora A
* Periodo 2: Desde <Fecha B> hasta <Fecha C> Operadora B
* Periodo 3: Desde <Fecha C> hasta <Fecha D> Operadora C
![image](AnalisisFuncional_NodoPortabilidad_SIGMA_3.0_v1.3_images/image_rId17.png)

1. Ventana de resultados de la consulta al nodo de portabilidad
* En este caso el combo de combo “Operadora”, tendrá habilitadas las operadoras que ha devuelto el nodo de portabilidad y el usuario deberá elegir sobre que operadora quiere realizar la petición modificando la información de las Fecha inicial y Fecha final que corresponda a la operadora seleccionada para poder crear la petición.
* CNP
* La consulta al nodo solo devuelva varias portabilidades en ese periodo de fecha establecido, aparecerá una ventana modal con la información de la siguiente manera, y podrá ser descargada en pdf por el usuario:
* Numeración para consultar:
* Información de Portabilidad del Número de teléfono <123456789>
* Periodo 1: Desde <Fecha A> hasta <Fecha B> Operadora A
* Periodo 2: Desde <Fecha B> hasta <Fecha C> Operadora B
* Periodo 3: Desde <Fecha C> hasta <Fecha D> Operadora C
![image](AnalisisFuncional_NodoPortabilidad_SIGMA_3.0_v1.3_images/image_rId17.png)

1. Ventana de resultados de la consulta al nodo de portabilidad
* En este caso el combo de combo “Operadora”, tendrá habilitadas las operadoras que ha devuelto el nodo de portabilidad y el usuario podrá elegir sobre que operadora quiere realizar la petición.
* Si el usuario selecciona otra operadora que no sea la devuelta por el nodo de portabilidad aparecerá un aviso con el siguiente mensaje “La operadora seleccionada no es la que propietaria de la numeración en el periodo indicado, en caso de continuar es posible que reciba una respuesta negativa del operador seleccionado” que tendrá que aceptar para poder realizar la petición.
* 
1. Ventana de aviso de que se va a realizar una petición diferente al resultado del nodo de portabilidad.
* 
### No devuelva ningún resultado para esa numeración:

* La consulta al nodo solo no devuelva ningún resultado en ese periodo de fecha establecido, es decir, no se encuentre la numeración en el nodo de portabilidad de las operadoras, aparecerá el siguiente mensaje: “En el periodo de fecha consultado la numeración no está asignada a ningún operador”. Esta opción generara un pdf, pendiente de que los cuerpos nos definan el formato para poder descargarlo en el sistema.
![image](AnalisisFuncional_NodoPortabilidad_SIGMA_3.0_v1.3_images/image_rId16.png)

1. Ventana de aviso de que no hay resultados al nodo de portabilidad
## Auditoria de las consultas al nodo de portabilidad

En relación con la consulta de las numeraciones al nodo de portabilidad, se generará un registro en una nueva tabla para almacenar las consultas realizadas.

La tabla almacenara los siguientes valores:

* Identificador
* Fecha
* Número de referencia
* Acción (Consulta múltiple/Consulta individual)
* Numeración para consultar
* Resultado de la consulta, se asignarán los siguientes códigos a la respuesta de la información proveniente del servicio web de portabilidad.
![image](AnalisisFuncional_NodoPortabilidad_SIGMA_3.0_v1.3_images/image_rId19.jpeg)

1. Ventana de auditoria de las consultas al nodo de portabilidad
A continuación, enlazamos la documentación aportada por Inetum de los servicios web.

# Acrónimos y referencias

## Tabla de acrónimos

| Acrónimo | Descripción |
|---|---|
|  |  |

# Aprobación

Sign-off de cliente.

| Cliente | Aprobador | Fecha | Firma |
|---|---|---|---|
| CNP |  |  |  |
| GC |  |  |  |

