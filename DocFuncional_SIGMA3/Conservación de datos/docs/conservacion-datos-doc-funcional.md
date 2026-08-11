# Documento Funcional — Conservación de Datos (SIGMA 3.0)

## 1. Portada y Control de Versiones

| Campo | Valor |
|---|---|
| **Título** | Conservación de Datos — Documento Funcional SIGMA 3.0 |
| **Versión** | 1.0 |
| **Fecha** | 2026/08/04 |
| **Autor** | Generado por copilot `d-generate-docs` a partir de las fuentes indicadas en el Apéndice 12.1 |
| **Proyecto** | SIGMA 3.0 |

### Historial de cambios

| Versión | Fecha | Modificaciones |
|---|---|---|
| 1.0 | 2026/08/04 | Versión inicial. Generada a partir del código fuente de SIGMA2 (`desarrollo/`), la documentación funcional de SIGMA2 del módulo (`DocFuncional/Conservación de datos/`), las secciones de "Conservación de Datos" y "Generales a todos los módulos" de los documentos transversales de Correcciones Adicionales v1.6 y Nuevas Funcionalidades v1.10, y las 4 capturas del diseño Figma de SIGMA3. |

---

## 2. Introducción

### 2.1 Propósito

Este documento describe el comportamiento funcional que debe tener el módulo **Conservación de Datos (CD)** de SIGMA 3.0: la gestión de peticiones dirigidas a operadoras de telecomunicaciones para la conservación y cesión de datos de tráfico y localización, en el marco de un Mandamiento Judicial (MJ). Consolida:

1. El comportamiento base ya implementado en SIGMA2 (código fuente y documentación funcional previa).
2. Las correcciones a ese comportamiento ya decididas para SIGMA3 (documento "Correcciones Adicionales").
3. Las nuevas funcionalidades solicitadas por el cliente para SIGMA3 o versiones posteriores (documento "Nuevas Funcionalidades").
4. El diseño de interfaz de usuario de SIGMA3 (capturas Figma).

### 2.2 Alcance

Incluido: alta, edición, confirmación, rechazo, cancelación, eliminación, consulta de estado, histórico, descarga de adjuntos y exportación a SILC de peticiones de CD; el modelo de estados de una petición de CD; su relación con el Mandamiento Judicial al que pertenece.

Excluido explícitamente: la gestión del propio Mandamiento Judicial como entidad (juzgados, procedimientos, adjuntos del MJ) salvo en lo que afecta directamente a una petición de CD; los módulos Lecrim, Prealtas, Oficios, Evidencias Legales, Salvaguardas, Intervenciones y Gestión de Novedades, que son objeto de documentación funcional propia; la integración técnica detallada con SILC/RX, no localizada en las fuentes analizadas.

### 2.3 Audiencia objetivo

Analistas funcionales y de negocio, equipos de QA y automatización de pruebas, desarrolladores, Product Owners, copilotos de generación de escenarios Gherkin.

### 2.4 Definiciones, acrónimos y abreviaturas

Ver Glosario del Dominio (sección 11).

### 2.5 Referencias

- `DocFuncional/Conservación de datos/ConservacionDatos_AnalisisFuncional_SIGMA_3.0_v1.6.md`
- `DocFuncional/Conservación de datos/ConservaciónDatos_Estados_SIGMA_3.0_v1.4.md`
- `DocFuncional/Conservación de datos/CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.6.md` (secciones "Conservación de Datos" y "Generales a todos los módulos")
- `DocFuncional/Conservación de datos/NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.10.md` (secciones "Conservación de Datos" y "Generales a todos los módulos")
- `screenshots/conservacion_datos_VISTA_GENERAL.png`, `conservacion_datos_EDICION.png`, `conservacion_datos_HISTORICO.png`, `conservacion_datos_ESTADOS_en_MandamientoJudicial.png`
- Código fuente SIGMA2: ver Apéndice 12.1 para el listado completo de ficheros analizados.

---

## 3. Descripción General del Sistema

### 3.1 Contexto y visión general

Una petición de CD nace siempre dentro de un Mandamiento Judicial (entidad `WarrantsBean` en el código de SIGMA2, tabla `WARRANTS`). El Mandamiento autoriza a solicitar a una o varias operadoras de telecomunicaciones (CSP) la conservación y cesión de determinados datos de tráfico sobre un servicio (Telefonía, Acceso a Internet, Email, Consulta No Estructurada) y un Tipo de Dato Aportado (TDA) concreto (número de teléfono, IMEI, IP, coordenadas, etc.), durante un intervalo de fechas.

Cada petición de CD (`SentRequestsBean`, tabla `SENT_REQUESTS`) transita por dos modelos de estado independientes y simultáneos, confirmados de forma cruzada entre la documentación de SIGMA2 (`ConservaciónDatos_Estados_SIGMA_3.0_v1.4.md`) y las constantes del código fuente (`RdhiTools/utilities/constants/Constants.java`):

- **Estado de Monitorización (EM)** — el ciclo de vida administrativo/de aprobación de la petición dentro de SIGMA (campo `RDHI_STATE`).
- **Estado del Flujo** — el ciclo de vida de la comunicación técnica con la operadora (campo `FLOW_STATE_ID`).

El diseño de SIGMA3 (capturas Figma) confirma que la petición de CD se visualiza embebida dentro del detalle del Mandamiento Judicial al que pertenece (pestaña "Conservación (N)"), además de en sus propios listados y en su propia pantalla de detalle/edición.

### 3.2 Restricciones generales

- El sistema distingue dos organizaciones/clientes con comportamiento parcialmente distinto: **CNP** (Cuerpo Nacional de Policía; identificador de organización en código `DGP`) y **GC** (Guardia Civil). Algunos campos son visibles solo en uno de los dos (p. ej. el NIV y, en SIGMA2, el "Nº de Referencia Interna" solo eran visibles en CNP; el Código de Grupo no es visible en GC pero se precarga igualmente con el grupo del usuario). **Nivel de confianza: CONFIRMADO** (documento base, código).
- El código fuente de SIGMA2 define además una tercera organización, `PFN`, no mencionada en ninguno de los documentos funcionales analizados para este módulo. **Nivel de confianza: SUPUESTO** — se marca como información insuficiente (ver sección 10 del documento y Apéndice 12.3).

### 3.3 Supuestos y dependencias

- Se asume que el modelo de datos de SIGMA3 para CD parte del mismo esquema relacional que SIGMA2 (`SENT_REQUESTS`, `WARRANTS`, `FLOW_STATES`, `HISTORICAL_FLOW_STATE`, `REJECTION_CAUSES`, `CATALOGUE_REQUESTS`, `SERVICES`, `INPUT_FIELD_TYPES` y las tablas de `INPUT_FIELD_*` por tipo de dato aportado), salvo en los puntos donde las correcciones o nuevas funcionalidades solicitan explícitamente un cambio.
- Depende del módulo Mandamientos Judiciales (para la creación y consulta del MJ contenedor) y de la integración con las operadoras de telecomunicaciones (envío/recepción de ficheros `rqMsg`/`rqAck`/`rpMsg`/`ccMsg`/`cclAck`/`errMsg`).

---

## 4. Actores y Partes Interesadas

De acuerdo con la aclaración de dominio del encargo, el sistema reconoce **exclusivamente dos roles/actores humanos**: **Operador** y **Administrador**. No se documenta ningún tercer rol humano; donde alguna fuente sugiere lo contrario, se marca explícitamente como CONFLICTO o SUPUESTO (ver 4.3).

### 4.1 Operador

