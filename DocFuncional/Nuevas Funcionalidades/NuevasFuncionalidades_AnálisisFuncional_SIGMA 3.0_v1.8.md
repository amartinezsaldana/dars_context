|  |  |  |  |
|---|---|---|---|
|  |  |  |  |
| Análisis funcional Nuevas funcionalidades SIGMA 3.X | Análisis funcional Nuevas funcionalidades SIGMA 3.X | Análisis funcional Nuevas funcionalidades SIGMA 3.X | Análisis funcional Nuevas funcionalidades SIGMA 3.X |
|  |  |  |  |
| **Versión:** | 1.8 |  |  |
| **Fecha:** | 2025/11/13 |  |  |
|  |  |  |  |

**Control del Documento**

**Control de distribución:****	**

| Autor | María Rodera | 2025/07/17 |
|---|---|---|
| **Revisado por** | María Rodera | 2025/11/13 |
| **Nombre fichero** | NuevasFuncionalidades_AnálisisFuncional_SIGMA3.X_v1.8.Docx | NuevasFuncionalidades_AnálisisFuncional_SIGMA3.X_v1.8.Docx |
| **********************Nivel de Confidencialidad****** |  |  |
| **Distribución** | Restringida | Restringida |

**Control de cambios:**

| Versión | Fecha actualización | Modificaciones en esta versión |
|---|---|---|
| 1.0 | 2025/07/21 | Versión inicial |
| 1.1 | 2025/07/21 | Revisado por María Rodera |
| 1.2 | 2025/08/06 | Revisado por María Rodera |
| 1.3 | 2025/08/13 | Revisado por María Rodera |
| 1.4 | 2025/08/21 | Revisado por María Rodera |
| 1.5 | 2025/09/08 | Revisado por María Rodera |
| 1.6 | 2025/09/17 | Revisado por María Rodera |
| 1.7 | 2025/11/05 | Revisado por María Rodera |
| 1.8 | 2025/11/13 | Revisado por María Rodera |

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

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId12.png)

### RF2.Aviso al entrar en la aplicación y notificación de eventos vía sms.

Se solicita añadir un aviso informativo con todo lo que tenga pendiente el usuario nada más acceder a la aplicación, el usuario no puede hacer nada en el sistema, hasta que se cierre la ventana. Pendiente de definir prioridad y el frontal de la aplicación. Se avisará que tipo de notificaciones quieren enviarse sms al usuario, dependiendo del tipo de petición, pendiente de definir y revisar.

### RF3.Liberar sesiones de peticiones

Se solicita añadir nueva funcionalidad para los administradores, por el cual se puedan liberar las sesiones de peticiones que estén en estado Editando, a través de un proceso por el cual se puedan liberar esa petición, y que en el caso de que el operador la esté editando, visualice un mensaje de que no puede editar esta petición.

### RF4. Listados – Campo NIV

Se solicita que en todos los listados de los módulos aparezca una columna nueva con el NIV.

### RF5. Aviso por correo de notificaciones

Se solicita que para ciertas acciones se notifique mediante un correo un aviso de que tiene pendiente esa acción. El correo se enviará al usuario que este dado de alta en ese sistema.

### RF6. Cambios literales del combo prioridad de la petición.

Se solicita que se cambien los literales del combo prioridad de petición, se cambian los siguientes:

* Normal  Normal (peticiones que se gestionan de manera ordinaria en horario laboral)
* UrgentePrioritario (estado que marca prioridad de atención dentro de las peticiones que se mandan de manera ordinaria, bien por necesidad de recibir respuesta a CD o una ILC en un plazo inferior al ordinario)
* De Emergencia Urgente (estado que se usa para tramite de peticiones fuera del horario laboral y que revisten una especial relevancia)
### RF7. Firma documentos aparezca en el histórico de peticiones

Se solicita que se visualizara en todos los módulos cuando se mande un documento a firmar, y cuando ese documento se haya firmado aparezcan esos datos en el histórico de las peticiones.

### RF8. Actualización del Catálogo de peticiones

Se solicita que se puedan añadir nuevas peticiones una vez acordadas las validaciones previas con la operadora.

