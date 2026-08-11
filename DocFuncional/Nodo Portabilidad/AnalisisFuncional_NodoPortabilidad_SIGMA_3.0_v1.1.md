|  |  |  |  |
|---|---|---|---|
|  |  |  |  |
| Análisis Funcional Nodo Portabilidad | Análisis Funcional Nodo Portabilidad | Análisis Funcional Nodo Portabilidad | Análisis Funcional Nodo Portabilidad |
|  |  |  |  |
| **Versión:** | 1.1 |  |  |
| **Fecha:** | 2026/01/21 |  |  |
|  |  |  |  |

**Control del Documento**

**Control de distribución:****	**

| Autor | María Rodera Moreno | 2026/01/16 |
|---|---|---|
| **Revisado por** | María Rodera Moreno | 2026/01/21 |
| **Nombre fichero** | AnalisisFuncional_NodoPortabilidad_SIGMA_3.0_v1.1.docx | AnalisisFuncional_NodoPortabilidad_SIGMA_3.0_v1.1.docx |
| **************Nivel de Confidencialidad****** |  |  |
| **Distribución** | Restringida | Restringida |

**Control de**** cambios****:**

| Versión | Fecha actualización | Modificaciones en esta versión |
|---|---|---|
| 1.0 | 2026/01/16 | Versión inicial |
| 1.1 | 2026/01/21 | Se añade los listados a consultar |

**Contenido**

# INTRODUCCIÓN

## Objetivos

Establecer los requisitos funcionales para el nodo de portabilidad para la consulta de números móviles y fijos en el sistema SIGMA 3.0.

Se establece este documento inicial de propuesta que se implementara en dos fases.

## Ámbito

Este documento se establece una aproximación inicial que, una vez aprobado su contenido, será implementado y desarrollado.

# Requisitos funcionales

Esta funcionalidad permite realizar consultas de números móviles y fijos nacionales, para obtener la información de a que operadoras están asignadas ese número, en un periodo de tiempo determinado (no superior a dos años desde la fecha actual).

Se utilizará el servicio web proporcionado por Inetum para llamar al nodo central de portabilidades. Hay dos tipos de llamadas al nodo central: “Consulta de una única numeración” y “Consulta de múltiples numeraciones mediante fichero”.

A continuación, proponemos dos opciones que serán implementadas en diferentes versiones:

## Punto de menú Nodo Portabilidades

Se creará un nuevo punto de menú, en el cual se podrán hacer consultas de uno o varias numeraciones a través de el botón Nuevo y un listado de las consultas realizadas ya por el grupo.

El punto de menú tendrá un formulario que contendrá el listado de las consultas realizadas y un botón de Nuevo.

El listado de las consultas realizadas tendrá las siguientes columnas:

* Numeración
* Fecha inicio
* Fecha fin
* Respuesta del nodo
* Portabilidades con las fechas y la operadora a la que pertenece
Al pinchar el botón de Nuevo, se mostrará una modal con el siguiente formulario:

* Fecha inicio
* Campo obligatorio.
* Formato fecha “YYYY-MM-DD”
* No podrá ser anterior a dos años desde la fecha actual.
* Fecha fin
* Campo obligatorio.
* Formato fecha “YYYY-MM-DD”
* No podrá ser superior a la fecha actual.
* Numero de referencia
* Campo obligatorio.
* Formato String máximo 80 caracteres, quedan excluidos los siguientes caracteres (/ \ ¨ * @ # ¡ ! ¿ ? () & % ª º ^ [] {}  ; , ‘)
* Numero de grupo que realiza la consulta.
* Id Agente
* Campo opcional.
* Formato String máximo 80 caracteres, quedan excluidos los siguientes caracteres (/ \ ¨ * @ # ¡ ! ¿ ? () & % ª º ^ [] {}  ; , ‘)
* ¿Agente facultado que realiza la consulta?
* Diligencia
* Campo opcional.
* Formato String máximo 80 caracteres, quedan excluidos los siguientes caracteres (/ \ ¨ * @ # ¡ ! ¿ ? () & % ª º ^ [] {}  ; , ‘)
* ¿Diligencia? ¿Cambiar por código investigación?
* Fichero entrada
* Campo obligatorio conteniendo la lista de números de teléfono a consultar
* Formato:
* .csv
* Cada numeración tiene que ser 9 dígitos.
* Cada línea deberá incluir una única numeración telefónica, finalizada con un salto de línea.
* Solo se permiten 50 numeraciones por fichero.
**Resultados posibles de la realización de la consulta**

* No se obtiene información del nodo de portabilidad por las siguientes causas:
* La entidad ha superado el cupo de consultas de numeraciones (cupo actual establecido con un máximo de consultas, de 200 numeraciones por entidad y día) aparecerá un aviso con una ventana modal indicando el siguiente mensaje: “La consulta supera el cupo diario de consultas de numeración. Disponible cupo X numeraciones consulta”.
* Si el servicio de portabilidad no está disponible en ese momento, aparecerá un aviso con una ventana modal indicando el siguiente mensaje: “El nodo de portabilidad no está disponible actualmente”.
* La consulta al nodo solo no devuelva ningún resultado en ese periodo de fecha establecido, es decir, no se encuentre la numeración en el nodo de portabilidad de las operadoras, aparecerá el siguiente mensaje: “Numeración no asignada a ningún operador”
* Se ha obtenido la información correctamente:
Se obtendrá un fichero con extensión con el siguiente formato:

* Numeración para consultar:
* Información de Portabilidad del Número de teléfono <123456789>
* Periodo 1: Desde <Fecha A> hasta <Fecha B> Operadora A
* Periodo 2: Desde <Fecha B> hasta <Fecha C> Operadora B
* Periodo 3: Desde <Fecha C> hasta <Fecha D> Operadora C
* Información de Portabilidad del Número de teléfono <987654321>
* Periodo 1: Desde <Fecha A> hasta <Fecha B> Operadora A
* Periodo 2: Desde <Fecha B> hasta <Fecha C> Operadora B
## Consulta en peticiones individuales

En las peticiones nuevas que se vayan creando, al seleccionar las peticiones de tipo servicio de “*T**elefonía*”, tipo de dato aportado: “*Teléfono Fijo*” y “*Teléfono Móvil*”. Al introducir la numeración se hará automáticamente una consulta al nodo de portabilidad, para ello se tiene que haber rellenado los campos de *Fecha **inicial *y* Fecha final** *del bloque “*Datos de petición*”, se pueden dar los siguientes casos:

* La consulta al nodo solo devuelva una portabilidad en ese periodo de fecha establecido, es decir, el sistema marcara automáticamente la Operadoraen el combo “Operadora”, deshabilitando el campo y solo dejando crear la petición a la operadora de la numeración.
* La consulta al nodo solo devuelva varias portabilidades en ese periodo de fecha establecido, aparecerá una ventana modal con la información de la siguiente manera, y podrá ser descargada por el usuario:
* Numeración para consultar:
* Información de Portabilidad del Número de teléfono <123456789>
* Periodo 1: Desde <Fecha A> hasta <Fecha B>  Operadora A
* Periodo 2: Desde <Fecha B> hasta <Fecha C>  Operadora B
* Periodo 3: Desde <Fecha C> hasta <Fecha D>  Operadora C
* En este caso el combo de combo “Operadora”, tendrá habilitadas las operadoras que ha devuelto el nodo de portabilidad y el usuario deberá elegir sobre que operadora quiere realizar la petición modificando la información de las Fecha inicial y Fecha final que corresponda a la operadora seleccionada para poder crear la petición.
* La consulta al nodo solo no devuelva ningún resultado en ese periodo de fecha establecido, es decir, no se encuentre la numeración en el nodo de portabilidad de las operadoras, aparecerá el siguiente mensaje: “Numeración no asignada a ningún operador”
## Auditoria de las consultas al nodo de portabilidad

En relación con la consulta de las numeraciones al nodo de portabilidad, se generará un registro en una nueva tabla para almacenar las consultas realizadas.

La tabla almacenara los siguientes valores:

* Identificador autonumérico de la consulta
* Fecha de la consulta
* Grupo que realiza la consulta
* Fecha de inicio
* Fecha de fin
* Numeración para consultar
* Resultado de la consulta, se asignarán los siguientes códigos a la respuesta de la información proveniente del servicio web de portabilidad.
* 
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

