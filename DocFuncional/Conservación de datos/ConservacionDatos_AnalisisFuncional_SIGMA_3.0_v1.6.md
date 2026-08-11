|  |  |  |  |
|---|---|---|---|
|  |  |  |  |
| Análisis Funcional Conservación de Datos SIGMA 3.0 | Análisis Funcional Conservación de Datos SIGMA 3.0 | Análisis Funcional Conservación de Datos SIGMA 3.0 | Análisis Funcional Conservación de Datos SIGMA 3.0 |
|  |  |  |  |
| **Versión:** | 1.6 |  |  |
| **Fecha:** | 2025/08/04 |  |  |
|  |  |  |  |

**Control del Documento**

**Control de distribución:****	**

| Autor | Eduardo De Mingo Blasco | 2025/06/12 |
|---|---|---|
| **Revisado por** | María Rodera Moreno | 2025/08/04 |
| **Nombre fichero** | ConservacionDatos_AnalisisFuncional_SIGMA_3.0_v1.6.Docx | ConservacionDatos_AnalisisFuncional_SIGMA_3.0_v1.6.Docx |
| **********************Nivel de Confidencialidad****** |  |  |
| **Distribución** | Restringida | Restringida |

**Control de cambios:**

| Versión | Fecha actualización | Modificaciones en esta versión |
|---|---|---|
| 1.0 | 2025/06/12 | Versión inicial |
| 1.1 | 2025/06/16 | Revisado por Alberto Briones Saez |
| 1.2 | 2025/06/23 | Revisado por María Rodera Moreno |
| 1.3 | 2025/07/02 | Revisado por María Rodera Moreno |
| 1.4 | 2025/07/09 | Revisado por María Rodera Moreno |
| 1.5 | 2025/07/23 | Revisado por María Rodera Moreno |
| 1.6 | 2025/08/04 | Revisado por María Rodera Moreno |

**Contenido**

# INTRODUCCIÓN

## Objetivos

Establecer una aproximación básica inicial a los requisitos funcionales para permitir al usuario realizar operaciones sobre “Mandamientos Judiciales” y la gestión de las peticiones de “Conservación de Datos” en el sistema SIGMA 3.0.

## Ámbito

Este documento se establece una aproximación inicial que, una vez aprobado su contenido, será ampliada en posteriores análisis más detallados.

## Asunciones

Este análisis establece una base sobre la que trabajar en el análisis más pormenorizado y en detalle de las operaciones sobre “Mandamientos Judiciales” y la gestión de las peticiones de “Conservación de Datos” en el sistema SIGMA 3.0.

# Requisitos funcionales

Se detallan los datos e información que se van a requerir para la gestión de los distintos tipos de peticiones de Conservación de Datos (CD) sobre un Mandamiento Judicial (MJ):

* Creación y edición de MJ
* Alta, edición, rechazo y confirmación de peticiones de CD.
## RF1.  Creación Solicitud: Datos del Mandamiento Judicial.

A continuación, se detallan los datos requeridos para la creación de un MJ:

1. Provincia: Selección del Juzgado de la provincia de obligatoria cumplimentación.
1. Localidad del juzgado: Selección del Juzgado de la Localidad de obligatoria cumplimentación.
1. Juzgado: Selección del Juzgado de obligatoria cumplimentación.
1. Tipo de procedimiento: Selección del procedimiento, de obligatoria cumplimentación.
1. Número de procedimiento:  Numero de procedimiento de obligatoria cumplimentación bajo la siguiente validación del formato.
1. Formato: N/AAAA
1. Longitud: de entre 6 y 16 caracteres
1. N: tiene que ver un valor numérico y no puede contener 0 a la izquierda
1. AAAA: deber ser un año entre el año actual y los 17 años previos.
1. Operadora: Selección de la operadora, de obligatoria cumplimentación.
1. Código de Grupo (solo visible CNP): Selector del grupo, por defecto, se selecciona el del usuario que está creando la petición, pero se puede modificar. En GC, aunque no sea visible, viene cargado por defecto el grupo al que pertenece el usuario.
1. Fecha del mandamiento judicial: Fecha del mandamiento, de obligatoria cumplimentación.
1. Nº de Referencia Interna (solo en CNP):  obligatoria cumplimentación, mínimo longitud de un carácter.
1. Sistema de Monitorización: Selección del sistema de monitorización, de obligatoria cumplimentación.
1. Archivo del mandamiento judicial: Fichero obligatorio y con formato PDF
GC

