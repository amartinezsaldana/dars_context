# INFORME — Generación de Documentación Funcional: Módulo Investigaciones (SIGMA 3.0)

Fecha de generación: 2026/07/29
Copiloto: `d-generate-docs`
Alcance encargado: módulo funcional "Investigaciones" (entidad Investigación/NIV, Diligencia Judicial, Equipo de Investigación Judicial, permisos entre grupos), en exclusiva. Se omitió el paso de integración externa/Playwright del flujo de trabajo por no existir URL ni entorno accesible para este encargo.

---

## 1. Análisis de Fuentes Realizado

### 1.1 Fuentes analizadas

| Fuente | Tipo | Ficheros/rutas |
|---|---|---|
| Documentación funcional previa SIGMA2/SIGMA3 (serie "Investigaciones/Diligencias Judiciales") | Documentación funcional (Markdown, ~1 por versión) | `DocFuncional/Investigaciones/1.Investigaciones_DiligenciasJudiciales_v1.3.md`, `v1.4.md`, `v1.5.md` (leídos íntegros) |
| Documentación funcional previa, terminología anterior ("Procedimiento Judicial/Diligencias Previas") | Documentación funcional (histórico) | `DocFuncional/Investigaciones/1. ProcedimientoJudicial_DiligenciaPrevias_RequisitoFuncional_v1.md`, `v1 1.md`, `v1 2.md` (leídos íntegros) |
| Documento complementario NIV | Documentación funcional | `DocFuncional/Investigaciones/NIV.md` (leído íntegro) |
| Diagramas de clases embebidos | Imagen (diagrama) | `1.Investigaciones_DiligenciasJudiciales_v1.5_images/image_rId16.png` e `image_rId17.png` (analizados con visión) |
| Diseño Figma SIGMA3 | Captura de pantalla de UI (diseño objetivo) | `screenshots/Dashboard_Investigaciones.png`, `Detalle_Investigacion.png`, `Diligencias_invetigacion_desplegadas.png`, `Detalle_documento_de_una_investigacion.png` (analizados con visión) |
| Código fuente SIGMA2 | Código fuente Java/JavaScript/SQL | Ver detalle en 1.2 |

### 1.2 Código fuente SIGMA2 analizado

Búsqueda inicial por palabras clave de dominio sobre `desarrollo/src/*` seguida de lectura de clases representativas para confirmar/corregir las hipótesis de módulos candidatos:

- Búsqueda exhaustiva de "Investigacion"/"Investigation" en todo `src/**/*.java`: **sin resultados**. Hallazgo clave: la entidad "Investigación" no existe en el código de SIGMA2.
- Búsqueda de "ProcedimientoJudicial", "DiligenciaPrevia", "GrupoInvestigador" como identificadores: sin resultados directos; se confirmó que la implementación usa nombres en inglés (`Warrant` = Mandamiento Judicial, `Court` = Juzgado) y el nombre heredado `DiligenciasPrevias` (tabla `DILIGENCIAS_PREVIAS`).
- Ficheros leídos en detalle: `RdhiBeanControlLayer/src/hibernateBeans/DiligenciasPreviasBean.java`, `RdhiManagerControlLayer/src/managers/DiligenciasPreviasMgr.java`, `RdhiDaoControlLayer/src/customDaos/CustomDiligenciasPreviasDAO.java`, `UserManagerLayer/src/managers/UserReqPermissionsMgr.java`, `RdhiBeanControlLayer/src/hibernateBeans/UserReqPermissionsBean.java`, `RdhiBeanControlLayer/src/hibernateBeans/{SentRequestsBean,Hi1RequestsBean,PrealtaRequestsBean}.java`, `AuditBeanLayer/src/hibernateBeans/AuditUsersReqPermissionsBean.java`.
- Validación de formato NIV localizada y verificada en `FrontDAPI/WebContent/javascriptSrc/dars/FrontCore/control/form/fc.vtypes.js` (función `fieldNivValidator`) y su uso condicional (`CDActivarNIV`) en `front.petition.form.js` y `RdhiPreAltaModule/WebContent/javascriptSrc/preAlta.panel.mainFormPanel.js`.
- Esquema de base de datos revisado: `bd/scripts/Crear_esquema.sql` (tablas `diligencias_previas`, `sent_requests`, `warrants`; nota: este script no incluye la columna `NIV`, pese a que los beans Java sí la referencian, lo que sugiere que es un volcado de esquema no totalmente actualizado respecto del código de aplicación; no se tomó como fuente contradictoria sino como evidencia secundaria de menor prioridad frente a los beans Java).
- Módulos candidatos indicados en el encargo (`FrontDAPI`, `RdhiControlModule`/`RdhiBeanControlLayer`/`RdhiDaoControlLayer`, `LECControlModule`/`LECManagerLayer`, `WarrantManagementModule`, `Hi1ControlModule`/`Hi1ManagerLayer`, `RdhiPreAltaModule`) fueron verificados: se confirmó que `RdhiBeanControlLayer`/`RdhiDaoControlLayer`/`RdhiManagerControlLayer` contienen el núcleo de dominio (Diligencia Previa, Warrants, permisos), y que `LECControlModule`, `WarrantManagementModule`, `Hi1ControlModule` y `RdhiPreAltaModule` solo aportan relaciones de contexto (referencian `DILIG_PREV_ID`/`NIV` pero no implementan lógica propia del módulo Investigaciones), tal como se había anticipado. No se replicó su detalle funcional propio.