### RF9. Nuevos filtros avanzados.

Se solicita unos nuevos filtros avanzados para las búsquedas, pendiente de un documento, por si es modulo a modulo o se utiliza uno general.

### RF10. Visualizar los fallos de firma en el histórico de peticiones

Se solicita que actualmente solo se visualizan los fallos de firma en el histórico de peticiones en CD, se pide que en un futuro se pueda para ILC, LEC y SVG. Aparte de estos errores, se solicita que se visualice, además de cuando se envía a firmar el documento, y cuando se firma.

### RF11. Aviso no respuesta de las operadoras

Se solicita que aparezca un aviso cuando las operadoras no han mandado la respuesta pertinente en un periodo establecido, pendiente de definir, que podrá ser configurable para cada cuerpo.

## Conservación de Datos

### RF1. Formulario - Datos de la Petición – Tipo Dato Aportado - Cambio literal “CIF” por “NIF”.

Se solicita cambiar el literal de CIF por NIF, pendiente de definir el frontal de la aplicación.

Evidencia:

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId13.png)

### RF2. Formulario - Datos de la Petición – Tipo Dato Aportado—Cambio visual “Identificador de Celda”

Se solicita partir el campo visual dependiendo del formato con la separación los “;” de la validación actual, pendiente de definir el frontal de la aplicación.

Evidencia:

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId14.png)

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId15.png)

### RF3. Formulario - Datos de la Petición – Tipo Dato Aportado— Cambio visual “Coordenadas”

Se solicita partir el campo visual dependiendo del formato con la separación los “;” de la validación actual, pendiente de definir el frontal de la aplicación.

Evidencia:

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId16.png)

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId17.png)

### RF4. Listados - Unificar Botones de “Descargar ficheros adjuntos” y “Descargar ficheros Excel”

Se solicita unificar las funcionalidades de ambos botones en uno solo, pendiente de definir el frontal de la aplicación.

Evidencia:

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId18.png)

### RF5. Listados - Exportar a SILC

Se solicita que cuando se mande información a SILC se reciba una confirmación por su parte, pendiente de definir qué tipo de confirmación/respuesta, pendiente de definir en que versión de SIGMA según prioridad establecida.

Evidencia:

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId19.png)

### RF6. Listado - Exportar a RX

Se solicita crear una nueva funcionalidad que sea exportar a RX, pendiente de definir en una reunión posterior, pendiente de definir en que versión de SIGMA según prioridad establecida.

### RF7. Listado - Cambiar nomenclatura de los estados.

Se solicita modificar la nomenclatura de los estados para que sea más intuitivo. Pendiente de que se definan por parte de los cuerpos, pendiente de definir en que versión de SIGMA según prioridad establecida.

### RF8.Formulario – Datos de la petición – Identificador petición anterior relacionada

Se solicita una validación para el campo Identificador de la petición anterior relacionada para el rol operador, que no pueda introducir un identificador relacional de Salvaguardas, el rol administrador si pudiese añadirlo.

### RF9. Listado- Funcionalidad desestimar.

Solo para rol operador, permite que las peticiones rechazadas por un administrador, si el operador en vez de editarlas, quiere eliminarla, marcara la nueva funcionalidad que establecerá el estado de esa petición a desestimada.

### RF10. Listados -Eliminar petición

Se solicita que esta funcionalidad una vez este implementada la nueva funcionalidad de Desestimar petición para el rol operador, esta funcionalidad solo se mantenga para el rol administrador.

### RF11. Peticiones a proveedores de servicio.

Se solicita que se puedan crear peticiones de Lecrim a proveedores de servicio, es decir, a aplicaciones/operadoras solo de internet, para que cambie el formulario, porque actualmente no cambia, y lo hacen a través de una consulta no estructurada.

### RF12. Listados- Solicitar Estado petición.

Se solicita modificar el alcance del botón solicitar Estado dentro de los listados de conservación de datos, actualmente está funcionalidad solo abarca desde que se recibe la respuesta de la operadora, se cambia para que tenga en cuenta desde que se envía a la operadora.

Evidencia:

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId20.png)

