# Documento Funcional: Módulo Investigaciones (SIGMA 3.0)

## 1. Portada y Control de Versiones

| Campo | Valor |
|---|---|
| **Título del documento** | Requisitos Funcionales: Investigaciones / Diligencias Judiciales / Equipo de Investigación Judicial (SIGMA 3.0) |
| **Versión** | 1.0 |
| **Fecha** | 2026/07/29 |
| **Autor** | Generado por copiloto `d-generate-docs` a partir de las fuentes indicadas en el apartado de Referencias |
| **Nivel de confidencialidad** | Restringida (heredado del documento fuente `1.Investigaciones_DiligenciasJudiciales_v1.5.md`) |

### Historial de cambios

| Versión | Fecha | Modificaciones |
|---|---|---|
| 1.0 | 2026/07/29 | Versión inicial generada por copiloto, consolidando la documentación funcional previa de SIGMA2 (versiones v1 a v1.5 del documento "Investigaciones / Diligencias Judiciales" y "NIV"), el análisis del código fuente de SIGMA2 y el diseño visual Figma de SIGMA3 para el módulo Investigaciones. |

Este documento sustituye, para el ámbito exclusivo de Investigaciones/Diligencias Judiciales/Equipo de Investigación Judicial/Permisos entre grupos, a la serie documental previa `DocFuncional/Investigaciones/1.Investigaciones_DiligenciasJudiciales_v1.0` a `v1.5` y a las versiones anteriores con el nombre `1. ProcedimientoJudicial_DiligenciaPrevias_RequisitoFuncional_v1` a `v1.2`. El resumen de la evolución entre esas versiones se incluye en el Apéndice 12.2.

---

## 2. Introducción

### 2.1 Propósito del documento

Definir de forma completa, verificable y trazable los requisitos funcionales del módulo **Investigaciones** de SIGMA 3.0, cubriendo la entidad Investigación (INV) y su identificador NIV, la entidad Diligencia Judicial (DJ), el Equipo de Investigación Judicial (asociación DJ + Grupo investigador) y la gestión de permisos/asignación entre grupos investigadores sobre estas entidades. El documento está orientado a servir de base para el desarrollo, las pruebas (incluida la generación de escenarios Gherkin) y la validación funcional del módulo.

### 2.2 Alcance del sistema o módulo

**Incluido en este documento:**
- Entidad Investigación (INV): estructura de datos, identificador NIV (formatos CNP y GC), campos Alias y Descripción, fechas de creación/modificación, grupo propietario.
- Entidad Diligencia Judicial (DJ, antes "Procedimiento Judicial"): composición (Juzgado + Tipo de Procedimiento Judicial + Número de Procedimiento), reglas de no-ficticiedad y deduplicación.
- Relación N:M entre Investigación y Diligencia Judicial.
- Equipo de Investigación Judicial (en SIGMA2 "Diligencia Previa"): asociación de una Diligencia Judicial con un Grupo investigador, regla de generación del nombre compuesto, reglas de alta y deduplicación.
- Gestión de permisos especiales de visualización y de asignación de elementos entre grupos investigadores.
- Interfaces de usuario del módulo, según el diseño Figma de SIGMA3 disponible (dashboard de Investigaciones, detalle de Investigación, árbol de Diligencias Judiciales desplegado, detalle de un Mandamiento Judicial dentro de una Investigación).

**Explícitamente fuera de alcance** (documentados en sus propios módulos funcionales, referenciados aquí solo de forma relacional):
- Detalle funcional completo de Oficios Policiales (`DocFuncional/Oficios Policiales`).
- Detalle funcional completo de Lecrim y Salvaguardas (`DocFuncional/Lecrim`).
- Detalle funcional completo de Mandamientos Judiciales (`DocFuncional/Mandamientos Judiciales`).
- Detalle funcional completo de Prealtas (`DocFuncional/Prealtas`).
- No se ha realizado exploración de una aplicación web en ejecución ni integración con herramientas externas (Playwright/MCP): esta fase del flujo de trabajo del copiloto se omitió por no existir URL ni entorno accesible.

### 2.3 Audiencia objetivo

Analistas funcionales y de negocio; equipos de QA y automatización de pruebas; copilotos de generación de escenarios Gherkin; desarrolladores que implementen el módulo; Product Owners y responsables de producto de SIGMA 3.0; equipos de onboarding.

### 2.4 Definiciones, acrónimos y abreviaturas

Ver Glosario del Dominio (sección 11) para el listado completo. Los acrónimos base proceden de la tabla de acrónimos de `1.Investigaciones_DiligenciasJudiciales_v1.5.md`: PJ, DJ, INV, LEC, SLV, MJ, DP.

### 2.5 Referencias (claves de trazabilidad usadas en este documento)

| Clave | Fuente | Tipo |
|---|---|---|
| `DOC-v1.5` | `DocFuncional/Investigaciones/1.Investigaciones_DiligenciasJudiciales_v1.5.md` | Documentación funcional previa SIGMA2/SIGMA3 (más reciente, prevalece en caso de contradicción) |
| `DOC-v1.4` | `DocFuncional/Investigaciones/1.Investigaciones_DiligenciasJudiciales_v1.4.md` | Documentación funcional previa (histórico) |
| `DOC-v1.3` | `DocFuncional/Investigaciones/1.Investigaciones_DiligenciasJudiciales_v1.3.md` | Documentación funcional previa (histórico) |
| `DOC-PJ-v1.2` | `DocFuncional/Investigaciones/1. ProcedimientoJudicial_DiligenciaPrevias_RequisitoFuncional_v1 2.md` | Documentación funcional previa (histórico, terminología anterior) |
| `DOC-PJ-v1.1` | `DocFuncional/Investigaciones/1. ProcedimientoJudicial_DiligenciaPrevias_RequisitoFuncional_v1 1.md` | Documentación funcional previa (histórico) |
| `DOC-PJ-v1` | `DocFuncional/Investigaciones/1. ProcedimientoJudicial_DiligenciaPrevias_RequisitoFuncional_v1.md` | Documentación funcional previa (histórico, versión inicial) |
| `DOC-NIV` | `DocFuncional/Investigaciones/NIV.md` | Documentación funcional previa (campo NIV, Alias, Descripción) |
| `FIGMA-Dashboard` | `screenshots/Dashboard_Investigaciones.png` | Diseño visual SIGMA3 (Figma) — máxima autoridad visual |
| `FIGMA-Detalle` | `screenshots/Detalle_Investigacion.png` | Diseño visual SIGMA3 (Figma) |
| `FIGMA-Diligencias` | `screenshots/Diligencias_invetigacion_desplegadas.png` | Diseño visual SIGMA3 (Figma) |
| `FIGMA-Documento` | `screenshots/Detalle_documento_de_una_investigacion.png` | Diseño visual SIGMA3 (Figma) |
| `CODE:<ruta>` | Código fuente SIGMA2, bajo `desarrollo/src/` | Comportamiento actualmente implementado en SIGMA2 (evidencia de código, no necesariamente objetivo de SIGMA3) |

---

## 3. Descripción General del Sistema

### 3.1 Contexto y visión general

SIGMA es la plataforma de gestión de interceptación legal y peticiones judiciales/policiales usada por CNP y GC. El módulo **Investigaciones** introduce en SIGMA 3.0 un nivel de agrupación superior (la Investigación, identificada por su NIV) que engloba las Diligencias Judiciales y los Oficios Policiales de un mismo expediente, y bajo cada Diligencia Judicial, los Equipos de Investigación Judicial (un equipo por cada grupo investigador que trabaja sobre esa diligencia) y sus Mandamientos Judiciales [`DOC-v1.5`, diagrama de clases, sección 12.1].

**Hallazgo relevante de arquitectura (INFERIDO, código):** en el código fuente de SIGMA2 no existe ninguna clase, tabla ni identificador que contenga la cadena "investigacion" o "investigation" (búsqueda exhaustiva en `desarrollo/src/**/*.java` sin resultados). El campo `NIV` sí existe en el código SIGMA2, pero como un atributo de texto plano almacenado directamente en las peticiones/solicitudes (`Hi1RequestsBean.java`, `SentRequestsBean.java`, `PrealtaRequestsBean.java`/`PrealtasBean.java`), no como una entidad "Investigación" propia con su propia tabla y relaciones N:M hacia Diligencias Judiciales. Esto significa que **la Investigación como entidad de primer nivel, con sus propias fecha de creación/modificación, grupo propietario y relación N:M hacia Diligencias Judiciales, es un concepto nuevo para SIGMA 3.0 que no tiene equivalente estructural directo en el modelo de datos de SIGMA2**; el código SIGMA2 solo aporta evidencia del campo NIV como atributo de petición y de su validación de formato.

De forma análoga, lo que la documentación de SIGMA 3.0 llama "Diligencia Judicial" y "Equipo de Investigación Judicial" corresponde en el código SIGMA2 a una única entidad plana: la tabla `DILIGENCIAS_PREVIAS` (clase `DiligenciasPreviasBean`), que ya combina en una sola fila el Juzgado + Tipo de Procedimiento + Número de Procedimiento + Grupo investigador + Año. SIGMA2 no mantiene una fila de "Diligencia Judicial" independiente y compartida por varios grupos: cuando dos grupos investigan el mismo Juzgado+Tipo+Número, se crean dos filas distintas en `DILIGENCIAS_PREVIAS`, relacionadas entre sí únicamente por la coincidencia de esos tres valores, no por una clave foránea explícita a una "Diligencia Judicial" padre [`CODE:RdhiDaoControlLayer/src/customDaos/CustomDiligenciasPreviasDAO.java`, `CODE:RdhiManagerControlLayer/src/managers/DiligenciasPreviasMgr.java`]. La separación conceptual entre "Diligencia Judicial" (Juzgado+Tipo+Número) y "Equipo de Investigación Judicial" (Diligencia Judicial + Grupo) que describe `DOC-v1.5` (RF3 y RF4) es, por tanto, una evolución del modelo de datos respecto de SIGMA2 y debe tratarse como tal al diseñar el modelo de datos de SIGMA 3.0.

