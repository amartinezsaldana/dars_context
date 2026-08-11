|  |  |  |  |
|---|---|---|---|
|  |  |  |  |
| Análisis funcional correcciones adicionales SIGMA 3.0 | Análisis funcional correcciones adicionales SIGMA 3.0 | Análisis funcional correcciones adicionales SIGMA 3.0 | Análisis funcional correcciones adicionales SIGMA 3.0 |
|  |  |  |  |
| **Versión:** | 1.3 |  |  |
| **Fecha:** | 2025/08/21 |  |  |
|  |  |  |  |

**Control del Documento**

**Control de distribución:****	**

| Autor | María Rodera | 2025/07/17 |
|---|---|---|
| **Revisado por** | María Rodera | 2025/08/21 |
| **Nombre fichero** | CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3.Docx | CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3.Docx |
| **********************Nivel de Confidencialidad****** |  |  |
| **Distribución** | Restringida | Restringida |

**Control de cambios:**

| Versión | Fecha actualización | Modificaciones en esta versión |
|---|---|---|
| 1.0 | 2025/07/17 | Versión inicial |
| 1.1 | 2025/07/21 | Revisado por María Rodera |
| 1.2 | 2025/08/04 | Revisado por María Rodera |
| 1.3 | 2025/08/21 | Revisado por María Rodera |

**Contenido**

# INTRODUCCIÓN

## Objetivos

El objetivo del presente documento es analizar la situación actual del sistema SIGMA 2.0, específicamente en relación con una funcionalidad existente que, según observaciones recientes, podría estar generando inconsistencias en el sistema y que se pueden abordar en SIGMA 3.0.

**Se ha identificado que la situación actual no requiere el desarrollo de una nueva funcionalidad, sino la corrección de la funcionalidad existente en el sistema SIGMA 2.0**.

Durante las reuniones de seguimiento se ha evidenciado que dicha funcionalidad podría estar generando inconsistencias en el sistema, afectando la integridad de los datos y el comportamiento esperado de ciertos procesos.

## Ámbito

El ámbito del presente documento es subscribe a la definición actual de funcionalidad existente y distintos flujos de estado en SIGMA 2.0, de cara a su migración a SIGMA 3.0.

## Exclusiones.

Queda excluido de este documento posibles cambios o implementaciones de flujos no contemplados que impliquen una nueva funcionalidad en la actualidad de SIGMA 2.0.

# Requisitos funcionales

En este apartado se definen las distintas modificaciones que **no estaban contempladas inicialmente** en la planificación de la entrega de SIGMA 3.0, pero que, debido a su relevancia y al impacto del sistema, se han decidido incluir en esta versión.

## Generales a todos los módulos

### RF1. Literal formulario “Grupo”.

Se solicita cambiar el literal “Grupo” por “Código de Grupo” en todos los formularios en los que se visualice el campo.

Evidencia:

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId12.png)

### RF2. Literal formulario “Ciudad”.

Se solicita cambiar el literal “Ciudad” por “Localidad” en todos los formularios en los que se visualice el campo.

Evidencia:

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId13.png)

## Conservación de Datos

### RF1. Eliminar el campo Nº de Referencia Interna (Solo CNP).

Se solicita eliminar el literal “Nº de Referencia Interna” dentro de los formularios de CD en el bloque de “Datos del Mandamiento Judicial”.

Evidencia:

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId14.png)

### RF2. El campo NIV dentro del bloque de Mandamiento Judicial.

Se solicita cambiar el campo NIV que actualmente se encuentra dentro del bloque “Datos de petición” a nivel del bloque “Datos del Mandamiento Judicial”.

Evidencia:

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId15.png)

### RF3. Listados- Solicitar Estado petición.

Se solicita modificar el alcance del botón solicitar Estado dentro de los listados de conservación de datos, actualmente está funcionalidad solo abarca desde que se recibe la respuesta de la operadora, se cambia para que tenga en cuenta desde que se envía a la operadora.

Evidencia:

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId16.png)

### RF4. Listados- Descargar todos los archivos.

Se solicita cambiar para que siempre se puedan descargar todos los archivos menos en el estado “Borrador”.

Evidencia:

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId17.png)

### RF5. Editar CD.

Se solicita modificar la funcionalidad ya que actualmente permite cambiar totalmente la petición generada y crear una nueva. Este comportamiento genera que la petición original quede descolgada del flujo, lo cual implica una pérdida de trazabilidad y afecta al histórico de acciones dentro del sistema.

Se bloquean los campos de “El servicio”, “Dato Aportado” y “Petición del Catalogo”.

Evidencia:

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId18.png)

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId19.png)

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId20.png)

### RF6. Estados de CD Estado de Flujo “Cerrado” pasa a “Respuesta Completa Recibida”.

Se solicita cambiar el estado Cerrado por Respuesta completa recibida. Actualmente cuando se recibía la respuesta completa de la operadora el estado pasaba directamente a Cerrado.

Evidencia:

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId21.png)

### RF7. Rechazar una petición de CD.

Se solicita cambiar la funcionalidad de rechazar una petición para poder crear un histórico de los rechazos que tenga una petición, actualmente solo se guarda el ultimo.

Solo se van a guardar en el modelo, pero no se podrán visualizar hasta que se defina para una versión posterior a Sigma 3.0.

### RF8.Eliminar del Catálogo de peticiones descatalogados

Se solicita eliminar del Catálogo de peticiones las Siguientes: “MAC”, “Nombre” y “Soporte de cabina”.

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId22.png)

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId23.png)

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId24.png)

## Mandamientos Judiciales

### RF1. Añadir el campo NIV al bloque de “Datos de Mandamiento Judicial”.