### RF13. Editar CD.

Se solicita modificar la funcionalidad ya que actualmente permite cambiar totalmente la petición generada y crear una nueva. Este comportamiento genera que la petición original quede descolgada del flujo, lo cual implica una pérdida de trazabilidad y afecta al histórico de acciones dentro del sistema. Se bloquean los campos de “El servicio”, “Dato Aportado” y “Petición del Catalogo”.

Evidencia:

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId21.png)

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId22.png)

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId23.png)

### RF14. Rechazar una petición de CD.

Se solicita cambiar la funcionalidad de rechazar una petición para poder crear un histórico de los rechazos que tenga una petición, actualmente solo se guarda el ultimo.

Solo se van a guardar en el modelo, pero no se podrán visualizar hasta que se defina para una versión posterior a Sigma 3.0.

### RF15. Programar envió de peticiones de CD.

Se solicita que se puedan programar él envió de peticiones para poder enviarlas a las operadoras determinado un número de peticiones (este será configurable) en un periodo de tiempo establecido (también configurable), pendiente de definir el numero de peticiones y el periodo de tiempo.

## Mandamientos Judiciales

### RF1. Listados - Añadir INT a un MJ cesado

Se solicita una nueva funcionalidad para poder añadir una INT a un MJ ya cesado. Pendiente de definir en una reunión posterior y en que versión de SIGMA según prioridad establecida.

### RF2. Listados – Nueva columna consulta estructurada

Se solicita una nueva columna para las consultas estructuradas para saber si tiene peticiones “R9Z01”.

### RF3. Cambiar el icono de Añadir CD

Se solicita cambiar el icono de añadir CD, aparece RD en vez de CD.

### RF4. Editar un MJ

Se solicita cuando se edite un Mandamiento Judicial, no se pueda editar el campo centro de monitorización y el que está actualmente que es la operadora.

## Prealtas

### RF1. Formulario - Datos de la Petición – Tipo Dato Aportado—Cambio literal “CIF” por “NIF”.

Se solicita cambiar el literal de CIF por NIF, pendiente de definir el frontal de la aplicación.

Evidencia:

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId13.png)

### RF2. Formulario - Datos de la Petición – Tipo Dato Aportado—Cambio visual “Identificador de Celda”

Se solicita partir el campo visual dependiendo del formato con la separación los “;” de la validación actual, pendiente de definir el frontal de la aplicación.

Evidencia:

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId14.png)

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId15.png)

### RF3. Formulario - Datos de la Petición – Tipo Dato Aportado— Cambio visual “Coordenadas”

Se solicita partir el campo visual dependiendo del formato con la separación los “;” de la validación actual, pendiente de definir el frontal de la aplicación.

Evidencia:

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId16.png)

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId17.png)

### RF4. Listados – Carga Masiva - Opciones”

Se solicita que para la carga masiva de prealtas solo aparezcan en la ventana modal las opciones seleccionables no todas, pendiente de definir el frontal de la aplicación.

Evidencia: 
![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId24.png)

### RF5. Listados – Carga Masiva – Nuevas opciones en Servicio Telefonía”

Se solicita que para la carga masiva de prealtas en el servicio de Telefonía se añadan el tipo aportado “IMSI” e “ICC”. Pendiente de definir en que versión de SIGMA según prioridad establecida.

### RF6. Listados – Carga Masiva – Formato plantilla”

Se solicita que la funcionalidad de cargar el Excel cambie, pendiente de definir posteriormente en una reunión previa, ya que actualmente la plantilla solo mantiene el formato en la primera columna y al añadir más si hay algún error en la línea no se sabe en cual está el error.

Evidencia:

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId25.png)

### RF7. Peticiones Prealta- Añadir a un MJ”

Se solicita que en las peticiones de la prealta se añada una nueva funcionalidad pendiente de definir en que versión de SIGMA según prioridad establecida, por la cual se puedan asociar peticiones a un MJ ya existente.

### RF8. Peticiones Prealta- Aviso Generar peticiones de CD

