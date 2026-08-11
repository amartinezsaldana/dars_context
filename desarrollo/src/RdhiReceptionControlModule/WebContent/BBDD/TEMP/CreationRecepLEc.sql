-- Generado por Oracle SQL Developer Data Modeler 18.1.0.082.1035
--   en:        2019-01-08 18:15:28 CET
--   sitio:      Oracle Database 12c
--   tipo:      Oracle Database 12c



CREATE TABLE additional_attachments (
    additional_attachment_id         NUMBER NOT NULL,
    additional_attachment_size       VARCHAR2(50 CHAR),
    response_id                      NUMBER NOT NULL,
    additional_attachment_path       VARCHAR2(255 CHAR),
    additional_attachment_filename   VARCHAR2(255 CHAR),
    signature_id                     NUMBER
);

CREATE UNIQUE INDEX additional_attachments_pk ON
    additional_attachments (
        additional_attachment_id
    ASC );

ALTER TABLE additional_attachments ADD CONSTRAINT additional_attachments_pk PRIMARY KEY ( additional_attachment_id );

CREATE TABLE countries (
    country_id     NUMBER NOT NULL,
    country_code   VARCHAR2(2 CHAR) NOT NULL,
    country_name   VARCHAR2(50 CHAR) NOT NULL
);

CREATE UNIQUE INDEX countries_pk ON
    countries (
        country_id
    ASC );

ALTER TABLE countries ADD CONSTRAINT countries_pk PRIMARY KEY ( country_id );

CREATE TABLE court_types (
    court_type_id     NUMBER NOT NULL,
    court_type_name   VARCHAR2(255 CHAR) NOT NULL,
    court_type_code   VARCHAR2(255 CHAR)
);

CREATE UNIQUE INDEX court_types_pk ON
    court_types (
        court_type_id
    ASC );

ALTER TABLE court_types ADD CONSTRAINT court_types_pk PRIMARY KEY ( court_type_id );

CREATE TABLE courts (
    court_id        NUMBER NOT NULL,
    court_code      VARCHAR2(255 CHAR),
    court_desc      VARCHAR2(255 CHAR) NOT NULL,
    court_show      VARCHAR2(255 CHAR),
    court_number    VARCHAR2(255 CHAR),
    court_type_id   NUMBER NOT NULL,
    town_id         NUMBER NOT NULL,
    province_id     NUMBER NOT NULL
);

CREATE UNIQUE INDEX courts_pk ON
    courts (
        court_id
    ASC );

ALTER TABLE courts ADD CONSTRAINT courts_pk PRIMARY KEY ( court_id );

CREATE TABLE csps (
    csp_id           NUMBER NOT NULL,
    csp_desc         VARCHAR2(255 CHAR) NOT NULL,
    csp_show         VARCHAR2(255 CHAR),
    csp_alias        VARCHAR2(255 CHAR),
    csp_host_alias   VARCHAR2(255 CHAR),
    csp_hidden       NUMBER(*,0) DEFAULT 1 NOT NULL
);

CREATE UNIQUE INDEX csps_pk ON
    csps (
        csp_id
    ASC );

ALTER TABLE csps ADD CONSTRAINT csps_pk PRIMARY KEY ( csp_id );

CREATE TABLE data_headers (
    data_header_id   NUMBER NOT NULL,
    country_id       NUMBER NOT NULL,
    request_number   VARCHAR2(255 CHAR),
    csp_id           NUMBER NOT NULL,
    timestamp        VARCHAR2(255 CHAR) NOT NULL,
    warrant_id       NUMBER,
    court_id         NUMBER
);

CREATE UNIQUE INDEX data_headers_pk ON
    data_headers (
        data_header_id
    ASC );

ALTER TABLE data_headers ADD CONSTRAINT data_headers_pk PRIMARY KEY ( data_header_id );

CREATE TABLE db_version (
    db_version     VARCHAR2(10 CHAR) NOT NULL,
    date_version   DATE
);

CREATE TABLE error_types (
    error_type_id   NUMBER NOT NULL,
    error_code      VARCHAR2(2 CHAR) NOT NULL,
    error_desc      VARCHAR2(255 CHAR) NOT NULL
);

CREATE UNIQUE INDEX error_types_pk ON
    error_types (
        error_type_id
    ASC );

ALTER TABLE error_types ADD CONSTRAINT error_types_pk PRIMARY KEY ( error_type_id );

CREATE TABLE generated_errors (
    generated_error_id             NUMBER NOT NULL,
    generated_error_info           VARCHAR2(255 CHAR) NOT NULL,
    generated_error_contact_info   VARCHAR2(255 CHAR),
    generated_error_date           VARCHAR2(255 CHAR) NOT NULL,
    generated_error_type_id        NUMBER NOT NULL,
    generated_error_filename       VARCHAR2(255 CHAR) NOT NULL,
    response_id                    NUMBER NOT NULL
);

CREATE UNIQUE INDEX generated_errors_pk ON
    generated_errors (
        generated_error_id
    ASC );

ALTER TABLE generated_errors ADD CONSTRAINT generated_errors_pk PRIMARY KEY ( generated_error_id );

CREATE TABLE generated_excels (
    generated_excel_id     NUMBER NOT NULL,
    generated_excel_date   VARCHAR2(255 CHAR) NOT NULL,
    response_id            NUMBER NOT NULL,
    generated_excel_size   VARCHAR2(50 CHAR),
    generated_excel_path   VARCHAR2(255 CHAR),
    generated_excel_name   VARCHAR2(255 CHAR)
);

CREATE UNIQUE INDEX generated_excels_pk ON
    generated_excels (
        generated_excel_id
    ASC );

ALTER TABLE generated_excels ADD CONSTRAINT generated_excels_pk PRIMARY KEY ( generated_excel_id );