Crea peticiones de CD y las edita mientras estén en un estado editable. Sin el permiso de confirmación (`ACC_ROL_MJ_CONFIRMAR_PET_CD`), sus peticiones nuevas quedan pendientes de revisión por un Administrador (EM "Enviado al Administrador") en lugar de confirmarse directamente. **Nivel de confianza: CONFIRMADO** (código `NewRequestMgr`, `ADConstants`).

### 4.2 Administrador

Único rol habilitado para: confirmar, rechazar, cancelar, eliminar, solicitar el estado y exportar a SILC una petición de CD. Sus peticiones nuevas se confirman automáticamente (EM "Confirmado") sin pasar por revisión de un tercero. **Nivel de confianza: CONFIRMADO** (documento base SIGMA2, código).

### 4.3 Actores no humanos y observaciones sobre actores

- **Operadora de telecomunicaciones (CSP)**: sistema externo, no actor humano. Interfaz de sistema (ver sección 9).
- **Sistema (procesos automáticos internos)**: aplica transiciones de estado automáticas al recibir ficheros de la operadora. No es un rol de usuario.
- **SILC**: sistema externo destino de exportación. Interfaz de sistema (ver sección 9).
- **CONFLICTO — actores en la captura Figma de Histórico**: la captura `conservacion_datos_HISTORICO.png` muestra entradas de histórico atribuidas a actores como "Traductor789" y "Supervisor101", además de "Admin123", "Operador456" y "Sistema". Estos dos primeros no corresponden a ninguno de los dos roles confirmados (Operador/Administrador) ni a ningún actor de sistema documentado en el código o la documentación de SIGMA2. Se interpreta como contenido de maquetación genérico (placeholder) del prototipo Figma, reutilizado de otra pantalla/caso de uso ajeno a CD, y **no se traslada como requisito funcional**. Se marca como **INFORMACIÓN A VALIDAR** con el equipo de diseño antes de tomar esta captura como referencia definitiva del histórico de una petición de CD.

---

## 5. Casos de Uso y Flujos Funcionales

### CU-001: Crear petición de Conservación de Datos

**Actor principal**: Operador
**Actores secundarios**: Administrador (puede crear también); Sistema (asigna estado inicial)
**Precondiciones**: Existe un Mandamiento Judicial al que asociar la petición.
**Disparador**: El usuario selecciona "Crear petición de CD" desde el Mandamiento Judicial.

#### Flujo Principal
1. El usuario selecciona el Servicio (Telefonía, Acceso a Internet, Email, Consulta No Estructurada).
2. El usuario selecciona el Tipo de Dato Aportado (TDA) correspondiente al Servicio elegido.
3. El sistema presenta el formulario específico de campos para ese TDA (ver RF-002 a RF-004).
4. El usuario cumplimenta la Prioridad (precargada a "Normal"), la Operadora de la petición, la Petición del Catálogo y los datos propios del TDA seleccionado, respetando las validaciones de formato de cada campo.
5. El usuario adjunta, opcionalmente, comentarios a la operadora, comentarios al administrador y un archivo adjunto.
6. El usuario confirma la creación.
7. El sistema determina el Estado de Monitorización inicial: "Confirmado" si el usuario tiene el permiso de confirmación; "Enviado al Administrador" en caso contrario.
8. El sistema fija el Estado del Flujo inicial a "Borrador".
9. El sistema hereda de forma automática en la petición el Código de Grupo y la Diligencia Previa del Mandamiento Judicial contenedor.
10. Si el Mandamiento Judicial estaba en estado "Tramitado", el sistema lo devuelve a estado "Pendiente".
11. El sistema registra la entrada correspondiente en el histórico de la petición.

#### Flujos Alternativos
**FA-01**: El usuario informa un Identificador de Petición Anterior Relacionada (opcional) para vincular la nueva petición con una previa.

**FA-02 (Administrador)**: Si el creador tiene permiso de confirmación, el paso 7 fija el EM directamente a "Confirmado" y el sistema registra la entrada de histórico como confirmación, sin paso intermedio de revisión.

#### Flujos de Error
**FE-01**: Alguno de los campos obligatorios del TDA no cumple su validación de formato (longitud, patrón, rango de fechas). El sistema rechaza el guardado y señala el campo incorrecto.
**FE-02**: La fecha de fin es anterior o igual a la fecha de inicio. El sistema rechaza el guardado.

**Postcondiciones**: Existe una nueva petición de CD en EM "Confirmado" o "Enviado al Administrador" y Estado de Flujo "Borrador", asociada al Mandamiento Judicial.
**Reglas de negocio aplicables**: RN-001, RN-002, RN-004, RN-005, RN-024.
**Requisitos funcionales asociados**: CD-RF-001, CD-RF-002, CD-RF-003, CD-RF-004, CD-RF-005.
**Nivel de confianza**: CONFIRMADO.

---

### CU-002: Editar petición de Conservación de Datos

**Actor principal**: Operador o Administrador
**Precondiciones**: La petición está en EM "Enviado al Administrador", "Visto por el Administrador" o "Rechazado".
**Disparador**: El usuario selecciona "Editar" sobre una petición.

#### Flujo Principal
1. El sistema muestra el formulario de la petición en modo edición.
2. Los datos del Mandamiento Judicial se muestran de solo lectura; no son editables desde este flujo.
3. El usuario puede modificar: Prioridad, Identificador de Petición Anterior Relacionada, comentarios a la operadora, comentarios al administrador y archivo adjunto.
4. El usuario guarda los cambios.
5. El sistema conserva el histórico de la petición sin desvincularla de sus registros previos.

#### Flujos Alternativos
**FA-01**: El usuario cancela la edición sin guardar cambios; el sistema descarta las modificaciones.

#### Flujos de Error
**FE-01**: Otro usuario está editando la misma petición en ese momento (Estado "Editando"). El sistema impide el acceso e informa de que la petición está bloqueada.

**Postcondiciones**: La petición conserva su identidad, su histórico y su vínculo con el Mandamiento Judicial; solo cambian los campos editables.
**Reglas de negocio aplicables**: RN-012, RN-013, RN-023.
**Requisitos funcionales asociados**: CD-RF-006, CD-RF-007.
**Nivel de confianza**: CONFIRMADO en la disponibilidad y en el bloqueo del Mandamiento Judicial; **CONFLICTO** en el alcance exacto de los campos bloqueados (ver RN-013).


---

### CU-003: Confirmar petición de Conservación de Datos

**Actor principal**: Administrador
**Precondiciones**: EM = "Enviado al Administrador" o "Visto por el Administrador".
**Disparador**: El Administrador selecciona "Confirmar Petición".

#### Flujo Principal
1. El Administrador revisa los datos de la petición.
2. El Administrador confirma.
3. El sistema cambia el EM a "Confirmado".
4. El sistema registra la entrada correspondiente en el histórico.

#### Flujos Alternativos
Ninguno identificado en las fuentes.

#### Flujos de Error
**FE-01**: La petición no está en un EM confirmable (p. ej. ya "Confirmado" o "Rechazado"). El sistema no ofrece la acción (botón deshabilitado/no visible).

**Postcondiciones**: La petición queda en EM "Confirmado", lista para su envío a la operadora.
**Reglas de negocio aplicables**: RN-008.
**Requisitos funcionales asociados**: CD-RF-008.
**Nivel de confianza**: CONFIRMADO.

---

### CU-004: Rechazar petición de Conservación de Datos

**Actor principal**: Administrador
**Precondiciones**: EM = "Enviado al Administrador" o "Visto por el Administrador".
**Disparador**: El Administrador selecciona "Rechazar Petición".

#### Flujo Principal
1. El Administrador introduce la causa de rechazo (texto libre).
2. El sistema normaliza el texto (elimina espacios repetidos y sobrantes).
3. El sistema cambia el EM a "Rechazado".
4. El sistema inserta un registro en el histórico de rechazos con la causa, el usuario y la fecha.
5. El sistema registra la entrada correspondiente en el histórico general de la petición.