Se solicita en la funcionalidad de generar peticiones de CD, en el caso de no seleccionar todas las peticiones de la prealta, sale un aviso de que no ha seleccionado todas las peticiones y que lo confirme de querer continua, pendiente de definir en que versión de SIGMA según prioridad establecida.

### RF9. Peticiones Prealta-Añadir Información adicional- Visualizar el archivo”

Se solicita que en la funcionalidad que el botón de descargar archivo se modifica para que se pueda visualizar temporalmente para comprobar que él archivo adjunto es correcto, pendiente de definir en que versión de SIGMA según prioridad establecida.

### RF10. Nuevos tipos en Cargas masivas.

Se solicita que se puedan añadir nuevos tipos en las cargas masivas.

## Oficios

### RF1.Listados – Nueva columna consulta estructurada

Se solicita una nueva columna para las consultas estructuradas para saber si tiene peticiones “LC99”.

### RF2. Editar un Oficio

Se solicita cuando se edite un Oficio, no se pueda editar el campo centro de monitorización y el que está actualmente que es la operadora.

## Lecrim

### RF1. Formulario - Datos de la Petición – Tipo Dato Aportado—Cambio literal “CIF” por “NIF”.

Se solicita cambiar el literal de CIF por NIF, pendiente de definir el frontal de la aplicación.

Evidencia:

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId13.png)

### RF2. Formulario - Datos de la Petición – Tipo Dato Aportado—Cambio visual “Identificador de Celda”

Se solicita partir el campo visual dependiendo del formato con la separación los “;” de la validación actual, pendiente de definir el frontal de la aplicación.

Evidencia:

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId14.png)

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId15.png)

### RF3. Formulario - Datos de la Petición – Tipo Dato Aportado— Cambio visual “Coordenadas”

Se solicita partir el campo visual dependiendo del formato con la separación los “;” de la validación actual, pendiente de definir el frontal de la aplicación.

Evidencia:

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId16.png)

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId17.png)

### RF4. Estados de Flujo- Error

Se solicita incluir este estado ya que no tiene contemplado este error y si está en CD, pendiente de definir en que versión de SIGMA según prioridad establecida.

### RF5. Formulario crear petición – Selección de operadora

Se solicita que se limite la selección de operadoras a un número determinado, dependiendo del tipo de Dato aportado, pendiente de definir en que versión de SIGMA según prioridad establecida.

* 1 operadora – Teléfono Fijo, Teléfono Móvil, IMSI, ICC, Email y 
Consulta no estructurada.
* 10 operadoras – IMEI, DNI, Pasaporte y NIE.
Evidencia:

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId26.png)

### RF6. Listado de Operadoras.

Se solicita a los cuerpos un listado de operadoras, para añadir una funcionalidad nueva que se actualicen semestralmente las operadoras ya que actualmente no está actualizado y puede haber operadoras obsoletas, pendiente de definir en que versión de SIGMA según prioridad establecida.

### RF7. Al generar un Oficio

Cuando se genera un oficio que contiene dos peticiones rechazadas y una confirmada, se genera el fichero con las tres peticiones, cuando debería ir con la confirmada.

### RF8. Listados- Multiseleción

Se solicita que en los listados de peticiones de LEC, se puedan seleccionar varias peticiones para confirmarlas a la vez.

### RF9.Listados – Funcionalidad desestimar

Solo para rol operador, permite que las peticiones rechazadas por un administrador, si el operador en vez de editarlas, quiere eliminarla, marcara la nueva funcionalidad que establecerá el estado de esa petición a desestimada.

### RF10. Listados -Eliminar petición

Se solicita que esta funcionalidad una vez este implementada la nueva funcionalidad de Desestimar petición para el rol operador, esta funcionalidad solo se mantenga para el rol administrador.

### RF11. Peticiones a proveedores de servicio.

Se solicita que se puedan crear peticiones de Lecrim a proveedores de servicio, es decir, a aplicaciones/operadoras solo de internet, para que cambie el formulario, porque actualmente no cambia, y lo hacen a través de una consulta no estructurada.

### RF12. Listados- Solicitar Estado petición.

