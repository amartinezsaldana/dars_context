|  |  |  |  |
|---|---|---|---|
|  |  |  |  |
| Análisis funcional Nuevas funcionalidades SIGMA 3.X | Análisis funcional Nuevas funcionalidades SIGMA 3.X | Análisis funcional Nuevas funcionalidades SIGMA 3.X | Análisis funcional Nuevas funcionalidades SIGMA 3.X |
|  |  |  |  |
| **Versión:** | 1.0 |  |  |
| **Fecha:** | 2025/07/21 |  |  |
|  |  |  |  |

**Control del Documento**

**Control de distribución:****	**

| Autor | María Rodera | 2025/07/17 |
|---|---|---|
| **Revisado por** | Revisor/es |  |
| **Nombre fichero** | NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.X_v1.0.Docx | NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.X_v1.0.Docx |
| **********************Nivel de Confidencialidad****** |  |  |
| **Distribución** | Restringida | Restringida |

**Control de**** cambios****:**

| Versión | Fecha actualización | Modificaciones en esta versión |
|---|---|---|
| 1.0 | 2025/07/21 | Versión inicial |
| 1.1 | 2025/07/21 | Revisado por María Rodera |

**Contenido**

# INTRODUCCIÓN

## Objetivos

El objetivo del presente documento es definir las funcionalidades que se abordaran en una versión posterior a SIGMA 3.0.

## Ámbito

El ámbito de este documento tiene como objetivo reflejar las nuevas funcionalidades aún por definir, solicitadas por el cliente durante las distintas reuniones mantenidas y distintos flujos de estado en una versión posterior a SIGMA 3.0.

# Requisitos

En este apartado se presentan las nuevas funcionalidades identificadas de los módulos existentes durante la revisión de SIGMA 3.0, las cuales se encuentran pendientes de definición funcional y de estimación de esfuerzo. La planificación de su incorporación en futuras versiones de SIGMA quedará sujeta a la priorización que defina el cliente.

## Generales a todos los módulos

### RF1. Bloque Datos de Solicitante en todos los formularios.

Se solicita añadir el bloque de “Datos de Solicitante” a todos los formularios, pendiente de definir el frontal de la aplicación.

Evidencia:

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.2_images/image_rId12.png)

### RF2.Aviso al entrar en la aplicación.

Se solicita añadir un aviso informativo con todo lo que tenga pendiente el usuario nada mas acceder a la aplicación, pendiente de definir prioridad y el frontal de la aplicación.

### RF3.Liberar sesiones de peticiones

Se solicita añadir nueva funcionalidad para los administradores, por el cual se puedan liberar las sesiones de peticiones que estén en estado Editando, a través de un proceso por el cual se puedan liberar esa petición, y que en el caso de que el operador la este editando, visualice un mensaje de que no puede editar esta petición.

### RF4. Listados – Campo NIV

Se solicita que en todos los listados de los módulos aparezca una columna nueva con el NIV.

## Conservación de Datos

### RF1. Formulario - Datos de la Petición – Tipo Dato Aportado - Cambio literal “CIF” por “NIF”.

Se solicita cambiar el literal de CIF por NIF, pendiente de definir el frontal de la aplicación.

Evidencia:

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.2_images/image_rId13.png)

### RF2. Formulario - Datos de la Petición – Tipo Dato Aportado—Cambio visual “Identificador de Celda”

Se solicita partir el campo visual dependiendo del formato con la separación los “;” de la validación actual, pendiente de definir el frontal de la aplicación.

Evidencia:

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.2_images/image_rId14.png)

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.2_images/image_rId15.png)

### RF3. Formulario - Datos de la Petición – Tipo Dato Aportado— Cambio visual “Coordenadas”

Se solicita partir el campo visual dependiendo del formato con la separación los “;” de la validación actual, pendiente de definir el frontal de la aplicación.

Evidencia:

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.2_images/image_rId16.png)

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.2_images/image_rId17.png)

### RF4. Listados - Unificar Botones de “Descargar ficheros adjuntos” y “Descargar ficheros Excel”

Se solicita unificar las funcionalidades de ambos botones en uno solo, pendiente de definir el frontal de la aplicación.