#### Flujos Alternativos
Ninguno identificado en las fuentes.

#### Flujos de Error
**FE-01**: La petición no está en un EM rechazable. El sistema no ofrece la acción.

**Postcondiciones**: La petición queda en EM "Rechazado"; el histórico de rechazos conserva el registro de este rechazo además de los anteriores.
**Reglas de negocio aplicables**: RN-008, RN-020.
**Requisitos funcionales asociados**: CD-RF-009, CD-RF-018.
**Nivel de confianza**: CONFIRMADO en el rechazo con causa; CONFIRMADO como requisito, pero **explícitamente sin UI en esta versión**, que el histórico de rechazos almacene todas las causas (RN-020): solo se persiste en modelo.



---

### CU-005: Solicitar cancelación de petición enviada a la operadora

**Actor principal**: Administrador
**Precondiciones**: EM = "Enviado a la Operadora" y Estado de Flujo = "Activo" (o "Respuesta Incompleta Recibida", según la matriz de transición del Estado de Flujo).
**Disparador**: El Administrador selecciona "Cancelación de Petición".

#### Flujo Principal
1. El Administrador confirma la solicitud de cancelación.
2. El sistema envía a la operadora el fichero de cancelación ("ccMsg").
3. El sistema cambia el Estado de Flujo a "Cancel Enviado".
4. El sistema registra la entrada correspondiente en el histórico.

#### Flujos Alternativos
Ninguno identificado en las fuentes.

#### Flujos de Error
**FE-01**: La operadora no confirma la cancelación (no se recibe "cclAck"). La petición permanece en "Cancel Enviado" hasta recibir respuesta o cerrarse por error (ver RN-006).

**Postcondiciones**: La petición queda en Estado de Flujo "Cancel Enviado", a la espera de la confirmación de la operadora.
**Reglas de negocio aplicables**: RN-006, RN-009.
**Requisitos funcionales asociados**: CD-RF-010.
**Nivel de confianza**: CONFIRMADO.

---

### CU-006: Solicitar el estado de una petición enviada a la operadora

**Actor principal**: Administrador
**Precondiciones**: EM = "Enviado a la Operadora". En SIGMA2 esta acción solo estaba disponible una vez recibida la primera respuesta de la operadora; la corrección de Fase 2 amplía su disponibilidad desde el momento del envío.
**Disparador**: El Administrador selecciona "Solicitud de estado de Petición".

#### Flujo Principal
1. El Administrador solicita el estado.
2. El sistema envía a la operadora una petición de estado ("getStatus").
3. El sistema registra la entrada correspondiente en el histórico.

#### Flujos Alternativos
Ninguno identificado en las fuentes.

#### Flujos de Error
**FE-01**: La operadora no responde a la solicitud de estado. No hay comportamiento de reintento ni de aviso documentado; se marca como INFORMACIÓN INSUFICIENTE (ver sección 10).

**Postcondiciones**: Se ha solicitado a la operadora el estado de tramitación de la petición.
**Reglas de negocio aplicables**: RN-009.
**Requisitos funcionales asociados**: CD-RF-011.
**Nivel de confianza**: CONFIRMADO en la existencia y en la corrección de alcance; SUPUESTO en el comportamiento ante falta de respuesta.

---

### CU-007: Eliminar petición de Conservación de Datos

**Actor principal**: Administrador
**Precondiciones**: EM = "Visto por el Administrador", "Enviado al Administrador" o "Rechazado".
**Disparador**: El Administrador selecciona "Eliminar petición".

#### Flujo Principal
1. El Administrador confirma la eliminación.
2. El sistema marca la petición como eliminada (borrado lógico, campo `IS_DELETED`).
3. El sistema registra la entrada correspondiente en el histórico.

#### Flujos Alternativos
Ninguno identificado en las fuentes.

#### Flujos de Error
**FE-01**: La petición no está en un EM eliminable. El sistema no ofrece la acción.

**Postcondiciones**: La petición deja de mostrarse en los listados activos.
**Reglas de negocio aplicables**: RN-010, RN-021.
**Requisitos funcionales asociados**: CD-RF-012.
**Nivel de confianza**: CONFIRMADO para el rol Administrador; el efecto de la futura funcionalidad "Desestimar" sobre esta acción (RN-021) es SUPUESTO/pendiente, por tratarse de una nueva funcionalidad sin desarrollo en SIGMA2.

---

### CU-008: Desestimar petición rechazada (nueva funcionalidad — rol Operador)

**Actor principal**: Operador
**Precondiciones**: La petición fue rechazada por un Administrador.
**Disparador**: El Operador selecciona "Desestimar" en lugar de editar la petición rechazada.

#### Flujo Principal
1. El Operador selecciona "Desestimar" sobre una petición en EM "Rechazado".
2. El sistema marca la petición con un nuevo estado "Desestimada".

#### Flujos Alternativos y de Error
No documentados en la fuente; funcionalidad pendiente de definición funcional completa.

**Postcondiciones**: La petición queda marcada como desestimada por el Operador, sin haber sido editada.
**Reglas de negocio aplicables**: RN-021.
**Requisitos funcionales asociados**: CD-RF-020.
**Nivel de confianza**: SUPUESTO en su totalidad — funcionalidad nueva, sin implementación de referencia en el código de SIGMA2, pendiente de definición según el propio documento de Nuevas Funcionalidades. Preguntas de validación: ¿qué ocurre con el registro de la petición desestimada en los listados e histórico? ¿es reversible?

---

### CU-009: Consultar el histórico de una petición

**Actor principal**: Operador o Administrador
**Precondiciones**: Ninguna; disponible en todos los estados.
**Disparador**: El usuario selecciona "Histórico".

#### Flujo Principal
1. El sistema muestra, en orden cronológico inverso, cada evento del ciclo de vida de la petición: descripción del evento, fecha/hora, usuario o "Sistema" cuando el evento es automático.

**Postcondiciones**: Ninguna (operación de solo lectura).
**Reglas de negocio aplicables**: Ninguna restrictiva; disponible siempre.
**Requisitos funcionales asociados**: CD-RF-013.
**Nivel de confianza**: CONFIRMADO en la disponibilidad universal; ver 4.3 sobre las reservas acerca del contenido exacto mostrado en la captura Figma de referencia.

---

### CU-010: Descargar ficheros adjuntos de una petición

**Actor principal**: Operador o Administrador
**Precondiciones**: EM distinto de "Borrador" (corrección de Fase 1: en SIGMA2 tampoco estaba disponible en "Enviado CSP" ni "Activo"; en SIGMA3 pasa a estar disponible en todos los estados salvo "Borrador").
**Disparador**: El usuario selecciona "Descargar" sobre una petición.

#### Flujo Principal
1. El sistema unifica en una sola acción la descarga de los archivos adjuntos y la descarga de los ficheros Excel asociados (antes eran dos botones independientes).
2. El sistema entrega el fichero o los ficheros correspondientes.

#### Flujos de Error
**FE-01**: La petición está en EM "Borrador". La acción no está disponible.

**Postcondiciones**: El usuario obtiene los ficheros adjuntos/Excel de la petición.
**Reglas de negocio aplicables**: RN-011.
**Requisitos funcionales asociados**: CD-RF-014, CD-RF-015.
**Nivel de confianza**: CONFIRMADO en la ampliación de disponibilidad (Corrección Fase 1); CONFIRMADO en la unificación de botones (Nueva Funcionalidad, pendiente de definición del frontal exacto).

---

### CU-011: Exportar petición(es) de Conservación de Datos a SILC

