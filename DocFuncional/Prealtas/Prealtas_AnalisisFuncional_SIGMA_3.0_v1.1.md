|  |  |  |  |
|---|---|---|---|
|  |  |  |  |
| Análisis Funcional Prealtas SIGMA 3.0 | Análisis Funcional Prealtas SIGMA 3.0 | Análisis Funcional Prealtas SIGMA 3.0 | Análisis Funcional Prealtas SIGMA 3.0 |
|  |  |  |  |
| **Versión:** | 1.1 |  |  |
| **Fecha:** | 2025/07/16 |  |  |
|  |  |  |  |

**Control del Documento**

**Control de distribución:****	**

| Autor | María Rodera Moreno | 2025/07/16 |
|---|---|---|
| **Revisado por** |  |  |
| **Nombre fichero** | Prealtas_AnalisisFuncional_SIGMA_3.0_v1.1.Docx | Prealtas_AnalisisFuncional_SIGMA_3.0_v1.1.Docx |
| **********************Nivel de Confidencialidad****** |  |  |
| **Distribución** | Restringida | Restringida |

**Control de**** cambios****:**

| Versión | Fecha actualización | Modificaciones en esta versión |
|---|---|---|
| 1.0 | 2025/07/10 | Versión inicial |
| 1.1 | 2025/07/16 | Revisado por María Rodera |

**Contenido**

# INTRODUCCIÓN

## Objetivos

Establecer una aproximación básica inicial a los requisitos funcionales para permitir al usuario realizar operaciones sobre “Prealtas” y la creación de las peticiones de “Conservación de Datos” en el sistema SIGMA 3.0.

## Ámbito

Este documento se establece una aproximación inicial que, una vez aprobado su contenido, será ampliada en posteriores análisis más detallados.

## Asunciones

Este análisis establece una base sobre la que trabajar en el análisis más pormenorizado y en detalle de las operaciones sobre “Prealtas” y la creación de las peticiones de “Conservación de Datos” en el sistema SIGMA 3.0.

# Requisitos funcionales

Se detallan los datos e información que se van a requerir para la gestión de los distintos tipos de peticiones de Prealtas:

* Creación de Prealta.
* Carga masiva de peticiones a una Prealta.
* Rechazar peticiones, añadir información adicional, generar peticiones de CD que provienen de una prealta.
## RF1.  Creación Prealta.

A continuación, se detallan los datos requeridos para la creación de una Prealta:

1. NIV (solo en CNP):  obligatoria cumplimentación bajo la siguiente validación del formato.
1. Longitud: 10 caracteres
1. El primer carácter es una letra
1. El segundo carácter puede ser una letra o “/”
1. Los siguientes caracteres son numéricos
1. El siguiente carácter es siempre “/”
1. Los dos últimos caracteres son dígitos y corresponden al año en curso.
1. Operadora: Selección de la operadora, de obligatoria cumplimentación.
1. Servicio: Selector del tipo de servicio, de obligatoria cumplimentación, desglosado los tipos más adelante.
1. Dato aportado: Selector del tipo de dato aportado, de obligatoria cumplimentación, desglosado los tipos más adelante.
GC

![image](Prealtas_AnalisisFuncional_SIGMA_3.0_v1.1_images/image_rId12.png)

CNP

![image](Prealtas_AnalisisFuncional_SIGMA_3.0_v1.1_images/image_rId13.png)

A continuación, se detallan los datos requeridos para la creación de peticiones de CD desglosados por Servicio y Tipo de Dato Aportado (en adelante TDA).

### Datos peticiones Conservación de Datos por Tipo de Dato Aportado

A continuación, se detallan los datos requeridos para la creación de una petición:

1. Prioridad de la Petición: Selección de la prioridad de la petición, de obligatoria cumplimentación, viene precargado por defecto con el valor “Normal”.
1. Identificador de la Petición Anterior Relacionada (Opcional):
1. Servicio: Selector del tipo de servicio, de obligatoria cumplimentación, desglosado los tipos más adelante.
1. Dato aportado: Selector del tipo de dato aportado, de obligatoria cumplimentación, desglosado los tipos más adelante.
A continuación, se detallan los datos requeridos para la creación de peticiones de CD desglosados por Servicio y Tipo de Dato Aportado (en adelante TDA).