Se solicita modificar el alcance del botón solicitar Estado dentro de los listados de Lecrim, actualmente está funcionalidad solo abarca desde que se recibe la respuesta de la operadora, se cambia para que tenga en cuenta desde que se envía a la operadora.

Evidencia:

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId27.png)

### RF13. Rechazar una petición de LEC.

Se solicita cambiar la funcionalidad de rechazar una petición para poder crear un histórico de los rechazos que tenga una petición, actualmente solo se guarda el ultimo.

Solo se van a guardar en el modelo, pero no se podrán visualizar hasta que se defina para una versión posterior a Sigma 3.0.

## Evidencias Legales

### RF1. Crear Evidencia – se pueda buscar por NIV

Se solicita un nuevo campo en el bloque “Búsqueda de peticiones de CD/LEC” para poder realizar las búsquedas por NIV.

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId28.png)

### RF2. Visualizador de Evidencias

Se solicita que, junto con las evidencias, se adjunte un visualizador para poder visualizar esas evidencias en cualquier sistema y que sea común a SILC.

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId29.png)

### RF3. Validador de Firma

Se solicita que las evidencias tengan un validador de firma común a SILC para las evidencias, que se valide directamente en el botón y que se compruebe en ese mismo momento la firma, y no haya que ir a un repositorio para comprobarlo.

### RF4. Crear evidencias de INT

Se solicitan una nueva funcionalidad en la cual se puedan crear evidencias de intervenciones, pendiente de definir.

### RF5.Importar INT de SILC

Se solicita una nueva funcionalidad que permita traer las evidencias de intervenciones de SILC y poder adjuntarlas a una investigación.

### RF6.Asignar contraseña a las evidencias

Se solicita crear una contraseña para cada evidencia legal, el formato sería el siguiente:

* CNP –“Grupo (En mayúscula) + a+!”
* GC – Pendiente de definir.
### RF7. Particionar las descargas de las evidencias.

Se solicita que las evidencias que tienen grandes dimensiones se puedan particionar en varias descargas y se muestre un aviso sobre el tamaño del fichero, por definir aun, convendría saber el tamaño de la evidencia y si se visualizara en una columna.

### RF8. Restringir el acceso a la evidencia con usuario y contraseña

Se solicita que se restringe el acceso por usuario a las evidencias, como actualmente se está haciendo en SILC.

### RF9. Seleccionar varias opciones al crear una EL

Se solicita que se pueda seleccionar CD o LEC, además de INT cuando se crea una evidencia, no solo de un tipo.

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId30.png)

### RF10.Visor de evidencias añadir un grid para ver los diferentes tipos de peticiones

Se solicita un grid dentro del visor de evidencias, dependiendo del tipo de petición que este en la evidencia.

### RF11.Exportación selectiva parcial de una evidencia de SILC

Se solicita poder exportar una parte parcial de la evidencia en SILC, siempre se informará de que falta información completa por lo tanto no será una evidencia. Se utilizará para analizar los datos y se pueda comprobar la validación de la firma.

### RF12. Estructura de los archivos en el visor

Se solicita una nueva nomenclatura más clara para el usuario, y organizar los datos según la investigación, así como ordenarlos por fecha de ocurrencia.

### RF13. Formato de las evidencias

Todas las evidencias se generarán en imágenes ISO. Actualmente se generan en ficheros comprimidos en zip.

### RF14. Borrado de las evidencias

Actualmente el borrado de evidencias está configurado en 15 días una vez descargada la evidencia del sistema de SIGMA. Se solicita que se pueda configurar de forma distinta para CNP y GC.

### RF15.Aviso Evidencias

Se solicita que el usuario reciba avisos, por ejemplo, cuando una evidencia pendiente ha finalizado. Se propone también que se envíe un correo electrónico al propietario que este dado de alta en el sistema. Pendiente de definir que avisos y para que roles.

## Gestión de Novedades

### RF1.Nuevo módulo gestor documental

Se solicita un nuevo módulo de gestor de documentos, que sea administrado por el rol administrador, pero que el rol operador, pueda visualizar los documentos y descargarlos, pendiente de analizar y estimar en que versión de SIGMA según prioridad.

### RF2.Crear una novedad

