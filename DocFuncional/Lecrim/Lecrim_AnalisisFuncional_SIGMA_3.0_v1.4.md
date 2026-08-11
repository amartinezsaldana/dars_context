|  |  |  |  |
|---|---|---|---|
|  |  |  |  |  |
| Análisis Funcional Lecrim SIGMA 3.0 | Análisis Funcional Lecrim SIGMA 3.0 | Análisis Funcional Lecrim SIGMA 3.0 | Análisis Funcional Lecrim SIGMA 3.0 | Análisis Funcional Lecrim SIGMA 3.0 |
|  |  |  |  |  |
| **Versión:** | 1.4 |  |  |  |
| **Fecha:** | 2025/08/04 |  |  |  |
|  |  |  |  |  |

**Control del Documento**

**Control de distribución:****	**

| Autor | María Rodera Moreno | 2025/07/16 |
|---|---|---|
| **Revisado por** | María Rodera | 2025/08/04 |
| **Nombre fichero** |  |  |
| **************Nivel de Confidencialidad****** |  |  |
| **Distribución** | Restringida | Restringida |

**Control de cambios:**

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

Establecer una aproximación básica inicial a los requisitos funcionales para permitir al usuario realizar operaciones sobre “Lecrim” en el sistema SIGMA 3.0.

## Ámbito

Este documento se establece una aproximación inicial que, una vez aprobado su contenido, será ampliada en posteriores análisis más detallados.

## Asunciones

Este análisis establece una base sobre la que trabajar en el análisis más pormenorizado y en detalle de las operaciones y la gestión de las peticiones de “Lecrim” en el sistema SIGMA 3.0.

# Requisitos funcionales

Se detallan los datos e información que se van a requerir para la gestión de los distintos tipos de peticiones de Lecrim (LEC):

* Creación y edición de LEC
* Alta, edición, rechazo y confirmación de peticiones de LEC.
## RF1. Creación Solicitud: Datos de la petición Lecrim.

A continuación, se detallan los datos requeridos para la creación de una LEC:

Estos datos se dividen en distintos bloques:

* Bloque de Datos del solicitante:
1. Teléfono de contacto: Precargado por defecto con el teléfono del usuario, campo editable, de obligatoria cumplimentación bajo la siguiente validación del formato.
1. Formato: Longitud entre 5 y 15 números
1. Email de contacto: Precargado por defecto con el email del usuario, campo editable, de obligatoria cumplimentación bajo la siguiente validación del formato.
1. Formato: usuario@dominio.com/.es
* Bloque de Datos del Oficio Policial:
1. Provincia: Selección del Juzgado de la provincia de obligatoria cumplimentación, precargado con el valor “LECRIM”, campo editable.
1. Ciudad: Selección del Juzgado de la Ciudad de obligatoria cumplimentación, precargado con el valor “LECRIM”, campo editable.
1. Juzgado: Selección del Juzgado de obligatoria cumplimentación, precargado con el valor “LECRIM”, campo editable.
1. Tipo de procedimiento: Selección del procedimiento, de obligatoria cumplimentación, precargado con el valor “LECRIM”, campo editable.
1. Número de procedimiento: Número de procedimiento de obligatoria cumplimentación bajo la siguiente validación del formato.
1. Formato: N/AAAA
1. Longitud: de entre 6 y 16 caracteres
1. N: tiene que ver un valor numérico y no puede contener 0 a la izquierda
1. AAAA: deber ser un año entre el año actual y los 17 años previos
1. Grupo (solo visible CNP): Selector del grupo, por defecto, se selecciona el del usuario que está creando la petición, pero se puede modificar. En GC, aunque no sea visible, viene cargado por defecto el grupo al que pertenece el usuario.
1. Sistema de Monitorización: Selección del sistema de monitorización, de obligatoria cumplimentación.
1. Fecha del Oficio: Fecha del mandamiento, de obligatoria cumplimentación.
1. NIV: Campo referente a la investigación.
* Bloque de Datos de la petición:
1. Prioridad de la Petición: Selección de la prioridad de la petición, de obligatoria cumplimentación, viene precargado por defecto con el valor “Normal”.
1. Identificador de la Petición Anterior Relacionada (Opcional): Identificador de la petición, campo opcional.
1. Servicio: Selector del tipo de servicio, de obligatoria cumplimentación, desglosado los tipos más adelante. Precargado con el valor “Telefonía”, campo editable.
1. Dato aportado: Selector del tipo de dato aportado, de obligatoria cumplimentación, desglosado los tipos más adelante. precargado con el valor “Teléfono Móvil”, campo editable.
A continuación, se detallan los datos requeridos para la creación de peticiones de Lecrim desglosados por Servicio y Tipo de Dato Aportado (en adelante TDA).

