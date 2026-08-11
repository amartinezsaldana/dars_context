# INFORME — Generación de Documentación Funcional: Módulo Conservación de Datos (SIGMA 3.0)

Fecha de generación: 2026/08/04
Copiloto: `d-generate-docs`
Alcance encargado: módulo funcional "Conservación de Datos" (petición de CD, su relación con el Mandamiento Judicial, su doble modelo de estados y las acciones de gestión sobre ella), en exclusiva. Se omitió el paso de integración externa/Playwright del flujo de trabajo por no existir URL ni entorno accesible para este encargo.

---

## 1. Análisis de Fuentes Realizado

### 1.1 Fuentes analizadas

| Fuente | Tipo | Ficheros/rutas |
|---|---|---|
| Documentación funcional base SIGMA2/SIGMA3 | Documentación funcional (Markdown) | `DocFuncional/Conservación de datos/ConservacionDatos_AnalisisFuncional_SIGMA_3.0_v1.6.md`, `ConservaciónDatos_Estados_SIGMA_3.0_v1.4.md` (ambos leídos íntegros) |
| Correcciones adicionales para SIGMA3 (documento transversal a todos los módulos) | Documentación funcional | `DocFuncional/Conservación de datos/CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.6.md` — extraídas y aplicadas únicamente las secciones "Conservación de Datos" (Fase 1 y Fase 2) y "Generales a todos los módulos" (Fase 1 y Fase 2); resto del documento (Mandamientos Judiciales, Prealtas, Oficios, Lecrim, Evidencias Legales, Salvaguardas, Intervenciones) fuera de alcance |
| Nuevas funcionalidades para SIGMA3/versiones posteriores (documento transversal) | Documentación funcional | `DocFuncional/Conservación de datos/NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.10.md` — extraídas y aplicadas únicamente las secciones "Conservación de Datos" y "Generales a todos los módulos"; resto fuera de alcance |
| Diseño Figma SIGMA3 | Captura de pantalla de UI (diseño objetivo) | `screenshots/conservacion_datos_VISTA_GENERAL.png`, `conservacion_datos_EDICION.png`, `conservacion_datos_HISTORICO.png`, `conservacion_datos_ESTADOS_en_MandamientoJudicial.png` (las 4 analizadas con visión) |
| Código fuente SIGMA2 | Código fuente Java | Ver detalle en 1.2 |

**Nota sobre documentos transversales**: se verificó que `CorrecionesAdicionales_AnálisisFuncional_SIGMA 3.0_v1.6.md` y `NuevasFuncionalidades_AnálisisFuncional_SIGMA 3.0_v1.10.md`, ambos ubicados dentro de `DocFuncional/Conservación de datos/`, son copias idénticas (verificado con `diff`, sin diferencias) de los documentos completos que existen en las carpetas raíz `DocFuncional/Correcciones adicionales/` y `DocFuncional/Nuevas Funcionalidades/`. No son documentos recortados para este módulo, sino el documento íntegro del programa SIGMA3 que cubre todos los módulos por secciones. Se localizaron mediante sus cabeceras (`### Conservación de Datos` / `## Conservación de Datos` y `### Generales a todos los módulos` / `## Generales a todos los módulos`) las secciones aplicables a este encargo y se ignoró explícitamente el resto.

### 1.2 Código fuente SIGMA2 analizado

Búsqueda inicial por palabras clave de dominio ("Rdhi", "CD", "SentRequests", "FlowState") sobre `desarrollo/src/*`, seguida de lectura de las clases representativas de cada capa para confirmar el comportamiento real:

- Módulo de UI/servlets: `RdhiControlModule/src/servlets/` (subcarpetas `search`, `load`, `save`, `send`, `update`, `delete`, `util`); se confirmó por nombre la existencia de cada operación descrita en el documento (`SaveNewRequestServlet`, `LoadSentRequestServlet`, `LoadGridSentRequestsServlet`, `UpdateRequestRdhiStateServlet`, `UpdateFlowStateServlet`, `DeleteSentRequestServlet`, `SendXmlRequestServlet`, `SaveCancelRequestServlet`, `SaveGetStatusRequestServlet`, `RejectRequestServlet`, `LoadHistoricalFlowStateServlet`, entre otras).
- Capa de dominio: `RdhiBeanControlLayer/src/hibernateBeans/SentRequestsBean.java` (entidad principal de la petición de CD, tabla `SENT_REQUESTS`), `FlowStatesBean.java`, `HistoricalFlowStateBean.java`, `RejectionCausesBean.java`, `WarrantsBean.java` (Mandamiento Judicial, relación con la petición vía `DILIG_PREV_ID`/`WARRANT_ATTACHMENT_ID`), `CatalogueRequestsBean.java`, `ServicesBean.java` — todos leídos íntegros.
- Capa de gestión de negocio: `RdhiManagerControlLayer/src/managers/SentRequestsMgr.java` (parcial, ~1100 de 1537 líneas, incluyendo el método `isflowStateChangeCorrect()` con la matriz completa de transiciones válidas del Estado de Flujo) y `NewRequestMgr.java` (íntegro; lógica de alta de petición, herencia de Código de Grupo/Diligencia Previa desde el Mandamiento, determinación del Estado de Monitorización inicial según permiso del usuario).
- Constantes de negocio: `RdhiTools/src/utilities/constants/Constants.java` (valores numéricos exactos de `FLOW_STATE_ID` y `RDHI_STATE`, verificados con `grep` forzando modo texto por estar el fichero en codificación ISO-8859 con saltos de línea CRLF) y `ADConstants.java` (constante `ACC_ROL_MJ_CONFIRMAR_PET_CD`, que confirma el mecanismo de permisos por rol que determina si una petición nueva se autoconfirma o queda pendiente de un Administrador).
- Se identificó, sin auditoría línea a línea por su volumen, la existencia de un paquete `RdhiManagerControlLayer/src/managers/RequestConstraints/` con del orden de 150 clases (`RequestConstraints1A01Mgr` … `RequestConstraints9Z01Mgr`), que evidencia un motor de validación de campos muy granular por tipo de petición del catálogo; su existencia se documenta como respaldo de CD-RF-002, sin desglosar cada regla individual.
- Se verificaron los identificadores de organización (`ORG_DGP`, `ORG_GC`, `ORG_PFN` en `Constants.java`) para contrastar con la distinción CNP/GC de la documentación funcional; se detectó que el código usa `DGP` como identificador de la organización que la documentación llama "CNP", y que existe una tercera organización (`PFN`) sin cobertura en los documentos funcionales de este módulo.

### 1.3 Metodología de análisis aplicada

1. Lectura completa de las instrucciones obligatorias (`d-generate-docs.md`, `generate-docs-standards.md`, `generate-docs-quality-verification.md`, `generate-docs-informe.md`).
2. Exploración de la estructura real de `desarrollo/src` para identificar los módulos Java candidatos (`RdhiControlModule`, `RdhiBeanControlLayer`, `RdhiDaoControlLayer`, `RdhiManagerControlLayer`, `RdhiTools`), verificando cada ruta y cada clase citada antes de darla por existente, tras detectar que un intento previo (agente en segundo plano) había fabricado rutas y contenido inexistentes.
3. Lectura íntegra de los dos documentos funcionales base de SIGMA2 para el módulo, y extracción dirigida (por cabecera de sección) de las partes de los dos documentos transversales de corrección/nueva funcionalidad aplicables a "Conservación de Datos".
4. Análisis visual (visión nativa) de las 4 capturas Figma de SIGMA3, contrastando cada campo y literal visible contra lo documentado en texto (confirmando, por ejemplo, que "Código de Grupo" y "Localidad" ya aparecen corregidos, y detectando la discrepancia sobre el bloqueo del campo "Servicio" en edición).
5. Lectura de clases representativas de cada capa del código (bean, manager, constantes) para extraer el modelo de estados real y las reglas de permisos, triangulando el resultado contra la documentación de estados y contra las capturas Figma.
6. Redacción del documento funcional siguiendo la estructura obligatoria de 12 secciones y los formatos estándar de caso de uso y requisito funcional, asignando nivel de confianza a cada elemento según el origen más fuerte disponible.
7. Autoevaluación crítica final según las 5 preguntas obligatorias (sección 8 de este informe).

### 1.4 Limitaciones encontradas durante el análisis