Se solicita que se puedan añadir imágenes en las novedades, se puedan visualizar previamente antes de crearlas y eliminar la limitación de texto que actualmente existe.

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId31.png)

### RF3.Nueva funcionalidad- Archivar Publicaciones

Se solicita poder archivar y desarchivar las publicaciones, solo disponible para el rol administrador y no se podrán editar estas publicaciones una vez archivadas y desarchivadas.

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId32.png)

### RF4.Acceso al módulo al rol operador

Se solicita que el rol operador tenga acceso al módulo de gestor de novedades en modo consulta, ya que actualmente solo le aparece en la pantalla inicial, si cierra todas las pestañas o recarga el acceso a la página.

## Salvaguardas

### RF1. Modificaciones envíos de SVG

Se solicita que los envíos de SVG, para envíos a PDF, se modifique el comportamiento de las siguientes operadoras.

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId33.png)

### RF2. Respuesta de CSP Error “23” o “24”.

Se solicita que el administrador pueda visualizar el comentario que llega con el error 23 y 24.

### RF3. Fecha de creación de una salvaguarda.

Se solicita que la fecha de creación de las salvaguardas sea de 15 días antes del año anterior en vez de 10 días.

### RF4.Oficio de una prórroga.

Cuando un operador realiza una prórroga actualmente no lo valida un administrador, por lo tanto, el oficio se queda en tramitado. Se ha valorado que a futuro una prórroga realizada por un operador sea validada por un administrador, de esta manera el oficio estaría en estado pendiente. Habría que bloquear la opción de añadir peticiones al oficio, en la prórroga de una Salvaguarda.

### RF5.Rechazar una petición de SVG.

Se solicita cambiar la funcionalidad de rechazar una petición para poder crear un histórico de los rechazos que tenga una petición, actualmente solo se guarda el ultimo.

Solo se van a guardar en el modelo, pero no se podrán visualizar hasta que se defina para una versión posterior a Sigma 3.0.

## Incidencias

### RF1. Cerrar peticiones en bloque en vez de una por una.

Se solicita una nueva funcionalidad de que un usuario administrador no tenga que cancelar todas las incidencias del oficio una a una si no todas las asociadas a él a nivel de Oficio, pendiente de definir en que versión de SIGMA según prioridad establecida.

### RF2. Módulo de incidencias para CNP

Se solicita que cuando se defina la nueva funcionalidad del módulo de incidencias, pueda haber comunicación entre el módulo y su sistema de incidencias. Pendiente de definir en una reunión posterior las funcionalidades del módulo de incidencias y en que versión de SIGMA según prioridad establecida.

### RF3. Crear Incidencias desde el propio modulo

Se solicita que se puedan crear incidencias desde el propio módulo de incidencias, aparte de que se puedan seguir creando como se crean actualmente, dentro de cada petición.

### RF4. Tipos de creación de incidencias

Se solicita que se puedan crear incidencias a las peticiones o incidencias que no están asignado a una petición y pueden ser de los tipos. Estos tipos se han recogido, pero están pendientes de definir, que roles y cuales aplicarían para cada uno de ellos. Este Listado no es el definitivo.

Serían los siguientes que no están asociados a una petición.

* Consulta (Puede ir no relacionada)  Hace referencia a solicitar información al administrador sobre un tema en concreto.
* Usuarios (Puede ir no relacionada)  Solicitar permisos especiales a una petición
* Reiteración  Sirve para mandar un recordatorio a la operadora para que de la respuesta que está pendiente. Se podrá pedir dependiendo del tipo de petición que se pueda efectuar a partir de X días de su envio a la operadora.
* Agilización  Permite explicar la urgencia de un caso para ser priorizado por encima del otros.
* Incidencia técnica Error técnico, faltan datos en una petición, no se oye una grabación de una evidencia en SILC.
* Ampliación de información Ante una respuesta de una operadora que pide más datos se aporta los mismos, en este caso estarían las ISPs.
### RF5. Crear incidencia a cualquier elemento