### 1.3 Metodología de análisis aplicada

1. Lectura completa de las instrucciones obligatorias (`d-generate-docs.md`, `generate-docs-standards.md`, `generate-docs-quality-verification.md`, `generate-docs-informe.md`).
2. Lectura íntegra, de más antigua a más reciente, de las 7 versiones de documentación funcional previa, para identificar la evolución terminológica y de reglas entre versiones (resumido en el Apéndice 12.2 del documento funcional).
3. Análisis visual (capacidad de visión nativa) de los 2 diagramas de clases embebidos y de las 4 capturas Figma de SIGMA3.
4. Exploración dirigida del código SIGMA2 mediante búsquedas de palabras clave y lectura de clases representativas de cada capa (bean, DAO, manager) para extraer comportamiento real: validaciones, reglas de deduplicación, generación de nombre compuesto, mecanismo de permisos.
5. Triangulación de las tres fuentes para cada regla/requisito, asignando nivel de confianza (CONFIRMADO/INFERIDO/SUPUESTO) según el origen más fuerte disponible y señalando explícitamente discrepancias entre código SIGMA2, documentación previa y diseño Figma como evolución SIGMA2→SIGMA3 (no como conflicto entre fuentes de igual peso).
6. Redacción del documento funcional siguiendo la estructura obligatoria de 12 secciones y los formatos estándar de caso de uso y requisito funcional.
7. Autoevaluación crítica final según las 5 preguntas obligatorias (sección 4 de este informe).

### 1.4 Limitaciones encontradas durante el análisis

- La entidad "Investigación" no tiene equivalente estructural en el código de SIGMA2: toda la lógica de NIV, fechas y grupo propietario a nivel de Investigación es, por tanto, un requisito nuevo sin comportamiento de referencia en código, solo con respaldo documental.
- El esquema de base de datos (`bd/scripts/Crear_esquema.sql`) parece no reflejar el estado más reciente del modelo de datos (falta la columna `NIV` presente en los beans Java), por lo que se ha priorizado el código de aplicación (beans/DAO) sobre el script de esquema como fuente de verdad de código.
- La documentación funcional previa deja explícitamente sin resolver (sección "Dudas" de `DOC-v1.5`) el ciclo de vida/cierre/historificación de las entidades y el formato de un campo de referencia a la investigación en GC obtenido de dos sistemas; ambos puntos se marcan como INFORMACIÓN INSUFICIENTE.
- No se ha explorado ninguna aplicación en ejecución ni se ha dispuesto de integración MCP/Playwright: todo el análisis de interfaz de usuario procede exclusivamente de las 4 capturas Figma estáticas, sin poder verificar interactividad, validaciones en tiempo real ni mensajes de error de la UI de SIGMA3.
- Los servidores MCP externos (Figma entre ellos) requieren autorización OAuth no disponible en esta sesión no interactiva; el análisis de Figma se realizó exclusivamente por lectura visual directa de los ficheros PNG proporcionados, no por conexión al archivo Figma real.

---

## 2. Descripción de Documentos Funcionales Generados

| Documento | Ruta | Ámbito |
|---|---|---|
| Documento funcional único | `DocFuncional_SIGMA3/Investigaciones/docs/investigaciones-doc-funcional.md` | Investigación (INV/NIV), Diligencia Judicial (DJ), Equipo de Investigación Judicial (DJ+Grupo), permisos/asignación entre grupos investigadores |