- No se auditó línea a línea el paquete `RequestConstraints` (~150 clases) del gestor de negocio por su volumen; se documenta su existencia y su función como motor de validación por tipo de campo, sin desglosar cada regla individual.
- No se leyó `SentRequestsMgr.java` en su totalidad (1537 líneas; se leyeron las primeras ~1100), por lo que reglas de negocio adicionales pudieran existir más adelante en el fichero, especialmente en torno a la generación de `InputField` por tipo de dato aportado (método `generateInputField`, cuyo inicio sí se revisó).
- No se ha explorado ninguna aplicación en ejecución ni se ha dispuesto de integración MCP/Playwright: todo el análisis de interfaz de usuario procede exclusivamente de las 4 capturas Figma estáticas.
- Los servidores MCP externos (Figma entre ellos) requieren autorización OAuth no disponible en esta sesión no interactiva; el análisis de Figma se realizó exclusivamente por lectura visual directa de los ficheros PNG proporcionados.
- No se localizó documentación técnica de la integración con las operadoras (protocolo, formato de transporte de los ficheros `rqMsg`/`rqAck`/`rpMsg`/`ccMsg`/`cclAck`/`errMsg`) ni con SILC/RX; su existencia y efecto sobre el Estado de Flujo se confirma en código y documentación, pero el detalle técnico de transporte queda fuera de las fuentes disponibles.
- La organización `PFN`, presente en el código, no está cubierta por ninguno de los documentos funcionales analizados para este módulo (que solo firman CNP y GC).

---

## 2. Descripción de Documentos Funcionales Generados

| Documento | Ruta | Ámbito |
|---|---|---|
| Documento funcional único | `DocFuncional_SIGMA3/Conservación de datos/docs/conservacion-datos-doc-funcional.md` | Petición de Conservación de Datos (CD): alta, edición, confirmación, rechazo, cancelación, eliminación, consulta de estado, histórico, descarga de adjuntos, exportación a SILC, recepción automática de comunicaciones de la operadora; relación con el Mandamiento Judicial contenedor y doble modelo de estados (Estado de Monitorización / Estado de Flujo) |

Se generó un único documento (no se dividió) porque toda la funcionalidad encargada gira en torno a una única entidad central (`SentRequestsBean`/petición de CD) y su ciclo de vida; no se identificaron sub-dominios con acoplamiento suficientemente bajo como para justificar ficheros separados, siguiendo el mismo criterio de proporcionalidad aplicado en el precedente del módulo Investigaciones.

**Estadísticas del documento generado:**
- Requisitos funcionales (RF): 20 (CD-RF-001 a CD-RF-020)
- Requisitos no funcionales (RNF): 3 (CD-RNF-001 a CD-RNF-003)
- Reglas de negocio (RN): 24 (CD-RN-001 a CD-RN-024)
- Casos de uso (CU): 12 (CU-001 a CU-012)
- Términos de glosario: 16

---

## 3. Distribución por Nivel de Confianza

Conteo sobre los 47 elementos numerados (20 RF + 24 RN + 3 RNF), tomando el nivel de confianza principal declarado en cada uno:

| Nivel | RF | RN | RNF | Total |
|---|---|---|---|---|
| CONFIRMADO | 16 | 19 | 3 | 38 |
| INFERIDO | 0 (como nivel principal; 1 RN tiene un matiz INFERIDO adicional) | 1 | 0 | 1 |
| SUPUESTO | 2 | 3 | 0 | 5 |
| CONFLICTO (requiere resolución antes de implementar) | 2 | 1 | 0 | 3 |
| **Total** | **20** | **24** | **3** | **47** |

Casos de uso (CU-001 a CU-012): 9 CONFIRMADO, 1 con CONFLICTO señalado (CU-002), 1 con reserva SUPUESTO parcial (CU-006), 1 SUPUESTO en su totalidad (CU-008).

### 3.1 Listado de elementos SUPUESTO o en CONFLICTO, con preguntas de validación pendientes

| ID | Elemento | Preguntas de validación |
|---|---|---|
| CD-RN-013 / CD-RF-007 (CONFLICTO) | Bloqueo de Servicio, Dato Aportado y Petición del Catálogo en edición | La corrección textual pide bloquear los tres campos; el diseño Figma de edición muestra "Servicio" como caja de texto editable. ¿Es un error de maquetación o el bloqueo de "Servicio" se descarta deliberadamente? |
| Sección 9.3 (CONFLICTO) | Formato de `RequestNumber` | Figma muestra un identificador de 5 segmentos (`DGPA3_ADE_S9Z01_000001_25`); el código exige 7 segmentos al derivar el número desde el nombre de fichero de la operadora. ¿Coexisten un identificador visible y un nombre de fichero técnico distintos, o hay una inconsistencia a resolver? |
| CD-RN-014 / CD-RF (validación de petición anterior relacionada) | Restricción de vínculo con Salvaguardas para el rol Operador | Funcionalidad nueva sin desarrollo de referencia. ¿Cómo se determina que un identificador "pertenece a Salvaguardas"? ¿Validación en el propio formulario o contra un catálogo de identificadores? |
| CD-RN-021 | Restricción de "Eliminar petición" al rol Administrador tras implementar "Desestimar" | Depende de que "Desestimar" (CD-RF-020) se implemente primero; ¿hay una fecha o versión objetivo para esta dependencia? |
| CD-RN-022 | Programación de envíos de peticiones por lotes | Número de peticiones por lote y periodo entre lotes pendientes de definir por el cliente. |
| CD-RF-020 / CU-008 | Funcionalidad "Desestimar" (rol Operador) | ¿Es reversible? ¿Cómo se refleja en listados e histórico? ¿Es un valor nuevo de Estado de Monitorización o un estado independiente? |
| CU-006 / CD-RF-011 | Comportamiento ante falta de respuesta de la operadora a una solicitud de estado | No documentado; sin mecanismo de reintento o aviso conocido. |
| CD-RN-007 | Retención interna del estado "Cerrado" tras recibir respuesta completa | ¿El estado "Cerrado" desaparece del modelo o se mantiene como subestado técnico no visible tras la corrección? |
| Sección 4.3 | Actores "Traductor789"/"Supervisor101" en la captura Figma de histórico | ¿Contenido de maquetación genérico reutilizado de otra pantalla, o indicio de actores adicionales no comunicados en el encargo? |