Se solicita que se pueda crear incidencias desde cualquier elemento y que se asocie solo a este, por ejemplo, se abre una incidencia a un mandamiento judicial, y es solo al mandamiento judicial, no es a todas las peticiones de CD de ese mandamiento judicial.

### RF6. Hilo de respuesta en las incidencias

Se solicita mantener el histórico de comunicaciones de interlocución entre la unidad y el administrador, actualmente solo se mantiene el ultimo que escribe en los comentarios.

### RF7. Incidencia cerrada estados

Actualmente cuando una incidencia está en estado cerrado, es un estado final. Se solicita que una incidencia, dependiendo del tipo de incidencia, pueda ser reabierta por la unidad si no se ha resuelto y mantener el hilo del histórico, sería un nuevo estado pendiente de definir. Si durante un tiempo estimado configurable pendiente de definir por los cuerpos, no se ha reabierto, pasará a un estado cerrado definitivo, el cual no se podrá reabrir.

### RF8. Hilo de respuesta para administradores

Se solicita un histórico para administradores independiente del hilo de respuesta de la unidad.

### RF9. Listados- Selección de varias peticiones

Se solicita que se puedan seleccionar varias peticiones en el mismo estado, y hacer la misma acción con ellos, saliendo una ventana para realizar la respuesta en cada caso y aplicarla a todas las incidencias asociadas.

### RF10. Listados- Dos nuevas columnas

Se solicitan dos nuevas columnas en los listados de incidencias. “Datos del Grupo” y “Tiempo de espera de incidencia abierta”

### RF11. Acceder a la petición asociada directamente desde la incidencia.

Nueva funcionalidad solo para el rol administrador, solicita que, al acceder a una petición asociada directamente a una petición, poder acceder directamente el elemento asociado.

### RF12. Desplegable elegible para tipo de respuesta

Nueva funcionalidad solo para el rol administrador, solicita que, al realizar una acción como confirmar o rechazar, dependiendo del seleccionable que se elige, se cargara un literal predeterminado en la descripción, que podrá ser editable antes de enviarlo. Pendiente de definir cuáles son los motivos de rechazo y cuáles son los literales asociados a estos.

### RF13.Duplicar incidencia

Nueva funcionalidad solo para el rol administrador, solicita que, se pueda duplicar una incidencia, pendiente de determinar en qué estado, y que campos puedan ser modificables, para crear una nueva incidencia con un identificador nuevo.

### RF14.Crean incidencia boletín para la operadora

Nueva funcionalidad solo para el rol administrador, solicita que, se pueda crear un boletín de incidencia para la operadora, SIGMA rellenara automáticamente los campos del Boletín que pueda rellenar, y dejaría al administrador rellenar aquellos que necesite, así como modificar los detalles de la incidencia. Devolvería el boletín en formato PDF para ser remitido posteriormente a las operadoras por correo electrónico.

### RF15.Migrar una incidencia a OTRS

Nueva funcionalidad solo para el rol administrador, solicita que, SIGMA debe poder comunicarse en OTRS a través de su API para crear en OTRS directamente la incidencia. SIGMA rellenaría automáticamente los campos necesarios en OTRS que se puedan rellenar con la información que tiene, y dejaría al administrador rellenar aquellos que no tenga. Además, el detalle de la incidencia que se envía a OTRS debe poder ser modificado por el administrador, ya que el texto que redactan los Operadores no tiene el lenguaje técnico necesario. Pendiente de analizar la API de OTRS para ver cómo se podría decidir importar automáticamente las respuestas, si no se considera viable, se rellenará la respuesta a la incidencia manualmente por los administradores.

## Intervenciones

### RF1. Listados – Rol operador - Columnas.

Se solicita que el rol operador solo visualice la columna de “Integr.”, pendiente de definir en que versión de SIGMA según prioridad establecida.

Evidencia:

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId34.png)

### RF2. Listados – Rol Administrador - Columnas.

Se solicita que el rol operador solo visualice las columnas de “Operadora” y “CM”, aunque pueda añadir después la de “Integr.”. Pendiente de definir en que versión de SIGMA según prioridad establecida.

Evidencia:

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId35.png)

### RF3. Bloque Datos de petición – Prioridad de la Petición- Cambio de literales