### 3.2 Restricciones generales

- El documento fuente `DOC-v1.5` está clasificado como "Restringida" y el presente documento hereda ese nivel de confidencialidad.
- El campo NIV, en su variante CNP, tiene una validación de formato ya implementada en el frontend de SIGMA2 (ExtJS) que coincide exactamente con la descrita en `DOC-v1.5`/`DOC-NIV`: 10 caracteres, `letra + (letra|"/") + 5 dígitos + "/" + 2 dígitos de año` [`CODE:FrontDAPI/WebContent/javascriptSrc/dars/FrontCore/control/form/fc.vtypes.js`, función `fieldNivValidator`, patrón `^[a-zA-Z\xF1\xD1]{1}[a-zA-Z\xF1\xD1/]{1}[0-9]{5}[/]{1}[0-9]{2}$`].
- No se ha encontrado en el código de SIGMA2 ninguna validación equivalente para el formato NIV de GC (22 caracteres: año 4 dígitos + código de unidad genérico 6 dígitos + autonumérico 10 dígitos). Este formato solo está definido en la documentación (`DOC-v1.5`, `DOC-NIV`) y representa, previsiblemente, una funcionalidad a implementar en SIGMA 3.0, no una migración de comportamiento existente.
- El campo NIV en SIGMA2 se activa/exige de forma condicional según un parámetro de configuración por tipo de petición/acción (`CDActivarNIV`), tanto en el formulario de petición genérico como en el módulo de Prealtas [`CODE:FrontDAPI/WebContent/javascriptSrc/front.petition.form.js`, `CODE:RdhiPreAltaModule/WebContent/javascriptSrc/preAlta.panel.mainFormPanel.js`]. La documentación funcional de Investigaciones no menciona esta condicionalidad; se marca como INFERIDO y pendiente de conciliar con el requisito de "NIV único" de toda Investigación.

### 3.3 Supuestos y dependencias

- Se asume que el diseño Figma (`FIGMA-Dashboard`, `FIGMA-Detalle`, `FIGMA-Diligencias`, `FIGMA-Documento`) refleja el objetivo visual y de comportamiento de SIGMA 3.0 para este módulo, con el nivel de autoridad más alto entre las fuentes disponibles para aspectos de interfaz de usuario, tal como se ha indicado en el encargo de este análisis. Cuando el diseño introduce campos o comportamientos no evidenciados ni en la documentación previa ni en el código, se marca explícitamente como SUPUESTO con preguntas de validación pendientes.
- Se depende de los módulos documentales de Oficios Policiales, Lecrim, Salvaguardas, Mandamientos Judiciales y Prealtas para el detalle funcional de las entidades relacionadas que aparecen en los diagramas y en las pantallas de este módulo, pero que no son objeto de este documento.
- La documentación funcional previa (`DOC-v1.5`, sección "Dudas") deja explícitamente pendientes de una reunión posterior a SIGMA 3.0 varios puntos: el ciclo de vida (cierre/historificación) de las Diligencias Judiciales/Investigaciones, y el formato/validación exacto de un campo de referencia a la investigación en GC obtenido de dos sistemas distintos. Estos puntos se marcan como INFORMACIÓN INSUFICIENTE en este documento.

---

## 4. Actores y Partes Interesadas

| Actor | Rol / Responsabilidad | Origen |
|---|---|---|
| **Usuario de grupo investigador** (agente CNP o GC) | Da de alta Investigaciones, Diligencias Judiciales y Equipos de Investigación Judicial; opera dentro del ámbito de su grupo investigador propietario. | CONFIRMADO — `DOC-v1.5`, casos de uso de creación |
| **Grupo investigador** (Código de Grupo) | Unidad organizativa propietaria de una Investigación y/o de un Equipo de Investigación Judicial; puede recibir permisos especiales sobre entidades de otro grupo. | CONFIRMADO — `DOC-v1.5` RF1, RF4, "Gestión de permisos" |
| **Rol Administrador** | Puede abrir cualquier petición de una Investigación en nombre de un grupo, aunque no pertenezca al grupo propietario; gestiona la asignación de permisos especiales entre grupos. | CONFIRMADO — `DOC-v1.5`/`DOC-v1.4` "Gestión de permisos" (no presente en `DOC-v1.3`, ver 12.2) |
| **Sistema SIGMA** (actor automático) | Valida el formato del NIV, detecta duplicados de Investigación y de Diligencia Judicial, genera el nombre compuesto del Equipo de Investigación Judicial, calcula el grupo del usuario conectado. | CONFIRMADO (reglas) / INFERIDO (mecanismo exacto) — `DOC-v1.5`; `CODE:RdhiManagerControlLayer/src/managers/DiligenciasPreviasMgr.java` |
| **Usuario de grupo receptor de permiso especial** | Grupo distinto del propietario al que se concede visibilidad (o asignación completa) sobre una Diligencia Judicial y sus elementos descendientes. | CONFIRMADO — `DOC-v1.5` "Gestión de permisos" |

Actores fuera de alcance de este módulo (interactúan con módulos relacionados, no con Investigaciones directamente): Juzgado, Operadora/CSP (Communication Service Provider), Centro de Monitorización — visibles en `FIGMA-Documento` como datos del Mandamiento Judicial, pero pertenecientes al módulo de Mandamientos Judiciales.

---

## 5. Casos de Uso y Flujos Funcionales

### 5.1 Descripción textual del flujo principal del módulo

Una Investigación (INV) se identifica por un NIV único y tiene un grupo investigador propietario. Contiene Oficios Policiales (peticiones Lecrim/Salvaguardas con Juzgado y Tipo de Procedimiento ficticios) y Diligencias Judiciales (Juzgado y Tipo de Procedimiento reales). Cada Diligencia Judicial puede tener uno o varios Equipos de Investigación Judicial, cada uno vinculado a un grupo investigador distinto, y cada Equipo tiene sus propios Mandamientos Judiciales. Una misma Diligencia Judicial puede pertenecer a varias Investigaciones, y una Investigación puede contener varias Diligencias Judiciales (relación N:M) [`DOC-v1.5`, diagrama de clases `image_rId17.png`, sección 12.1].

### CU-001: Alta de una Investigación

**Actor principal**: Usuario de grupo investigador
**Actores secundarios**: Sistema SIGMA
**Precondiciones**: El usuario tiene sesión iniciada y pertenece a un grupo investigador con permiso de alta de peticiones.
**Disparador**: El usuario inicia el alta de una petición (Oficio Policial o Diligencia Judicial) indicando un NIV que el sistema no tiene registrado.

#### Flujo Principal
1. El usuario introduce el NIV en el campo correspondiente del formulario de la petición [`CODE:FrontDAPI/WebContent/javascriptSrc/front.petition.form.js`, campo `front.field.NIV`].
2. El sistema valida el formato del NIV según el organismo: 10 caracteres para CNP (`letra + letra|"/" + 5 dígitos + "/" + 2 dígitos de año`), 22 caracteres para GC (`año(4) + código de unidad "000000"(6) + autonumérico(10)`) [`DOC-v1.5` RF1; `DOC-NIV`; validación CNP confirmada en `CODE:fc.vtypes.js`].
3. El sistema comprueba que no exista ya una Investigación registrada con ese NIV [`DOC-v1.5`, "Creación de una Investigación"].
4. El sistema da de alta la Investigación con: NIV, fecha de creación, fecha de última modificación (igual a la de creación en el alta), y Código de Grupo investigador propietario (el del usuario) [`DOC-v1.5` RF1].
5. El sistema asocia a la Investigación la petición (Oficio Policial o Diligencia Judicial) que motivó su alta.

#### Flujos Alternativos
**FA-01**: El NIV introducido ya existe y el usuario desea asociar una nueva petición a la Investigación existente en lugar de crear una nueva → ver CU-002/CU-003; el sistema reutiliza la Investigación existente [`DOC-v1.5`].

#### Flujos de Error
**FE-01**: El NIV no cumple el formato validado (longitud o patrón) → el sistema rechaza el valor y muestra el mensaje de formato esperado [`CODE:fc.vtypes.js`, `fieldNivValidatorText`].
**FE-02**: El sistema detecta que el NIV ya existe y el usuario intenta dar de alta una segunda Investigación con ese mismo NIV (en vez de asociarla) → no se da de alta una nueva Investigación [`DOC-v1.5`: "En el caso de que el sistema detecte que ya se ha grabado con anterioridad... no se dará de alta en el sistema"].

**Postcondiciones**: Existe una Investigación con NIV único, fecha de creación y de última modificación, y grupo propietario asignado.
**Reglas de negocio aplicables**: INV-RN-001, INV-RN-002, INV-RN-003, INV-RN-011, INV-RN-016.
**Requisitos funcionales asociados**: INV-RF-001, INV-RF-002, INV-RF-003, INV-RF-004, INV-RF-005, INV-RF-014.
**Nivel de confianza**: CONFIRMADO (flujo principal y reglas centrales, `DOC-v1.5`); INFERIDO (mecanismo de validación de formato CNP, código); SUPUESTO (validación de formato GC, sin evidencia de código).

---

### CU-002: Alta de Diligencia Judicial para una Investigación

**Actor principal**: Usuario de grupo investigador
**Actores secundarios**: Sistema SIGMA
**Precondiciones**: Existe una Investigación con NIV asignado.
**Disparador**: El usuario registra una Diligencia Judicial (Juzgado + Tipo de Procedimiento Judicial + Número de Procedimiento, todos no ficticios) para asociarla a una Investigación.