---

## 4. Conflictos e Información Insuficiente Detectados

### 4.1 Diferencias SIGMA2 (código/documentación base) → SIGMA3 (correcciones, nuevas funcionalidades, Figma) — evolución, no conflicto entre fuentes de igual peso

1. **Descarga de adjuntos/Excel**: SIGMA2 la restringía en los EM "Borrador", "Enviado CSP" y "Activo"; la corrección de Fase 1 la amplía a todos los EM salvo "Borrador". Cambio de comportamiento explícito y documentado, aplicado como requisito vigente (CD-RN-011).
2. **Ubicación del NIV**: en SIGMA2 el NIV vivía en el bloque "Datos de la petición"; la corrección de Fase 1 lo traslada al bloque "Datos del Mandamiento Judicial". Confirmado también visualmente en Figma. Aplicado como requisito vigente (CD-RN-002).
3. **Estado de Flujo "Respuesta Completa Recibida"**: en SIGMA2 era transitorio y pasaba inmediatamente a "Cerrado"; la corrección de Fase 2 solicita que deje de transicionar automáticamente. Aplicado como requisito de cambio (CD-RN-007), con el detalle de implementación exacto marcado como INFERIDO.
4. **Edición de Servicio/Dato Aportado/Petición del Catálogo**: en SIGMA2 se podían cambiar libremente en edición (rompiendo la trazabilidad); la Nueva Funcionalidad CD-RF12 pide bloquearlos. Aplicado como requisito vigente, con la salvedad de CONFLICTO señalada en 3.1 respecto al diseño Figma.
5. **Alcance de "Solicitar estado de Petición"**: en SIGMA2 solo aplicaba tras la primera respuesta de la operadora; la corrección de Fase 2 lo amplía a desde el envío. Aplicado como requisito vigente (CD-RN-009).

### 4.2 Información insuficiente (declarada explícitamente en las fuentes o detectada por ausencia de datos)

- Protocolo y formato técnico exacto de la integración con las operadoras de telecomunicaciones y con SILC/RX: se confirma su existencia y su efecto sobre el modelo de estados, pero no el detalle de transporte.
- Comportamiento del sistema ante la falta de respuesta de una operadora a una solicitud de estado.
- Parámetros exactos de la futura programación de envíos por lotes (CD-RN-022).
- Mecanismo exacto de la futura restricción de vínculo con peticiones de Salvaguardas para el rol Operador (CD-RN-014).
- Comportamiento y reversibilidad de la futura funcionalidad "Desestimar" (CD-RF-020).
- Cobertura funcional de la organización `PFN`, presente en código pero no en los documentos fuente de este módulo.

No se han detectado contradicciones internas entre los propios requisitos del documento generado; los puntos marcados como CONFLICTO lo son entre una fuente textual (corrección/nueva funcionalidad) y una fuente visual (diseño Figma), y se han documentado como tales sin resolverlos arbitrariamente a favor de una u otra.

---

## 5. Glosario Global del Dominio

Ver sección 11 del documento funcional (`conservacion-datos-doc-funcional.md`) para el glosario completo de 16 términos, incluyendo las variantes detectadas: "Grupo"→"Código de Grupo" y "Ciudad"→"Localidad" (evolución terminológica por corrección), `RDHI_STATE` (código)↔Estado de Monitorización (funcional), `FLOW_STATE_ID` (código)↔Estado del Flujo (funcional), `DGP` (identificador de organización en código)↔CNP (término funcional).

---