#### Servicio de Telefonía

Se detallan los datos necesarios para la creación de peticiones de Lecrim para el servicio de Telefonía por TDA:

* Teléfono Fijo
* Código de País: Seleccionar un país del selector de obligatoria cumplimentación.
* N. º de Teléfono: Longitud entre 5 y 15 números de obligatoria cumplimentación.
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* Teléfono Móvil
* Código de País: Seleccionar un país del selector de obligatoria cumplimentación
* N. º de Teléfono Móvil: Longitud entre 5 y 15 números de obligatoria cumplimentación.
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* IMSI
* IMSI: Sólo caracteres numéricos. Longitud entre 15 y 17 dígitos de obligatoria cumplimentación.
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* IMEI
* IMEI: Sólo caracteres numéricos. Longitud entre 14 y 17 dígitos de obligatoria cumplimentación.
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* ICC
* ICC: Sólo caracteres numéricos. Longitud entre 14 y 19 dígitos de obligatoria cumplimentación.
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* DNI
* Código de País: Seleccionar un país del selector de obligatoria cumplimentación.
* DNI: obligatoria cumplimentación bajo la siguiente validación del formato.
* Formato: 8 dígitos, 1 carácter de control (letra).
* Longitud: de entre 9 caracteres.
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* Pasaporte
* Código de País: Seleccionar un país del selector de obligatoria cumplimentación.
* Número de Pasaporte:  obligatoria cumplimentación bajo la siguiente validación del formato.
* Longitud: Entre 6 y 9 caracteres.
* Formato: Puede contener números y letras.
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* NIE
* Código de País: Seleccionar un país del selector de obligatoria cumplimentación.
* NIE: obligatoria cumplimentación bajo la siguiente validación del formato.
* Longitud: 9 caracteres.
* Formato: Letra inicial + 7 dígitos + letra final de control.
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
#### Servicio de Email

Se detallan los datos necesarios para la creación de peticiones de Lecrim para el servicio de Email por TDA:

* DNI
* Código de país: Seleccionar un país del selector de obligatoria cumplimentación.
* DNI: obligatoria cumplimentación bajo la siguiente validación del formato.
* Formato: 8 dígitos, 1 carácter de control (letra).
* Longitud: de entre 9 caracteres.
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* Pasaporte
* Código de país: Seleccionar un país del selector de obligatoria cumplimentación.
* Número de pasaporte: Obligatoria cumplimentación bajo la siguiente validación del formato.
* Longitud: Entre 6 y 9 caracteres.
* Formato: Puede contener números y letras.
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* NIE
* Código de País: Seleccionar un país del selector de obligatoria cumplimentación.
* NIE: Obligatoria cumplimentación bajo la siguiente validación del formato.
* Longitud: 9 caracteres.
* Formato: Letra inicial + 7 dígitos + letra final de control.
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* Email
* Email: obligatoria cumplimentación bajo la siguiente validación del formato.
* usuario+@+dominio+.com.
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
#### Servicio de Consulta No Estructurada

Se detallan los datos necesarios para la creación de peticiones de Lecrim para el servicio de Consulta No Estructurada:

* Texto no estructurado
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* Bloque de Selección de operadora:
1. Filtrado Nombre Operadora: Campo opcional que filtra por la operadora
1. Tipo de operadora: Precargado por defecto con el valor “Operadoras principales”, campo editable, de obligatoria cumplimentación.
1. Selección de Operadora: Tabla en la cual se añadirán las operadoras.
* Bloque de Peticiones del catálogo:
En ella visualizaremos las peticiones del Catalogo disponibles seleccionables.

* Bloque de Peticiones a crear:
En ella visualizaremos las peticiones del Catalogo añadidas para crearlas.

GC

![image](Lecrim_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId16.png)

CNP

![image](Lecrim_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId17.png)

# Acciones para la gestión de peticiones de Lecrim

A continuación, se detallan las distintas acciones que se pueden realizar para la gestión de peticiones de LEC.

## Acciones en los listados de Lecrim.

A continuación, se detallan las acciones sobre peticiones de Lecrim que se puede realizar desde los distintos listados de peticiones de Lecrim.

### Cancelación de Petición

Esta funcionalidad permite solicitar la cancelación de una petición, solo activo para el rol administrador, está activa únicamente cuando:

* El Estado de Monitorización se encuentra en el estado “Enviado CSP”.
* El Estado es "Activo".
![image](Lecrim_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId18.png)

### Solicitud de estado de Petición