Se generó un único documento (no se dividió) porque las cuatro sub-áreas encargadas (Investigación, Diligencia Judicial, Equipo de Investigación Judicial, permisos) están fuertemente acopladas entre sí en las fuentes analizadas (comparten el mismo diagrama de clases, los mismos casos de uso de alta y la misma sección de gestión de permisos en `DOC-v1.5`), y su volumen conjunto (17 RF, 21 RN, 6 CU) no justifica la sobrecarga de mantenimiento de varios ficheros separados.

**Estadísticas del documento generado:**
- Requisitos funcionales (RF): 17 (INV-RF-001 a INV-RF-017)
- Requisitos no funcionales (RNF): 4 (INV-RNF-001 a INV-RNF-004)
- Reglas de negocio (RN): 21 (INV-RN-001 a INV-RN-021)
- Casos de uso (CU): 6 (CU-001 a CU-006)
- Términos de glosario: 16

---

## 3. Distribución por Nivel de Confianza

Conteo conjunto sobre los 42 elementos numerados (17 RF + 21 RN + 4 RNF), tomando el nivel de confianza principal declarado en cada uno (cuando un elemento combina niveles, p. ej. "CONFIRMADO en la regla, SUPUESTO en el mecanismo", se contabiliza por el nivel principal de la regla funcional):

| Nivel | RF | RN | RNF | Total |
|---|---|---|---|---|
| CONFIRMADO | 12 | 15 | 2 | 29 |
| INFERIDO | 0 (como nivel principal; 4 RF tienen un matiz INFERIDO adicional) | 2 | 1 | 3 |
| SUPUESTO | 5 | 4 | 1 | 10 |
| **Total** | **17** | **21** | **4** | **42** |

Casos de uso (CU-001 a CU-006): 4 CONFIRMADO, 2 SUPUESTO (CU-005, CU-006).

### 3.1 Listado de elementos SUPUESTO con preguntas de validación pendientes

| ID | Elemento | Preguntas de validación |
|---|---|---|
| INV-RF-003 / INV-RN-003 | Formato NIV GC (22 caracteres) | ¿Existe ya un generador/validador de este formato en algún componente no localizado? ¿Quién genera el autonumérico de 10 dígitos y con qué garantía de unicidad? |
| INV-RF-012 / INV-RN-013 (mecanismo) | Reasignación completa de Diligencia Judicial a otro grupo | ¿Cuál es el flujo de pantalla exacto? ¿Se conserva histórico de la reasignación (grupo anterior, fecha, usuario)? |
| INV-RF-015 | Listado/Dashboard de Investigaciones | ¿Qué campos del listado son responsabilidad de este módulo frente a módulos relacionados? ¿Cómo se calcula el indicador "Varios grupos"? |
| INV-RF-016 | Árbol jerárquico del detalle de Investigación | ¿El código mostrado junto a cada Diligencia Judicial es un identificador a definir o un dato de otro módulo? ¿Qué determina el orden de los nodos? |
| INV-RF-017 / INV-RN-019 | Acciones "Nuevo/Histórico/Descargar/Archivar" sobre la Investigación | ¿Estas acciones, visibles ya en el diseño Figma, están respaldadas por una decisión posterior a `DOC-v1.5` no documentada? `DOC-v1.5` declara el ciclo de vida pendiente de una reunión posterior a SIGMA 3.0. |
| INV-RN-018 | Indicador "Varios grupos" | ¿Distingue entre grupo propietario único y grupos con permiso especial, o los agrupa indistintamente? |
| INV-RN-020 | Código de Diligencia Judicial en el árbol (p. ej. "DGPA3_25_0000106") | ¿Cuál es su origen, formato y regla de generación? |
| INV-RN-021 | Formato del NIV inconsistente entre listado/detalle de Investigación y detalle de Mandamiento Judicial | ¿"NIV-2024-00847" es un valor de visualización simplificado (mock) o el dato real a persistir? |
| INV-RNF-002 (mecanismo) | Unicidad del NIV a nivel de BD | ¿Se implementará como restricción `UNIQUE` en BD o solo como comprobación aplicativa? |
| INV-RNF-004 | Rendimiento del árbol jerárquico | ¿Cuál es el volumen máximo esperado de Diligencias/Mandamientos por Investigación y el tiempo de respuesta objetivo (SLA)? |
| CU-005 | Reasignación completa a otro grupo | Ver INV-RF-012. |
| CU-006 | Consulta de detalle de Investigación (secuencia completa) | Toda la secuencia de interfaz procede solo del diseño Figma; ver preguntas anteriores. |