![image](ConservacionDatos_AnalisisFuncional_SIGMA_3.0_v1.6_images/image_rId16.png)

CNP

![image](ConservacionDatos_AnalisisFuncional_SIGMA_3.0_v1.6_images/image_rId17.png)

## RF2. Datos peticiones Conservación de Datos por Tipo de Dato Aportado

A continuación, se detallan los datos requeridos para la creación de una petición:

1. NIV (solo en CNP):  obligatoria cumplimentación bajo la siguiente validación del formato.
1. Longitud: 10 caracteres
1. El primer carácter es una letra
1. El segundo carácter puede ser una letra o “/”
1. Los siguientes caracteres son numéricos
1. El siguiente carácter es siempre “/”
1. Los dos últimos caracteres son dígitos y corresponden al año en curso.
1. Prioridad de la Petición: Selección de la prioridad de la petición, de obligatoria cumplimentación, viene precargado por defecto con el valor “Normal”.
1. Identificador de la Petición Anterior Relacionada (Opcional):
1. Servicio: Selector del tipo de servicio, de obligatoria cumplimentación, desglosado los tipos más adelante.
1. Dato aportado: Selector del tipo de dato aportado, de obligatoria cumplimentación, desglosado los tipos más adelante.
A continuación, se detallan los datos requeridos para la creación de peticiones de CD desglosados por Servicio y Tipo de Dato Aportado (en adelante TDA).

### Servicio de Telefonía

* *Se detallan los datos necesarios para la creación de peticiones de CD para el servicio de Telefonía por TDA:

* Teléfono Fijo
* Código de País: Seleccionar un país del selector de obligatoria cumplimentación.
* N.º de Teléfono:  Longitud entre 5 y 15 números de obligatoria cumplimentación.
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* Teléfono Móvil
* Código de País: Seleccionar un país del selector de obligatoria cumplimentación
* N.º de Teléfono Móvil: Longitud entre 5 y 15 números de obligatoria cumplimentación.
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
* Longitud: de entre 9 caracteres.
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* CIF
* Código de País: Seleccionar un país del selector de obligatoria cumplimentación.
* CIF:  obligatoria cumplimentación bajo la siguiente validación del formato.
* Longitud: de entre 9 caracteres.
* N: tiene que ver un valor numérico y no puede contener 0 a la izquierda.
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
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* Domicilio de Instalación
* Calle: Campo de obligada cumplimentación.
* N.º Edificio: Campo opcional
* N.º de Piso: Campo opcional
* Nombre de Edificio: Campo opcional
* N.º apartado de correos: Campo opcional
* Código Postal: Campo opcional
* Código de País: Seleccionar un país del selector de obligatoria cumplimentación.
1. Provincia: Selección una provincia del selector de obligatoria cumplimentación.
1. Localidad: Selección una localidad del selector de obligatoria cumplimentación.
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* Domicilio de Facturación
* Calle: Campo de obligada cumplimentación.
* N.º Edificio: Campo opcional
* N.º de Piso: Campo opcional
* Nombre de Edificio: Campo opcional
* N.º apartado de correos: Campo opcional
* Código Postal: Campo opcional
* Código de País: Seleccionar un país del selector de obligatoria cumplimentación.
1. Provincia: Selección una provincia del selector de obligatoria cumplimentación.
1. Localidad: Selección una localidad del selector de obligatoria cumplimentación.
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* Identificador de Celda
* Identificador de Celda: obligatoria cumplimentación bajo la siguiente validación del formato.
* Formato 2G/3G: 000;00;12345;12345
* Formato 4G: 000;00;1234567;890
* Formato 5G:000;00;1234567;89012
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* Coordenadas
* Latitud: obligatoria cumplimentación bajo la siguiente validación del formato.
* Longitud de 10 con el formato GGLMMSS,CC.
* G= Grados
* L= punto cardinal (N o S)
* M= minutos
* S= segundos
* C= centésimas de segundo
* Longitud: obligatoria cumplimentación bajo la siguiente validación del formato.
* Longitud de 11 con el formato GGGLMMSS,CC.
* G= Grados
* L= punto cardinal (W o E)
* M= minutos
* S= segundos
* C= centésimas de segundo
* Rumbo Azimut: Campo opcional.
* MapDatum: Selector de obligatorio cumplimiento.
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* Número de Serie
* Tipo número de serie: Campo selector de obligatorio cumplimiento.
* Número de serie: Campo de obligatorio cumplimiento.
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* Tarjeta de crédito
* N.º de Tarjeta de Crédito: Campo numérico de longitud mínima de 13 caracteres, campo de obligada cumplimentación
* Importe: Campo numérico de obligada cumplimentación.
* Fecha y hora de pago: la fecha y hora de pago son de obligatoria cumplimentación.
* Cuenta Bancaria
* N.º de Cuenta bancaria: Campo numérico de longitud mínima de 20 caracteres, campo de obligada cumplimentación
* Importe: Campo numérico de obligada cumplimentación.
* Fecha y hora de pago: la fecha y hora de pago son de obligatoria cumplimentación.
* Texto no estructurado
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
### Servicio de Acceso a Internet