Esta funcionalidad permite solicitar el estado en el que se encuentra una petición, solo para rol administrador, está activa únicamente cuando:

* el Estado de Monitorización se encuentra en el estado “Enviado CSP”.
* el Estado es "Activo".
![image](Lecrim_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId19.png)

### Descargar ficheros adjuntos

Esta funcionalidad sirve para descargar ficheros adjuntos asociados a la petición. NO está disponible cuando el **Estado **de la petición es:

* Borrador
* 
* Enviado CSP
![image](Lecrim_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId21.png)

* Activo
![image](Lecrim_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId22.png)

### Visualizar Histórico

Esta funcionalidad sirve para visualizar el histórico del clico de vida de una petición, desde su creación hasta el estado actual en el que se encuentre.

![image](Lecrim_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId23.png)

El acceso al histórico siempre está disponible en todos los estados de la solicitud.  Se visualizará una modal con los cambios de estado.

![image](Lecrim_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId24.png)

### Eliminar petición

Esta funcionalidad permite eliminar peticiones, solo para el rol administrador, está activa únicamente cuando el ***Estado de Monitorización****** ***de la petición presenta alguno de los siguientes:

* Visto Administrador, Enviado al Administrador y Rechazado
El rol que tenga asociado el usuario debe tener permisos para realizar esta acción.

![image](Lecrim_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId25.png)

### Ver incidencias

Esta funcionalidad sirve para ver las incidencias asociadas a la petición. Sólo se habilitará para una petición con incidencias y para un usuario con los permisos adecuados.

![image](Lecrim_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId26.png)

Al hacer clic sobre este botón, aparecerá una ventana con el listado de incidencias.

![image](Lecrim_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId27.png)

### Descargar todos los archivos

Esta funcionalidad sirve para descargar todos los archivos relacionados con una petición, solo disponible para rol administrador, está activa únicamente cuando el ***Estado de Monitorización*** es “__*Enviado al CSP*__*”*.

![image](Lecrim_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId28.png)

## Acciones incluidas en el formulario de Lecrim.

### Nueva Incidencia

Esta funcionalidad crear nuevas incidencias asociadas las peticiones Lecrim.

![image](Lecrim_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId29.png)

Será visible mientras el estado de la petición Lecrim NO sea uno de los siguientes;

1. Estado Monitorización: “Visto por el administrador”, “Enviado al administrador”. y “Rechazado”
También se aplica a todas las solicitudes que están dentro del listado

1. Lecrim – Tramitadas y Activas
Al clicar en el botón se nos abrirá el formulario para la creación de la Incidencia.

### Confirmar Petición

Esta funcionalidad sirve para confirmar la petición, solo activo para rol de administrador, se activa en los casos que se encuentren en los siguientes estados:

1. Estado Monitorización: “Visto por el administrador” y “Enviado al administrador”.
![image](Lecrim_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId30.png)

### Rechazar Petición

Esta funcionalidad sirve para rechazar la petición, solo activo para rol de administrador, se activa en los casos que se encuentren en los siguientes estados:

1. Estado Monitorización: “Visto por el administrador” y “Enviado al administrador”.
![image](Lecrim_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId31.png)

### Ver Incidencias

Esta funcionalidad se activa siempre que la petición tenga creada cualquier incidencia durante su gestión.

![image](Lecrim_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId32.png)

En el aparecerá un listado con las incidencias creadas.

![image](Lecrim_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId33.png)

### Editar Petición

No permite modificar los datos de la solicitud relativos al **Datos del Oficio Policial**.

La acción se habilita cuando la petición Lecrim este con Estado:

* Enviado al Administrador, Visto Administrador, Rechazado
![image](Lecrim_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId34.png)

Permite modificar los siguientes **datos de la petición** respetando las reglas de validación anteriormente descritas:

1. Identificador de la Petición Anterior Relacionada
1. Código de país
1. Dato aportado que esté solucionado.
1. Datos del solicitante
Permite añadir información extra como **“Comentarios a la Operadora”**, **“Comentarios al Administrador”** e incluir cualquier **“Archivo Adjunto”**

![image](Lecrim_AnalisisFuncional_SIGMA_3.0_v1.4_images/image_rId35.png)

También se aplica a todas las solicitudes que están dentro del listado

1. Lecrim – Pendientes y Rechazadas
# Acrónimos y referencias

## Tabla de acrónimos

| Acrónimo | Descripción |
|---|---|
| LEC | Lecrim |
| OF | Oficios |

# Aprobación

Sign-off de cliente.

| Cliente | Aprobador | Fecha | Firma |
|---|---|---|---|
| CNP |  |  |  |
| GC |  |  |  |