**Actor principal**: Administrador
**Precondiciones**: EM = "Enviado al CSP" y Estado de Flujo = "Cerrado"; la LEA (cuerpo/unidad) del grupo investigador tiene asociado como centro de monitorización SILC; el tipo de Petición del Catálogo corresponde a localizaciones.
**Disparador**: El Administrador selecciona "Exportar a SILC".

#### Flujo Principal
1. El Administrador selecciona la petición o peticiones a exportar.
2. El sistema valida que se cumplen las tres condiciones de la precondición.
3. El sistema envía la información a SILC.
4. El sistema marca la petición como "Cerrado y exportado a SILC".

#### Flujos de Error
**FE-01**: No se cumple alguna de las condiciones. El sistema no ofrece la acción para esa petición.

**Postcondiciones**: La petición queda marcada como exportada a SILC.
**Reglas de negocio aplicables**: RN-015.
**Requisitos funcionales asociados**: CD-RF-016.
**Nivel de confianza**: CONFIRMADO en la existencia y condiciones; SUPUESTO en el mecanismo de confirmación de recepción por parte de SILC (Nueva Funcionalidad RF5: hoy no se recibe confirmación, se solicita añadirla en una versión futura).

---

### CU-012: Recepción automática de comunicaciones de la operadora

**Actor principal**: Sistema (proceso automático)
**Actor secundario**: Operadora de telecomunicaciones (CSP)
**Precondiciones**: Existe una petición en Estado de Flujo "Enviado" o posterior, en espera de comunicación de la operadora.
**Disparador**: Llegada de un fichero XML de la operadora (`rqAck`, `rpMsg`, `cclAck`, `errMsg`).

#### Flujo Principal
1. El sistema identifica la petición asociada a partir del número de petición (`RequestNumber`) contenido en el fichero recibido.
2. El sistema aplica la transición de Estado de Flujo correspondiente al tipo de fichero recibido, validando que la transición es permitida (ver RN-006).
3. El sistema registra la entrada correspondiente en el histórico.

#### Flujos de Error
**FE-01**: El fichero recibido no referencia ninguna petición existente en base de datos. El sistema genera un mensaje de error (código de error 4) y no aplica ninguna transición.
**FE-02**: La transición solicitada no es válida según la matriz de RN-006. El sistema no aplica la transición y registra el error.

**Postcondiciones**: El Estado de Flujo de la petición refleja la comunicación recibida.
**Reglas de negocio aplicables**: RN-006, RN-007.
**Requisitos funcionales asociados**: CD-RF-017.
**Nivel de confianza**: CONFIRMADO.

---

## 6. Reglas de Negocio

| ID | Regla | Origen | Nivel de confianza |
|---|---|---|---|
| CD-RN-001 | Toda petición de CD pertenece a un único Mandamiento Judicial; hereda de él el Código de Grupo y la Diligencia Previa. | `NewRequestMgr.java`, `WarrantsBean.java` | CONFIRMADO |
| CD-RN-002 | El NIV, cuando aplica (solo CNP), sigue el formato: 10 caracteres, 1ª posición letra, 2ª posición letra o "/", posiciones intermedias numéricas, penúltima posición "/", 2 últimas posiciones el año en curso. En SIGMA3 se ubica en el bloque "Datos del Mandamiento Judicial", no en "Datos de la petición". | Doc. base RF2; Corrección Fase 1 CD-RF2; Figma VISTA_GENERAL | CONFIRMADO |
| CD-RN-003 | El campo "Nº de Referencia Interna" se elimina de los formularios de petición de CD (bloque Mandamiento Judicial); se mantiene únicamente en el propio Mandamiento Judicial. | Corrección Fase 1 CD-RF1 | CONFIRMADO |
| CD-RN-004 | El Estado de Monitorización inicial de una petición depende del permiso de confirmación del usuario creador: "Confirmado" si lo tiene (habitualmente Administrador), "Enviado al Administrador" en caso contrario (Operador). | `NewRequestMgr.java`, `ADConstants.ACC_ROL_MJ_CONFIRMAR_PET_CD` | CONFIRMADO |
| CD-RN-005 | El Estado del Flujo inicial de toda petición nueva es "Borrador". | `NewRequestMgr.java` | CONFIRMADO |
| CD-RN-006 | Matriz de transiciones válidas del Estado del Flujo: Borrador→Enviado; Enviado→Activo\|Cerrado(Error); Activo→Respuesta Incompleta\|Respuesta Completa\|Cancel Enviado\|Cerrado(Rechazado); Respuesta Incompleta→Respuesta Incompleta\|Respuesta Completa\|Cancel Enviado\|Cerrado(Error); Respuesta Completa→Cerrado\|Cerrado(Error); Cancel Enviado→Cerrado(Cancelado)\|Cerrado(Error). Cualquier otra transición es rechazada. | `SentRequestsMgr.isflowStateChangeCorrect()` | CONFIRMADO |
| CD-RN-007 | El Estado del Flujo "Respuesta Completa Recibida" deja de ser transitorio hacia "Cerrado" de forma automática e inmediata; en SIGMA3 permanece como estado visible. | Corrección Fase 2 CD-RF2 | CONFIRMADO como requisito de cambio; INFERIDO el detalle exacto de implementación (si "Cerrado" se retiene como subestado interno o desaparece del modelo visible) |
| CD-RN-008 | Confirmar y Rechazar una petición solo están disponibles para el rol Administrador, y solo cuando el EM es "Enviado al Administrador" o "Visto por el Administrador". | Doc. base, acciones "Confirmar Petición"/"Rechazar Petición" | CONFIRMADO |
| CD-RN-009 | Cancelar una petición y Solicitar su estado solo están disponibles para el rol Administrador y solo cuando el EM es "Enviado a la Operadora"; la corrección de Fase 2 amplía "Solicitar estado" para que cuente desde el envío a la operadora, no solo desde la recepción de la primera respuesta. | Doc. base; Corrección Fase 2 CD-RF1 | CONFIRMADO |
| CD-RN-010 | Eliminar una petición solo está disponible para el rol Administrador y solo cuando el EM es "Visto por el Administrador", "Enviado al Administrador" o "Rechazado". | Doc. base, acción "Eliminar petición" | CONFIRMADO |
| CD-RN-011 | Descargar ficheros adjuntos/Excel de una petición está disponible en todos los EM salvo "Borrador" (amplía la restricción de SIGMA2, que además excluía "Enviado CSP" y "Activo"). | Corrección Fase 1 CD-RF3 | CONFIRMADO |
| CD-RN-012 | Editar una petición no permite modificar ningún dato del Mandamiento Judicial asociado; solo datos propios de la petición. Disponible en EM "Enviado al Administrador", "Visto Administrador" y "Rechazado". | Doc. base, acción "Editar Petición" | CONFIRMADO |
| CD-RN-013 | En SIGMA3, los campos Servicio, Dato Aportado y Petición del Catálogo quedan bloqueados durante la edición, para no perder la trazabilidad de la petición original (en SIGMA2 su cambio equivalía a crear una petición nueva desconectada del histórico). | Nueva Funcionalidad CD-RF12 | CONFIRMADO como requisito; **CONFLICTO** — la captura Figma EDICIÓN muestra "Dato Aportado" y "Petición del Catálogo" como texto no editable, pero "Servicio" se muestra como una caja de texto editable, lo que contradice el bloqueo de los tres campos solicitado en el texto de la corrección. |
| CD-RN-014 | El campo "Identificador de la Petición Anterior Relacionada" no puede referenciar una petición de Salvaguardas cuando lo introduce un Operador; el Administrador no tiene esta restricción. | Nueva Funcionalidad CD-RF8 | CONFIRMADO como requisito; SUPUESTO en el mecanismo exacto de validación (funcionalidad nueva, sin desarrollo de referencia) |
| CD-RN-015 | Exportar a SILC solo está disponible para el Administrador, y solo cuando el EM es "Enviado al CSP" y el Estado de Flujo es "Cerrado", la LEA del grupo investigador tiene asociado SILC como centro de monitorización, y el tipo de Petición del Catálogo corresponde a localizaciones. | Doc. base, acción "Exportar a SILC" | CONFIRMADO |
| CD-RN-016 | Se eliminan (descatalogan) del Catálogo de Peticiones los tipos "MAC", "Nombre" y "Soporte de cabina". | Corrección Fase 1 CD-RF4 | CONFIRMADO |
| CD-RN-017 | Todos los listados del sistema (incluidos los de CD) incorporan una columna con el NIV. | Corrección Fase 2, Generales RF1 | CONFIRMADO |
| CD-RN-018 | El literal "Grupo" se sustituye por "Código de Grupo" y "Ciudad" por "Localidad" en todos los formularios. | Corrección Fase 1, Generales RF1/RF2 | CONFIRMADO — verificado también visualmente en las 4 capturas Figma, que ya emplean ambos literales corregidos |
| CD-RN-019 | El combo de prioridad de la petición cambia sus literales: "Normal"→"Normal", "Urgente"→"Prioritario", "De Emergencia"→"Urgente". | Nueva Funcionalidad, Generales RF5 | CONFIRMADO como requisito; pendiente de verificación visual completa (Figma solo muestra el valor "Normal") |
| CD-RN-020 | El rechazo de una petición conserva en el modelo de datos el histórico completo de causas de rechazo (no solo la última); su visualización queda excluida de esta versión. | Nueva Funcionalidad CD-RF13 | CONFIRMADO como requisito de modelo; visualización EXPLÍCITAMENTE EXCLUIDA de SIGMA3 |
| CD-RN-021 | Una vez implementada la funcionalidad "Desestimar" (exclusiva del rol Operador, para peticiones rechazadas), la acción "Eliminar petición" queda restringida exclusivamente al rol Administrador. | Nueva Funcionalidad CD-RF9/RF10 | SUPUESTO — funcionalidad nueva sin desarrollo de referencia en SIGMA2 |
| CD-RN-022 | Las peticiones de CD pueden programarse para su envío a operadoras en lotes: número de peticiones por lote y periodo entre lotes, ambos configurables. | Nueva Funcionalidad CD-RF14 | SUPUESTO — parámetros de número y periodo pendientes de definir |
| CD-RN-023 | Mientras un usuario está editando una petición, ningún otro usuario (Operador o Administrador) puede acceder a ella (Estado "Editando"). | Doc. Estados; campo `EDITING_USER_NAME` en `SentRequestsBean.java` | CONFIRMADO |
| CD-RN-024 | Si el Mandamiento Judicial contenedor estaba en estado "Tramitado" al crear una nueva petición de CD asociada, el Mandamiento vuelve automáticamente a estado "Pendiente". | `NewRequestMgr.java` | CONFIRMADO |