Se solicita añadir el campo NIV al bloque “Datos del Mandamiento Judicial”.

Evidencia:

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId25.png)

### RF2. Eliminar el campo Nº de Referencia Interna (Solo CNP).

Se solicita eliminar el literal “Nº de Referencia Interna” dentro de los formularios de CD en el bloque de “Datos del Mandamiento Judicial”.

Evidencia:

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId26.png)

### RF3. Listados – Copiar Mandamientos

Se solicita eliminar la funcionalidad de Copiar Mandamientos que aparece en los listados de MJ.

Evidencia:

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId27.png)

## Prealtas

### RF1.Listados – Acceder a la petición

Se solicita añadir el literal de Seleccionar todas para que sea más intuitivo en la creación de las prealtas.

Evidencia:

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId28.png)

## Oficios

### RF1. Añadir el campo NIV al bloque de “Datos de Oficio Policial”.

Se solicita añadir el campo NIV al bloque “Datos del Oficio Policial”.

Evidencia:

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId29.png)

## Lecrim

### RF1. Añadir el campo NIV al bloque de “Datos de Oficio Policial”.

Se solicita añadir el campo NIV al bloque “Datos del Oficio Policial”.

Evidencia:

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId30.png)

### RF2. Listados- Descargar todos los archivos.

Se solicita cambiar para que siempre se puedan descargar todos los archivos menos en el estado “Borrador”.

Evidencia:

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId31.png)

### RF3. Listados- Solicitar Estado petición.

Se solicita modificar el alcance del botón solicitar Estado dentro de los listados de Lecrim, actualmente está funcionalidad solo abarca desde que se recibe la respuesta de la operadora, se cambia para que tenga en cuenta desde que se envía a la operadora.

Evidencia:

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId32.png)

### RF4. Rechazar una petición de LEC.

Se solicita cambiar la funcionalidad de rechazar una petición para poder crear un histórico de los rechazos que tenga una petición, actualmente solo se guarda el ultimo.

Solo se van a guardar en el modelo, pero no se podrán visualizar hasta que se defina para una versión posterior a Sigma 3.0.

### RF5.Bloque Datos de Petición – Tipo de Dato aportado eliminar descatalogados

Se solicita eliminar del Catálogo de peticiones los siguientes Tipos de Dato aportado que actualmente están descatalogados: “MAC”, “Nombre” y “Soporte de cabina”.

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId22.png)

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId23.png)

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId24.png)

### RF6.Bloque Datos de Petición –Eliminar tipo de servicio Internet

Se solicita eliminar el tipo de servicio internet en la creación de peticiones tipo LEC.

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId33.png)

## Evidencias Legales

### RF1.Listados - Icono borrador

Se solicita modificar el actual icono que aparece en la imagen por el icono de borrador de CD.

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId34.png)

### RF2.Listados – Añadir las columnas de “Grupo” y “Unidad”

Se solicita añadir dos nuevas columnas al listado de Evidencias Legales, serían las de “Grupo” y “Unidad”.

### RF3.Crear Evidencia Legar- Eliminar campo Diligencia Previa

Se solicita eliminar del bloque “Búsqueda de peticiones de CD/LEC” el campo de Diligencia Previa y del bloque de “Solicitudes de CD/LEC”.

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId35.png)

### RF4.Crear Evidencia Legar- Anular la obligatoriedad en los campos de la Fecha

Se solicita eliminar la obligatoriedad del bloque “Búsqueda de peticiones de CD/LEC” de cumplimentar los campos de “Fecha Inicial Creación petición” y “Fecha Final Creación petición” al realizar la búsqueda de peticiones.

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId36.png)

## Gestión de Novedades

Actualmente no hay ningún cambio que aplique a este módulo.

## Salvaguardas

### RF1.Rechazar una petición de SVG.

Se solicita cambiar la funcionalidad de rechazar una petición para poder crear un histórico de los rechazos que tenga una petición, actualmente solo se guarda el ultimo.

Solo se van a guardar en el modelo, pero no se podrán visualizar hasta que se defina para una versión posterior a Sigma 3.0.

### RF2.Eliminar del Catálogo de peticiones descatalogados

Se solicita eliminar del Catálogo de peticiones las Siguientes: “MAC”, “Nombre” y “Soporte de cabina”.

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId22.png)

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId23.png)

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId24.png)

### RF3.Eliminar el tipo de Servicio Multimedia

Se solicita eliminar el tipo de servicio multimedia al crear una salvaguarda.

### RF4.Listados de Oficio – Eliminar los estados de Rechazado y Caducado

Se solicita eliminar los estados Rechazado y Caducado de los listados de los oficios de Salvaguardas.

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId37.png)

## Incidencias

Actualmente no hay ningún cambio que aplique a este módulo.

## Intervenciones

### RF1.Listado - Columna WMS.

Se solicita eliminar esta columna.

Evidencia:

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId38.png)

### RF2.Bloque Datos de la petición – Prioridad de la petición

Se solicita que se incluya el valor “De Emergencia” que si que esta en las peticiones de LEC y CD

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId39.png)

### RF3. Bloque Datos de la petición –Calculo fecha final

Se solicita una validación que no se puedan añadir mas de 90 en el caso de que la opción seleccionada sea “Días” y no mas de 3 en el caso de la opción seleccionada sea “Meses”.

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId40.png)

### RF4. Listados – Cesar petición

Actualmente este estado solo se habilita en cerrado y enviado a la operadora, tiene que ser cerrado temporal.

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId41.png)

### RF4. Listados – Gestionar reenvió por rechazo – Solo rol Administrador

Actualmente esta funcionalidad se habilita para rol operador, solo es para el rol administrador.

![image](CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.3_images/image_rId42.png)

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