---

## 4. Conflictos e Información Insuficiente Detectados

### 4.1 Diferencias SIGMA2 (código) → SIGMA3 (documentación/Figma) — evolución, no conflicto entre fuentes de igual peso

1. **Investigación como entidad de primer nivel**: no existe en el modelo de datos ni en el código de SIGMA2; el NIV es hoy un atributo de texto en las peticiones (Hi1Requests, SentRequests, PrealtaRequests), no de una entidad Investigación con relación N:M a Diligencias Judiciales. Es una capacidad nueva a construir para SIGMA3.
2. **Separación Diligencia Judicial vs. Equipo de Investigación Judicial**: SIGMA2 modela ambas como una única fila plana en `DILIGENCIAS_PREVIAS` (Juzgado+Tipo+Número+Grupo+Año). La documentación de SIGMA3 las trata como dos niveles distintos (DJ compartible entre grupos; Equipo = DJ+Grupo). El modelo de datos de SIGMA3 deberá introducir una entidad "Diligencia Judicial" independiente que hoy no existe.
3. **Modelo de permisos**: SIGMA2 gestiona la visibilidad especial a nivel de usuario individual y petición concreta (tabla `USER_REQ_PERMISSIONS`, campo `VISIBILITY`); la documentación de SIGMA3 describe permisos a nivel de grupo completo, en cascada sobre "todos los elementos descendientes" de una Diligencia Judicial. Es un cambio de granularidad pendiente de validar técnicamente.
4. **NIV GC (22 caracteres)**: definido en la documentación (`DOC-v1.5`, `DOC-NIV`) pero sin ninguna validación ni generador equivalente localizado en el código de SIGMA2 (que solo implementa la variante CNP de 10 caracteres).
5. **Campo NIV condicional por configuración** (`CDActivarNIV`): el código de SIGMA2 activa/desactiva el campo NIV según el tipo de petición/acción configurada; la documentación funcional no menciona esta condicionalidad y describe el NIV como atributo intrínseco y obligatorio de toda Investigación. Requiere conciliación.
6. **Acciones de ciclo de vida ya visibles en Figma** ("Histórico", "Archivar") frente a la declaración expresa de `DOC-v1.5` de que el ciclo de vida/cierre queda pendiente de una reunión posterior a SIGMA 3.0. Se marca como punto a conciliar, no como error.
7. **Formato de NIV inconsistente dentro del propio diseño Figma**: el NIV mostrado en el listado/detalle de Investigación ("NIV-2024-00847") no respeta el formato de 10/22 caracteres documentado y validado en código, mientras que el NIV mostrado en el detalle de un Mandamiento Judicial de la misma Investigación ("II12345/25") sí lo respeta (formato CNP exacto). Se recomienda validar si el primero es un valor de maquetación simplificado.

### 4.2 Información insuficiente (declarada explícitamente en las fuentes o detectada por ausencia de datos)

- Ciclo de vida, cierre e historificación de Investigaciones/Diligencias Judiciales: `DOC-v1.5` remite expresamente a una reunión posterior a SIGMA 3.0.
- Formato/validación de un campo de referencia a la investigación en GC obtenido de dos sistemas distintos: `DOC-v1.5` lo declara pendiente de definir (reunión del 08/07/2025, sin acta disponible en las fuentes analizadas).
- Mensaje/comportamiento del sistema cuando falta alguno de los valores obligatorios (Juzgado, Tipo PJ, Número) al dar de alta una Diligencia Judicial: no documentado en ninguna fuente.
- Comportamiento si el grupo receptor de un permiso especial ya tenía uno previamente asignado, y mecanismo de revocación desde la interfaz de SIGMA3: no documentado.
- Detalle operativo (pantallas, validaciones, histórico) de la reasignación completa de una Diligencia Judicial a otro grupo: no documentado ni implementado en el código analizado.

No se han detectado contradicciones directas entre `DOC-v1.5` y el resto de versiones documentales previas que no estén ya resueltas por la prevalencia de `DOC-v1.5` (ver evolución en el Apéndice 12.2 del documento funcional); tampoco se han detectado contradicciones internas entre requisitos del propio documento generado.

---

## 5. Glosario Global del Dominio