---

## 7. Requisitos Funcionales

### CD-RF-001: Alta de petición de Conservación de Datos

**Descripción**: El sistema debe permitir crear una petición de CD asociada a un Mandamiento Judicial, con Servicio, Tipo de Dato Aportado, Prioridad, Operadora de la petición y Petición del Catálogo.
**Actor**: Operador, Administrador
**Precondición**: Existe un Mandamiento Judicial.
**Comportamiento esperado**: El sistema crea el registro con Estado de Flujo "Borrador" y el Estado de Monitorización determinado por el permiso del creador (ver CD-RN-004).
**Criterio de aceptación**: Dado un Mandamiento Judicial existente, cuando un Operador sin permiso de confirmación crea una petición de CD con todos los campos obligatorios válidos, entonces la petición queda registrada en EM "Enviado al Administrador" y Estado de Flujo "Borrador".
**Prioridad**: Alta
**Origen**: `ConservacionDatos_AnalisisFuncional_SIGMA_3.0_v1.6.md` (RF2); `NewRequestMgr.java`
**Nivel de confianza**: CONFIRMADO

### CD-RF-002: Validación de campos por Tipo de Dato Aportado

**Descripción**: El sistema debe validar el formato de cada campo específico del TDA seleccionado (teléfono, IMSI, IMEI, ICC, DNI/NIF, CIF, pasaporte, NIE, domicilio, identificador de celda, coordenadas, número de serie, tarjeta de crédito, cuenta bancaria, texto no estructurado) según las reglas de formato y longitud documentadas en la sección 5 (CU-001).
**Actor**: Operador, Administrador
**Precondición**: Se ha seleccionado un Servicio y un TDA.
**Comportamiento esperado**: El sistema rechaza el guardado si algún campo no cumple su validación.
**Criterio de aceptación**: Dado un TDA "Teléfono Móvil", cuando el número introducido tiene menos de 5 o más de 15 dígitos, entonces el sistema rechaza el guardado.
**Prioridad**: Alta
**Origen**: `ConservacionDatos_AnalisisFuncional_SIGMA_3.0_v1.6.md` (RF2, desglose por Servicio/TDA)
**Nivel de confianza**: CONFIRMADO

### CD-RF-003: Validación de rango de fechas de la petición

**Descripción**: El sistema debe validar que la fecha y hora de inicio son anteriores a la fecha actual, y que la fecha y hora de fin son anteriores a la fecha actual y posteriores a la fecha y hora de inicio, para los TDA que requieren rango de fechas.
**Actor**: Operador, Administrador
**Precondición**: El TDA seleccionado requiere fecha de inicio y fin.
**Comportamiento esperado**: El sistema rechaza el guardado si el rango no es válido.
**Criterio de aceptación**: Dado un TDA con rango de fechas, cuando la fecha de fin es anterior o igual a la fecha de inicio, entonces el sistema rechaza el guardado.
**Prioridad**: Alta
**Origen**: `ConservacionDatos_AnalisisFuncional_SIGMA_3.0_v1.6.md` (RF2)
**Nivel de confianza**: CONFIRMADO

### CD-RF-004: Formato del NIV a nivel de Mandamiento Judicial

**Descripción**: El sistema debe validar el NIV con el formato de 10 caracteres descrito en CD-RN-002, y mostrarlo en el bloque "Datos del Mandamiento Judicial" de la petición de CD, no en "Datos de la petición".
**Actor**: Operador, Administrador
**Precondición**: Organización CNP.
**Comportamiento esperado**: El sistema rechaza el guardado del NIV si no cumple el formato.
**Criterio de aceptación**: Dado un NIV con longitud distinta de 10 caracteres, cuando se intenta guardar, entonces el sistema rechaza la operación.
**Prioridad**: Alta
**Origen**: Doc. base RF2; Corrección Fase 1 CD-RF2; Figma VISTA_GENERAL
**Nivel de confianza**: CONFIRMADO

### CD-RF-005: Herencia de Código de Grupo y Diligencia Previa desde el Mandamiento Judicial

**Descripción**: El sistema debe asignar automáticamente a la petición de CD el Código de Grupo y el identificador de Diligencia Previa del Mandamiento Judicial contenedor.
**Actor**: Sistema
**Precondición**: Se está creando una petición de CD.
**Comportamiento esperado**: El sistema copia ambos valores del Mandamiento Judicial en el momento del alta.
**Criterio de aceptación**: Dado un Mandamiento Judicial con Código de Grupo "Grupo 2", cuando se crea una petición de CD asociada, entonces la petición queda registrada con Código de Grupo "Grupo 2".
**Prioridad**: Alta
**Origen**: `NewRequestMgr.java`
**Nivel de confianza**: CONFIRMADO

### CD-RF-006: Edición de petición sin modificar el Mandamiento Judicial