CREATE TABLE lc0025_responses (
    lc025_id                        NUMBER(19) NOT NULL,
    lc025_lc003_id                  NUMBER(19) NOT NULL,
    lc025_reception_date            TIMESTAMP WITH TIME ZONE NOT NULL,
    lc025_status                    NUMBER(10),
    lc025_data_type                 NUMBER(10) NOT NULL,
    lc025_additional_other_info     VARCHAR2(500 CHAR),
    lc025_additional_contact_info   VARCHAR2(500 CHAR),
    lc025_lc02x_rsp_status_id       NUMBER(10),
    lc025_filename                  VARCHAR2(255 CHAR) NOT NULL,
    lc025_filepath                  VARCHAR2(255 CHAR),
    lc025_lc027_id                  NUMBER(10) NOT NULL,
    lc025_signature_id              NUMBER(10) NOT NULL,
    lc025_etsi_type                 NUMBER(10)
);

CREATE UNIQUE INDEX idx_lc025 ON
    lc0025_responses (
        lc025_id
    ASC );

ALTER TABLE lc0025_responses ADD CONSTRAINT pk_lc025 PRIMARY KEY ( lc025_id );

CREATE TABLE lc026_response_attachments (
    lc0026_lc025_id              NUMBER(19) NOT NULL,
    lc026_attachment_path        VARCHAR2(250 CHAR),
    lc026_attachment_file_name   VARCHAR2(250 CHAR)
);

ALTER TABLE lc026_response_attachments ADD CONSTRAINT pk_lc026 PRIMARY KEY ( lc0026_lc025_id );

CREATE TABLE lc027_responses_types (
    lc027_id                 NUMBER(10) NOT NULL,
    lc027_desc               VARCHAR2(255 CHAR),
    lc027_module_id          NUMBER(10),
    lc027_suffix_extension   VARCHAR2(255 CHAR)
);

ALTER TABLE lc027_responses_types ADD CONSTRAINT pk_lc027 PRIMARY KEY ( lc027_id );

CREATE TABLE lc028_response_error_info (
    lc0028_lc025_id            NUMBER(19) NOT NULL,
    lc028_error_info           VARCHAR2(500 CHAR),
    lc028_error_contact_info   VARCHAR2(250 CHAR)
);

ALTER TABLE lc028_response_error_info ADD CONSTRAINT pk_lc028 PRIMARY KEY ( lc0028_lc025_id );

CREATE TABLE procedure_types (
    procedure_type_id     NUMBER NOT NULL,
    procedure_type_desc   VARCHAR2(255 CHAR) NOT NULL,
    procedure_type_show   VARCHAR2(255 CHAR)
);

CREATE UNIQUE INDEX procedure_types_pk ON
    procedure_types (
        procedure_type_id
    ASC );

ALTER TABLE procedure_types ADD CONSTRAINT procedure_types_pk PRIMARY KEY ( procedure_type_id );

CREATE TABLE provinces (
    province_id     NUMBER NOT NULL,
    province_name   VARCHAR2(50 CHAR) NOT NULL,
    country_id      NUMBER NOT NULL,
    province_code   VARCHAR2(50 CHAR) NOT NULL
);

CREATE UNIQUE INDEX province_code_unique ON
    provinces (
        province_code
    ASC );

CREATE UNIQUE INDEX provinces_pk ON
    provinces (
        province_id
    ASC );

ALTER TABLE provinces ADD CONSTRAINT provinces_pk PRIMARY KEY ( province_id );

ALTER TABLE provinces ADD CONSTRAINT province_code_unique UNIQUE ( province_code );

CREATE TABLE received_errors (
    received_error_id             NUMBER NOT NULL,
    received_error_filename       VARCHAR2(255 CHAR) NOT NULL,
    received_error_error_date     VARCHAR2(255 CHAR) NOT NULL,
    received_error_information    VARCHAR2(255 CHAR) NOT NULL,
    received_error_contact_info   VARCHAR2(255 CHAR),
    received_error_type_id        NUMBER NOT NULL,
    response_id                   NUMBER NOT NULL
);

CREATE UNIQUE INDEX received_errors_pk ON
    received_errors (
        received_error_id
    ASC );

ALTER TABLE received_errors ADD CONSTRAINT received_errors_pk PRIMARY KEY ( received_error_id );

CREATE TABLE response_api_process_state (
    rsp_api_process_state_id     NUMBER NOT NULL,
    rsp_api_process_state_show   VARCHAR2(255 CHAR),
    rsp_api_process_state_desc   VARCHAR2(255 CHAR)
);

CREATE UNIQUE INDEX response_api_process_state_pk ON
    response_api_process_state (
        rsp_api_process_state_id
    ASC );

ALTER TABLE response_api_process_state ADD CONSTRAINT response_api_process_state_pk PRIMARY KEY ( rsp_api_process_state_id );

CREATE TABLE response_process_state (
    response_process_state_id     NUMBER NOT NULL,
    response_process_state_show   VARCHAR2(20 CHAR) NOT NULL,
    response_process_state_desc   VARCHAR2(100 CHAR)
);

CREATE UNIQUE INDEX response_process_state_pk ON
    response_process_state (
        response_process_state_id
    ASC );

ALTER TABLE response_process_state ADD CONSTRAINT response_process_state_pk PRIMARY KEY ( response_process_state_id );

CREATE TABLE response_status (
    response_status_id     NUMBER NOT NULL,
    response_status_show   VARCHAR2(20 CHAR) NOT NULL,
    response_status_desc   VARCHAR2(100 CHAR)
);

CREATE UNIQUE INDEX response_status_pk ON
    response_status (
        response_status_id
    ASC );

ALTER TABLE response_status ADD CONSTRAINT response_status_pk PRIMARY KEY ( response_status_id );

CREATE TABLE responses (
    response_id                 NUMBER NOT NULL,
    sent_request_pk_id          NUMBER NOT NULL,
    response_reception_date     VARCHAR2(255 CHAR) NOT NULL,
    response_status_id          NUMBER,
    response_type               NUMBER(*,0) NOT NULL,
    response_filename           VARCHAR2(255 CHAR) NOT NULL,
    data_header_id              NUMBER,
    additional_other_info       VARCHAR2(500 CHAR),
    additional_contact_info     VARCHAR2(500 CHAR),
    response_process_state_id   NUMBER,
    filepath                    VARCHAR2(255 CHAR)
);