#### Flujo Principal
1. El usuario introduce Juzgado, Tipo de Procedimiento Judicial y Número de Procedimiento, todos con valores NO ficticios [`DOC-v1.5`, "Creación de Diligencia Judicial (DJ) para una investigación"].
2. El sistema obtiene el código de grupo investigador del usuario conectado [`CODE:RdhiManagerControlLayer/src/managers/DiligenciasPreviasMgr.java`, método `generarDiligenciaPrevia`, uso de `ADUtiles.getCodGrupo`].
3. El sistema busca si ya existe un registro con la misma combinación Juzgado + Tipo de Procedimiento + Número + Grupo investigador (el año no se tiene en cuenta en la búsqueda) [`CODE:RdhiDaoControlLayer/src/customDaos/CustomDiligenciasPreviasDAO.java`, método `getSelectByNameNoYear`].
4. Si existe coincidencia, el sistema reutiliza el registro existente y no crea uno nuevo [`DOC-v1.5`: "el sistema utilizará la DJ ya existente... y no se dará de alta en el sistema, para una misma combinación"].
5. Si no existe coincidencia, el sistema genera el nombre compuesto (ver INV-RN-007) y da de alta un nuevo registro [`DOC-v1.5` RF4; `CODE:generarNombreDiligenciaPrevia`].
6. El sistema asocia la Diligencia Judicial (nueva o reutilizada) a la Investigación indicada por su NIV.

#### Flujos Alternativos
**FA-01**: El Juzgado y/o el Tipo de Procedimiento Judicial son ficticios (por ejemplo, "LECRIM" o "SALVAGUARDAS") → el elemento se trata como Oficio Policial (RF2), no como Diligencia Judicial [`DOC-v1.5` RF2; `DOC-PJ-v1`, "Creación de DI de tipo Policial: Lecrim/Salvaguardas"].

#### Flujos de Error
**FE-01**: INFORMACIÓN INSUFICIENTE — ninguna de las fuentes analizadas detalla el mensaje o comportamiento del sistema cuando falta alguno de los tres valores obligatorios (Juzgado, Tipo PJ, Número).

**Postcondiciones**: La Investigación queda asociada a una Diligencia Judicial (nueva o reutilizada).
**Reglas de negocio aplicables**: INV-RN-004, INV-RN-005, INV-RN-008, INV-RN-009.
**Requisitos funcionales asociados**: INV-RF-006, INV-RF-007.
**Nivel de confianza**: CONFIRMADO (flujo principal, `DOC-v1.5`); INFERIDO (mecanismo exacto de deduplicación, que en el código incluye el grupo investigador en la clave de búsqueda; ver nota de la sección 3.1).

---

### CU-003: Alta de Equipo de Investigación Judicial para la misma Diligencia y distinto grupo

**Actor principal**: Usuario de un grupo investigador (grupo B) distinto del que dio de alta la Diligencia Judicial (grupo A)
**Precondiciones**: Existe ya una Diligencia Judicial dada de alta (Juzgado + Tipo PJ + Número) para el grupo A.
**Disparador**: Un usuario del grupo B introduce la misma combinación Juzgado + Tipo PJ + Número que la ya existente para el grupo A.

#### Flujo Principal
1. El usuario del grupo B introduce Juzgado, Tipo PJ y Número idénticos a los ya registrados para el grupo A [`DOC-v1.5`, "Creación de Equipo de investigación judicial para la misma Diligencia y diferente grupo Investigador"].
2. El sistema busca coincidencia exacta incluyendo el grupo investigador (grupo B); no encuentra coincidencia porque el registro existente pertenece al grupo A [`CODE:CustomDiligenciasPreviasDAO.getSelectByNameNoYear`].
3. El sistema da de alta un nuevo Equipo de Investigación Judicial para el grupo B, con su propio nombre compuesto [`DOC-v1.5`; `CODE:generarNombreDiligenciaPrevia`].
4. El nuevo Equipo de Investigación Judicial (grupo B) dispone de sus propios Mandamientos Judiciales, independientes de los del grupo A [`DOC-v1.5`, "Una misma Diligencia Judicial puede estar asignada a varios grupos"].

**Postcondiciones**: Existen dos (o más) Equipos de Investigación Judicial para la misma combinación Juzgado+Tipo PJ+Número, uno por cada grupo investigador, cada uno con sus propios Mandamientos Judiciales.

**Nota técnica (INFERIDO, código)**: el modelo de datos de SIGMA2 (tabla `DILIGENCIAS_PREVIAS`) no mantiene una fila independiente de "Diligencia Judicial" compartida entre el grupo A y el grupo B; la relación conceptual entre ambos Equipos se limita, en SIGMA2, a la coincidencia de valores Juzgado+Tipo+Número entre sus respectivos registros, sin clave foránea explícita a una entidad "Diligencia Judicial" padre. El modelo de datos de SIGMA 3.0 deberá introducir esa entidad padre para soportar de forma nativa la relación N:M Investigación–Diligencia Judicial y la relación 1:N Diligencia Judicial–Equipo de Investigación Judicial descritas en `DOC-v1.5`.

**Reglas de negocio aplicables**: INV-RN-006, INV-RN-009, INV-RN-010.
**Requisitos funcionales asociados**: INV-RF-008, INV-RF-009, INV-RF-010.
**Nivel de confianza**: CONFIRMADO (doc); INFERIDO (mecanismo de código y su implicación sobre el modelo de datos).

---

### CU-004: Asignación de permiso especial de visualización a un grupo distinto del propietario

**Actor principal**: Rol Administrador / usuario con permisos de gestión de grupos
**Actores secundarios**: Grupo receptor del permiso
**Precondiciones**: Existe una Diligencia Judicial (o Investigación) cuyo grupo propietario es distinto del grupo al que se desea dar acceso.
**Disparador**: El usuario con permisos de gestión asigna un permiso especial de visualización a otro grupo sobre una Diligencia Judicial y sus elementos descendientes.

#### Flujo Principal
1. El usuario con permisos de gestión selecciona la Diligencia Judicial y el grupo al que se concederá el permiso especial [`DOC-v1.5`, "Gestión de permisos para las investigaciones"].
2. El sistema concede visibilidad al grupo indicado sobre la Diligencia Judicial y todos sus elementos descendientes (Equipos de Investigación Judicial, Mandamientos Judiciales) [`DOC-v1.5`].
3. El grupo propietario original conserva su acceso [`DOC-v1.5`: "Cuando el propietario sigue teniendo acceso a las mismas"].

#### Flujos Alternativos
**FA-01**: En lugar de un permiso de solo visualización, se realiza una asignación completa de los elementos a otro grupo (el propietario pierde el acceso) → ver CU-005 [`DOC-v1.5`].
**FA-02**: El usuario con rol Administrador abre una petición de la Investigación en nombre de un grupo al que no pertenece, sin necesidad de que ese grupo tenga un permiso especial previamente asignado [`DOC-v1.5`/`DOC-v1.4`, "El Rol administrador puede abrir cualquier petición en una investigación en nombre de un grupo"].

#### Flujos de Error
**FE-01**: INFORMACIÓN INSUFICIENTE — la documentación no especifica el comportamiento si el grupo receptor ya tenía un permiso especial previamente asignado sobre la misma Diligencia Judicial, ni el mecanismo de revocación desde la interfaz.

**Postcondiciones**: El grupo receptor puede visualizar la Diligencia Judicial y sus elementos descendientes; el grupo propietario mantiene su acceso.

**Nota técnica (INFERIDO, código)**: en SIGMA2, la concesión de visibilidad especial se gestiona a nivel de **usuario individual** y de **petición concreta** (tabla `USER_REQ_PERMISSIONS`, campo `VISIBILITY`), mediante los métodos `addSentRequestsPermissions`/`addHi1RequestsPermissions` [`CODE:UserManagerLayer/src/managers/UserReqPermissionsMgr.java`], y no a nivel de grupo completo ni en cascada sobre "todos los elementos descendientes" de una Diligencia Judicial, como describe `DOC-v1.5`. Esta es una diferencia de granularidad entre el modelo de permisos actual de SIGMA2 (usuario + petición) y el modelo funcional objetivo de SIGMA 3.0 (grupo + entidad jerárquica completa) que requiere validación explícita con el equipo. Se ha confirmado (INFERIDO, código) que las altas/bajas de permisos quedan auditadas (`CODE:AuditBeanLayer/src/hibernateBeans/AuditUsersReqPermissionsBean.java`).

**Reglas de negocio aplicables**: INV-RN-011, INV-RN-012, INV-RN-014, INV-RN-015.
**Requisitos funcionales asociados**: INV-RF-011, INV-RF-013.
**Nivel de confianza**: CONFIRMADO (a nivel funcional-conceptual, `DOC-v1.5`); SUPUESTO en el mecanismo técnico de implementación.
**Preguntas de validación pendientes**: ¿El nuevo modelo de permisos por grupo sustituirá completamente al modelo actual de permisos por usuario+petición individual, o convivirán ambos? ¿Cómo se implementa técnicamente la cascada de permisos a "todos los elementos descendientes" de una Diligencia Judicial?

---

### CU-005: Reasignación completa de una Diligencia Judicial a otro grupo

**Actor principal**: Rol Administrador / usuario con permisos de gestión de grupos
**Precondiciones**: Existe una Diligencia Judicial con grupo propietario A.
**Disparador**: El usuario con permisos de gestión reasigna la Diligencia Judicial al grupo B.

#### Flujo Principal
1. El usuario con permisos de gestión selecciona la Diligencia Judicial y el grupo destino B [`DOC-v1.5`, "Gestión de permisos para las investigaciones"].
2. El sistema transfiere la visibilidad exclusiva de los elementos de la Diligencia Judicial al grupo B.
3. El grupo A pierde el acceso a dichos elementos [`DOC-v1.5`: "el propietario pierde acceso a los elementos siendo estos solo visibles por el grupo diferente asignado"].