**Descripción**: El sistema debe permitir editar una petición de CD en EM "Enviado al Administrador", "Visto por el Administrador" o "Rechazado", sin permitir modificar ningún dato del bloque "Datos del Mandamiento Judicial".
**Actor**: Operador, Administrador
**Precondición**: EM = "Enviado al Administrador" \| "Visto por el Administrador" \| "Rechazado".
**Comportamiento esperado**: El sistema muestra el bloque del Mandamiento Judicial en modo solo lectura durante la edición.
**Criterio de aceptación**: Dada una petición en EM "Rechazado", cuando el usuario entra en modo edición, entonces los campos del bloque "Datos del Mandamiento Judicial" no son editables.
**Prioridad**: Alta
**Origen**: Doc. base, acción "Editar Petición"; Figma EDICIÓN
**Nivel de confianza**: CONFIRMADO

### CD-RF-007: Bloqueo de Servicio, Dato Aportado y Petición del Catálogo en edición

**Descripción**: El sistema debe impedir la modificación de los campos Servicio, Dato Aportado y Petición del Catálogo durante la edición de una petición existente.
**Actor**: Operador, Administrador
**Precondición**: Se está editando una petición existente.
**Comportamiento esperado**: Los tres campos se muestran de solo lectura.
**Criterio de aceptación**: Dada una petición en edición, cuando el usuario intenta modificar el campo Servicio, Dato Aportado o Petición del Catálogo, entonces el sistema no permite el cambio.
**Prioridad**: Media
**Origen**: Nueva Funcionalidad CD-RF12
**Nivel de confianza**: CONFIRMADO como requisito; **CONFLICTO** con la captura Figma EDICIÓN (ver CD-RN-013) — requiere validación de diseño antes de implementar
**Notas de validación**: Confirmar con el equipo de diseño si el campo "Servicio" debe bloquearse igual que los otros dos, dado que el diseño Figma lo muestra editable.

### CD-RF-008: Confirmación de petición

**Descripción**: El sistema debe permitir a un Administrador confirmar una petición en EM "Enviado al Administrador" o "Visto por el Administrador", cambiando su EM a "Confirmado".
**Actor**: Administrador
**Precondición**: EM = "Enviado al Administrador" \| "Visto por el Administrador".
**Comportamiento esperado**: El sistema cambia el EM y registra el evento en el histórico.
**Criterio de aceptación**: Dada una petición en EM "Enviado al Administrador", cuando el Administrador confirma, entonces el EM pasa a "Confirmado".
**Prioridad**: Alta
**Origen**: Doc. base, acción "Confirmar Petición"; Figma
**Nivel de confianza**: CONFIRMADO

### CD-RF-009: Rechazo de petición con causa

**Descripción**: El sistema debe permitir a un Administrador rechazar una petición en EM "Enviado al Administrador" o "Visto por el Administrador", registrando obligatoriamente una causa de rechazo.
**Actor**: Administrador
**Precondición**: EM = "Enviado al Administrador" \| "Visto por el Administrador".
**Comportamiento esperado**: El sistema cambia el EM a "Rechazado" e inserta la causa en el histórico de rechazos.
**Criterio de aceptación**: Dada una petición en EM "Visto por el Administrador", cuando el Administrador la rechaza indicando una causa, entonces el EM pasa a "Rechazado" y la causa queda registrada.
**Prioridad**: Alta
**Origen**: Doc. base, acción "Rechazar Petición"; `SentRequestsMgr.rejectSentRequest()`
**Nivel de confianza**: CONFIRMADO

### CD-RF-010: Cancelación de petición enviada

**Descripción**: El sistema debe permitir a un Administrador solicitar la cancelación de una petición en EM "Enviado a la Operadora" y Estado de Flujo "Activo", enviando el fichero de cancelación a la operadora.
**Actor**: Administrador
**Precondición**: EM = "Enviado a la Operadora"; Estado de Flujo = "Activo".
**Comportamiento esperado**: El sistema cambia el Estado de Flujo a "Cancel Enviado".
**Criterio de aceptación**: Dada una petición en Estado de Flujo "Activo", cuando el Administrador solicita la cancelación, entonces el Estado de Flujo pasa a "Cancel Enviado".
**Prioridad**: Media
**Origen**: Doc. base, acción "Cancelación de Petición"
**Nivel de confianza**: CONFIRMADO

### CD-RF-011: Solicitud de estado ampliada

**Descripción**: El sistema debe permitir a un Administrador solicitar el estado de una petición en EM "Enviado a la Operadora" desde el momento del envío, no solo tras la primera respuesta de la operadora.
**Actor**: Administrador
**Precondición**: EM = "Enviado a la Operadora".
**Comportamiento esperado**: El sistema envía la solicitud de estado a la operadora.
**Criterio de aceptación**: Dada una petición recién enviada a la operadora (sin respuesta previa), cuando el Administrador solicita el estado, entonces el sistema permite la acción.
**Prioridad**: Media
**Origen**: Corrección Fase 2 CD-RF1
**Nivel de confianza**: CONFIRMADO

### CD-RF-012: Eliminación de petición

**Descripción**: El sistema debe permitir a un Administrador eliminar (lógicamente) una petición en EM "Visto por el Administrador", "Enviado al Administrador" o "Rechazado".
**Actor**: Administrador
**Precondición**: EM = "Visto por el Administrador" \| "Enviado al Administrador" \| "Rechazado".
**Comportamiento esperado**: El sistema marca la petición como eliminada y deja de mostrarla en los listados activos.
**Criterio de aceptación**: Dada una petición en EM "Rechazado", cuando el Administrador la elimina, entonces deja de aparecer en el listado de peticiones activas.
**Prioridad**: Media
**Origen**: Doc. base, acción "Eliminar petición"
**Nivel de confianza**: CONFIRMADO

### CD-RF-013: Histórico de la petición

**Descripción**: El sistema debe mostrar, en todos los estados, el histórico cronológico de eventos de una petición de CD.
**Actor**: Operador, Administrador
**Precondición**: Ninguna.
**Comportamiento esperado**: El sistema lista los eventos con fecha, usuario o "Sistema" y descripción.
**Criterio de aceptación**: Dada cualquier petición de CD, cuando el usuario abre "Histórico", entonces se muestran todos los eventos registrados, incluidos los automáticos.
**Prioridad**: Media
**Origen**: Doc. base, acción "Visualizar Histórico"; `HistoricalFlowStateBean.java`; Figma HISTORICO
**Nivel de confianza**: CONFIRMADO

### CD-RF-014: Descarga unificada de adjuntos y ficheros Excel

**Descripción**: El sistema debe unificar en una sola acción la descarga de los archivos adjuntos y la descarga de los ficheros Excel de una petición.
**Actor**: Operador, Administrador
**Precondición**: EM distinto de "Borrador".
**Comportamiento esperado**: Una única acción entrega ambos tipos de fichero.
**Criterio de aceptación**: Dada una petición en EM "Confirmado", cuando el usuario selecciona "Descargar", entonces obtiene tanto los adjuntos como el Excel en una sola operación.
**Prioridad**: Media
**Origen**: Nueva Funcionalidad CD-RF4
**Nivel de confianza**: CONFIRMADO como requisito; SUPUESTO en el detalle exacto de la interfaz unificada (pendiente de definir el frontal)

### CD-RF-015: Disponibilidad de descarga ampliada

**Descripción**: El sistema debe permitir la descarga de ficheros adjuntos/Excel en cualquier EM salvo "Borrador".
**Actor**: Operador, Administrador
**Precondición**: EM distinto de "Borrador".
**Comportamiento esperado**: La acción está disponible salvo en "Borrador".
**Criterio de aceptación**: Dada una petición en EM "Activo", cuando el usuario intenta descargar, entonces el sistema lo permite (a diferencia del comportamiento de SIGMA2, que lo impedía en ese EM).
**Prioridad**: Media
**Origen**: Corrección Fase 1 CD-RF3
**Nivel de confianza**: CONFIRMADO