Se detallan los datos necesarios para la creación de peticiones de CD para el servicio de Acceso a Internet por TDA:

* Teléfono fijo
* Código de País: Seleccionar un país del selector de obligatoria cumplimentación.
* N.º de Teléfono: Longitud entre 5 y 15 números de obligatoria cumplimentación
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* 
* Teléfono móvil
* Código de País: Seleccionar un país del selector de obligatoria cumplimentación.
* N.º de Teléfono Móvil: Longitud entre 5 y 15 números de obligatoria cumplimentación.
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* IMEI
* IMEI: Sólo caracteres numéricos. Longitud entre 14 y 17 dígitos de obligatoria cumplimentación.
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* DNI
* Código de país: Seleccionar un país del selector de obligatoria cumplimentación.
* DNI obligatoria cumplimentación bajo la siguiente validación del formato.
* Longitud: de entre 9 caracteres.
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* Pasaporte
* Código de país: Seleccionar un país del selector de obligatoria cumplimentación.
* Número de pasaporte: obligatoria cumplimentación bajo la siguiente validación del formato.
* Longitud: Entre 6 y 9 caracteres.
* Formato: Puede contener números y letras.
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* NIE
* Código de País: Seleccionar un país del selector de obligatoria cumplimentación.
* NIE: obligatoria cumplimentación bajo la siguiente validación del formato.
* Longitud: 9 caracteres.
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* IP
* Dirección IP: obligatoria cumplimentación bajo la siguiente validación del formato.
* Texto de Longitud: Entre 7 y 45 caracteres.
* IPv4: 127.0.0.1
* IPv6: 1111:2222:3333:4444:5555:6666:7777:8888
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* IP + Puerto
* Dirección IP: obligatoria cumplimentación bajo la siguiente validación del formato.
* Texto de Longitud: Entre 7 y 45 caracteres.
* IPv4: 127.0.0.1
* IPv6: 1111:2222:3333:4444:5555:6666:7777:8888
* Puerto: obligatoria cumplimentación, solo numérico, longitud mínima de 1.
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
### Servicio de Email

Se detallan los datos necesarios para la creación de peticiones de CD para el servicio de Email por TDA:

* Teléfono fijo
* Código de País: Seleccionar un país del selector de obligatoria cumplimentación.
* N.º de Teléfono: Longitud entre 5 y 15 números de obligatoria cumplimentación
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* Teléfono móvil
* Código de País: Seleccionar un país del selector de obligatoria cumplimentación.
* N.º de Teléfono Móvil: Longitud entre 5 y 15 números de obligatoria cumplimentación.
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* DNI
* Código de país: Seleccionar un país del selector de obligatoria cumplimentación.
* DNI: obligatoria cumplimentación bajo la siguiente validación del formato.
* Longitud: de entre 9 caracteres.
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* Pasaporte
* Código de país: Seleccionar un país del selector de obligatoria cumplimentación.
* Número de pasaporte: obligatoria cumplimentación bajo la siguiente validación del formato.
* Longitud: Entre 6 y 9 caracteres.
* Formato: Puede contener números y letras.
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* NIE
* Código de País: Seleccionar un país del selector de obligatoria cumplimentación.
* NIE: obligatoria cumplimentación bajo la siguiente validación del formato.
* Longitud: 9 caracteres.
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* Email
* Email: obligatoria cumplimentación bajo la siguiente validación del formato.
* usuario+@+dominio+.com.
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
### Servicio de Consulta No Estructurada

Se detallan los datos necesarios para la creación de peticiones de CD para el servicio de Consulta No Estructurada:

* Texto no estructurado
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* Fichero adjunto a la petición de CD
# Acciones para la gestión de peticiones de Conservación de datos

A continuación, se detallan las distintas acciones que se pueden realizar para la gestión de peticiones de CD.

## Acciones en los listados de Conservación de Datos.

A continuación, se detallan las acciones sobre peticiones de CD que se puede realizar desde los distintos listados de peticiones de CD.

### Cancelación de Petición

Esta funcionalidad permite solicitar la cancelación de una petición, solo disponible para el rol Administrador, está activa únicamente cuando:

* el Estado de Monitorización se encuentra en el estado “Enviado CSP”
* el Estado es "Activo"
![image](ConservacionDatos_AnalisisFuncional_SIGMA_3.0_v1.6_images/image_rId18.png)

### Solicitud de estado de Petición

Esta funcionalidad permite solicitar el estado en el que se encuentra una petición, solo disponible para el rol Administrador, está activa únicamente cuando:

* el Estado de Monitorización se encuentra en el estado “Enviado CSP”
* el Estado es "Activo"
![image](ConservacionDatos_AnalisisFuncional_SIGMA_3.0_v1.6_images/image_rId19.png)

### Eliminar petición

Esta funcionalidad permite eliminar peticiones, solo disponible para el rol Administrador, está activa únicamente cuando el ***Estado de Monitorización*** de la petición presenta alguno de los siguientes:

* Visto Administrador, Enviado al Administrador y Rechazado
![image](ConservacionDatos_AnalisisFuncional_SIGMA_3.0_v1.6_images/image_rId20.png)

### Descargar ficheros adjuntos

Esta funcionalidad sirve para descargar ficheros adjuntos asociados a la petición. NO está disponible cuando el **Estado **de la petición es:

* Borrador
* 
* Enviado CSP
![image](ConservacionDatos_AnalisisFuncional_SIGMA_3.0_v1.6_images/image_rId22.png)

* Activo
* 
* 
### Descargar ficheros Excel

Esta funcionalidad sirve para descargar ficheros adjuntos asociados a la petición. NO está disponible cuando el **Estado **de la petición es:

* Borrador
* 
* Enviado CSP
* 
* Activo
![image](ConservacionDatos_AnalisisFuncional_SIGMA_3.0_v1.6_images/image_rId26.png)

### Visualizar Histórico

Esta funcionalidad sirve para visualizar el histórico del clico de vida de una petición, desde su creación hasta el estado actual en el que se encuentre.

![image](ConservacionDatos_AnalisisFuncional_SIGMA_3.0_v1.6_images/image_rId27.png)

El acceso al histórico siempre está disponible en todos los estados de la solicitud.

![image](ConservacionDatos_AnalisisFuncional_SIGMA_3.0_v1.6_images/image_rId28.png)

### Ver incidencias

Esta funcionalidad sirve para ver las incidencias asociadas a la petición. Sólo se habilitará para una petición con incidencias y para un usuario con los permisos adecuados.

![image](ConservacionDatos_AnalisisFuncional_SIGMA_3.0_v1.6_images/image_rId29.png)

Al hacer clic sobre este botón, aparecerá una ventana con el listado de incidencias.

![image](ConservacionDatos_AnalisisFuncional_SIGMA_3.0_v1.6_images/image_rId30.png)

### Exportar a SILC