Evidencia:

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.2_images/image_rId18.png)

### RF5. Listados - Exportar a SILC

Se solicita que cuando se mande información a SILC se reciba una confirmación por su parte, pendiente de definir qué tipo de confirmación/respuesta, pendiente de definir en que versión de SIGMA según prioridad establecida.

Evidencia:

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.2_images/image_rId19.png)

### RF6. Listado - Exportar a RX

Se solicita crear una nueva funcionalidad que sea exportar a RX, pendiente de definir en una reunión posterior, pendiente de definir en que versión de SIGMA según prioridad establecida.

### RF7. Listado - Cambiar nomenclatura de los estados.

Se solicita modificar la nomenclatura de los estados para que sea más intuitivo. Pendiente de que se definan por parte de los cuerpos, pendiente de definir en que versión de SIGMA según prioridad establecida.

### RF8.Formulario – Datos de la petición – Identificador petición anterior relacionada

Se solicita una validación para el campo Identificador de la petición anterior relacionada para el rol operador, que no pueda introducir un identificador relacional de Salvaguardas, el rol administrador si podría añadirlo.

### RF9. Listado- Funcionalidad desestimar.

Solo para rol operador, permite que las peticiones rechazadas por un administrador, si el operador en vez de editarlas, quiere eliminarla, marcara la nueva funcionalidad que establecerá el estado de esa petición a desestimada.

## Mandamientos Judiciales

### RF1. Listados - Añadir INT a un MJ cesado

Se solicita una nueva funcionalidad para poder añadir una INT a un MJ ya cesado. Pendiente de definir en una reunión posterior y en que versión de SIGMA según prioridad establecida.

### RF2. Listados – Nueva columna consulta estructurada

Se solicita una nueva columna para las consultas estructuradas para saber si tiene peticiones “R9Z01”.

### RF3. Cambiar el icono de Añadir CD

Se solicita cambiar el icono de añadir CD, aparece RD en vez de CD.

## Prealtas

### RF1. Formulario - Datos de la Petición – Tipo Dato Aportado—Cambio literal “CIF” por “NIF”.

Se solicita cambiar el literal de CIF por NIF, pendiente de definir el frontal de la aplicación.

Evidencia:

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.2_images/image_rId13.png)

### RF2. Formulario - Datos de la Petición – Tipo Dato Aportado—Cambio visual “Identificador de Celda”

Se solicita partir el campo visual dependiendo del formato con la separación los “;” de la validación actual, pendiente de definir el frontal de la aplicación.

Evidencia:

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.2_images/image_rId14.png)

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.2_images/image_rId15.png)

### RF3. Formulario - Datos de la Petición – Tipo Dato Aportado— Cambio visual “Coordenadas”

Se solicita partir el campo visual dependiendo del formato con la separación los “;” de la validación actual, pendiente de definir el frontal de la aplicación.

Evidencia:

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.2_images/image_rId16.png)

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.2_images/image_rId17.png)

### RF4. Listados – Carga Masiva - Opciones”

Se solicita que para la carga masiva de prealtas solo aparezcan en la ventana modal las opciones seleccionables no todas, pendiente de definir el frontal de la aplicación.

Evidencia: 
![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.2_images/image_rId20.png)

### RF5. Listados – Carga Masiva – Nuevas opciones en Servicio Telefonía”

Se solicita que para la carga masiva de prealtas en el servicio de Telefonía se añadan el tipo aportado “IMSI” e “ICC”. Pendiente de definir en que versión de SIGMA según prioridad establecida.

### RF6. Listados – Carga Masiva – Formato plantilla”

Se solicita que la funcionalidad de cargar el Excel cambie, pendiente de definir posteriormente en una reunión previa, ya que actualmente la plantilla solo mantiene el formato en la primera columna y al añadir más si hay algún error en la línea no se sabe en cual está el error.

Evidencia:

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.2_images/image_rId21.png)

### RF7. Peticiones Prealta- Añadir a un MJ”

Se solicita que en las peticiones de la prealta se añada una nueva funcionalidad pendiente de definir en que versión de SIGMA según prioridad establecida, por la cual se puedan asociar peticiones a un MJ ya existente.