**Postcondiciones**: Solo el grupo B tiene acceso a la Diligencia Judicial y sus elementos.

**INFORMACIÓN INSUFICIENTE**: La documentación (`DOC-v1.5`, sección "Dudas") remite el detalle operativo de esta asignación al punto de gestión de permisos sin mayor desarrollo, y señala expresamente que el ciclo de vida/cierre/historificación asociado a estas entidades "se definirá en una reunión posterior a la versión de SIGMA 3.0". No se ha encontrado en el código de SIGMA2 evidencia de una funcionalidad de reasignación de grupo propietario para `DILIGENCIAS_PREVIAS` (la tabla no contiene columnas de "grupo anterior" ni de histórico de reasignaciones).

**Reglas de negocio aplicables**: INV-RN-013.
**Requisitos funcionales asociados**: INV-RF-012.
**Nivel de confianza**: SUPUESTO.
**Preguntas de validación pendientes**: ¿Cuál es el flujo de pantalla y las validaciones para ejecutar esta reasignación? ¿Se conserva un histórico de la reasignación (grupo anterior, fecha, usuario que la ejecutó)? ¿Aplica igual a nivel de Investigación completa o solo a nivel de Diligencia Judicial?

---

### CU-006: Consulta del detalle de una Investigación

**Actor principal**: Usuario de un grupo con acceso a la Investigación (propietario o con permiso especial)
**Precondiciones**: Existe una Investigación dada de alta y el usuario pertenece a un grupo con acceso a ella.
**Disparador**: El usuario accede al detalle de una Investigación desde el listado del módulo "Investigaciones".

#### Flujo Principal
1. El usuario accede al listado de Investigaciones del dashboard y visualiza, para cada una: nombre/alias, NIV, indicador del/de los grupo(s) con acceso, fecha de creación [`FIGMA-Dashboard`].
2. El usuario selecciona una Investigación y accede a su detalle, donde se muestran NIV, indicador de grupo(s), fecha de creación y fecha de última actualización [`FIGMA-Detalle`].
3. El sistema presenta un árbol jerárquico de Diligencias Judiciales (identificadas por Juzgado, un código y una fecha), expandible por Equipo de Investigación Judicial (nombrado por el grupo investigador), mostrando los Mandamientos Judiciales de cada equipo con su estado (por ejemplo, "Pendiente", "Rechazado") [`FIGMA-Diligencias`].
4. El sistema presenta en paralelo el listado de Oficios Policiales de la Investigación [`FIGMA-Detalle`].
5. El usuario puede seleccionar un Mandamiento Judicial concreto para ver su detalle completo (datos del mandamiento, de la petición, de conservación, de intervención, y el documento adjunto) [`FIGMA-Documento`].

**Postcondiciones**: El usuario visualiza la información jerárquica de la Investigación sin modificarla.

**Nivel de confianza**: SUPUESTO — toda la secuencia procede exclusivamente del diseño visual Figma, sin confirmación en la documentación funcional previa ni en el código de SIGMA2 (que no implementa la entidad Investigación como tal).

**Preguntas de validación pendientes**:
- ¿Las acciones "Nuevo", "Histórico", "Descargar" y "Archivar" visibles en la cabecera del detalle de la Investigación (`FIGMA-Detalle`) corresponden a funcionalidad ya definida? La documentación funcional v1.5 indica expresamente que el ciclo de vida (cierre/historificación) de estas entidades queda pendiente de definición en una reunión posterior a SIGMA 3.0; su presencia ya en el diseño Figma debe conciliarse con ese punto abierto.
- ¿Qué significa exactamente el indicador "Varios grupos" mostrado en el listado y en el detalle cuando una Investigación tiene más de un grupo con acceso? ¿Distingue entre grupo propietario único y grupos con permiso especial, o los agrupa indistintamente?
- Se observa que el NIV mostrado en el listado/detalle de Investigación (por ejemplo, "NIV-2024-00847") no se ajusta al formato de 10 caracteres (CNP) ni de 22 caracteres (GC) validado en `DOC-v1.5`/`DOC-NIV` y en el código (`CODE:fc.vtypes.js`), mientras que el NIV mostrado en el detalle de un Mandamiento Judicial dentro de la misma Investigación (`FIGMA-Documento`, valor "II12345/25") sí cumple exactamente el formato CNP de 10 caracteres. ¿Es "NIV-2024-00847" un identificador de visualización simplificado (mock) del diseño, o el valor real que se pretende almacenar? Esta discrepancia se documenta también como INV-RN-021.
**Requisitos funcionales asociados**: INV-RF-014, INV-RF-015, INV-RF-016, INV-RF-017.

---

## 6. Reglas de Negocio

| ID | Regla | Origen | Nivel de confianza |
|---|---|---|---|
| INV-RN-001 | Toda Investigación tiene un NIV único; no se da de alta una segunda Investigación con un NIV ya registrado. | `DOC-v1.5` RF1 y "Creación de una Investigación" | CONFIRMADO |
| INV-RN-002 | El NIV en CNP tiene 10 caracteres: 1ª posición letra; 2ª posición letra o "/"; 5 dígitos numéricos; "/"; 2 dígitos de año en curso. | `DOC-v1.5` RF1; `DOC-NIV` | CONFIRMADO (doc) / INFERIDO (código: `CODE:fc.vtypes.js` `fieldNivValidator`, coincide exactamente) |
| INV-RN-003 | El NIV en GC tiene 22 caracteres: año (4) + código de unidad genérico "000000" (6) + autonumérico generado por la aplicación (10), precargado por defecto y no editable. | `DOC-v1.5` RF1; `DOC-NIV` | CONFIRMADO (doc); sin evidencia de implementación en el código de SIGMA2 analizado |
| INV-RN-004 | Una Diligencia Judicial se compone de Juzgado + Tipo de Procedimiento Judicial + Número de Procedimiento, todos con valores NO ficticios. | `DOC-v1.5` RF3 y "Creación de Diligencia Judicial" | CONFIRMADO |
| INV-RN-005 | Si el Juzgado o el Tipo de Procedimiento Judicial son ficticios (p. ej. "LECRIM", "SALVAGUARDAS"), el elemento se considera Oficio Policial (RF2), no Diligencia Judicial. | `DOC-v1.5` RF2; `DOC-PJ-v1` | CONFIRMADO |
| INV-RN-006 | Si el usuario indica una combinación Juzgado+Tipo+Número ya existente pero con un grupo investigador distinto, se da de alta un nuevo Equipo de Investigación Judicial (no se reutiliza el existente). | `DOC-v1.5`, "Creación de Equipo de investigación judicial para la misma Diligencia y diferente grupo Investigador" | CONFIRMADO (doc); INFERIDO (código: el grupo forma parte de la clave de búsqueda, `CODE:CustomDiligenciasPreviasDAO.getSelectByNameNoYear`) |
| INV-RN-007 | El nombre compuesto del Equipo de Investigación Judicial se genera como: `Grupo + "_" + Año + "_" + Iniciales tipo de Juzgado + "_" + Número de Juzgado + "_" + Código de ciudad del Juzgado + "_" + Iniciales tipo de procedimiento + "_" + Número de Procedimiento`. | `DOC-v1.5` RF4 (ejemplo: `PATRIMONIO_2024_AP_100_03014_A_1/2024`) | CONFIRMADO — coincide exactamente con `CODE:DiligenciasPreviasMgr.generarNombreDiligenciaPrevia` |
| INV-RN-008 | Una Investigación puede contener una o varias Diligencias Judiciales. | `DOC-v1.5` RF1; diagrama de clases (12.1) | CONFIRMADO |
| INV-RN-009 | Una misma Diligencia Judicial puede pertenecer a varias Investigaciones (relación N:M). | `DOC-v1.5`, sección "Dudas": "Si, una misma Diligencia Judicial puede estar asignada a varias investigaciones"; diagrama de clases (12.1, `image_rId17.png`, "Diligencias Judiciales C" compartida por Investigación 1 e Investigación 2) | CONFIRMADO |
| INV-RN-010 | Cada Equipo de Investigación Judicial (grupo asignado a una Diligencia Judicial) tiene sus propios Mandamientos Judiciales, independientes de los de otros grupos asignados a la misma Diligencia Judicial. | `DOC-v1.5`, "Una misma Diligencia Judicial puede estar asignada a varios grupos" | CONFIRMADO (doc); INFERIDO (código: `warrants.dilig_prev_id` referencia la fila específica de grupo, `CODE:bd/scripts/Crear_esquema.sql`, tabla `warrants`) |
| INV-RN-011 | Una Investigación tiene un grupo propietario único, pero varios grupos pueden tener permiso sobre ella si se les asignan permisos especiales. | `DOC-v1.5` RF1 | CONFIRMADO |
| INV-RN-012 | La asignación de un permiso especial de visualización a un grupo no propietario no elimina el acceso del grupo propietario. | `DOC-v1.5`, "Gestión de permisos para las investigaciones" | CONFIRMADO |
| INV-RN-013 | La asignación completa de los elementos de una Diligencia Judicial a un grupo distinto del propietario elimina el acceso del grupo propietario (los elementos solo son visibles por el nuevo grupo). | `DOC-v1.5`, "Gestión de permisos para las investigaciones" | CONFIRMADO |
| INV-RN-014 | El rol Administrador puede abrir cualquier petición de una Investigación en nombre de un grupo, aunque no pertenezca al grupo propietario. | `DOC-v1.4`/`DOC-v1.5`, "Gestión de permisos" (regla ausente en `DOC-v1.3`) | CONFIRMADO |
| INV-RN-015 | En SIGMA2, la concesión/revocación de visibilidad especial se gestiona a nivel de usuario individual y de petición concreta (campo `VISIBILITY` en `USER_REQ_PERMISSIONS`), no a nivel de grupo completo con cascada sobre una jerarquía de entidades. | INFERIDO — `CODE:UserManagerLayer/src/managers/UserReqPermissionsMgr.java` | INFERIDO — diferencia arquitectónica SIGMA2→SIGMA3 pendiente de validar |
| INV-RN-016 | El campo NIV en SIGMA2 solo se muestra/exige de forma condicional según un parámetro de configuración por tipo de petición o acción (`CDActivarNIV`). | INFERIDO — `CODE:FrontDAPI/WebContent/javascriptSrc/front.petition.form.js`; `CODE:RdhiPreAltaModule/WebContent/javascriptSrc/preAlta.panel.mainFormPanel.js` | INFERIDO — no mencionado en la documentación funcional; pendiente de conciliar con INV-RN-001 |
| INV-RN-017 | La Investigación se identifica adicionalmente con un campo Alias (acrónimo/nombre corto, máximo 20 caracteres) y un campo Descripción (máximo 200 caracteres). | `DOC-NIV`, "Campo Alias" y "Campo de Descripción" | CONFIRMADO |
| INV-RN-018 | En el listado de Investigaciones, cuando existe más de un grupo con acceso, la interfaz muestra el indicador "Varios grupos" en lugar de listar cada grupo individualmente. | `FIGMA-Dashboard`, `FIGMA-Detalle` | SUPUESTO — sin respaldo en documentación ni código; pregunta de validación en CU-006 |
| INV-RN-019 | El detalle de una Investigación incluye acciones de ciclo de vida ("Nuevo", "Histórico", "Descargar", "Archivar") sobre la propia Investigación. | `FIGMA-Detalle` | SUPUESTO — contradice el punto explícito de `DOC-v1.5` ("Dudas") de que el ciclo de vida/cierre queda pendiente de definición posterior a SIGMA 3.0; requiere validación de si ya se ha resuelto ese punto abierto |
| INV-RN-020 | El identificador mostrado para cada Diligencia Judicial en el árbol del detalle de Investigación (por ejemplo, "DGPA3_25_0000106") es un código propio de la Diligencia Judicial, distinto del nombre compuesto documentado para el Equipo de Investigación Judicial (que se muestra como nodo hijo, por ejemplo "Grupo De Delitos Tecnologicos"). | `FIGMA-Diligencias` | SUPUESTO — no hay evidencia en doc ni código de un código de Diligencia Judicial con este patrón; requiere validación de su origen y formato |
| INV-RN-021 | El NIV mostrado en el listado/detalle de Investigación (formato observado: "NIV-2024-00847") no coincide con los formatos de 10 (CNP) o 22 (GC) caracteres validados en `DOC-v1.5`/`DOC-NIV` y en el código, mientras que el NIV mostrado en el detalle de un Mandamiento Judicial de esa misma Investigación ("II12345/25") sí cumple el formato CNP de 10 caracteres. | `FIGMA-Dashboard`, `FIGMA-Detalle` vs. `FIGMA-Documento` | SUPUESTO — diferencia a resolver; ver pregunta de validación en CU-006 |