CREATE UNIQUE INDEX responses_pk ON
    responses (
        response_id
    ASC );

ALTER TABLE responses ADD CONSTRAINT responses_pk PRIMARY KEY ( response_id );

CREATE TABLE responses_api (
    responses_api_id          NUMBER NOT NULL,
    hi_request_pk_id          NUMBER,
    response_reception_date   VARCHAR2(255 CHAR),
    response_filename         VARCHAR2(255 CHAR),
    request_id                VARCHAR2(255 CHAR),
    filepath                  VARCHAR2(255 CHAR),
    process_state_id          NUMBER,
    module_id                 NUMBER,
    lea_id                    NUMBER,
    source_system_id          NUMBER
);

CREATE UNIQUE INDEX responses_api_pk ON
    responses_api (
        responses_api_id
    ASC );

ALTER TABLE responses_api ADD CONSTRAINT responses_api_pk PRIMARY KEY ( responses_api_id );

CREATE TABLE signatures (
    signature_id         NUMBER NOT NULL,
    response_id          NUMBER NOT NULL,
    signature_path       VARCHAR2(255 CHAR) NOT NULL,
    signature_filename   VARCHAR2(255 CHAR) NOT NULL,
    signature_date       VARCHAR2(255 CHAR) NOT NULL,
    signature_type_id    NUMBER NOT NULL
);

CREATE UNIQUE INDEX signatures_pk ON
    signatures (
        signature_id
    ASC );

ALTER TABLE signatures ADD CONSTRAINT signatures_pk PRIMARY KEY ( signature_id );

CREATE TABLE signatures_types (
    signatures_types_id          NUMBER NOT NULL,
    signatures_types_name        VARCHAR2(255 CHAR) NOT NULL,
    signatures_types_extension   VARCHAR2(255 CHAR) NOT NULL
);

CREATE UNIQUE INDEX signatures_types_pk ON
    signatures_types (
        signatures_types_id
    ASC );

ALTER TABLE signatures_types ADD CONSTRAINT signatures_types_pk PRIMARY KEY ( signatures_types_id );

CREATE TABLE tipo_01_titular_telefonia (
    tipo_01_id                NUMBER NOT NULL,
    apellido_cliente          VARCHAR2(50 CHAR),
    nombre_cliente            VARCHAR2(50 CHAR),
    domicilio                 VARCHAR2(500 CHAR),
    tipo_documento            VARCHAR2(50 CHAR),
    documento                 VARCHAR2(50 CHAR),
    linea                     VARCHAR2(50 CHAR),
    fecha_alta                VARCHAR2(20 CHAR),
    fecha_baja                VARCHAR2(20 CHAR),
    tipo_contrato             VARCHAR2(50 CHAR),
    record_number             NUMBER,
    additional_other_info     VARCHAR2(500 CHAR),
    additional_contact_info   VARCHAR2(500 CHAR),
    response_id               NUMBER NOT NULL
);

CREATE UNIQUE INDEX tipo_01_id_pk ON
    tipo_01_titular_telefonia (
        tipo_01_id
    ASC );

ALTER TABLE tipo_01_titular_telefonia ADD CONSTRAINT tipo_01_id_pk PRIMARY KEY ( tipo_01_id );

CREATE TABLE tipo_02_titular_y_msisdn (
    tipo_02_id                NUMBER NOT NULL,
    linea                     VARCHAR2(50 CHAR),
    apellido_cliente          VARCHAR2(50 CHAR),
    nombre_cliente            VARCHAR2(50 CHAR),
    domicilio                 VARCHAR2(500 CHAR),
    tipo_documento            VARCHAR2(50 CHAR),
    documento                 VARCHAR2(50 CHAR),
    fecha_inicio              VARCHAR2(20 CHAR),
    fecha_fin                 VARCHAR2(20 CHAR),
    record_number             NUMBER,
    additional_other_info     VARCHAR2(500 CHAR),
    additional_contact_info   VARCHAR2(500 CHAR),
    response_id               NUMBER NOT NULL
);

CREATE UNIQUE INDEX tipo_02_titular_y_msisdn_pk ON
    tipo_02_titular_y_msisdn (
        tipo_02_id
    ASC );

ALTER TABLE tipo_02_titular_y_msisdn ADD CONSTRAINT tipo_02_titular_y_msisdn_pk PRIMARY KEY ( tipo_02_id );

CREATE TABLE tipo_03_contrato (
    tipo_03_id                NUMBER NOT NULL,
    linea                     VARCHAR2(50 CHAR),
    apellido_cliente          VARCHAR2(50 CHAR),
    nombre_cliente            VARCHAR2(50 CHAR),
    domicilio                 VARCHAR2(500 CHAR),
    tipo_documento            VARCHAR2(20 CHAR),
    documento                 VARCHAR2(20 CHAR),
    fecha_alta                VARCHAR2(20 CHAR),
    fecha_baja                VARCHAR2(20 CHAR),
    record_number             NUMBER,
    additional_other_info     VARCHAR2(500 CHAR),
    additional_contact_info   VARCHAR2(500 CHAR),
    response_id               NUMBER NOT NULL
);

CREATE UNIQUE INDEX tipo_03_contrato_pk ON
    tipo_03_contrato (
        tipo_03_id
    ASC );

ALTER TABLE tipo_03_contrato ADD CONSTRAINT tipo_03_contrato_pk PRIMARY KEY ( tipo_03_id );

CREATE TABLE tipo_04_puk (
    tipo_04_id                NUMBER NOT NULL,
    icc                       VARCHAR2(50 CHAR),
    puk1                      VARCHAR2(25 CHAR),
    puk2                      VARCHAR2(25 CHAR),
    record_number             NUMBER,
    additional_other_info     VARCHAR2(500 CHAR),
    additional_contact_info   VARCHAR2(500 CHAR),
    response_id               NUMBER NOT NULL
);