## 6. Estructura de Archivos y Estadísticas

```
DocFuncional_SIGMA3/Conservación de datos/
├── INFORME.md
└── docs/
    └── conservacion-datos-doc-funcional.md
```

- Documentos funcionales generados: 1
- Requisitos funcionales totales: 20
- Requisitos no funcionales totales: 3
- Reglas de negocio totales: 24
- Casos de uso totales: 12
- Cobertura estimada del módulo encargado: alta para el modelo de estados y las acciones de gestión sobre una petición ya existente (triangulación sólida entre documentación base, correcciones/nuevas funcionalidades y código); media para las nuevas funcionalidades sin desarrollo de referencia (desestimar, envío por lotes, restricción de petición relacionada con Salvaguardas); media-baja para el detalle técnico de la integración con operadoras/SILC/RX (confirmada su existencia y efecto funcional, no su protocolo de transporte).

---

## 7. Recomendaciones para el Equipo

1. **Validación prioritaria**: resolver el conflicto entre el texto de la corrección "Editar CD" (CD-RF12, bloqueo de Servicio/Dato Aportado/Petición del Catálogo) y el diseño Figma de edición, que muestra "Servicio" como editable; y aclarar el formato definitivo de `RequestNumber` (5 vs. 7 segmentos) antes de fijar el modelo de datos de SIGMA3.
2. **Áreas que necesitan mayor investigación**: definición funcional completa de "Desestimar" (CD-RF-020); parámetros de la programación de envíos por lotes (CD-RN-022); mecanismo de validación de "petición anterior relacionada" contra Salvaguardas (CD-RN-014); cobertura de la organización `PFN` en este módulo.
3. **Mejoras sobre la documentación existente**: los documentos de "Correcciones Adicionales" y "Nuevas Funcionalidades" son transversales a todo SIGMA3 y no están particionados por módulo en ficheros independientes; para futuras generaciones de documentación por módulo se recomienda extraer y mantener versionadas las secciones relevantes de cada módulo por separado, reduciendo el riesgo de que un agente (humano o automático) las interprete erróneamente como documentos ya acotados al módulo.
4. **Próximos pasos recomendados**: (a) validar con el equipo de diseño las discrepancias señaladas en la sección 3.1; (b) confirmar el protocolo técnico de integración con operadoras y SILC con el equipo de arquitectura; (c) priorizar, junto al cliente, cuáles de las nuevas funcionalidades sin desarrollo de referencia entran en el alcance de SIGMA 3.0 frente a una versión posterior, dado que el propio documento de Nuevas Funcionalidades las presenta como pendientes de priorización.

---

## 8. Autoevaluación Crítica (obligatoria)

1. **¿Podría un equipo de QA generar casos de prueba directamente a partir de este documento sin necesidad de información adicional?** En su mayoría sí: los 20 RF incluyen criterio de aceptación en formato Dado/Cuando/Entonces y los 12 CU documentan flujo principal, alternativos y de error. Los casos marcados CONFLICTO o SUPUESTO (CD-RF-007, CD-RF-011, CD-RF-020) requieren la validación señalada en 3.1 antes de convertirse en un caso de prueba definitivo, y así se ha indicado explícitamente en cada uno.
2. **¿Podría un desarrollador implementar la funcionalidad documentada sin ambigüedad?** Para los elementos CONFIRMADO, sí, incluyendo la matriz exacta de transiciones de estado (CD-RN-006) verificada contra el código. Para los elementos SUPUESTO (funcionalidades nuevas sin desarrollo de referencia), no sin antes resolver las preguntas de validación listadas.
3. **¿Todos los requisitos de nivel SUPUESTO están claramente identificados y tienen preguntas de validación?** Sí, ver sección 3.1 de este informe y el campo "Notas de validación" de cada RF/RN afectado en el documento funcional.
4. **¿Existe algún requisito funcional que no pueda verificarse con una prueba?** No; incluso los marcados SUPUESTO (p. ej. CD-RF-020) tienen un criterio de aceptación provisional utilizable como borrador, condicionado a resolver sus preguntas pendientes.
5. **¿Hay información contradictoria entre fuentes que no haya sido documentada como conflicto?** No se ha detectado ninguna adicional a las señaladas en la sección 4.1 (tratadas como evolución) y en la sección 3.1 (tratadas explícitamente como CONFLICTO).

**Conclusión**: el documento cumple los criterios de calidad obligatorios de `generate-docs-quality-verification.md`. Todas las limitaciones y conflictos detectados están documentados explícitamente y no comprometen la accionabilidad del resto del documento.

---

**Fin del INFORME**