**Preguntas de validación pendientes de las reglas SUPUESTO (INV-RN-018 a INV-RN-021)**: quedan recogidas y desarrolladas en las preguntas de validación de CU-005 y CU-006 (secciones 5). En síntesis: (a) significado exacto del indicador "Varios grupos"; (b) si las acciones de ciclo de vida ya visibles en el diseño Figma están respaldadas por una decisión posterior a `DOC-v1.5` no documentada; (c) origen y formato del código mostrado por Diligencia Judicial en el árbol; (d) motivo de la discrepancia de formato del NIV entre las pantallas de listado/detalle de Investigación y la de detalle de Mandamiento Judicial.

---

## 7. Requisitos Funcionales

### INV-RF-001: Alta de Investigación con NIV único

**Descripción**: El sistema debe permitir dar de alta una Investigación identificada por un NIV que no exista previamente en el sistema.
**Actor**: Usuario de grupo investigador.
**Precondición**: El usuario dispone de un NIV válido (formato CNP o GC) que no está registrado.
**Comportamiento esperado**: El sistema crea un nuevo registro de Investigación con el NIV indicado.
**Criterio de aceptación**: Dado un NIV con formato válido y no registrado, cuando el usuario solicita el alta, entonces el sistema crea la Investigación y la hace consultable por su NIV.
**Prioridad**: Alta
**Origen**: `DOC-v1.5` RF1, "Creación de una Investigación"
**Nivel de confianza**: CONFIRMADO

### INV-RF-002: Validación de formato del NIV (CNP)

**Descripción**: El sistema debe validar que un NIV de organismo CNP tenga 10 caracteres con el patrón: letra, (letra o "/"), 5 dígitos, "/", 2 dígitos de año.
**Actor**: Sistema SIGMA.
**Precondición**: El usuario introduce un valor en el campo NIV.
**Comportamiento esperado**: El sistema rechaza cualquier valor que no cumpla el patrón y muestra el detalle del formato esperado.
**Criterio de aceptación**: Dado un NIV de longitud distinta de 10 o que no cumpla el patrón `^[a-zA-Z][a-zA-Z/][0-9]{5}/[0-9]{2}$`, cuando se valida, entonces el sistema lo rechaza con un mensaje de error de formato.
**Prioridad**: Alta
**Origen**: `DOC-v1.5` RF1; `DOC-NIV`; `CODE:FrontDAPI/WebContent/javascriptSrc/dars/FrontCore/control/form/fc.vtypes.js` (`fieldNivValidator`)
**Nivel de confianza**: CONFIRMADO (regla); INFERIDO (implementación exacta verificada en código)

### INV-RF-003: Validación de formato del NIV (GC)

**Descripción**: El sistema debe validar que un NIV de organismo GC tenga 22 caracteres: año (4 dígitos) + código de unidad genérico "000000" (6 dígitos) + autonumérico generado por la aplicación (10 dígitos), precargado por defecto y no editable por el usuario.
**Actor**: Sistema SIGMA.
**Precondición**: La Investigación se da de alta para el organismo GC.
**Comportamiento esperado**: El sistema genera y precarga el NIV en el formato de 22 caracteres, sin permitir su edición manual.
**Criterio de aceptación**: Dado un alta de Investigación para GC, cuando se genera el NIV, entonces tiene 22 caracteres con la estructura año+unidad+autonumérico y el campo no es editable.
**Prioridad**: Alta
**Origen**: `DOC-v1.5` RF1; `DOC-NIV`
**Nivel de confianza**: SUPUESTO — no se ha encontrado en el código de SIGMA2 ninguna validación ni generador de NIV de 22 caracteres; solo existe la validación CNP de 10 caracteres.
**Notas de validación**: ¿Existe ya un generador/validador de este formato en algún otro componente no localizado? ¿Quién genera el autonumérico de 10 dígitos y con qué garantía de unicidad?

### INV-RF-004: Registro de fechas de creación y de última modificación de la Investigación

**Descripción**: El sistema debe registrar la fecha de creación de la Investigación y actualizar la fecha de última modificación cada vez que se actualice cualquier petición contenida en ella.
**Actor**: Sistema SIGMA.
**Precondición**: Existe una Investigación dada de alta.
**Comportamiento esperado**: El sistema almacena la fecha de creación en el alta y recalcula la fecha de última modificación ante cualquier actualización de una petición asociada.
**Criterio de aceptación**: Dada una Investigación existente, cuando se actualiza cualquier petición asociada a ella, entonces la fecha de última modificación de la Investigación se actualiza a la fecha de esa operación.
**Prioridad**: Media
**Origen**: `DOC-v1.5` RF1: "Fecha de última modificación → Fecha de la última modificación/actualización de cualquier petición que esté dentro de la INV"
**Nivel de confianza**: CONFIRMADO

### INV-RF-005: Asignación de grupo investigador propietario a la Investigación

**Descripción**: El sistema debe asignar a toda Investigación un Código de Grupo investigador propietario en el momento del alta.
**Actor**: Sistema SIGMA.
**Precondición**: Existe un usuario autenticado perteneciente a un grupo investigador.
**Comportamiento esperado**: El sistema asocia el grupo del usuario que realiza el alta como grupo propietario de la Investigación.
**Criterio de aceptación**: Dado el alta de una Investigación por un usuario del grupo G, cuando se completa el alta, entonces el campo "grupo propietario" de la Investigación es G.
**Prioridad**: Alta
**Origen**: `DOC-v1.5` RF1
**Nivel de confianza**: CONFIRMADO

### INV-RF-006: Alta de Diligencia Judicial con deduplicación por combinación Juzgado+Tipo+Número+Grupo

**Descripción**: El sistema debe reutilizar una Diligencia Judicial existente si la combinación Juzgado+Tipo de Procedimiento+Número+Grupo investigador ya existe, y crear una nueva en caso contrario.
**Actor**: Sistema SIGMA.
**Precondición**: El usuario introduce Juzgado, Tipo de Procedimiento y Número no ficticios.
**Comportamiento esperado**: El sistema busca coincidencia exacta (ignorando el año) antes de crear un nuevo registro.
**Criterio de aceptación**: Dada una combinación Juzgado+Tipo+Número+Grupo ya existente, cuando se repite esa misma combinación, entonces el sistema no crea un nuevo registro y reutiliza el existente.
**Prioridad**: Alta
**Origen**: `DOC-v1.5`, "Creación de Diligencia Judicial (DJ) para una investigación"; `CODE:RdhiDaoControlLayer/src/customDaos/CustomDiligenciasPreviasDAO.java` (`getSelectByNameNoYear`)
**Nivel de confianza**: CONFIRMADO (doc); INFERIDO (mecanismo de código)