CREATE UNIQUE INDEX tipo_04_puk_pk ON
    tipo_04_puk (
        tipo_04_id
    ASC );

ALTER TABLE tipo_04_puk ADD CONSTRAINT tipo_04_puk_pk PRIMARY KEY ( tipo_04_id );

CREATE TABLE tipo_05_msisdn (
    tipo_05_id                NUMBER NOT NULL,
    msisdn                    VARCHAR2(50 CHAR),
    fecha_evento              VARCHAR2(20 CHAR),
    record_number             NUMBER,
    additional_other_info     VARCHAR2(500 CHAR),
    additional_contact_info   VARCHAR2(500 CHAR),
    response_id               NUMBER NOT NULL
);

CREATE UNIQUE INDEX tipo_05_msisdn_pk ON
    tipo_05_msisdn (
        tipo_05_id
    ASC );

ALTER TABLE tipo_05_msisdn ADD CONSTRAINT tipo_05_msisdn_pk PRIMARY KEY ( tipo_05_id );

CREATE TABLE tipo_06_estado_linea (
    tipo_06_id                NUMBER NOT NULL,
    fecha_alta                VARCHAR2(20 CHAR),
    fecha_baja                VARCHAR2(20 CHAR),
    record_number             NUMBER,
    additional_other_info     VARCHAR2(500 CHAR),
    additional_contact_info   VARCHAR2(500 CHAR),
    response_id               NUMBER NOT NULL
);

CREATE UNIQUE INDEX tipo_06_estado_linea_pk ON
    tipo_06_estado_linea (
        tipo_06_id
    ASC );

ALTER TABLE tipo_06_estado_linea ADD CONSTRAINT tipo_06_estado_linea_pk PRIMARY KEY ( tipo_06_id );

CREATE TABLE tipo_07_fact_y_pago (
    tipo_07_id                NUMBER NOT NULL,
    linea                     VARCHAR2(50 CHAR),
    fecha_alta                VARCHAR2(20 CHAR),
    fecha_baja                VARCHAR2(20 CHAR),
    tipo_contrato             VARCHAR2(50 CHAR),
    medio_pago_prepago        VARCHAR2(50 CHAR),
    medio_pago_contrato       VARCHAR2(50 CHAR),
    record_number             NUMBER,
    additional_other_info     VARCHAR2(500 CHAR),
    additional_contact_info   VARCHAR2(500 CHAR),
    response_id               NUMBER NOT NULL
);

CREATE UNIQUE INDEX tipo_07_fact_y_pago_pk ON
    tipo_07_fact_y_pago (
        tipo_07_id
    ASC );

ALTER TABLE tipo_07_fact_y_pago ADD CONSTRAINT tipo_07_fact_y_pago_pk PRIMARY KEY ( tipo_07_id );

CREATE TABLE tipo_08_factura (
    tipo_08_id                NUMBER NOT NULL,
    linea                     VARCHAR2(50 CHAR),
    fecha_alta                VARCHAR2(20 CHAR),
    fecha_baja                VARCHAR2(20 CHAR),
    tipo_contrato             VARCHAR2(50 CHAR),
    record_number             NUMBER,
    additional_other_info     VARCHAR2(500 CHAR),
    additional_contact_info   VARCHAR2(500 CHAR),
    response_id               NUMBER NOT NULL
);

CREATE UNIQUE INDEX tipo_08_factura_pk ON
    tipo_08_factura (
        tipo_08_id
    ASC );

ALTER TABLE tipo_08_factura ADD CONSTRAINT tipo_08_factura_pk PRIMARY KEY ( tipo_08_id );

CREATE TABLE tipo_09_trafico (
    tipo_09_id                 NUMBER NOT NULL,
    sentido_origen             VARCHAR2(55 CHAR),
    numero_origen              VARCHAR2(20 CHAR),
    imsi_origen                VARCHAR2(25 CHAR),
    imei_origen                VARCHAR2(50 CHAR),
    sentido_destino            VARCHAR2(55 CHAR),
    numero_destino             VARCHAR2(20 CHAR),
    imsi_destino               VARCHAR2(20 CHAR),
    imei_destino               VARCHAR2(50 CHAR),
    fecha_inicio               VARCHAR2(20 CHAR),
    fecha_fin                  VARCHAR2(20 CHAR),
    duracion                   VARCHAR2(25 CHAR),
    tipo_comunicacion_evento   VARCHAR2(55 CHAR),
    tipo_servicio_evento       VARCHAR2(55 CHAR),
    record_number              NUMBER,
    additional_other_info      VARCHAR2(500 CHAR),
    additional_contact_info    VARCHAR2(500 CHAR),
    response_id                NUMBER NOT NULL
);

CREATE UNIQUE INDEX tipo_09_trafico_pk ON
    tipo_09_trafico (
        tipo_09_id
    ASC );

ALTER TABLE tipo_09_trafico ADD CONSTRAINT tipo_09_trafico_pk PRIMARY KEY ( tipo_09_id );

CREATE TABLE tipo_10_trafico_y_loc (
    tipo_10_id                 NUMBER NOT NULL,
    sentido_origen             VARCHAR2(55 CHAR),
    numero_origen              VARCHAR2(20 CHAR),
    cgi_origen                 VARCHAR2(20 CHAR),
    latitud_celda_origen       VARCHAR2(20 CHAR),
    longitud_celda_origen      VARCHAR2(20 CHAR),
    direccion_celda_origen     VARCHAR2(500 CHAR),
    provincia_celda_origen     VARCHAR2(125 CHAR),
    localidad_celda_origen     VARCHAR2(125 CHAR),
    imsi_origen                VARCHAR2(25 CHAR),
    imei_origen                VARCHAR2(50 CHAR),
    sentido_destino            VARCHAR2(55 CHAR),
    numero_destino             VARCHAR2(20 CHAR),
    cgi_destino                VARCHAR2(20 CHAR),
    latitud_celda_destino      VARCHAR2(20 CHAR),
    longitud_celda_destino     VARCHAR2(20 CHAR),
    direccion_celda_destino    VARCHAR2(500 CHAR),
    provincia_celda_destino    VARCHAR2(125 CHAR),
    localidad_celda_destino    VARCHAR2(125 CHAR),
    imsi_destino               VARCHAR2(25 CHAR),
    imei_destino               VARCHAR2(50 CHAR),
    fecha_inicio               VARCHAR2(20 CHAR),
    fecha_fin                  VARCHAR2(20 CHAR),
    duracion                   VARCHAR2(25 CHAR),
    tipo_comunicacion_evento   VARCHAR2(55 CHAR),
    tipo_servicio_evento       VARCHAR2(55 CHAR),
    record_number              NUMBER,
    additional_other_info      VARCHAR2(500 CHAR),
    additional_contact_info    VARCHAR2(500 CHAR),
    response_id                NUMBER NOT NULL
);