### RF8. Peticiones Prealta- Aviso Generar peticiones de CD

Se solicita en la funcionalidad de generar peticiones de CD, en el caso de no seleccionar todas las peticiones de la prealta, sale un aviso de que no ha seleccionado todas las peticiones y que lo confirme de querer continua, pendiente de definir en que versión de SIGMA según prioridad establecida.

### RF9. Peticiones Prealta-Añadir Información adicional- Visualizar el archivo”

Se solicita que en la funcionalidad que el botón de descargar archivo se modifica para que se pueda visualizar temporalmente para comprobar que él archivo adjunto es correcto, pendiente de definir en que versión de SIGMA según prioridad establecida.

## Oficios

### Listados – Nueva columna consulta estructurada

Se solicita una nueva columna para las consultas estructuradas para saber si tiene peticiones “LC99”.

## Lecrim

### RF1. Formulario - Datos de la Petición – Tipo Dato Aportado—Cambio literal “CIF” por “NIF”.

Se solicita cambiar el literal de CIF por NIF, pendiente de definir el frontal de la aplicación.

Evidencia:

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.2_images/image_rId13.png)

### RF2. Formulario - Datos de la Petición – Tipo Dato Aportado—Cambio visual “Identificador de Celda”

Se solicita partir el campo visual dependiendo del formato con la separación los “;” de la validación actual, pendiente de definir el frontal de la aplicación.

Evidencia:

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.2_images/image_rId14.png)

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.2_images/image_rId15.png)

### RF3. Formulario - Datos de la Petición – Tipo Dato Aportado— Cambio visual “Coordenadas”

Se solicita partir el campo visual dependiendo del formato con la separación los “;” de la validación actual, pendiente de definir el frontal de la aplicación.

Evidencia:

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.2_images/image_rId16.png)

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.2_images/image_rId17.png)

### RF4. Estados de Flujo- Error

Se solicita incluir este estado ya que no tiene contemplado este error y si está en CD, pendiente de definir en que versión de SIGMA según prioridad establecida.

### RF5. Formulario crear petición – Selección de operadora

Se solicita que se limite la selección de operadoras a un número determinado, dependiendo del tipo de Dato aportado, pendiente de definir en que versión de SIGMA según prioridad establecida.

* 1 operadora – Teléfono Fijo, Teléfono Móvil, IMSI, ICC, Email y 
Consulta no estructurada.
* 10 operadoras – IMEI, DNI, Pasaporte y NIE.
Evidencia:

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.2_images/image_rId22.png)

### RF6. Listado de Operadoras.

Se solicita a los cuerpos un listado de operadoras, para añadir una funcionalidad nueva que se actualicen semestralmente las operadoras ya que actualmente no está actualizado y puede haber operadoras obsoletas, pendiente de definir en que versión de SIGMA según prioridad establecida.

### RF7. Al generar un Oficio

Cuando se genera un oficio que contiene dos peticiones rechazadas y una confirmada, se genera el fichero con las tres peticiones, cuando debería ir con la confirmada.

### RF8. Listados- Multiseleción

Se solicita que en los listados de peticiones de LEC, se puedan seleccionar varias peticiones para confirmarlas a la vez.

### RF9.Listados – Funcionalidad desestimar

Solo para rol operador, permite que las peticiones rechazadas por un administrador, si el operador en vez de editarlas, quiere eliminarla, marcara la nueva funcionalidad que establecerá el estado de esa petición a desestimada.

## Evidencias Legales

### RF1. Crear Evidencia – se pueda buscar por NIV

Se solicita un nuevo campo en el bloque “Búsqueda de peticiones de CD/LEC” para poder realizar las búsquedas por NIV.

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.2_images/image_rId23.png)

### RF2. Visualizador de Evidencias

Se solicita que, junto con las evidencias, se adjunte un visualizador para poder visualizar esas evidencias en cualquier sistema y que sea común a SILC.

### RF3. Validador de Firma

Se solicita que las evidencias tengan un validador de firma común a SILC para las evidencias.

### RF4. Crear evidencias de INT