### INV-RF-007: Asociación N:M entre Investigación y Diligencia Judicial

**Descripción**: El sistema debe permitir que una Investigación contenga varias Diligencias Judiciales y que una Diligencia Judicial pertenezca a varias Investigaciones.
**Actor**: Sistema SIGMA.
**Precondición**: Existen una Investigación y una Diligencia Judicial dadas de alta.
**Comportamiento esperado**: El sistema mantiene una relación muchos-a-muchos entre ambas entidades.
**Criterio de aceptación**: Dada una Diligencia Judicial DJ1 asociada a la Investigación INV1, cuando se asocia también a la Investigación INV2, entonces DJ1 es consultable desde ambas Investigaciones sin duplicarse.
**Prioridad**: Alta
**Origen**: `DOC-v1.5` RF1, RF3, sección "Dudas"; diagrama de clases (12.1)
**Nivel de confianza**: CONFIRMADO (regla funcional); SUPUESTO (mecanismo de persistencia, dado que no existe en SIGMA2 una entidad "Diligencia Judicial" independiente para modelar esta relación de forma nativa — ver nota técnica de CU-003).
**Notas de validación**: ¿Se creará en SIGMA 3.0 una tabla/entidad "Diligencia Judicial" independiente de "Equipo de Investigación Judicial", o se seguirá derivando la relación por coincidencia de valores Juzgado+Tipo+Número como en SIGMA2?

### INV-RF-008: Alta de Equipo de Investigación Judicial con generación de nombre compuesto

**Descripción**: El sistema debe generar automáticamente el nombre del Equipo de Investigación Judicial concatenando Grupo, Año, Iniciales de tipo de Juzgado, Número de Juzgado, Código de ciudad del Juzgado, Iniciales de tipo de procedimiento y Número de procedimiento, separados por guion bajo.
**Actor**: Sistema SIGMA.
**Precondición**: Se ha determinado que debe crearse un nuevo Equipo de Investigación Judicial (ver INV-RF-006/INV-RF-009).
**Comportamiento esperado**: El sistema construye el nombre siguiendo exactamente el patrón documentado.
**Criterio de aceptación**: Dado Grupo="PATRIMONIO", Año=2024, Iniciales de Juzgado="AP", Número de Juzgado="100", Código de ciudad="03014", Iniciales de procedimiento="A", Número de procedimiento="1/2024", cuando se genera el nombre, entonces el resultado es `PATRIMONIO_2024_AP_100_03014_A_1/2024`.
**Prioridad**: Alta
**Origen**: `DOC-v1.5` RF4; `CODE:RdhiManagerControlLayer/src/managers/DiligenciasPreviasMgr.java` (`generarNombreDiligenciaPrevia`)
**Nivel de confianza**: CONFIRMADO — coincidencia exacta entre documentación y código.

### INV-RF-009: Alta de nuevo Equipo de Investigación Judicial cuando cambia el grupo

**Descripción**: El sistema debe dar de alta un nuevo Equipo de Investigación Judicial cuando la combinación Juzgado+Tipo+Número ya existe pero se indica un grupo investigador distinto del ya registrado.
**Actor**: Sistema SIGMA.
**Precondición**: Existe una Diligencia Judicial para el grupo A; un usuario del grupo B introduce la misma combinación.
**Comportamiento esperado**: El sistema crea un nuevo registro para el grupo B en lugar de reutilizar el del grupo A.
**Criterio de aceptación**: Dada una Diligencia Judicial con Juzgado J, Tipo T, Número N para el grupo A, cuando un usuario del grupo B introduce J+T+N, entonces el sistema crea un nuevo Equipo de Investigación Judicial para el grupo B.
**Prioridad**: Alta
**Origen**: `DOC-v1.5`, "Creación de Equipo de investigación judicial para la misma Diligencia y diferente grupo Investigador"
**Nivel de confianza**: CONFIRMADO

### INV-RF-010: Independencia de Mandamientos Judiciales por Equipo de Investigación Judicial

**Descripción**: El sistema debe mantener los Mandamientos Judiciales de cada Equipo de Investigación Judicial de forma independiente de los de otros Equipos que compartan la misma Diligencia Judicial.
**Actor**: Sistema SIGMA.
**Precondición**: Existen dos o más Equipos de Investigación Judicial para la misma Diligencia Judicial (distintos grupos).
**Comportamiento esperado**: Cada Mandamiento Judicial queda vinculado a un único Equipo de Investigación Judicial (grupo).
**Criterio de aceptación**: Dado un Mandamiento Judicial creado bajo el Equipo de Investigación Judicial del grupo A, cuando se consulta el Equipo del grupo B para la misma Diligencia Judicial, entonces dicho Mandamiento no aparece en el listado del grupo B.
**Prioridad**: Alta
**Origen**: `DOC-v1.5`, "Una misma Diligencia Judicial puede estar asignada a varios grupos"; `CODE:bd/scripts/Crear_esquema.sql` (tabla `warrants`, columna `dilig_prev_id`)
**Nivel de confianza**: CONFIRMADO

### INV-RF-011: Asignación de permiso especial de visualización sin pérdida de acceso del propietario

**Descripción**: El sistema debe permitir asignar a un grupo distinto del propietario un permiso especial de visualización sobre una Diligencia Judicial y todos sus elementos descendientes, sin retirar el acceso del grupo propietario.
**Actor**: Rol Administrador / usuario con permisos de gestión.
**Precondición**: Existe una Diligencia Judicial con grupo propietario definido.
**Comportamiento esperado**: El sistema concede visibilidad al grupo receptor y mantiene la visibilidad del grupo propietario.
**Criterio de aceptación**: Dada una Diligencia Judicial del grupo A, cuando se asigna permiso especial de visualización al grupo B, entonces tanto el grupo A como el grupo B pueden consultar la Diligencia Judicial y sus elementos descendientes.
**Prioridad**: Alta
**Origen**: `DOC-v1.5`, "Gestión de permisos para las investigaciones"
**Nivel de confianza**: CONFIRMADO (regla funcional); SUPUESTO (mecanismo técnico, ver nota de CU-004 sobre el modelo de permisos por usuario+petición actualmente implementado en SIGMA2).
**Notas de validación**: ¿El nuevo modelo de permisos por grupo sustituirá completamente al modelo actual de permisos por usuario+petición individual (`USER_REQ_PERMISSIONS`/`VISIBILITY`), o convivirán ambos? ¿Cómo se implementa técnicamente la cascada de permisos a "todos los elementos descendientes" de una Diligencia Judicial?

### INV-RF-012: Reasignación completa de elementos a otro grupo con pérdida de acceso del propietario

**Descripción**: El sistema debe permitir reasignar los elementos de una Diligencia Judicial a un grupo distinto del propietario, retirando el acceso del grupo propietario original.
**Actor**: Rol Administrador / usuario con permisos de gestión.
**Precondición**: Existe una Diligencia Judicial con grupo propietario A.
**Comportamiento esperado**: El sistema transfiere la visibilidad exclusiva al grupo B y retira la del grupo A.
**Criterio de aceptación**: Dada una Diligencia Judicial del grupo A, cuando se reasigna completamente al grupo B, entonces el grupo A deja de poder consultar la Diligencia Judicial y sus elementos, y el grupo B pasa a ser el único con acceso.
**Prioridad**: Media
**Origen**: `DOC-v1.5`, "Gestión de permisos para las investigaciones"
**Nivel de confianza**: SUPUESTO — sin detalle operativo en la documentación ni evidencia de implementación en el código analizado.
**Notas de validación**: ¿Cuál es el flujo de pantalla exacto? ¿Se conserva histórico de la reasignación?

### INV-RF-013: Apertura de peticiones por el rol Administrador en nombre de cualquier grupo

**Descripción**: El sistema debe permitir que un usuario con rol Administrador abra cualquier petición de una Investigación en nombre de un grupo, aunque no pertenezca al grupo propietario de la Investigación.
**Actor**: Rol Administrador.
**Precondición**: El usuario tiene asignado el rol Administrador.
**Comportamiento esperado**: El sistema permite la apertura de la petición sin exigir pertenencia al grupo propietario.
**Criterio de aceptación**: Dado un usuario con rol Administrador y una Investigación propiedad del grupo A, cuando el usuario abre una petición de esa Investigación en nombre del grupo B, entonces el sistema permite la operación.
**Prioridad**: Media
**Origen**: `DOC-v1.4`/`DOC-v1.5`, "Gestión de permisos para las investigaciones" (regla ausente en `DOC-v1.3`)
**Nivel de confianza**: CONFIRMADO

### INV-RF-014: Campos identificativos Alias y Descripción de la Investigación

**Descripción**: El sistema debe permitir registrar en la Investigación un campo Alias (máximo 20 caracteres, usado como nombre/título identificativo) y un campo Descripción (máximo 200 caracteres).
**Actor**: Usuario de grupo investigador.
**Precondición**: Existe una Investigación dada de alta.
**Comportamiento esperado**: El sistema almacena y muestra el Alias y la Descripción asociados a la Investigación.
**Criterio de aceptación**: Dada una Investigación con Alias de longitud ≤ 20 y Descripción de longitud ≤ 200, cuando se guarda, entonces ambos valores quedan asociados a la Investigación y son visibles en su listado y detalle.
**Prioridad**: Media
**Origen**: `DOC-NIV`, "Campo Alias" y "Campo de Descripción"; confirmado visualmente en `FIGMA-Dashboard` (p. ej. "Operativo 9-Halcón" como alias y su descripción) y `FIGMA-Detalle`
**Nivel de confianza**: CONFIRMADO

### INV-RF-015: Listado/Dashboard de Investigaciones con indicador de grupos con acceso