#### Servicio de Telefonía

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
* Formato: 8 dígitos, 1 carácter de control (letra).
* Longitud: de entre 9 caracteres.
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* CIF
* Código de País: Seleccionar un país del selector de obligatoria cumplimentación.
* CIF:  obligatoria cumplimentación bajo la siguiente validación del formato.
* Formato: 1 letra, 7 dígitos, 1 carácter de control (letra o número).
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
* Formato: Letra inicial + 7 dígitos + letra final de control.
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* Nombre
* Tratamiento: Seleccionar un tratamiento del selector de obligatoria cumplimentación.
* Nombre: Campo de obligada cumplimentación
* Parte entre nombre y apellidos: Campo opcional
* Primer apellido: Campo de obligada cumplimentación
* Prefijo al apellido: Campo opcional
* Sufijo al apellido: Campo opcional
* Segundo apellido: Campo opcional
* Prefijo al segundo apellido: Campo opcional
* Sufijo al segundo apellido: Campo opcional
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
* Soporte Cabina
* Soporte Cabina: caracteres, con una longitud de 19 posiciones, campo de obligada cumplimentación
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
#### Servicio de Acceso a Internet

Se detallan los datos necesarios para la creación de peticiones de CD para el servicio de Acceso a Internet por TDA:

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
* IMEI
* IMEI: Sólo caracteres numéricos. Longitud entre 14 y 17 dígitos de obligatoria cumplimentación.
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* DNI
* Código de país: Seleccionar un país del selector de obligatoria cumplimentación.
* DNI obligatoria cumplimentación bajo la siguiente validación del formato.
* Formato: 8 dígitos, 1 carácter de control (letra).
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
* Formato: Letra inicial + 7 dígitos + letra final de control.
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
* MAC
* MAC: campo de obligatoria cumplimentación con el siguiente formato.
* 11:11:11:11:11:11.
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
#### Servicio de Email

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
* Formato: 8 dígitos, 1 carácter de control (letra).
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
* Formato: Letra inicial + 7 dígitos + letra final de control.
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* Email
* Email: obligatoria cumplimentación bajo la siguiente validación del formato.
* usuario+@+dominio+.com.
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
#### Servicio de Consulta No Estructurada

Se detallan los datos necesarios para la creación de peticiones de CD para el servicio de Consulta No Estructurada:

* Texto no estructurado
* Fecha y hora inicial: Tiene que ser una fecha anterior a la fecha actual, son de obligatoria cumplimentación.
* Fecha y hora final: Tiene que ser una fecha anterior a la fecha actual y superior a la fecha y hora de inicio, son de obligatoria cumplimentación.
* Fichero adjunto a la petición de CD
### Catalogo Peticiones HIA

Dependiendo de lo que se seleccione en los campos de “Servicio” y “Dato Aportado”, se cargaran listados con las peticiones que estén disponibles en el catálogo para esos valores introducidos:

Seleccionaremos las peticiones que añadiremos a la prealta.

![image](Prealtas_AnalisisFuncional_SIGMA_3.0_v1.1_images/image_rId18.png)

# Acciones para la gestión de peticiones de PREALTA

A continuación, se detallan las distintas acciones que se pueden realizar para la gestión de peticiones de Prealtas.

## Acciones en los listados de Conservación de Datos.

A continuación, se detallan las acciones sobre peticiones de Prealtas que se puede realizar desde los listados.

### Generar Documento

Esta funcionalidad permite general el documento Word de la prealta:

![image](Prealtas_AnalisisFuncional_SIGMA_3.0_v1.1_images/image_rId19.png)

El documento Word descargado contendrá la siguiente información.

![image](Prealtas_AnalisisFuncional_SIGMA_3.0_v1.1_images/image_rId20.png)

### Generar Prealtas de Excel

Esta funcionalidad permite hacer Carga masiva de peticiones a una Prealta, solo para rol Administrador, está activa únicamente cuando:

* el Estado es "Pendiente"
![image](Prealtas_AnalisisFuncional_SIGMA_3.0_v1.1_images/image_rId21.png)

Al hacer clic en el botón nos aparecerá un “formulario de generación de prealtas a partir de plantilla”,

![image](Prealtas_AnalisisFuncional_SIGMA_3.0_v1.1_images/image_rId22.png)

En el campo “Servicio” sólo se pueden seleccionar las opciones “Telefonía”, “Acceso a Internet” y “Email”.

En caso de haber optado por “Telefonía”, en el campo “Dato Aportado” tendremos que seleccionar la opción “Identificador de Celda”, “IMEI” y “Teléfono Móvil”.

Si hemos elegido la opción “Acceso a Internet”, en el campo “Dato Aportado” tendremos que seleccionar la opción “IMEI”, “IP” y “Teléfono Móvil”.

Si hemos elegido la opción de “Email” en el campo “Dato Aportado” tendremos que seleccionar la opción “Teléfono Móvil”.

Ya que solo se pueden seleccionar peticiones del catálogo que tengan estos datos aportados para la carga masiva.

![image](Prealtas_AnalisisFuncional_SIGMA_3.0_v1.1_images/image_rId23.png)

Se deberá rellenar el fichero con la plantilla Excel para poder realizar la petición, el formato de la plantilla es el siguiente:

![image](Prealtas_AnalisisFuncional_SIGMA_3.0_v1.1_images/image_rId24.png)

Una vez creado aparecerá el siguiente mensaje

![image](Prealtas_AnalisisFuncional_SIGMA_3.0_v1.1_images/image_rId25.png)

Se visualizará la petición asociada a la prealta.

![image](Prealtas_AnalisisFuncional_SIGMA_3.0_v1.1_images/image_rId26.png)

## Acciones incluidas en el formulario de Prealtas.

### Rechazar peticiones

Esta funcionalidad permite rechazar peticiones asociadas a las prealtas, está activa únicamente cuando:

* el Estado es "Pendiente"
![image](Prealtas_AnalisisFuncional_SIGMA_3.0_v1.1_images/image_rId27.png)

Al clicar en el botón se nos abrirá el formulario para confirmar el rechazo.

![image](Prealtas_AnalisisFuncional_SIGMA_3.0_v1.1_images/image_rId28.png)

A continuación, visualizaremos el cambio de estado en la petición de la prealta.

![image](Prealtas_AnalisisFuncional_SIGMA_3.0_v1.1_images/image_rId29.png)

### Añadir información adicional

Esta funcionalidad sirve para añadir información adicional a una o varias peticiones, está activa únicamente cuando:

* el Estado es "Pendiente"
![image](Prealtas_AnalisisFuncional_SIGMA_3.0_v1.1_images/image_rId30.png)

Si la petición no contiene información adicional se abrirá el siguiente modal para incluir la información

![image](Prealtas_AnalisisFuncional_SIGMA_3.0_v1.1_images/image_rId31.png)

En caso de contener ya información se mostrará en el modal pudiendo editar los campos.

![image](Prealtas_AnalisisFuncional_SIGMA_3.0_v1.1_images/image_rId32.png)

### Generar Peticiones de CD que provienen de Prealtas

Para poder generar las peticiones de CD debemos seleccionar todas las peticiones, independientemente del estado que tengan, aunque las de estado rechazadas no se generaran, y hacer clic en el botón.

![image](Prealtas_AnalisisFuncional_SIGMA_3.0_v1.1_images/image_rId33.png)

Nos aparecerá la siguiente ventana, en la que tendremos que añadir los datos para la creación del MJ:

![image](Prealtas_AnalisisFuncional_SIGMA_3.0_v1.1_images/image_rId34.png)

Se rellenan los datos y se generan las peticiones.

# Acrónimos y referencias

## Tabla de acrónimos

| Acrónimo | Descripción |
|---|---|
| CD | Conservación de Datos |
| MJ | Mandamiento Judicial |
| PRE | Prealtas |

# Aprobación

Sign-off de cliente.

| Cliente | Aprobador | Fecha | Firma |
|---|---|---|---|
| CNP |  |  |  |
| GC |  |  |  |