Ver sección 11 del documento funcional (`investigaciones-doc-funcional.md`) para el glosario completo con 16 términos, incluyendo variantes detectadas: PJ → DJ (evolución terminológica), DP/"Línea de investigación" → Equipo de Investigación Judicial (evolución terminológica), Warrant (código) → Mandamiento Judicial (funcional), Court (código) → Juzgado (funcional), COD_GRUPO (columna de código) → Código de Grupo/Grupo investigador (funcional).

---

## 6. Estructura de Archivos y Estadísticas

```
DocFuncional_SIGMA3/Investigaciones/
├── INFORME.md
└── docs/
    └── investigaciones-doc-funcional.md
```

- Documentos funcionales generados: 1
- Requisitos funcionales totales: 17
- Requisitos no funcionales totales: 4
- Reglas de negocio totales: 21
- Casos de uso totales: 6
- Cobertura estimada del módulo encargado: alta para las reglas de composición y deduplicación de Diligencia Judicial/Equipo de Investigación Judicial (triangulación doc+código); media-baja para el comportamiento de interfaz de usuario de la Investigación como entidad (solo Figma, sin código de referencia); baja para el ciclo de vida/cierre de las entidades (declarado como pendiente en la propia documentación fuente).

---

## 7. Recomendaciones para el Equipo

1. **Validación prioritaria**: resolver primero las 4 discrepancias arquitectónicas señaladas en 4.1 (entidad Investigación nueva, separación DJ/Equipo, modelo de permisos por grupo vs. por usuario, y formato NIV GC), ya que condicionan el diseño del modelo de datos de SIGMA3 antes de iniciar el desarrollo.
2. **Áreas que necesitan mayor investigación**: convocar la reunión pendiente (referida en `DOC-v1.5`, sección "Dudas") sobre ciclo de vida/cierre/historificación de Investigaciones y Diligencias Judiciales, y sobre el campo de referencia a la investigación en GC; ambos puntos bloquean el desarrollo de las acciones "Histórico"/"Archivar" ya presentes en el diseño Figma (INV-RF-017).
3. **Mejoras sobre la documentación existente**: consolidar `DOC-v1.5` y `NIV.md` en un único documento fuente (actualmente los campos Alias/Descripción viven en un documento aparte no referenciado desde `DOC-v1.5`); aclarar en la documentación previa la condicionalidad del campo NIV por tipo de petición, hoy solo visible en código.
4. **Próximos pasos recomendados**: (a) confirmar con el equipo de diseño si los valores mostrados en el diseño Figma (formato de NIV en el listado, código de Diligencia Judicial, indicador "Varios grupos") son definitivos o representativos; (b) definir el modelo de datos que soporte de forma nativa la relación N:M Investigación–Diligencia Judicial; (c) decidir si el modelo de permisos se migra de usuario+petición a grupo+entidad jerárquica o si conviven ambos.

---

## 8. Datos específicos para el copiloto generador de escenarios

- **Requisitos funcionales con criterios de aceptación claros y medibles**: los 17 RF (INV-RF-001 a INV-RF-017) incluyen, cada uno, un criterio de aceptación en formato Dado/Cuando/Entonces o equivalente verificable; ver sección 7 del documento funcional. Los marcados SUPUESTO (INV-RF-003, 012, 015, 016, 017) requieren resolver su pregunta de validación antes de convertirse en escenario Gherkin definitivo, pero ya cuentan con un criterio de aceptación provisional utilizable como borrador.
- **Casos de uso con flujos de eventos detallados**: los 6 CU (CU-001 a CU-006) documentan flujo principal numerado, flujos alternativos (FA-xx) y flujos de error (FE-xx) explícitos, listos para derivar escenarios Gherkin "happy path" y de excepción; CU-005 y CU-006 tienen menor detalle de flujos de error por ser SUPUESTO (Figma-only o sin desarrollo operativo en la fuente).
- **Reglas de negocio con condiciones y excepciones especificadas**: las 21 RN (INV-RN-001 a INV-RN-021) están numeradas, con origen y nivel de confianza explícitos, aptas para convertirse directamente en condiciones de precondición/postcondición de los escenarios de prueba.
- **Advertencia para el copiloto de escenarios**: no generar escenarios de aceptación final para INV-RF-003, INV-RF-012, INV-RF-015, INV-RF-016, INV-RF-017, INV-RN-018, INV-RN-019, INV-RN-020 e INV-RN-021 sin marcarlos como "pendientes de validación", dado su nivel SUPUESTO.