**Descripción**: El sistema debe mostrar un listado de Investigaciones con, al menos, Alias, NIV, indicador de grupo(s) con acceso y fecha de creación.
**Actor**: Usuario de grupo investigador.
**Precondición**: Existen Investigaciones a las que el usuario tiene acceso.
**Comportamiento esperado**: El sistema presenta el listado con los campos indicados, distinguiendo cuándo hay un único grupo o varios grupos con acceso.
**Criterio de aceptación**: Dado un usuario con acceso a N Investigaciones, cuando accede al listado, entonces ve N filas con Alias, NIV, grupo(s) y fecha de creación de cada una.
**Prioridad**: Media
**Origen**: `FIGMA-Dashboard`
**Nivel de confianza**: SUPUESTO — sin respaldo en documentación funcional previa ni en código (la entidad Investigación no existe en SIGMA2).
**Notas de validación**: ¿Qué campos adicionales del listado (contadores de módulos relacionados, buscador) son responsabilidad de este módulo frente a módulos relacionados? ¿Cómo se calcula y distingue el indicador "Varios grupos" (ver INV-RN-018)?

### INV-RF-016: Detalle de Investigación con árbol jerárquico de Diligencias Judiciales

**Descripción**: El sistema debe mostrar, en el detalle de una Investigación, un árbol jerárquico expandible de Diligencias Judiciales, con sus Equipos de Investigación Judicial y los Mandamientos Judiciales de cada equipo, junto con el listado de Oficios Policiales de la Investigación.
**Actor**: Usuario de grupo investigador.
**Precondición**: Existe una Investigación con Diligencias Judiciales y/o Oficios Policiales asociados.
**Comportamiento esperado**: El sistema despliega la jerarquía Investigación > Diligencia Judicial > Equipo de Investigación Judicial > Mandamientos Judiciales al expandir cada nivel.
**Criterio de aceptación**: Dada una Investigación con una Diligencia Judicial que tiene dos Equipos de Investigación Judicial, cuando el usuario expande la Diligencia Judicial, entonces ve los dos Equipos, y al expandir cada Equipo ve sus Mandamientos Judiciales correspondientes.
**Prioridad**: Media
**Origen**: `FIGMA-Detalle`, `FIGMA-Diligencias`
**Nivel de confianza**: SUPUESTO — coherente con el diagrama de clases de `DOC-v1.5` (12.1), pero sin confirmación textual explícita de este comportamiento de interfaz en la documentación funcional.
**Notas de validación**: ¿El código mostrado junto a cada Diligencia Judicial (por ejemplo, "DGPA3_25_0000106") es un identificador funcional a definir o un dato de otro módulo (ver INV-RN-020)? ¿Qué determina el orden de los nodos en el árbol?

### INV-RF-017: Acciones de gestión sobre la Investigación (Nuevo, Histórico, Descargar, Archivar)

**Descripción**: El sistema debe ofrecer, en el detalle de una Investigación, acciones para crear un nuevo elemento asociado, consultar el histórico, descargar información y archivar la Investigación.
**Actor**: Usuario de grupo investigador con permisos suficientes.
**Precondición**: Existe una Investigación en detalle.
**Comportamiento esperado**: El sistema ejecuta la acción seleccionada sobre la Investigación.
**Criterio de aceptación**: INFORMACIÓN INSUFICIENTE — no se dispone de detalle funcional de qué hace exactamente cada acción, qué datos produce "Histórico"/"Descargar", ni qué implica "Archivar" sobre el ciclo de vida de la Investigación y sus elementos descendientes.
**Prioridad**: Baja (pendiente de definición)
**Origen**: `FIGMA-Detalle`
**Nivel de confianza**: SUPUESTO
**Notas de validación**: `DOC-v1.5` (sección "Dudas") declara expresamente pendiente de una reunión posterior a SIGMA 3.0 el ciclo de vida y la historificación de estas entidades. Es necesario confirmar si estas acciones del diseño Figma ya son objeto de una decisión posterior no reflejada en `DOC-v1.5`, o si su implementación debe esperar a dicha definición.

---

## 8. Requisitos No Funcionales

### INV-RNF-001: Auditoría de cambios de permisos

**Descripción**: Toda asignación o revocación de un permiso especial sobre una Diligencia Judicial/Investigación debe quedar registrada de forma auditable (usuario, fecha, entidad afectada, acción).
**Origen**: INFERIDO — `CODE:AuditBeanLayer/src/hibernateBeans/AuditUsersReqPermissionsBean.java` (existe ya una entidad de auditoría de permisos de usuario sobre peticiones en SIGMA2).
**Nivel de confianza**: INFERIDO.

### INV-RNF-002: Integridad y unicidad del NIV

**Descripción**: El sistema debe garantizar la unicidad del NIV a nivel de Investigación como restricción de integridad de datos, no solo como validación de interfaz.
**Origen**: CONFIRMADO — `DOC-v1.5` RF1.
**Nivel de confianza**: CONFIRMADO (regla); SUPUESTO (mecanismo: si se implementará como restricción única a nivel de base de datos o solo como comprobación aplicativa).
**Notas de validación**: ¿La unicidad del NIV se implementará como restricción `UNIQUE` a nivel de base de datos sobre la nueva entidad Investigación, o solo como comprobación aplicativa previa al alta?

### INV-RNF-003: Confidencialidad y control de acceso por grupo

**Descripción**: El acceso a una Investigación y sus elementos descendientes debe estar restringido por grupo investigador (propietario o con permiso especial), de forma consistente con la clasificación "Restringida" del propio documento funcional que origina estos requisitos.
**Origen**: CONFIRMADO — `DOC-v1.5`, control de distribución del documento y sección "Gestión de permisos".
**Nivel de confianza**: CONFIRMADO.

### INV-RNF-004: Rendimiento de la vista jerárquica de Investigación

**Descripción**: El árbol de Diligencias Judiciales/Equipos/Mandamientos Judiciales del detalle de una Investigación debe permitir su expansión y consulta sin degradación perceptible del tiempo de respuesta en investigaciones con un volumen significativo de elementos asociados (en el ejemplo del diseño se muestran 12 Diligencias Judiciales, 12 Oficios Policiales y 25 Prealtas).
**Origen**: SUPUESTO — `FIGMA-Detalle`; no hay cifra objetivo (SLA) definida en ninguna fuente analizada.
**Nivel de confianza**: SUPUESTO.
**Notas de validación**: ¿Cuál es el volumen máximo esperado de Diligencias Judiciales/Mandamientos por Investigación y el tiempo de respuesta objetivo?

---

## 9. Interfaces del Sistema

### 9.1 Interfaces de usuario identificadas

| Pantalla | Descripción | Origen |
|---|---|---|
| Dashboard de Investigaciones | Listado de Investigaciones con contadores globales de módulos relacionados (Mandamientos Judiciales, Oficios Policiales, Intervenciones, Conservación de datos, LECRIM, Salvaguardas) y buscador por tipo/nombre. | `FIGMA-Dashboard` (SUPUESTO en cuanto a comportamiento exacto de cada contador/filtro, fuera del alcance de detalle de este módulo salvo el propio listado de Investigaciones) |
| Detalle de Investigación | Cabecera con NIV, grupo(s), fechas y acciones (Nuevo, Histórico, Descargar, Archivar); paneles de Diligencias Judiciales, Oficios Policiales y Pre-Altas asociadas. | `FIGMA-Detalle` (SUPUESTO) |
| Árbol de Diligencias Judiciales desplegado | Expansión de una Diligencia Judicial para mostrar sus Equipos de Investigación Judicial (por grupo) y, al expandir cada equipo, sus Mandamientos Judiciales con estado. | `FIGMA-Diligencias` (SUPUESTO) |
| Detalle de documento/Mandamiento Judicial dentro de una Investigación | Ficha del Mandamiento Judicial (Provincia, Ciudad, Juzgado, Tipo de Procedimiento, Número, Operadora, Grupo, Centro de Monitorización, Fecha, NIV, archivo adjunto) con pestañas de Petición/Datos adicionales/Conservación/Intervención y visor de documento. | `FIGMA-Documento` (fuera de alcance de detalle funcional propio de este módulo — pertenece a Mandamientos Judiciales; se referencia solo por mostrar el NIV heredado de la Investigación) |
| Formulario de petición con campo NIV | Campo de texto NIV, máximo 10 caracteres, con validación de formato CNP, visible/habilitado según configuración (`CDActivarNIV`). | `CODE:FrontDAPI/WebContent/javascriptSrc/front.petition.form.js`; `CODE:RdhiPreAltaModule/WebContent/javascriptSrc/preAlta.panel.mainFormPanel.js` (INFERIDO) |

### 9.2 Interfaces con sistemas externos

No se han identificado interfaces con sistemas externos específicas de este módulo. Las integraciones con sistemas externos (envío/recepción Lecrim, Salvaguardas, firma de Mandamientos Judiciales, CSP/Operadoras) pertenecen a los módulos documentales de Lecrim, Salvaguardas y Mandamientos Judiciales, fuera del alcance de este documento.

### 9.3 Formatos de entrada y salida de datos

| Dato | Formato |
|---|---|
| NIV (CNP) | Cadena de 10 caracteres: `[A-Za-zÑñ][A-Za-zÑñ/][0-9]{5}/[0-9]{2}` — CONFIRMADO/INFERIDO |
| NIV (GC) | Cadena de 22 caracteres: `AAAA` (año) + `000000` (código de unidad) + `NNNNNNNNNN` (autonumérico) — CONFIRMADO (doc), sin evidencia de implementación |
| Alias de Investigación | Cadena de hasta 20 caracteres — CONFIRMADO |
| Descripción de Investigación | Cadena de hasta 200 caracteres — CONFIRMADO |
| Nombre compuesto de Equipo de Investigación Judicial | Cadena `Grupo_Año_InicialesJuzgado_NúmeroJuzgado_CódigoCiudad_InicialesTipoProcedimiento_NúmeroProcedimiento` — CONFIRMADO |