CREATE UNIQUE INDEX tipo_10_trafico_y_loc_pk ON
    tipo_10_trafico_y_loc (
        tipo_10_id
    ASC );

ALTER TABLE tipo_10_trafico_y_loc ADD CONSTRAINT tipo_10_trafico_y_loc_pk PRIMARY KEY ( tipo_10_id );

CREATE TABLE tipo_11_trafico_datos (
    tipo_11_id                NUMBER NOT NULL,
    sentido_origen            VARCHAR2(55 CHAR),
    linea_origen              VARCHAR2(50 CHAR),
    imsi_origen               VARCHAR2(25 CHAR),
    imei_origen               VARCHAR2(50 CHAR),
    sentido_destino           VARCHAR2(55 CHAR),
    linea_destino             VARCHAR2(50 CHAR),
    imsi_destino              VARCHAR2(25 CHAR),
    imei_destino              VARCHAR2(50 CHAR),
    fecha_inicio              VARCHAR2(20 CHAR),
    fecha_fin                 VARCHAR2(20 CHAR),
    duracion                  VARCHAR2(25 CHAR),
    record_number             NUMBER,
    additional_other_info     VARCHAR2(500 CHAR),
    additional_contact_info   VARCHAR2(500 CHAR),
    response_id               NUMBER NOT NULL
);

CREATE UNIQUE INDEX tipo_11_trafico_datos_seq_pk ON
    tipo_11_trafico_datos (
        tipo_11_id
    ASC );

ALTER TABLE tipo_11_trafico_datos ADD CONSTRAINT tipo_11_trafico_datos_seq_pk PRIMARY KEY ( tipo_11_id );

CREATE TABLE tipo_12_traf_datos_y_loc (
    tipo_12_id                NUMBER NOT NULL,
    sentido_origen            VARCHAR2(55 CHAR),
    linea_origen              VARCHAR2(50 CHAR),
    cgi_origen                VARCHAR2(20 CHAR),
    latitud_celda_origen      VARCHAR2(20 CHAR),
    longitud_celda_origen     VARCHAR2(20 CHAR),
    direccion_celda_origen    VARCHAR2(500 CHAR),
    provincia_celda_origen    VARCHAR2(125 CHAR),
    localidad_celda_origen    VARCHAR2(125 CHAR),
    imsi_origen               VARCHAR2(25 CHAR),
    imei_origen               VARCHAR2(50 CHAR),
    sentido_destino           VARCHAR2(55 CHAR),
    linea_destino             VARCHAR2(50 CHAR),
    cgi_destino               VARCHAR2(20 CHAR),
    latitud_celda_destino     VARCHAR2(20 CHAR),
    longitud_celda_destino    VARCHAR2(20 CHAR),
    direccion_celda_destino   VARCHAR2(500 CHAR),
    provincia_celda_destino   VARCHAR2(125 CHAR),
    localidad_celda_destino   VARCHAR2(125 CHAR),
    imsi_destino              VARCHAR2(25 CHAR),
    imei_destino              VARCHAR2(50 CHAR),
    fecha_inicio              VARCHAR2(20 CHAR),
    fecha_fin                 VARCHAR2(20 CHAR),
    duracion                  VARCHAR2(25 CHAR),
    record_number             NUMBER,
    additional_other_info     VARCHAR2(500 CHAR),
    additional_contact_info   VARCHAR2(500 CHAR),
    response_id               NUMBER NOT NULL
);

CREATE UNIQUE INDEX tipo_12_traf_datos_y_loc_pk ON
    tipo_12_traf_datos_y_loc (
        tipo_12_id
    ASC );

ALTER TABLE tipo_12_traf_datos_y_loc ADD CONSTRAINT tipo_12_traf_datos_y_loc_pk PRIMARY KEY ( tipo_12_id );

CREATE TABLE tipo_13_trafico_bts (
    tipo_13_id                  NUMBER NOT NULL,
    sentido_origen              VARCHAR2(55 CHAR),
    numero_origen               VARCHAR2(75 CHAR),
    cgi_origen                  VARCHAR2(20 CHAR),
    latitud_celda_origen        VARCHAR2(20 CHAR),
    longitud_celda_origen       VARCHAR2(20 CHAR),
    direccion_celda_origen      VARCHAR2(500 CHAR),
    provincia_celda_origen      VARCHAR2(125 CHAR),
    localidad_celda_origen      VARCHAR2(125 CHAR),
    imsi_origen                 VARCHAR2(25 CHAR),
    imei_origen                 VARCHAR2(50 CHAR),
    nombre_cliente_origen       VARCHAR2(200 CHAR),
    apellido_cliente_origen     VARCHAR2(200 CHAR),
    direccion_cliente_origen    VARCHAR2(500 CHAR),
    tipo_documento_origen       VARCHAR2(50 CHAR),
    documento_origen            VARCHAR2(50 CHAR),
    sentido_destino             VARCHAR2(55 CHAR),
    numero_destino              VARCHAR2(75 CHAR),
    cgi_destino                 VARCHAR2(20 CHAR),
    latitud_celda_destino       VARCHAR2(20 CHAR),
    longitud_celda_destino      VARCHAR2(20 CHAR),
    direccion_celda_destino     VARCHAR2(500 CHAR),
    provincia_celda_destino     VARCHAR2(125 CHAR),
    localidad_celda_destino     VARCHAR2(125 CHAR),
    imsi_destino                VARCHAR2(25 CHAR),
    imei_destino                VARCHAR2(50 CHAR),
    nombre_cliente_destino      VARCHAR2(200 CHAR),
    apellido_cliente_destino    VARCHAR2(200 CHAR),
    direccion_cliente_destino   VARCHAR2(500 CHAR),
    tipo_documento_destino      VARCHAR2(50 CHAR),
    documento_destino           VARCHAR2(50 CHAR),
    fecha_inicio                VARCHAR2(20 CHAR),
    fecha_fin                   VARCHAR2(20 CHAR),
    duracion                    VARCHAR2(25 CHAR),
    tipo_comunicacion_evento    VARCHAR2(55 CHAR),
    tipo_servicio_evento        VARCHAR2(55 CHAR),
    record_number               NUMBER,
    additional_other_info       VARCHAR2(500 CHAR),
    additional_contact_info     VARCHAR2(500 CHAR),
    response_id                 NUMBER NOT NULL
);