Se solicita por parte de CNP que se cambien los literales del combo de prioridad de la petición a los siguientes:

* Normal (peticiones que se gestionan de manera ordinaria en horario laboral)
* Prioritario (estado que marca prioridad de atención dentro de las peticiones que se envían de manera ordinaria, bien por necesidad de recibir respuesta a CD o una IL en un plazo inferior al ordinario)
* Urgente (estado que se usa para tramite de peticiones fuera de horario laboral y que revisten una especial relevancia)
![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId36.png)

### RF4. Nuevo tipo de dato Otros

Se solicita un nuevo tipo de datos Otros, en el servicio de interceptación telefónica, que funcione como una consulta no estructurada para los números de teléfonos Fijos de DGS y los router de Sartlink.

### RF5. Eliminar campos de comentario de bloqueos.

Se solicita eliminar los comentarios de bloqueos en las funcionalidades de cesar petición, prorrogar petición y gestionar envió por rechazo.

### RF6. Eliminar peticiones

Si la única petición de ILC pertenece al mandamiento, se eliminará ese mandamiento, esta opción estará solo para rol administrador, cuando se habilite la funcionalidad de desestimar, se eliminará esta funcionalidad.

### RF7.Gestionar Envió por rechazo

Se solicita que en la funcionalidad de gestionar envió por rechazo, se quiere poder mandar en las peticiones multiCSP una parcial en vez de del bloque general. Solo para rol administrador.

### RF8. Cambiar estados

Se solicita eliminar en la parte de la operadora el estado “Cerrado definitivo”.

### RF9.Cancelar petición

Se solicita revisar esta funcionalidad de cancelar petición, pendiente de revisar si las operadoras tienen definido esta funcionalidad. Queda pendiente de revisarla como la funcionalidad de “duplicar petición” en CD.

### RF10.Listados – Funcionalidad desestimar

Solo para rol operador, permite que las peticiones rechazadas por un administrador, si el operador en vez de editarlas, quiere eliminarla, marcara la nueva funcionalidad que establecerá el estado de esa petición a desestimada.

### RF11. Listados -Eliminar petición

Se solicita que esta funcionalidad una vez este implementada la nueva funcionalidad de Desestimar petición para el rol operador, esta funcionalidad solo se mantenga para el rol administrador.

### RF12.Rechazar una petición de ILC.

Se solicita cambiar la funcionalidad de rechazar una petición para poder crear un histórico de los rechazos que tenga una petición, actualmente solo se guarda el ultimo.

Solo se van a guardar en el modelo, pero no se podrán visualizar hasta que se defina para una versión posterior a Sigma 3.0.

### RF13.Bloque Datos de la petición – Prioridad de la petición

Se solicita que se incluya el valor “De Emergencia” que sí que está en las peticiones de LEC y CD

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId37.png)

### RF14. Bloque Datos de la petición –Calculo fecha final

Se solicita una validación que no se puedan añadir más de 90 en el caso de que la opción seleccionada sea “Días” y no más de 3 en el caso de la opción seleccionada sea “Meses”.

![image](NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.8_images/image_rId38.png)

### RF15.Envio de los ficheros xml/pdf

Las operadoras solicitan que los envíos de ficheros xml y pdf de Intervenciones se generen sin acentos ni caracteres raros en el nombre del fichero.

## Integración con el módulo de portabilidad

Una implementación con el api para consultar el nodo, que cuando se realice una petición se haga una consulta al nodo y te diga a que operadora pertenece.

Consultar que operadoras que ha tenido ese número, para poder pedir peticiones conservación de datos a que operadoras en que periodos de tiempo.

## Módulo de operadoras

Se solicita que se puedan crear operadoras por el propio usuario.

## Módulo de gestor documental

Se solicita que se puedan crear documentos y poder adjuntarlos por el propio usuario.

## Módulo de estadísticas

Se solicita que se puedan visualizar estadísticas por el propio usuario.

## Módulo de auditoría

Se solicita que se puedan visualizar auditorias por el propio usuario.

## Módulo de Investigaciones

Se solicita que se puedan crear investigaciones por el propio usuario.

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