---

## 10. Criterios de Aceptación

| Funcionalidad | Criterio de aceptación | RF relacionados |
|---|---|---|
| Alta de Investigación | NIV único, con formato validado según organismo; fechas de creación/modificación y grupo propietario asignados automáticamente. | INV-RF-001 a INV-RF-005 |
| Alta de Diligencia Judicial | Reutilización si la combinación Juzgado+Tipo+Número+Grupo ya existe; alta nueva en caso contrario; asociación N:M con Investigaciones. | INV-RF-006, INV-RF-007 |
| Alta de Equipo de Investigación Judicial | Nombre compuesto generado automáticamente con el patrón documentado; alta de nuevo equipo si cambia el grupo para la misma Diligencia Judicial; Mandamientos Judiciales independientes por equipo. | INV-RF-008, INV-RF-009, INV-RF-010 |
| Gestión de permisos | Permiso especial de visualización no retira acceso del propietario; asignación completa sí lo retira; rol Administrador opera en nombre de cualquier grupo. | INV-RF-011, INV-RF-012, INV-RF-013 |
| Identificación de la Investigación | Alias (≤20) y Descripción (≤200) visibles en listado y detalle. | INV-RF-014 |
| Interfaz de consulta | Listado y detalle jerárquico navegables sin modificar los datos subyacentes. | INV-RF-015, INV-RF-016 |
| Acciones de ciclo de vida | INFORMACIÓN INSUFICIENTE — sin criterio verificable hasta resolver las preguntas de validación de INV-RF-017. | INV-RF-017 |

---

## 11. Glosario del Dominio

| Término | Definición | Variantes/sinónimos detectados |
|---|---|---|
| **INV / Investigación** | Entidad de agrupación de primer nivel identificada por un NIV, con fecha de creación, fecha de última modificación y grupo investigador propietario; puede contener Diligencias Judiciales y Oficios Policiales. | — |
| **NIV** | Código único que identifica una Investigación. Formato de 10 caracteres en CNP, de 22 caracteres en GC. | En el diseño Figma aparece también con un formato no estandarizado en el listado ("NIV-2024-00847"), ver INV-RN-021. |
| **DJ / Diligencia Judicial** | Elemento compuesto por Juzgado + Tipo de Procedimiento Judicial + Número de Procedimiento, todos con valores no ficticios. Denominada anteriormente "Procedimiento Judicial (PJ)". | PJ (terminología anterior, `DOC-PJ-v1`/`v1.1`/`v1.2`) |
| **OP / Oficios Policiales** | Elemento compuesto por Juzgado ficticio + Tipo de Procedimiento Judicial ficticio + Número de Procedimiento, asociado a peticiones Lecrim o Salvaguardas. Fuera de alcance de detalle funcional en este documento. | — |
| **Equipo de Investigación Judicial** | Asociación entre una Diligencia Judicial y un Grupo investigador, con nombre compuesto generado automáticamente. Conocida en SIGMA2 como "Diligencia Previa (DP)". | DP (terminología SIGMA2); en `DOC-PJ-v1.2` se denominó también "Línea de investigación (LI)" en una versión intermedia ya superada. |
| **DP / Diligencia Previa** | Nombre usado en el código y base de datos de SIGMA2 (tabla `DILIGENCIAS_PREVIAS`) para la entidad que en la documentación de SIGMA 3.0 se divide conceptualmente en Diligencia Judicial + Equipo de Investigación Judicial. | Ver nota de arquitectura en sección 3.1. |
| **MJ / Mandamiento Judicial** | Documento/autorización judicial vinculado a un Equipo de Investigación Judicial concreto (tabla `warrants` en el código). Detalle funcional fuera de alcance (módulo Mandamientos Judiciales). | Warrant (nombre en código) |
| **PJ / Procedimiento Judicial** | Terminología usada en versiones documentales anteriores (`DOC-PJ-v1` a `v1.2`) para lo que después pasó a llamarse Diligencia Judicial. | — |
| **LEC / Petición Lecrim** | Petición policial asociada a un Oficio Policial. Fuera de alcance de detalle funcional en este documento (ver `DocFuncional/Lecrim`). | — |
| **SLV / Petición Salvaguardas** | Petición policial asociada a un Oficio Policial. Fuera de alcance de detalle funcional en este documento. | — |
| **Grupo investigador / Código de Grupo** | Unidad organizativa (basada en la jerarquía de Active Directory del sistema, `AD_H_NODE_ID`) propietaria de una Investigación o de un Equipo de Investigación Judicial, y unidad de asignación de permisos especiales. | COD_GRUPO (nombre de columna en código) |
| **Alias** | Nombre corto/acrónimo identificativo de una Investigación (máximo 20 caracteres). | — |
| **Descripción** | Texto breve descriptivo de una Investigación (máximo 200 caracteres). | — |
| **Juzgado ficticio / no ficticio** | Un Juzgado (o Tipo de Procedimiento Judicial) "ficticio" es un valor reservado (p. ej. "LECRIM", "SALVAGUARDAS") usado para representar peticiones que no corresponden a un procedimiento judicial real; "no ficticio" indica un Juzgado/Tipo real. | — |
| **VISIBILITY** | Campo técnico (código SIGMA2) que indica si un usuario tiene concedida visibilidad especial sobre una petición concreta. | — |
| **CDActivarNIV** | Parámetro de configuración de acción/tipo de petición que activa/desactiva la visibilidad y edición del campo NIV en el formulario correspondiente. | — |
| **AD_H_NODE_ID** | Identificador técnico del nodo de jerarquía de Active Directory asociado a un Grupo investigador o a una Diligencia Previa/Equipo de Investigación Judicial. | — |
| **CSP** | Communication Service Provider (Operadora de telecomunicaciones), visible como dato en el detalle de un Mandamiento Judicial. Fuera de alcance funcional de este módulo. | Operadora |

---

## 12. Apéndices

### 12.1 Diagramas de clases (fuente: `DOC-v1.5`)

- `1.Investigaciones_DiligenciasJudiciales_v1.5_images/image_rId16.png`: jerarquía Investigación → {Oficios Policiales → Lecrim/Salvaguardas; Diligencias Judiciales → Equipo de Investigación Judicial → Mandamientos Judiciales → Conservación de Datos/Intervenciones}.
- `1.Investigaciones_DiligenciasJudiciales_v1.5_images/image_rId17.png`: ejemplo con dos Investigaciones (Investigación 1 e Investigación 2, cada una con su NIV); la Investigación 1 tiene tres Diligencias Judiciales (A, B, C) con hasta dos Equipos de Investigación Judicial cada una (por grupo), cada Equipo con sus propios Mandamientos Judiciales y Peticiones CD/ILC; la "Diligencia Judicial C" se muestra compartida entre la Investigación 1 y la Investigación 2, evidenciando visualmente la relación N:M (INV-RN-009).

### 12.2 Evolución de la documentación funcional previa (histórico de versiones)

| Cambio | Versión en la que aparece | Detalle |
|---|---|---|
| Terminología inicial "Procedimiento Judicial (PJ)" / "Diligencia Previa (DP)" | `DOC-PJ-v1` a `v1.2` | DP definida como PJ + Grupo investigador; existían tipos "Judicial" y "Policial" de DP según ficticiedad del PJ. |
| Introducción confusa de "Investigación" como sinónimo de PJ y "Línea de investigación (LI)" | `DOC-PJ-v1.2` | Versión transitoria: renombra PJ a "Investigación" y DP a "Diligencia (DI)"; introduce "Línea de investigación" = Diligencia + Grupo. Terminología abandonada en versiones posteriores. |
| Renombrado del documento a "Investigaciones_DiligenciasJudiciales" y consolidación de terminología actual (INV, DJ, OP, Equipo de Investigación Judicial) | `DOC-v1.3` | RF1 Investigación con NIV (GC pendiente de definir), Grupo (sin distinguir aún propietario de asociado); RF2 Oficios Policiales incluía "+ Grupo investigador" en su composición. |
| NIV: se define completamente el formato GC (22 caracteres) y se pasa de "Grupo" a "Código de Grupo" (propietario único); RF2 deja de incluir el grupo en su composición; RF4 pasa a llamarse "Equipo de investigación Judicial"; se añade la regla del rol Administrador | `DOC-v1.4` | Cambios consolidados y mantenidos en `DOC-v1.5`. |
| Última revisión, sin cambios de contenido reseñados adicionales respecto a v1.4 | `DOC-v1.5` | Versión vigente y prevalente para este documento. |
| Definición de los campos Alias y Descripción de la Investigación | `DOC-NIV` v1.0 | Documento específico complementario a RF1, no integrado en `DOC-v1.5`. |

### 12.3 Capturas de diseño Figma analizadas

- `screenshots/Dashboard_Investigaciones.png` — listado de Investigaciones y contadores de módulos relacionados.
- `screenshots/Detalle_Investigacion.png` — cabecera de detalle de Investigación, panel de Diligencias Judiciales y de Oficios Policiales, tabla de Pre-Altas.
- `screenshots/Diligencias_invetigacion_desplegadas.png` — árbol de Diligencias Judiciales expandido, mostrando Equipos de Investigación Judicial y sus Mandamientos Judiciales con estado.
- `screenshots/Detalle_documento_de_una_investigacion.png` — ficha de un Mandamiento Judicial concreto dentro de una Investigación, con el campo NIV en formato CNP de 10 caracteres.

Todas las capturas corresponden a "SIGMA 3.0 FRONTEND" según la cabecera visible en cada una, y se han tratado como la evidencia visual más autoritativa del diseño objetivo de SIGMA 3.0 para este módulo, conforme al encargo de este análisis.