Esta funcionalidad sirve para exportar peticiones a SILC, solo disponible para el rol Administrador, está activa únicamente cuando:

* Estado de Monitorización es “Enviado al CSP” y el Estado es “Cerrado”
* Cuando la LEA que pertenece el grupo investigador tenga asociado como centro de monitorización SILC
* Solo tipos de peticiones correspondientes a localizaciones
Se adjunta un Listado de Tipos de Petición de Catalogo que se pueden exportar a SILC:

### Descargar todos los archivos

Esta funcionalidad sirve para descargar todos los archivos relacionados con una petición está activa, solo para el rol administrador, únicamente cuando el ***Estado de Monitorización*** es “__*Enviado al *____*CSP*__*”*.

![image](ConservacionDatos_AnalisisFuncional_SIGMA_3.0_v1.6_images/image_rId33.png)

## Acciones incluidas en el formulario de Conservación de Datos.

### Nueva Incidencia

Esta funcionalidad crear nuevas incidencias asociadas las peticiones CD.

![image](ConservacionDatos_AnalisisFuncional_SIGMA_3.0_v1.6_images/image_rId34.png)

Será visible mientras el estado de la petición CD NO sea uno de los siguientes;

1. Estado Monitorización: “Visto por el administrador”, “Enviado al administrador” y “Rechazado”
También se aplica a todas las solicitudes que están dentro del listado

1. CD – Tramitadas y Activas
Al clicar en el botón se nos abrirá el formulario para la creación de la Incidencia.

### Confirmar Petición

Esta funcionalidad sirve para confirmar la petición, solo para el rol Administrador, se activa en los casos que se encuentren en los siguientes estados:

1. Estado Monitorización: “Visto por el administrador” y “Enviado al administrador”.
![image](ConservacionDatos_AnalisisFuncional_SIGMA_3.0_v1.6_images/image_rId35.png)

### Rechazar Petición

Esta funcionalidad sirve para rechazar la petición, solo para el rol Administrador, se activa en los casos que se encuentren en los siguientes estados:

1. Estado Monitorización: “Visto por el administrador” y “Enviado al administrador”.
![image](ConservacionDatos_AnalisisFuncional_SIGMA_3.0_v1.6_images/image_rId36.png)

### Ver Incidencias

Esta funcionalidad se activa siempre que la petición tenga creada cualquier incidencia durante su gestión.

![image](ConservacionDatos_AnalisisFuncional_SIGMA_3.0_v1.6_images/image_rId37.png)

En el aparecerá un listado con las incidencias creadas.

![image](ConservacionDatos_AnalisisFuncional_SIGMA_3.0_v1.6_images/image_rId38.png)

### Editar Petición

No permite modificar los datos de la solicitud relativos al **Mandamiento Judicial**.

La acción se habilita cuando la petición CD este con Estado:

* Enviado al Administrador, Visto Administrador y Rechazado
![image](ConservacionDatos_AnalisisFuncional_SIGMA_3.0_v1.6_images/image_rId39.png)

Permite modificar los siguientes **datos de la petición** respetando las reglas de validación anteriormente descritas:

1. La Prioridad de la petición
1. Identificador de la Petición Anterior Relacionada
1. El Servicio
1. El Tipo de Dato Aportado
1. La Petición del catálogo
1. Los datos relativos al TDA de la petición
Permite añadir información extra como **“Comentarios a la Operadora”**, **“Comentarios al Administrador”** e incluir cualquier **“Archivo Adjunto”**

![image](ConservacionDatos_AnalisisFuncional_SIGMA_3.0_v1.6_images/image_rId40.png)

También se aplica a todas las solicitudes que están dentro del listado

1. CD – Pendientes y Rechazadas
# Acrónimos y referencias

## Tabla de acrónimos

| Acrónimo | Descripción |
|---|---|
| MJ | Mandamiento Judicial |
| CD | Conservación de Datos |
| TDA | Tipo de Dato Aportado |

# Aprobación

Sign-off de cliente.

| Cliente | Aprobador | Fecha | Firma |
|---|---|---|---|
| CNP |  |  |  |
| GC |  |  |  |