Se solicitan una nueva funcionalidad en la cual se puedan crear evidencias de intervenciones, pendiente de definir.

### RF5.Importar INT de SILC

Se solicita una nueva funcionalidad que permita traer las evidencias de intervenciones de SILC y poder adjuntarlas a una investigación.

### RF6.Asignar contraseña a las evidencias

Se solicita crear una contraseña para cada evidencia legal, el formato sería el siguiente:

* CNP –“Grupo (En mayúscula) + a+!”
* GC – Pendiente de definir, aunque se quiere utilizar el NIV.
### RF7. Particionar las descargas de las evidencias.

Se solicita que las evidencias que tienen mucho tamaño, se puedan particionar en varias descargas y se muestre un aviso sobre el tamaño del fichero, por definir aun, convendría saber el tamaño de la evidencia y se mostrara en una columna.

## Gestión de Novedades

### RF1.Nuevo módulo gestor documental

Se solicita un nuevo modulo de gestor de documentos, que sea administrado por el rol administrador, pero que el rol operador, pueda visualizar los documentos y descargarlos, pendiente de analizar y estimar en que versión de SIGMA según prioridad.

### RF2.Crear una novedad

Se solicita que se puedan añadir imágenes en las novedades, se puedan visualizar previamente antes de crearlas y eliminar la limitación de texto que actualmente existe.

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.2_images/image_rId24.png)

### RF3.Nueva funcionalidad- Archivar Publicaciones

Se solicita poder archivar y desarchivar las publicaciones, solo disponible para el rol administrador y no se podrán editar estas publicaciones una vez archivadas y desarchivadas.

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.2_images/image_rId25.png)

### RF4.Acceso al módulo al rol operador

Se solicita que el rol operador tenga acceso al módulo de gestor de novedades en modo consulta, ya que actualmente solo le aparece en la pantalla inicial, si cierra todas las pestañas o recarga el acceso a la página.

## Salvaguardas

### RF1. Modificaciones envíos de SVG

Se solicita que los envíos de SVG, para envíos a PDF, se modifique el comportamiento de las siguientes operadoras.

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.2_images/image_rId26.png)

### RF2. Respuesta de CSP Error “23” o “24”.

Se solicita que el administrador pueda visualizar el comentario que llega con el error 23 y 24.

## Incidencias

### RF1. Cerrar peticiones en bloque en vez de una por una.

Se solicita una nueva funcionalidad de que un usuario administrador no tenga que cancelar todas las incidencias del oficio una a una si no todas las asociadas a él a nivel de Oficio, pendiente de definir en que versión de SIGMA según prioridad establecida.

### RF2. Modulo de incidencias para CNP

Se solicita que cuando se defina la nueva funcionalidad del módulo de incidencias, pueda haber comunicación entre el módulo y su sistema de incidencias. Pendiente de definir en una reunión posterior las funcionalidades del módulo de incidencias y en que versión de SIGMA según prioridad establecida.

## Intervenciones

### RF1. Listados – Rol operador - Columnas.

Se solicita que el rol operador solo visualice la columna de “Integr.”, pendiente de definir en que versión de SIGMA según prioridad establecida.

Evidencia:

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.2_images/image_rId27.png)

### RF2. Listados – Rol Administrador - Columnas.

Se solicita que el rol operador solo visualice las columnas de “Operadora” y “CM”, pendiente de definir en que versión de SIGMA según prioridad establecida.

Evidencia:

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.2_images/image_rId28.png)

# Acrónimos y referencias

## Tabla de acrónimos

| Acrónimo | Descripción |
|---|---|
| CD | Conservación de Datos |
| MJ | Mandamientos Judiciales |
| PRE | Prealtas |
| OF | Oficios |
| LEC | Lecrim |
| EV | Evidencias Legales |
| GN | Gestión de Novedades |
| SVG | Salvaguardas |
| INC | Incidencias |
| INT | Intervenciones |

# Aprobación

Sign-off de cliente.

| Cliente | Aprobador | Fecha | Firma |
|---|---|---|---|
| CNP | XXX | Xxxx/xx/xx |  |
| GC | XXX | Xxxx/xx/xx |  |