### CD-RF-016: Exportación a SILC

**Descripción**: El sistema debe permitir a un Administrador exportar a SILC una petición de CD que cumpla EM "Enviado al CSP", Estado de Flujo "Cerrado", LEA con centro de monitorización SILC y tipo de petición de localización.
**Actor**: Administrador
**Precondición**: Ver CD-RN-015.
**Comportamiento esperado**: El sistema envía la información a SILC y marca la petición como exportada.
**Criterio de aceptación**: Dada una petición que cumple las tres condiciones, cuando el Administrador exporta a SILC, entonces la petición queda marcada como "Cerrado y exportado a SILC".
**Prioridad**: Media
**Origen**: Doc. base, acción "Exportar a SILC"
**Nivel de confianza**: CONFIRMADO

### CD-RF-017: Procesamiento automático de comunicaciones de la operadora

**Actor**: Sistema
**Descripción**: El sistema debe aplicar automáticamente la transición de Estado de Flujo correspondiente al recibir cada tipo de fichero de la operadora (`rqAck`→Activo, `rpMsg` incompleto→Respuesta Incompleta Recibida, `rpMsg` completo→Respuesta Completa Recibida, `cclAck`→Cerrado(Cancelado), `errMsg`→Cerrado(Error), `rpMsg status:failed`→Cerrado(Rechazado)), validando la transición contra la matriz de CD-RN-006.
**Precondición**: Existe una petición en espera de comunicación.
**Comportamiento esperado**: El sistema identifica la petición por `RequestNumber` y aplica la transición.
**Criterio de aceptación**: Dado un fichero `rqAck` recibido para una petición en Estado de Flujo "Enviado", cuando se procesa, entonces el Estado de Flujo pasa a "Activo".
**Prioridad**: Alta
**Origen**: `ConservaciónDatos_Estados_SIGMA_3.0_v1.4.md`; `SentRequestsMgr.java`
**Nivel de confianza**: CONFIRMADO

### CD-RF-018: Histórico de causas de rechazo en modelo de datos

**Descripción**: El sistema debe conservar en el modelo de datos todas las causas de rechazo de una petición, no solo la más reciente, aunque su visualización quede excluida de esta versión.
**Actor**: Sistema
**Precondición**: Se rechaza una petición más de una vez a lo largo de su ciclo de vida.
**Comportamiento esperado**: El sistema inserta un nuevo registro histórico en cada rechazo, sin sobrescribir los anteriores.
**Criterio de aceptación**: Dada una petición rechazada dos veces en su ciclo de vida, cuando se consulta el modelo de datos, entonces existen dos registros de causa de rechazo distintos.
**Prioridad**: Baja
**Origen**: Nueva Funcionalidad CD-RF13
**Nivel de confianza**: CONFIRMADO como requisito de modelo; visualización EXPLÍCITAMENTE EXCLUIDA

### CD-RF-019: Columna NIV en listados

**Descripción**: El sistema debe mostrar una columna con el NIV en todos los listados de peticiones de CD.
**Actor**: Operador, Administrador
**Precondición**: Ninguna.
**Comportamiento esperado**: El listado incluye la columna NIV.
**Criterio de aceptación**: Dado el listado de peticiones de CD, cuando se visualiza, entonces incluye una columna con el NIV de cada petición.
**Prioridad**: Baja
**Origen**: Corrección Fase 2, Generales RF1
**Nivel de confianza**: CONFIRMADO

### CD-RF-020: Desestimar petición rechazada (rol Operador)

**Descripción**: El sistema debe permitir a un Operador marcar como "Desestimada" una petición que un Administrador haya rechazado, sin pasar por edición.
**Actor**: Operador
**Precondición**: EM = "Rechazado".
**Comportamiento esperado**: El sistema cambia el estado de la petición a "Desestimada".
**Criterio de aceptación**: Dada una petición en EM "Rechazado", cuando el Operador selecciona "Desestimar", entonces la petición queda marcada como "Desestimada".
**Prioridad**: Baja
**Origen**: Nueva Funcionalidad CD-RF9
**Nivel de confianza**: SUPUESTO — funcionalidad nueva sin desarrollo de referencia
**Notas de validación**: ¿Es reversible? ¿Cómo se refleja en los listados y en el histórico? ¿Convive "Desestimada" con el modelo de Estado de Monitorización existente o es un estado independiente?

---

## 8. Requisitos No Funcionales

### CD-RNF-001: Bloqueo de edición concurrente

**Descripción**: El sistema debe impedir que dos usuarios editen simultáneamente la misma petición de CD.
**Origen**: Doc. Estados, "Estado Editando"; campo `EDITING_USER_NAME`
**Nivel de confianza**: CONFIRMADO

### CD-RNF-002: Trazabilidad de acciones administrativas

**Descripción**: Toda acción que cambie el Estado de Monitorización o el Estado de Flujo de una petición debe quedar registrada en su histórico con usuario (o "Sistema") y fecha/hora.
**Origen**: `HistoricalFlowStateBean.java`
**Nivel de confianza**: CONFIRMADO

### CD-RNF-003: Multi-organización (CNP/GC)

**Descripción**: El sistema debe adaptar la visibilidad de determinados campos (NIV, Código de Grupo) según la organización del usuario (CNP o GC), sin duplicar lógica de negocio específica por organización fuera de la visibilidad de campos.
**Origen**: Doc. base RF1/RF2; código `Constants.ORG_GC`/`ORG_DGP`
**Nivel de confianza**: CONFIRMADO

---

## 9. Interfaces del Sistema

### 9.1 Interfaces de usuario

- **Detalle/Vista General de petición de CD**: bloques "Datos del Mandamiento Judicial", "Datos de la Petición" y "Datos Adicionales de la Petición", con acciones Editar, Descargar, Histórico y Nueva Incidencia. Confirmado en `screenshots/conservacion_datos_VISTA_GENERAL.png`.
- **Edición de petición de CD**: mismos bloques con los campos editables habilitados según CD-RN-012/CD-RN-013, y acciones Cancelar/Guardar cambios. Confirmado en `screenshots/conservacion_datos_EDICION.png`.
- **Histórico de petición**: modal con línea de tiempo de eventos. Confirmado en `screenshots/conservacion_datos_HISTORICO.png`; ver reserva de la sección 4.3 sobre los actores mostrados.
- **Listado embebido de peticiones de CD dentro del Mandamiento Judicial**: pestaña "Conservación (N)" en el detalle del Mandamiento Judicial, con indicador de estado por fila. Confirmado en `screenshots/conservacion_datos_ESTADOS_en_MandamientoJudicial.png`. **SUPUESTO**: los valores de estado observados en esa vista ("Activo", "Tramitado", "Pendiente") no cubren la totalidad de los EM/Estados de Flujo documentados en la sección 3.1; se desconoce si se trata de un indicador simplificado/agregado o de un subconjunto de estados. Pendiente de validación con el equipo de diseño.

### 9.2 Interfaces con sistemas externos

| Interfaz | Dirección | Datos intercambiados | Nivel de confianza |
|---|---|---|---|
| Operadora de telecomunicaciones (CSP) | Bidireccional | Envío: `rqMsg` (solicitud), `ccMsg` (cancelación), `errMsg` (error detectado por SIGMA), petición de estado. Recepción: `rqAck`, `rpMsg` (parcial/completo), `cclAck`, `errMsg` (error de la operadora) | CONFIRMADO en existencia y en el efecto sobre el Estado de Flujo (CD-RN-006); INFERIDO en el protocolo/formato exacto de transporte |
| SILC | Salida | Datos de peticiones de localización cerradas | CONFIRMADO en existencia y condiciones de disparo; SUPUESTO en el mecanismo de confirmación de recepción (pendiente, Nueva Funcionalidad CD-RF5) |
| RX | No determinado | No determinado | INFORMACIÓN INSUFICIENTE — mencionado en Nueva Funcionalidad (Mandamientos Judiciales RF... ver documento de ese módulo) sin detalle aplicable a CD en las fuentes analizadas |