CREATE UNIQUE INDEX tipo_13_trafico_bts_pk ON
    tipo_13_trafico_bts (
        tipo_13_id
    ASC );

ALTER TABLE tipo_13_trafico_bts ADD CONSTRAINT tipo_13_trafico_bts_pk PRIMARY KEY ( tipo_13_id );

CREATE TABLE tipo_14_trafico_abonados (
    tipo_14_id                  NUMBER NOT NULL,
    sentido_origen              VARCHAR2(55 CHAR),
    numero_origen               VARCHAR2(30 CHAR),
    cgi_origen                  VARCHAR2(20 CHAR),
    latitud_celda_origen        VARCHAR2(20 CHAR),
    longitud_celda_origen       VARCHAR2(20 CHAR),
    direccion_celda_origen      VARCHAR2(500 CHAR),
    provincia_celda_origen      VARCHAR2(50 CHAR),
    localidad_celda_origen      VARCHAR2(50 CHAR),
    imsi_origen                 VARCHAR2(25 CHAR),
    imei_origen                 VARCHAR2(50 CHAR),
    nombre_cliente_origen       VARCHAR2(200 CHAR),
    apellido_cliente_origen     VARCHAR2(200 CHAR),
    direccion_cliente_origen    VARCHAR2(500 CHAR),
    tipo_documento_origen       VARCHAR2(50 CHAR),
    documento_origen            VARCHAR2(50 CHAR),
    sentido_destino             VARCHAR2(55 CHAR),
    numero_destino              VARCHAR2(30 CHAR),
    imsi_destino                VARCHAR2(25 CHAR),
    imei_destino                VARCHAR2(50 CHAR),
    nombre_cliente_destino      VARCHAR2(200 CHAR),
    apellido_cliente_destino    VARCHAR2(200 CHAR),
    direccion_cliente_destino   VARCHAR2(500 CHAR),
    tipo_documento_destino      VARCHAR2(50 CHAR),
    documento_destino           VARCHAR2(50 CHAR),
    fecha_inicio                VARCHAR2(20 CHAR),
    fecha_fin                   VARCHAR2(20 CHAR),
    duracion                    VARCHAR2(25 CHAR),
    tipo_comunicacion_evento    VARCHAR2(55 CHAR),
    tipo_servicio_evento        VARCHAR2(55 CHAR),
    record_number               NUMBER,
    additional_other_info       VARCHAR2(500 CHAR),
    additional_contact_info     VARCHAR2(500 CHAR),
    response_id                 NUMBER NOT NULL
);

CREATE UNIQUE INDEX tipo_14_trafico_abonados_pk ON
    tipo_14_trafico_abonados (
        tipo_14_id
    ASC );

ALTER TABLE tipo_14_trafico_abonados ADD CONSTRAINT tipo_14_trafico_abonados_pk PRIMARY KEY ( tipo_14_id );

CREATE TABLE tipo_15_localizacion (
    tipo_15_id                NUMBER NOT NULL,
    cgi                       VARCHAR2(20 CHAR),
    latitud_celda             VARCHAR2(20 CHAR),
    longitud_celda            VARCHAR2(20 CHAR),
    direccion_celda           VARCHAR2(500 CHAR),
    provincia_celda           VARCHAR2(125 CHAR),
    localidad_celda           VARCHAR2(125 CHAR),
    fecha_inicio              VARCHAR2(20 CHAR),
    fecha_fin                 VARCHAR2(20 CHAR),
    duracion                  VARCHAR2(25 CHAR),
    record_number             NUMBER,
    additional_other_info     VARCHAR2(500 CHAR),
    additional_contact_info   VARCHAR2(500 CHAR),
    response_id               NUMBER NOT NULL
);

CREATE UNIQUE INDEX tipo_15_localizacion_pk ON
    tipo_15_localizacion (
        tipo_15_id
    ASC );

ALTER TABLE tipo_15_localizacion ADD CONSTRAINT tipo_15_localizacion_pk PRIMARY KEY ( tipo_15_id );

CREATE TABLE tipo_16_titular_internet (
    tipo_16_id                NUMBER NOT NULL,
    apellido_cliente          VARCHAR2(200 CHAR),
    nombre_cliente            VARCHAR2(200 CHAR),
    direccion_cliente         VARCHAR2(500 CHAR),
    tipo_documento            VARCHAR2(50 CHAR),
    documento                 VARCHAR2(50 CHAR),
    fecha_inicio              VARCHAR2(20 CHAR),
    fecha_fin                 VARCHAR2(20 CHAR),
    duracion                  VARCHAR2(25 CHAR),
    record_number             NUMBER,
    additional_other_info     VARCHAR2(500 CHAR),
    additional_contact_info   VARCHAR2(500 CHAR),
    response_id               NUMBER NOT NULL
);

CREATE UNIQUE INDEX tipo_16_titular_internet_pk ON
    tipo_16_titular_internet (
        tipo_16_id
    ASC );

ALTER TABLE tipo_16_titular_internet ADD CONSTRAINT tipo_16_titular_internet_pk PRIMARY KEY ( tipo_16_id );

CREATE TABLE tipo_17_info_ip_y_puertos (
    tipo_17_id                  NUMBER NOT NULL,
    fecha_inicio_asign_ip       VARCHAR2(20 CHAR),
    fecha_fin_asign_ip          VARCHAR2(20 CHAR),
    duracion_asign_ip           VARCHAR2(25 CHAR),
    ipv4                        VARCHAR2(15 CHAR),
    ipv6                        VARCHAR2(40 CHAR),
    ipv6_con_rango              VARCHAR2(40 CHAR),
    rango_ipv6                  VARCHAR2(3 CHAR),
    puerto_asignado             VARCHAR2(25 CHAR),
    fecha_inicio_asign_puerto   VARCHAR2(20 CHAR),
    fecha_fin_asign_puerto      VARCHAR2(20 CHAR),
    numero_linea_gprs           VARCHAR2(50 CHAR),
    numero_linea_adsl           VARCHAR2(50 CHAR),
    record_number               NUMBER,
    additional_other_info       VARCHAR2(500 CHAR),
    additional_contact_info     VARCHAR2(500 CHAR),
    response_id                 NUMBER NOT NULL
);

CREATE UNIQUE INDEX tipo_17_info_ip_y_puertos_pk ON
    tipo_17_info_ip_y_puertos (
        tipo_17_id
    ASC );

ALTER TABLE tipo_17_info_ip_y_puertos ADD CONSTRAINT tipo_17_info_ip_y_puertos_pk PRIMARY KEY ( tipo_17_id );

CREATE TABLE tipo_18_email (
    tipo_18_id                NUMBER NOT NULL,
    fecha_alta                VARCHAR2(20 CHAR),
    fecha_baja                VARCHAR2(20 CHAR),
    email                     VARCHAR2(300 CHAR),
    record_number             NUMBER,
    additional_other_info     VARCHAR2(500 CHAR),
    additional_contact_info   VARCHAR2(500 CHAR),
    response_id               NUMBER NOT NULL
);

CREATE UNIQUE INDEX tipo_18_email_pk ON
    tipo_18_email (
        tipo_18_id
    ASC );

ALTER TABLE tipo_18_email ADD CONSTRAINT tipo_18_email_pk PRIMARY KEY ( tipo_18_id );

CREATE TABLE tipo_19_trafico_email (
    tipo_19_id                NUMBER NOT NULL,
    fecha_envio               VARCHAR2(20 CHAR),
    email_origen              VARCHAR2(300 CHAR),
    email_destino             VARCHAR2(300 CHAR),
    record_number             NUMBER,
    additional_other_info     VARCHAR2(500 CHAR),
    additional_contact_info   VARCHAR2(500 CHAR),
    response_id               NUMBER NOT NULL
);

CREATE UNIQUE INDEX tipo_19_trafico_email_pk ON
    tipo_19_trafico_email (
        tipo_19_id
    ASC );

ALTER TABLE tipo_19_trafico_email ADD CONSTRAINT tipo_19_trafico_email_pk PRIMARY KEY ( tipo_19_id );

CREATE TABLE tipo_20_trafico_in_email (
    tipo_20_id                NUMBER NOT NULL,
    fecha_envio               VARCHAR2(20 CHAR),
    email_origen              VARCHAR2(300 CHAR),
    record_number             NUMBER,
    additional_other_info     VARCHAR2(500 CHAR),
    additional_contact_info   VARCHAR2(500 CHAR),
    response_id               NUMBER NOT NULL
);

CREATE UNIQUE INDEX tipo_20_trafico_in_email_pk ON
    tipo_20_trafico_in_email (
        tipo_20_id
    ASC );

ALTER TABLE tipo_20_trafico_in_email ADD CONSTRAINT tipo_20_trafico_in_email_pk PRIMARY KEY ( tipo_20_id );

CREATE TABLE tipo_21_trafico_out_email (
    tipo_21_id                NUMBER NOT NULL,
    fecha_envio               VARCHAR2(20 CHAR),
    email_destino             VARCHAR2(300 CHAR),
    record_number             NUMBER,
    additional_other_info     VARCHAR2(500 CHAR),
    additional_contact_info   VARCHAR2(500 CHAR),
    response_id               NUMBER NOT NULL
);

CREATE UNIQUE INDEX tipo_21_trafico_out_email_pk ON
    tipo_21_trafico_out_email (
        tipo_21_id
    ASC );

ALTER TABLE tipo_21_trafico_out_email ADD CONSTRAINT tipo_21_trafico_out_email_pk PRIMARY KEY ( tipo_21_id );

CREATE TABLE tipo_22_titular_email (
    tipo_22_id                NUMBER NOT NULL,
    fecha_alta                VARCHAR2(20 CHAR),
    fecha_baja                VARCHAR2(20 CHAR),
    apellido_cliente          VARCHAR2(200 CHAR),
    nombre_cliente            VARCHAR2(50 CHAR),
    direccion_cliente         VARCHAR2(500 CHAR),
    tipo_documento            VARCHAR2(50 CHAR),
    documento                 VARCHAR2(50 CHAR),
    record_number             NUMBER,
    additional_other_info     VARCHAR2(500 CHAR),
    additional_contact_info   VARCHAR2(500 CHAR),
    response_id               NUMBER NOT NULL
);

CREATE UNIQUE INDEX tipo_22_titular_email_pk ON
    tipo_22_titular_email (
        tipo_22_id
    ASC );

ALTER TABLE tipo_22_titular_email ADD CONSTRAINT tipo_22_titular_email_pk PRIMARY KEY ( tipo_22_id );

CREATE TABLE tipo_23_estado_servicio (
    tipo_23_id                NUMBER NOT NULL,
    fecha_alta                VARCHAR2(20 CHAR),
    fecha_baja                VARCHAR2(20 CHAR),
    record_number             NUMBER,
    additional_other_info     VARCHAR2(500 CHAR),
    additional_contact_info   VARCHAR2(500 CHAR),
    response_id               NUMBER NOT NULL
);