### 9.3 Formatos de entrada y salida de datos

Ver los formatos de campo por TDA detallados en CU-001/CD-RF-002, y el formato del NIV en CD-RN-002. El número de petición (`RequestNumber`) sigue un formato de 5 segmentos separados por guion bajo (confirmado visualmente en Figma como `DGPA3_ADE_S9Z01_000001_25`); el código fuente valida este formato exigiendo exactamente 7 segmentos al derivar el número de petición desde el nombre de fichero recibido de la operadora (`SentRequestsMgr.getRequestNumberByFileName()`). **CONFLICTO/SUPUESTO**: el número de segmentos observado en Figma (5) no coincide con el exigido por el código para los ficheros de operadora (7); se desconoce si ambos formatos coexisten para propósitos distintos (identificador visible al usuario vs. nombre de fichero técnico) o si se trata de una inconsistencia a resolver.

---

## 10. Criterios de Aceptación

Los criterios de aceptación específicos de cada requisito funcional se detallan en la sección 7, en el campo "Criterio de aceptación" de cada CD-RF. A nivel de módulo:

- El módulo se considera funcionalmente completo para SIGMA3 cuando se han implementado todos los CD-RF con nivel de confianza CONFIRMADO, y se han resuelto o trasladado a una decisión explícita de negocio los puntos marcados como CONFLICTO (CD-RN-013, formato de `RequestNumber` en 9.3) y SUPUESTO (CD-RN-014, CD-RN-021, CD-RN-022, CD-RF-020).
- **Información insuficiente identificada**: comportamiento del sistema si la operadora no responde a una solicitud de estado (CU-006, FE-01); protocolo/formato técnico exacto de la integración con las operadoras y con RX (sección 9.2); detalle de la organización `PFN` no cubierta por los documentos fuente (sección 3.2).

---

## 11. Glosario del Dominio

| Término | Definición | Variantes/sinónimos detectados |
|---|---|---|
| CD | Conservación de Datos | — |
| MJ | Mandamiento Judicial | Warrant (código) |
| TDA | Tipo de Dato Aportado | Dato Aportado |
| EM | Estado de Monitorización | `RDHI_STATE` (código) |
| Estado del Flujo | Estado de la comunicación técnica con la operadora | `FLOW_STATE_ID` (código) |
| NIV | Número de Identificación de la investigación/Vehículo asociado al Mandamiento Judicial (formato de 10 caracteres) | — |
| CSP | Operadora de telecomunicaciones destinataria de la petición | Operadora |
| SILC | Sistema externo de destino de exportación de peticiones de localización cerradas | — |
| CNP | Cuerpo Nacional de Policía (una de las dos organizaciones/clientes) | `DGP` (identificador de organización en código) |
| GC | Guardia Civil (la otra organización/cliente) | — |
| PFN | Organización adicional presente en el código de SIGMA2, sin cobertura en los documentos funcionales analizados para este módulo | — |
| Diligencia Previa | Procedimiento judicial al que se vincula el Mandamiento Judicial y, por herencia, la petición de CD | `DILIG_PREV_ID` (código) |
| Código de Grupo | Identificador del grupo/unidad investigadora al que pertenece la petición | Grupo (literal previo, corregido) |
| Localidad | Municipio del juzgado o del domicilio de instalación/facturación | Ciudad (literal previo, corregido) |
| rqMsg / rqAck / rpMsg / ccMsg / cclAck / errMsg | Tipos de fichero XML intercambiados con la operadora que disparan transiciones del Estado del Flujo | — |
| Editando | Estado transitorio que bloquea la petición para otros usuarios mientras se edita | — |
| Desestimar | Nueva funcionalidad (SUPUESTO) por la que un Operador descarta una petición rechazada sin editarla | — |

---

## 12. Apéndices

### 12.1 Fuentes de código fuente SIGMA2 analizadas

- `desarrollo/src/RdhiBeanControlLayer/src/hibernateBeans/SentRequestsBean.java`
- `desarrollo/src/RdhiBeanControlLayer/src/hibernateBeans/FlowStatesBean.java`
- `desarrollo/src/RdhiBeanControlLayer/src/hibernateBeans/HistoricalFlowStateBean.java`
- `desarrollo/src/RdhiBeanControlLayer/src/hibernateBeans/RejectionCausesBean.java`
- `desarrollo/src/RdhiBeanControlLayer/src/hibernateBeans/WarrantsBean.java`
- `desarrollo/src/RdhiBeanControlLayer/src/hibernateBeans/CatalogueRequestsBean.java`
- `desarrollo/src/RdhiBeanControlLayer/src/hibernateBeans/ServicesBean.java`
- `desarrollo/src/RdhiManagerControlLayer/src/managers/SentRequestsMgr.java`
- `desarrollo/src/RdhiManagerControlLayer/src/managers/NewRequestMgr.java`
- `desarrollo/src/RdhiTools/src/utilities/constants/Constants.java`
- `desarrollo/src/RdhiTools/src/utilities/constants/ADConstants.java`
- Listado de servlets de `desarrollo/src/RdhiControlModule/src/servlets/` (search, load, save, send, update, delete, util) relacionados con `SentRequests`, `FlowState` y `Warrant`, explorado por nombre para confirmar la existencia de cada operación descrita en las secciones 5 y 7, sin lectura línea a línea exhaustiva de los ~150 gestores de validación por tipo de campo/petición del paquete `RdhiManagerControlLayer/src/managers/RequestConstraints/` (existencia confirmada, contenido individual no auditado por su volumen).

### 12.2 Documentación funcional previa analizada

- `ConservacionDatos_AnalisisFuncional_SIGMA_3.0_v1.6.md` (leído íntegro)
- `ConservaciónDatos_Estados_SIGMA_3.0_v1.4.md` (leído íntegro)
- `CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.6.md` — secciones "Conservación de Datos" (Fase 1 y Fase 2) y "Generales a todos los módulos" (Fase 1 y Fase 2); resto del documento fuera de alcance
- `NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.10.md` — sección "Conservación de Datos" y "Generales a todos los módulos"; resto del documento fuera de alcance

### 12.3 Puntos pendientes de validación (consolidado)

1. CD-RN-013/CD-RF-007: conflicto entre el texto de la corrección (bloquear Servicio, Dato Aportado y Petición del Catálogo) y el diseño Figma de edición (Servicio se muestra editable).
2. Sección 9.3: conflicto entre el formato de `RequestNumber` visible en Figma (5 segmentos) y el exigido por el código para ficheros de operadora (7 segmentos).
3. CD-RN-014/RN-021/RN-022, CD-RF-020: funcionalidades nuevas sin desarrollo de referencia en SIGMA2 (validación de petición anterior relacionada con Salvaguardas, desestimar, programar envíos por lotes).
4. Sección 4.3: actores no reconocidos ("Traductor789", "Supervisor101") en la captura Figma de histórico.
5. Sección 3.2: organización `PFN` presente en código sin cobertura documental para este módulo.
6. CU-006/CD-RF-011: comportamiento del sistema ante falta de respuesta de la operadora a una solicitud de estado.
7. CD-RN-007: alcance exacto de la desaparición/retención interna del estado "Cerrado" tras la corrección de "Respuesta Completa Recibida".

---

**Fin del Documento Funcional**