CREATE UNIQUE INDEX tipo_23_estado_servicio_pk ON
    tipo_23_estado_servicio (
        tipo_23_id
    ASC );

ALTER TABLE tipo_23_estado_servicio ADD CONSTRAINT tipo_23_estado_servicio_pk PRIMARY KEY ( tipo_23_id );

CREATE TABLE tipo_24_fecha_act_servicio (
    tipo_24_id                NUMBER NOT NULL,
    fecha_activacion          VARCHAR2(20 CHAR),
    record_number             NUMBER,
    additional_other_info     VARCHAR2(500 CHAR),
    additional_contact_info   VARCHAR2(500 CHAR),
    response_id               NUMBER NOT NULL
);

CREATE UNIQUE INDEX tipo_24_fecha_act_servicio_pk ON
    tipo_24_fecha_act_servicio (
        tipo_24_id
    ASC );

ALTER TABLE tipo_24_fecha_act_servicio ADD CONSTRAINT tipo_24_fecha_act_servicio_pk PRIMARY KEY ( tipo_24_id );

CREATE TABLE towns (
    town_id         NUMBER NOT NULL,
    town_name       VARCHAR2(100 CHAR) NOT NULL,
    has_court       NUMBER NOT NULL,
    town_show       VARCHAR2(100 CHAR) NOT NULL,
    province_code   VARCHAR2(50 CHAR) NOT NULL,
    town_code       VARCHAR2(50 CHAR) NOT NULL,
    town_code_xml   VARCHAR2(50 CHAR)
);

CREATE UNIQUE INDEX town_code_unique ON
    towns (
        town_code_xml
    ASC );

CREATE UNIQUE INDEX towns_pk ON
    towns (
        town_id
    ASC );

ALTER TABLE towns ADD CONSTRAINT towns_pk PRIMARY KEY ( town_id );

CREATE TABLE warrant_attachments (
    warrant_attachment_id        NUMBER NOT NULL,
    warrant_attachment_content   BLOB NOT NULL,
    warrant_filename             VARCHAR2(255 CHAR) NOT NULL
);

CREATE UNIQUE INDEX warrant_attachments_pk ON
    warrant_attachments (
        warrant_attachment_id
    ASC );

ALTER TABLE warrant_attachments ADD CONSTRAINT warrant_attachments_pk PRIMARY KEY ( warrant_attachment_id );

CREATE TABLE warrants (
    warrant_pk_id           NUMBER NOT NULL,
    warrant_id_xml          VARCHAR2(255 CHAR),
    warrant_creation_date   VARCHAR2(255 CHAR),
    warrant_attachment_id   NUMBER,
    procedure_type_id       NUMBER,
    procedure_number        VARCHAR2(16 CHAR)
);

CREATE UNIQUE INDEX warrant_id_xml_unique ON
    warrants (
        warrant_id_xml
    ASC );

CREATE UNIQUE INDEX warrants_pk ON
    warrants (
        warrant_pk_id
    ASC );

ALTER TABLE warrants ADD CONSTRAINT warrants_pk PRIMARY KEY ( warrant_pk_id );

ALTER TABLE lc0025_responses
    ADD CONSTRAINT fk_lc0025_lc027 FOREIGN KEY ( lc025_lc027_id )
        REFERENCES lc027_responses_types ( lc027_id );

ALTER TABLE lc0025_responses
    ADD CONSTRAINT fk_lc0025_signatures FOREIGN KEY ( lc025_signature_id )
        REFERENCES signatures ( signature_id );

ALTER TABLE lc026_response_attachments
    ADD CONSTRAINT fk_lc026_lc0025 FOREIGN KEY ( lc0026_lc025_id )
        REFERENCES lc0025_responses ( lc025_id );

ALTER TABLE lc028_response_error_info
    ADD CONSTRAINT fk_lc028_lc0025 FOREIGN KEY ( lc0028_lc025_id )
        REFERENCES lc0025_responses ( lc025_id );

ALTER TABLE signatures
    ADD CONSTRAINT fk_signature_type_id FOREIGN KEY ( signature_type_id )
        REFERENCES signatures_types ( signatures_types_id );

ALTER TABLE signatures
    ADD CONSTRAINT signatures_fk FOREIGN KEY ( response_id )
        REFERENCES responses ( response_id );



-- Informe de Resumen de Oracle SQL Developer Data Modeler: 
-- 
-- CREATE TABLE                            51
-- CREATE INDEX                            50
-- ALTER TABLE                             57
-- CREATE VIEW                              0
-- ALTER VIEW                               0
-- CREATE PACKAGE                           0
-- CREATE PACKAGE BODY                      0
-- CREATE PROCEDURE                         0
-- CREATE FUNCTION                          0
-- CREATE TRIGGER                           0
-- ALTER TRIGGER                            0
-- CREATE COLLECTION TYPE                   0
-- CREATE STRUCTURED TYPE                   0
-- CREATE STRUCTURED TYPE BODY              0
-- CREATE CLUSTER                           0
-- CREATE CONTEXT                           0
-- CREATE DATABASE                          0
-- CREATE DIMENSION                         0
-- CREATE DIRECTORY                         0
-- CREATE DISK GROUP                        0
-- CREATE ROLE                              0
-- CREATE ROLLBACK SEGMENT                  0
-- CREATE SEQUENCE                          0
-- CREATE MATERIALIZED VIEW                 0
-- CREATE SYNONYM                           0
-- CREATE TABLESPACE                        0
-- CREATE USER                              0
-- 
-- DROP TABLESPACE                          0
-- DROP DATABASE                            0
-- 
-- REDACTION POLICY                         0
-- TSDP POLICY                              0
-- 
-- ORDS DROP SCHEMA                         0
-- ORDS ENABLE SCHEMA                       0
-- ORDS ENABLE OBJECT                       0
-- 
-- ERRORS                                   0
-- WARNINGS                                 0
