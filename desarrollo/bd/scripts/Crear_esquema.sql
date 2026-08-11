-- Generado por Oracle SQL Developer Data Modeler 18.1.0.082.1035
--   en:        2019-02-20 10:53:16 CET
--   sitio:      Oracle Database 12c
--   tipo:      Oracle Database 12c



CREATE OR REPLACE TYPE number_array IS
    TABLE OF NUMBER;
/

CREATE OR REPLACE TYPE string_array IS
    TABLE OF VARCHAR2(255);
/

CREATE OR REPLACE TYPE t_groups_array IS
    TABLE OF VARCHAR2(500);
/

CREATE TABLE access_log (
    access_log_id      NUMBER NOT NULL,
    silc_user_id       NUMBER NOT NULL,
    access_ip          VARCHAR2(25 CHAR),
    access_date_time   DATE NOT NULL
);

CREATE UNIQUE INDEX access_log_pk ON
    access_log (
        access_log_id
    ASC );

ALTER TABLE access_log ADD CONSTRAINT access_log_pk PRIMARY KEY ( access_log_id );

CREATE TABLE ad_hierarchy_nodes (
    ad_h_node_pk_id   NUMBER NOT NULL,
    ad_h_node_str     VARCHAR2(500 CHAR) NOT NULL,
    cod_h_node_str    VARCHAR2(500 CHAR) NOT NULL
);

CREATE UNIQUE INDEX ad_hierarchy_node ON
    ad_hierarchy_nodes (
        ad_h_node_pk_id
    ASC );

ALTER TABLE ad_hierarchy_nodes ADD CONSTRAINT ad_hierarchy_node PRIMARY KEY ( ad_h_node_pk_id );

CREATE TABLE ad_user_hierarchy_rels (
    user_id     NUMBER NOT NULL,
    h_node_id   NUMBER NOT NULL
);

CREATE UNIQUE INDEX user_groups_rels ON
    ad_user_hierarchy_rels (
        user_id
    ASC,
        h_node_id
    ASC );

ALTER TABLE ad_user_hierarchy_rels ADD CONSTRAINT user_groups_rels PRIMARY KEY ( user_id,
                                                                                 h_node_id );

CREATE TABLE ad_users (
    ad_user_pk_id   NUMBER NOT NULL,
    user_code       VARCHAR2(100 CHAR) NOT NULL
);

CREATE UNIQUE INDEX ad_users ON
    ad_users (
        ad_user_pk_id
    ASC );

ALTER TABLE ad_users ADD CONSTRAINT ad_users PRIMARY KEY ( ad_user_pk_id );

CREATE TABLE additional_attachments (
    additional_attachment_id         NUMBER NOT NULL,
    additional_attachment_path       VARCHAR2(255 CHAR),
    additional_attachment_filename   VARCHAR2(255 CHAR)
);

ALTER TABLE additional_attachments ADD CONSTRAINT additional_attachments_pk PRIMARY KEY ( additional_attachment_id );

CREATE TABLE admin_comments_history (
    adm_comment_id       NUMBER NOT NULL,
    sent_request_pk_id   NUMBER NOT NULL,
    user_name            VARCHAR2(255 CHAR) NOT NULL,
    comment_text         VARCHAR2(500 CHAR) NOT NULL,
    creation_date        VARCHAR2(255 CHAR) NOT NULL
);

CREATE UNIQUE INDEX adm_comment_id_pk ON
    admin_comments_history (
        adm_comment_id
    ASC );

ALTER TABLE admin_comments_history ADD CONSTRAINT adm_comment_id_pk PRIMARY KEY ( adm_comment_id );

CREATE TABLE audit_actions (
    action_id     NUMBER NOT NULL,
    module_id     NUMBER NOT NULL,
    action_name   VARCHAR2(255 CHAR) NOT NULL,
    action_desc   VARCHAR2(255 CHAR),
    action_show   VARCHAR2(255 CHAR)
);

CREATE UNIQUE INDEX audit_actions_pk ON
    audit_actions (
        action_id
    ASC );

ALTER TABLE audit_actions ADD CONSTRAINT audit_actions_pk PRIMARY KEY ( action_id );

CREATE TABLE audit_modules (
    module_id     NUMBER NOT NULL,
    module_name   VARCHAR2(50 CHAR) NOT NULL,
    module_show   VARCHAR2(50 CHAR)
);

CREATE UNIQUE INDEX audit_modules_pk ON
    audit_modules (
        module_id
    ASC );

ALTER TABLE audit_modules ADD CONSTRAINT audit_modules_pk PRIMARY KEY ( module_id );

CREATE TABLE audit_register (
    audit_id                   NUMBER NOT NULL,
    action_id                  NUMBER NOT NULL,
    sent_request_id            NUMBER,
    silc_user_id               NUMBER,
    audit_desc                 VARCHAR2(255 CHAR),
    audit_date_time            DATE NOT NULL,
    cancel_request_id          NUMBER,
    get_status_request_id      NUMBER,
    warrant_procedure_number   VARCHAR2(16 CHAR)
);

CREATE UNIQUE INDEX table1_pk ON
    audit_register (
        audit_id
    ASC );

ALTER TABLE audit_register ADD CONSTRAINT table1_pk PRIMARY KEY ( audit_id );

CREATE TABLE cancel_requests (
    cancel_request_id   NUMBER NOT NULL,
    rd_header_id        VARCHAR2(255 CHAR),
    data_header_id      NUMBER NOT NULL,
    sent_request_id     NUMBER NOT NULL
);

CREATE UNIQUE INDEX cancel_requests_pk ON
    cancel_requests (
        cancel_request_id
    ASC );

ALTER TABLE cancel_requests ADD CONSTRAINT cancel_requests_pk PRIMARY KEY ( cancel_request_id );

CREATE TABLE catalogue_requests (
    cr_id                     NUMBER NOT NULL,
    catalogue_request_id      NUMBER NOT NULL,
    catalogue_request_value   VARCHAR2(250 CHAR) NOT NULL,
    catalogue_request_show    VARCHAR2(250 CHAR),
    in_field_type_id          NUMBER,
    catalogue_request_desc    VARCHAR2(250 CHAR),
    service_id                NUMBER,
    service_block_id          VARCHAR2(1 CHAR),
    data_category_id          NUMBER,
    query_type_id             NUMBER,
    req_field_type_id         NUMBER,
    req_rsp_data_type_id      NUMBER,
    cr_prealta                VARCHAR2(250 CHAR)
);

CREATE UNIQUE INDEX catalogue_requests_pk ON
    catalogue_requests (
        cr_id
    ASC );

ALTER TABLE catalogue_requests ADD CONSTRAINT catalogue_requests_pk PRIMARY KEY ( cr_id );

CREATE TABLE co001_process_state (
    co001_id                   NUMBER(38) NOT NULL,
    co001_process_state_desc   VARCHAR2(255 CHAR) NOT NULL
);

CREATE UNIQUE INDEX pk_co001 ON
    co001_process_state (
        co001_id
    ASC );

ALTER TABLE co001_process_state ADD CONSTRAINT pk_co001 PRIMARY KEY ( co001_id );

CREATE TABLE countries (
    country_code   VARCHAR2(2 CHAR) NOT NULL,
    country_name   VARCHAR2(50 CHAR) NOT NULL,
    country_id     NUMBER NOT NULL,
    phone_code     VARCHAR2(255 CHAR)
);

CREATE UNIQUE INDEX countries_pk ON
    countries (
        country_id
    ASC );

ALTER TABLE countries ADD CONSTRAINT countries_pk PRIMARY KEY ( country_id );

CREATE TABLE court_types (
    court_type_id     NUMBER NOT NULL,
    court_type_name   VARCHAR2(255 CHAR) NOT NULL,
    court_type_code   VARCHAR2(255 CHAR),
    court_initials    VARCHAR2(10 CHAR)
);

CREATE UNIQUE INDEX court_types_pk ON
    court_types (
        court_type_id
    ASC );

ALTER TABLE court_types ADD CONSTRAINT court_types_pk PRIMARY KEY ( court_type_id );

CREATE TABLE courts (
    court_id               NUMBER NOT NULL,
    court_code             VARCHAR2(255 CHAR),
    court_desc             VARCHAR2(255 CHAR) NOT NULL,
    court_show             VARCHAR2(255 CHAR),
    court_number           VARCHAR2(4 CHAR),
    court_type_id          NUMBER NOT NULL,
    town_id                NUMBER NOT NULL,
    province_id            NUMBER NOT NULL,
    functional_unit_code   VARCHAR2(255 CHAR)
);

CREATE UNIQUE INDEX courts_pk ON
    courts (
        court_id
    ASC );

ALTER TABLE courts ADD CONSTRAINT courts_pk PRIMARY KEY ( court_id );

CREATE TABLE csp_implements_cr (
    csp_implements_cr_id   NUMBER NOT NULL,
    csp_id                 NUMBER NOT NULL,
    cr_id                  NUMBER NOT NULL,
    cr_implemented         NUMBER(*,0) NOT NULL
);

ALTER TABLE csp_implements_cr
    ADD CONSTRAINT chk_cr_impl CHECK ( cr_implemented IN (
        0,
        1
    ) );

CREATE UNIQUE INDEX csp_implements_cr_pk ON
    csp_implements_cr (
        csp_implements_cr_id
    ASC );

CREATE UNIQUE INDEX unique_csp_cr ON
    csp_implements_cr (
        csp_id
    ASC,
        cr_id
    ASC );

ALTER TABLE csp_implements_cr ADD CONSTRAINT csp_implements_cr_pk PRIMARY KEY ( csp_implements_cr_id );

ALTER TABLE csp_implements_cr ADD CONSTRAINT unique_csp_cr UNIQUE ( csp_id,
                                                                    cr_id );

CREATE TABLE csp_implements_cr_hi1 (
    csp_implements_cr_hi1_pk_id   NUMBER NOT NULL,
    csp_id                        NUMBER NOT NULL,
    hi1_cr_id                     NUMBER NOT NULL,
    hi1_cr_impl                   NUMBER(1) DEFAULT 0
);

CREATE UNIQUE INDEX csp_implements_cr_hi1_pk ON
    csp_implements_cr_hi1 (
        csp_implements_cr_hi1_pk_id
    ASC );

ALTER TABLE csp_implements_cr_hi1 ADD CONSTRAINT csp_implements_cr_hi1_pk PRIMARY KEY ( csp_implements_cr_hi1_pk_id );

CREATE TABLE csp_implements_csp_cases (
    csp_imp_csp_cases_pk_id   NUMBER NOT NULL,
    csp_root_id               NUMBER,
    csp_related_id            NUMBER,
    catalog_req_id            NUMBER,
    module_id                 NUMBER
);

ALTER TABLE csp_implements_csp_cases ADD CONSTRAINT csp_implements_csp_cases_pk PRIMARY KEY ( csp_imp_csp_cases_pk_id );

CREATE TABLE csp_status (
    csp_status_id      NUMBER NOT NULL,
    csp_status_value   VARCHAR2(255 CHAR) NOT NULL,
    csp_status_show    VARCHAR2(255 CHAR) NOT NULL,
    csp_status_desc    VARCHAR2(255 CHAR)
);

CREATE UNIQUE INDEX csp_states_pk ON
    csp_status (
        csp_status_id
    ASC );

ALTER TABLE csp_status ADD CONSTRAINT csp_states_pk PRIMARY KEY ( csp_status_id );

CREATE TABLE csps (
    csp_id               NUMBER NOT NULL,
    csp_desc             VARCHAR2(255 CHAR) NOT NULL,
    csp_show             VARCHAR2(255 CHAR),
    csp_alias            VARCHAR2(255 CHAR),
    csp_host_alias       VARCHAR2(255 CHAR),
    csp_hidden           NUMBER(*,0) DEFAULT 1 NOT NULL,
    csp_hidden_hi1       NUMBER DEFAULT 1,
    csp_standard         NUMBER,
    csp_address          VARCHAR2(500 CHAR),
    csp_standard_hi1     NUMBER,
    csp_host_alias_hi1   VARCHAR2(255 CHAR)
);

COMMENT ON COLUMN csps.csp_standard IS
    'Columna que indica si la operadora es virtual 0 o no 1';

CREATE UNIQUE INDEX csp_alias_unique ON
    csps (
        csp_alias
    ASC );

CREATE UNIQUE INDEX csps_pk ON
    csps (
        csp_id
    ASC );

ALTER TABLE csps ADD CONSTRAINT csps_pk PRIMARY KEY ( csp_id );

ALTER TABLE csps ADD CONSTRAINT csp_alias_unique UNIQUE ( csp_alias );

CREATE TABLE data_categories (
    data_category_id      NUMBER NOT NULL,
    data_category_value   VARCHAR2(50 CHAR) NOT NULL,
    data_category_show    VARCHAR2(50 CHAR) NOT NULL,
    data_category_desc    VARCHAR2(250 CHAR)
);

CREATE UNIQUE INDEX data_categories_pk ON
    data_categories (
        data_category_id
    ASC );

ALTER TABLE data_categories ADD CONSTRAINT data_categories_pk PRIMARY KEY ( data_category_id );

CREATE TABLE data_headers (
    data_header_id   NUMBER NOT NULL,
    country_id       NUMBER NOT NULL,
    request_number   VARCHAR2(255 CHAR),
    csp_id           NUMBER NOT NULL,
    timestamp        VARCHAR2(255 CHAR) NOT NULL,
    warrant_id       NUMBER
);

CREATE UNIQUE INDEX data_headers_pk ON
    data_headers (
        data_header_id
    ASC );

ALTER TABLE data_headers ADD CONSTRAINT data_headers_pk PRIMARY KEY ( data_header_id );

CREATE TABLE db_version (
    db_version     VARCHAR2(10 BYTE) NOT NULL,
    date_version   DATE
);

CREATE TABLE diligencias_previas (
    dilig_prev_id     NUMBER NOT NULL,
    dilig_prev_name   VARCHAR2(255 CHAR) NOT NULL,
    cod_grupo         VARCHAR2(500 CHAR),
    year              NUMBER,
    ad_h_node_id      NUMBER
);

CREATE UNIQUE INDEX subcases_pk ON
    diligencias_previas (
        dilig_prev_id
    ASC );

ALTER TABLE diligencias_previas ADD CONSTRAINT subcases_pk PRIMARY KEY ( dilig_prev_id );

CREATE TABLE dwms_le_petitions (
    lep_id                   NUMBER NOT NULL,
    lep_le_pk_id             NUMBER NOT NULL,
    lep_sent_request_pk_id   NUMBER NOT NULL
);

CREATE UNIQUE INDEX dwms_le_pk ON
    dwms_le_petitions (
        lep_id
    ASC );

ALTER TABLE dwms_le_petitions ADD CONSTRAINT dwms_le_petitions_pk PRIMARY KEY ( lep_id );

CREATE TABLE dwms_legal_evidence_state (
    le_state_id            NUMBER NOT NULL,
    le_state_description   VARCHAR2(150 CHAR) NOT NULL
);

CREATE UNIQUE INDEX dwms_legal_evidence_statee_pk ON
    dwms_legal_evidence_state (
        le_state_id
    ASC );

ALTER TABLE dwms_legal_evidence_state ADD CONSTRAINT dwms_legal_evidence_state_pk PRIMARY KEY ( le_state_id );

CREATE TABLE dwms_legal_evidences (
    le_pk_id              NUMBER NOT NULL,
    le_reference_number   VARCHAR2(150 CHAR) NOT NULL,
    le_date               VARCHAR2(255 CHAR) NOT NULL,
    le_state_id           NUMBER NOT NULL,
    le_user_name          VARCHAR2(255 CHAR) NOT NULL,
    le_file_path          VARCHAR2(255 CHAR),
    le_file_name          VARCHAR2(255 CHAR),
    cod_grupo             VARCHAR2(500 CHAR),
    ad_h_node_id          NUMBER
);

CREATE UNIQUE INDEX dwms_legal_evidences_pk ON
    dwms_legal_evidences (
        le_pk_id
    ASC );

ALTER TABLE dwms_legal_evidences ADD CONSTRAINT dwms_legal_evidences_pk PRIMARY KEY ( le_pk_id );

CREATE TABLE files_with_ack (
    filename_id   NUMBER NOT NULL,
    filename      VARCHAR2(60 CHAR) NOT NULL
);

CREATE UNIQUE INDEX files_with_ack_pk ON
    files_with_ack (
        filename_id
    ASC );

ALTER TABLE files_with_ack ADD CONSTRAINT files_with_ack_pk PRIMARY KEY ( filename_id );

CREATE TABLE flow_states (
    flow_state_id     NUMBER NOT NULL,
    flow_state_show   VARCHAR2(50 CHAR) NOT NULL,
    flow_state_desc   VARCHAR2(255 CHAR)
);

CREATE UNIQUE INDEX flow_states_pk ON
    flow_states (
        flow_state_id
    ASC );

ALTER TABLE flow_states ADD CONSTRAINT flow_states_pk PRIMARY KEY ( flow_state_id );

CREATE TABLE get_status_requests (
    get_status_request_id   NUMBER NOT NULL,
    rd_header_id            VARCHAR2(255 CHAR) NOT NULL,
    data_header_id          NUMBER NOT NULL,
    sent_request_id         NUMBER NOT NULL,
    request_status_id       NUMBER
);

CREATE UNIQUE INDEX get_status_requests_pk ON
    get_status_requests (
        get_status_request_id
    ASC );

CREATE INDEX gst_req_dual_idx ON
    get_status_requests (
        sent_request_id
    ASC,
        request_status_id
    ASC );

ALTER TABLE get_status_requests ADD CONSTRAINT get_status_requests_pk PRIMARY KEY ( get_status_request_id );

CREATE TABLE hi_integration_states (
    integration_requests_state_id   NUMBER NOT NULL,
    request_state_reception_date    VARCHAR2(255 CHAR) NOT NULL,
    request_integration_id          NUMBER,
    csp_status_id                   NUMBER,
    csp_message                     VARCHAR2(500 CHAR),
    wms_status_id                   NUMBER,
    wms_message                     VARCHAR2(500 CHAR),
    mc_status_id                    NUMBER,
    mc_message                      VARCHAR2(500 CHAR),
    integration_state_filename      VARCHAR2(255 CHAR),
    integration_file_path           VARCHAR2(255 CHAR)
);

CREATE UNIQUE INDEX integration_requests_state_pk ON
    hi_integration_states (
        integration_requests_state_id
    ASC );

ALTER TABLE hi_integration_states ADD CONSTRAINT integration_requests_state_pk PRIMARY KEY ( integration_requests_state_id );

CREATE TABLE hi_rejections (
    rejection_id      NUMBER NOT NULL,
    rejection_cause   VARCHAR2(500 CHAR) NOT NULL,
    hi_request_id     NUMBER NOT NULL,
    hi_user_name      VARCHAR2(255 CHAR),
    creation_date     VARCHAR2(255 CHAR),
    module_id         NUMBER
);

CREATE UNIQUE INDEX hi1_rejections_pk ON
    hi_rejections (
        rejection_id
    ASC );

ALTER TABLE hi_rejections ADD CONSTRAINT hi1_rejections_pk PRIMARY KEY ( rejection_id );

CREATE TABLE hi_states (
    hi_state_id      NUMBER NOT NULL,
    hi_state_show    VARCHAR2(255 CHAR) NOT NULL,
    hi_state_desc    VARCHAR2(255 CHAR),
    hi1_state_show   VARCHAR2(255 CHAR)
);

CREATE UNIQUE INDEX hi1_states_pk ON
    hi_states (
        hi_state_id
    ASC );

ALTER TABLE hi_states ADD CONSTRAINT hi1_states_pk PRIMARY KEY ( hi_state_id );

CREATE TABLE hi_states_bck (
    hi_states_bck_tmp_id   NUMBER NOT NULL,
    pk_id                  NUMBER NOT NULL,
    hi_state_id            NUMBER NOT NULL,
    module_id              NUMBER NOT NULL
);

CREATE UNIQUE INDEX hi_states_bck_pk ON
    hi_states_bck (
        hi_states_bck_tmp_id
    ASC );

ALTER TABLE hi_states_bck ADD CONSTRAINT hi_states_bck_pk PRIMARY KEY ( hi_states_bck_tmp_id );

CREATE TABLE hi1_catalogue_requests (
    hi1_catalogue_request_id   NUMBER NOT NULL,
    cr_value                   VARCHAR2(255 CHAR),
    cr_show                    VARCHAR2(255 CHAR),
    hi1_file_type_id           NUMBER,
    input_field_type_id        NUMBER,
    interception_criteria_id   NUMBER
);

CREATE UNIQUE INDEX hi1_catalogue_request_id_pk ON
    hi1_catalogue_requests (
        hi1_catalogue_request_id
    ASC );

ALTER TABLE hi1_catalogue_requests ADD CONSTRAINT hi1_catalogue_request_id_pk PRIMARY KEY ( hi1_catalogue_request_id );

CREATE TABLE hi1_delivery_audio_type (
    hi1_delivery_audio_type_id     NUMBER NOT NULL,
    hi1_delivery_audio_type_show   VARCHAR2(255 CHAR) NOT NULL,
    hi1_delivery_audio_type_desc   VARCHAR2(255 CHAR)
);

CREATE UNIQUE INDEX hi1_delivery_audio_type_pk ON
    hi1_delivery_audio_type (
        hi1_delivery_audio_type_id
    ASC );

ALTER TABLE hi1_delivery_audio_type ADD CONSTRAINT hi1_delivery_audio_type_pk PRIMARY KEY ( hi1_delivery_audio_type_id );

CREATE TABLE hi1_file_types (
    hi1_file_type_id     NUMBER(*,0) NOT NULL,
    hi1_file_type_desc   VARCHAR2(255 CHAR)
);

CREATE UNIQUE INDEX hi1_file_types_pk ON
    hi1_file_types (
        hi1_file_type_id
    ASC );

ALTER TABLE hi1_file_types ADD CONSTRAINT hi1_file_types_pk PRIMARY KEY ( hi1_file_type_id );

CREATE TABLE hi1_input_field_telephony (
    hi1_input_field_telephony_id   NUMBER NOT NULL,
    country_id                     NUMBER,
    input_field_telephony_value    VARCHAR2(255 CHAR),
    interception_criteria_id       NUMBER
);

CREATE UNIQUE INDEX hi1_input_field_telephony_pk ON
    hi1_input_field_telephony (
        hi1_input_field_telephony_id
    ASC );

ALTER TABLE hi1_input_field_telephony ADD CONSTRAINT hi1_input_field_telephony_pk PRIMARY KEY ( hi1_input_field_telephony_id );

CREATE TABLE hi1_input_field_values (
    input_field_id             NUMBER NOT NULL,
    input_field_value          VARCHAR2(255 CHAR),
    interception_criteria_id   NUMBER
);

CREATE UNIQUE INDEX hi1_input_field_values_pk ON
    hi1_input_field_values (
        input_field_id
    ASC );

ALTER TABLE hi1_input_field_values ADD CONSTRAINT hi1_input_field_values_pk PRIMARY KEY ( input_field_id );

CREATE TABLE hi1_integration_messages (
    hi1_integration_messages_pk_id   NUMBER NOT NULL,
    request_integration_id           NUMBER NOT NULL,
    csp_message                      VARCHAR2(500 CHAR),
    wms_message                      VARCHAR2(500 CHAR),
    mc_message                       VARCHAR2(500 CHAR)
);

CREATE UNIQUE INDEX hi1_integration_messages_pk_id ON
    hi1_integration_messages (
        hi1_integration_messages_pk_id
    ASC );

ALTER TABLE hi1_integration_messages ADD CONSTRAINT hi1_integration_messages_pk_id PRIMARY KEY ( hi1_integration_messages_pk_id );

CREATE TABLE hi1_interception_criteria (
    interception_criteria_id     NUMBER NOT NULL,
    interception_criteria_desc   VARCHAR2(255 CHAR),
    input_field_type_value       VARCHAR2(100 CHAR),
    input_field_type_desc        VARCHAR2(255 CHAR),
    hi1_request_type_id          NUMBER
);

CREATE UNIQUE INDEX hi1_interception_criteria_pk ON
    hi1_interception_criteria (
        interception_criteria_id
    ASC );

ALTER TABLE hi1_interception_criteria ADD CONSTRAINT hi1_interception_criteria_pk PRIMARY KEY ( interception_criteria_id );

CREATE TABLE hi1_interception_mode_types (
    interception_mode_id     NUMBER(*,0) NOT NULL,
    interception_mode_desc   VARCHAR2(255 CHAR)
);

CREATE UNIQUE INDEX hi1_interception_mode_types_pk ON
    hi1_interception_mode_types (
        interception_mode_id
    ASC );

ALTER TABLE hi1_interception_mode_types ADD CONSTRAINT hi1_interception_mode_types_pk PRIMARY KEY ( interception_mode_id );

CREATE TABLE hi1_network_types (
    network_id     NUMBER NOT NULL,
    network_desc   VARCHAR2(255 CHAR),
    network_show   VARCHAR2(255 CHAR)
);

CREATE UNIQUE INDEX hi1_network_types_pk ON
    hi1_network_types (
        network_id
    ASC );

ALTER TABLE hi1_network_types ADD CONSTRAINT hi1_network_types_pk PRIMARY KEY ( network_id );

CREATE TABLE hi1_priorities (
    hi1_priority_id     NUMBER NOT NULL,
    hi1_priority_desc   VARCHAR2(255 BYTE)
);

CREATE UNIQUE INDEX hi1_priorities_pk ON
    hi1_priorities (
        hi1_priority_id
    ASC );

ALTER TABLE hi1_priorities ADD CONSTRAINT hi1_priorities_pk PRIMARY KEY ( hi1_priority_id );

CREATE TABLE hi1_request_type (
    hi1_request_type_id       NUMBER NOT NULL,
    hi1_request_type_name     VARCHAR2(255 BYTE),
    hi1_request_type_enable   NUMBER(1)
);

CREATE UNIQUE INDEX hi1_request_type_pk ON
    hi1_request_type (
        hi1_request_type_id
    ASC );

ALTER TABLE hi1_request_type ADD CONSTRAINT hi1_request_type_pk PRIMARY KEY ( hi1_request_type_id );

CREATE TABLE hi1_requests (
    hi1_request_id           NUMBER NOT NULL,
    start_date               VARCHAR2(255 CHAR) NOT NULL,
    end_date                 VARCHAR2(255 CHAR) NOT NULL,
    user_name                VARCHAR2(255 CHAR) NOT NULL,
    creation_date            VARCHAR2(255 CHAR),
    priority_id              NUMBER,
    warrant_id               NUMBER NOT NULL,
    csp_id                   NUMBER NOT NULL,
    input_field_id           NUMBER NOT NULL,
    contact_info             VARCHAR2(255 CHAR),
    hi_state_id              NUMBER NOT NULL,
    rejection_cause          VARCHAR2(500 CHAR),
    cod_grupo                VARCHAR2(500 CHAR),
    dilig_prev_id            NUMBER,
    editing_user_name        VARCHAR2(255 CHAR),
    modification_date        VARCHAR2(255 CHAR),
    hi1_request_pk_id        NUMBER NOT NULL,
    interception_mode_id     NUMBER(20),
    hi1_file_type_id         NUMBER(*,0),
    network_id               NUMBER(*,0),
    file_path                VARCHAR2(255 BYTE),
    file_name                VARCHAR2(255 BYTE),
    is_deleted               NUMBER(1) DEFAULT 0 NOT NULL,
    comments_to_admin        VARCHAR2(255 CHAR),
    csp_status_id            NUMBER,
    mc_status_id             NUMBER,
    wms_status_id            NUMBER,
    request_id               VARCHAR2(255 CHAR),
    delivery_audio_type_id   NUMBER,
    csp_message              VARCHAR2(255 CHAR),
    source_system_id         NUMBER,
    system_users             BLOB,
    liid                     VARCHAR2(255 CHAR),
    cr_id                    NUMBER,
    lea_id                   NUMBER,
    flag_closer              NUMBER,
    ad_h_node_id             NUMBER,
    hi1_root_id              NUMBER(38) DEFAULT 0 NOT NULL,
    root_monitoring_state    NUMBER(38) DEFAULT 0 NOT NULL,
    root_reception_state     NUMBER(38) NOT NULL,
    co001_process_id         NUMBER(38) NOT NULL
);

CREATE UNIQUE INDEX hi1_requests_pk ON
    hi1_requests (
        hi1_request_pk_id
    ASC );

ALTER TABLE hi1_requests ADD CONSTRAINT hi1_requests_pk PRIMARY KEY ( hi1_request_pk_id );

CREATE TABLE hi1_requests_original_bck (
    hi1_request_id           NUMBER NOT NULL,
    start_date               VARCHAR2(255 CHAR) NOT NULL,
    end_date                 VARCHAR2(255 CHAR) NOT NULL,
    user_name                VARCHAR2(255 CHAR) NOT NULL,
    creation_date            VARCHAR2(255 CHAR),
    priority_id              NUMBER,
    warrant_id               NUMBER NOT NULL,
    csp_id                   NUMBER NOT NULL,
    input_field_id           NUMBER NOT NULL,
    contact_info             VARCHAR2(255 CHAR),
    hi_state_id              NUMBER NOT NULL,
    rejection_cause          VARCHAR2(500 CHAR),
    cod_grupo                VARCHAR2(500 CHAR),
    dilig_prev_id            NUMBER,
    editing_user_name        VARCHAR2(255 CHAR),
    modification_date        VARCHAR2(255 CHAR),
    hi1_request_pk_id        NUMBER NOT NULL,
    interception_mode_id     NUMBER(20),
    hi1_file_type_id         NUMBER(*,0),
    network_id               NUMBER(*,0),
    file_path                VARCHAR2(255 BYTE),
    file_name                VARCHAR2(255 BYTE),
    is_deleted               NUMBER(1) DEFAULT 0 NOT NULL,
    comments_to_admin        VARCHAR2(255 CHAR),
    csp_status_id            NUMBER,
    mc_status_id             NUMBER,
    wms_status_id            NUMBER,
    request_id               VARCHAR2(255 CHAR),
    delivery_audio_type_id   NUMBER,
    csp_message              VARCHAR2(255 CHAR),
    source_system_id         NUMBER,
    system_users             BLOB,
    liid                     VARCHAR2(255 CHAR),
    cr_id                    NUMBER,
    lea_id                   NUMBER,
    flag_closer              NUMBER,
    ad_h_node_id             NUMBER,
    hi1_root_id              NUMBER(38),
    root_monitoring_state    NUMBER DEFAULT 0 NOT NULL,
    root_reception_state     NUMBER NOT NULL,
    co001_process_id         NUMBER(38) NOT NULL
);

CREATE UNIQUE INDEX hi1_requests_pk_original ON
    hi1_requests_original_bck (
        hi1_request_pk_id
    ASC );

ALTER TABLE hi1_requests_original_bck ADD CONSTRAINT hi1_requests_pk_original PRIMARY KEY ( hi1_request_pk_id );

CREATE TABLE historical_flow_state (
    historical_flow_state_id   NUMBER NOT NULL,
    hi_request_id              NUMBER,
    module_id                  NUMBER,
    file_path                  VARCHAR2(255 CHAR),
    file_name                  VARCHAR2(255 CHAR)
);

CREATE UNIQUE INDEX historical_flow_state_pk ON
    historical_flow_state (
        historical_flow_state_id
    ASC );

ALTER TABLE historical_flow_state ADD CONSTRAINT historical_flow_state_pk PRIMARY KEY ( historical_flow_state_id );

CREATE TABLE info_ftp (
    info_ftp_id       NUMBER NOT NULL,
    url_data          VARCHAR2(255 CHAR),
    port_number       VARCHAR2(255 CHAR),
    protocol          VARCHAR2(255 CHAR),
    user_ftp          VARCHAR2(255 CHAR),
    pass_ftp          VARCHAR2(255 CHAR),
    ftp_description   VARCHAR2(250 CHAR)
);

CREATE UNIQUE INDEX info_ftp_pk ON
    info_ftp (
        info_ftp_id
    ASC );

ALTER TABLE info_ftp ADD CONSTRAINT info_ftp_pk PRIMARY KEY ( info_ftp_id );

CREATE TABLE info_path (
    info_path_id   NUMBER NOT NULL,
    info_ftp_id    NUMBER,
    path_string    VARCHAR2(255 CHAR),
    path_type_id   NUMBER NOT NULL
);

CREATE UNIQUE INDEX info_path_pk ON
    info_path (
        info_path_id
    ASC );

ALTER TABLE info_path ADD CONSTRAINT info_path_pk PRIMARY KEY ( info_path_id );

CREATE TABLE input_field_addr_inf (
    input_field_add_inf_id   NUMBER NOT NULL,
    input_field_type_id      NUMBER NOT NULL,
    flat_number              VARCHAR2(255 CHAR),
    building_name            VARCHAR2(255 CHAR),
    building_number          VARCHAR2(255 CHAR),
    street_name              VARCHAR2(255 CHAR),
    po_box                   VARCHAR2(255 CHAR),
    postal_code              VARCHAR2(255 CHAR),
    province_code            VARCHAR2(255 CHAR),
    town_code                VARCHAR2(255 CHAR),
    country_code             VARCHAR2(255 CHAR)
);

CREATE UNIQUE INDEX input_field_add_inf_pk ON
    input_field_addr_inf (
        input_field_add_inf_id
    ASC );

ALTER TABLE input_field_addr_inf ADD CONSTRAINT input_field_add_inf_pk PRIMARY KEY ( input_field_add_inf_id );

CREATE TABLE input_field_auth_inf (
    input_field_auth_inf_id         NUMBER(*,0) NOT NULL,
    input_field_auth_inf_document   VARCHAR2(200 CHAR) NOT NULL,
    input_field_auth_inf_type       VARCHAR2(30 CHAR) NOT NULL
);

CREATE UNIQUE INDEX input_field_auth_inf_pk ON
    input_field_auth_inf (
        input_field_auth_inf_id
    ASC );

ALTER TABLE input_field_auth_inf ADD CONSTRAINT input_field_auth_inf_pk PRIMARY KEY ( input_field_auth_inf_id );

CREATE TABLE input_field_coordinates (
    input_field_coord_id   NUMBER NOT NULL,
    input_field_type_id    NUMBER NOT NULL,
    latitude               VARCHAR2(10 CHAR),
    longitude              VARCHAR2(11 CHAR),
    map_datum              VARCHAR2(12 CHAR),
    azimuth                VARCHAR2(3 CHAR)
);

CREATE UNIQUE INDEX input_field_utm_coord_pk ON
    input_field_coordinates (
        input_field_coord_id
    ASC );

ALTER TABLE input_field_coordinates ADD CONSTRAINT input_field_utm_coord_pk PRIMARY KEY ( input_field_coord_id );

CREATE TABLE input_field_ip_port (
    input_field_ip_port_id   NUMBER NOT NULL,
    input_field_type_id      NUMBER NOT NULL,
    ip_v4_binary_add         VARCHAR2(255 CHAR),
    ip_v6_binary_add         VARCHAR2(255 CHAR),
    ip_text_add              VARCHAR2(45 CHAR),
    port_number              NUMBER(*,0)
);

CREATE UNIQUE INDEX input_field_ip_port_pk ON
    input_field_ip_port (
        input_field_ip_port_id
    ASC );

ALTER TABLE input_field_ip_port ADD CONSTRAINT input_field_ip_port_pk PRIMARY KEY ( input_field_ip_port_id );

CREATE TABLE input_field_names (
    input_field_name_id     NUMBER NOT NULL,
    input_field_type_id     NUMBER DEFAULT 10 NOT NULL,
    salutation              VARCHAR2(100 CHAR),
    surname                 VARCHAR2(255 CHAR) NOT NULL,
    surname_prefix          VARCHAR2(100 CHAR),
    surname_sufix           VARCHAR2(100 CHAR),
    middle_names            VARCHAR2(100 CHAR),
    firstname               VARCHAR2(255 CHAR) NOT NULL,
    second_surname          VARCHAR2(255 CHAR),
    second_surname_prefix   VARCHAR2(100 CHAR),
    second_surname_suffix   VARCHAR2(100 CHAR)
);

CREATE UNIQUE INDEX input_field_names_pk ON
    input_field_names (
        input_field_name_id
    ASC );

ALTER TABLE input_field_names ADD CONSTRAINT input_field_names_pk PRIMARY KEY ( input_field_name_id );

CREATE TABLE input_field_num_serie (
    input_field_num_serie_id    NUMBER NOT NULL,
    input_field_type_id         NUMBER NOT NULL,
    device_id_type              VARCHAR2(50 CHAR),
    telephony_device_id         VARCHAR2(50 CHAR),
    subscriber_id               VARCHAR2(50 CHAR),
    national_telephony_device   VARCHAR2(2 CHAR)
);

CREATE UNIQUE INDEX input_field_tel_dev_pk ON
    input_field_num_serie (
        input_field_num_serie_id
    ASC );

ALTER TABLE input_field_num_serie ADD CONSTRAINT input_field_tel_dev_pk PRIMARY KEY ( input_field_num_serie_id );

CREATE TABLE input_field_payments (
    input_field_payment_id           NUMBER NOT NULL,
    input_field_type_id              NUMBER NOT NULL,
    input_field_payment_method_num   VARCHAR2(255 CHAR) NOT NULL,
    input_field_payment_amount       VARCHAR2(255 CHAR) NOT NULL,
    input_field_payment_date         VARCHAR2(255 CHAR) NOT NULL
);

CREATE UNIQUE INDEX input_field_payments_pk ON
    input_field_payments (
        input_field_payment_id
    ASC );

ALTER TABLE input_field_payments ADD CONSTRAINT input_field_payments_pk PRIMARY KEY ( input_field_payment_id );

CREATE TABLE input_field_telephony (
    input_field_telephony_id   NUMBER NOT NULL,
    input_field_type_id        NUMBER NOT NULL,
    country_id                 NUMBER NOT NULL,
    input_field_number         VARCHAR2(255 CHAR) NOT NULL
);

CREATE UNIQUE INDEX input_field_telephony_pk ON
    input_field_telephony (
        input_field_telephony_id
    ASC );

ALTER TABLE input_field_telephony ADD CONSTRAINT input_field_telephony_pk PRIMARY KEY ( input_field_telephony_id );

CREATE TABLE input_field_types (
    in_field_type_id        NUMBER NOT NULL,
    in_field_type_value     VARCHAR2(50 CHAR) NOT NULL,
    in_field_type_show      VARCHAR2(50 CHAR),
    in_field_type_desc      VARCHAR2(250 CHAR),
    in_field_type_prealta   VARCHAR2(250 CHAR)
);

CREATE UNIQUE INDEX input_fields_pk ON
    input_field_types (
        in_field_type_id
    ASC );

ALTER TABLE input_field_types ADD CONSTRAINT input_fields_pk PRIMARY KEY ( in_field_type_id );

CREATE TABLE input_fields (
    input_field_id        NUMBER NOT NULL,
    input_field_type_id   NUMBER NOT NULL,
    input_field_value     VARCHAR2(250 CHAR) NOT NULL,
    field_type_desc       VARCHAR2(100 CHAR) NOT NULL
);

CREATE UNIQUE INDEX input_field_simples_pk ON
    input_fields (
        input_field_id
    ASC );

ALTER TABLE input_fields ADD CONSTRAINT input_field_simples_pk PRIMARY KEY ( input_field_id );

CREATE TABLE int_dest_systems (
    int_dest_system_id     NUMBER NOT NULL,
    int_mc_system_path     VARCHAR2(255 CHAR),
    int_dest_system_desc   VARCHAR2(255 CHAR)
);

CREATE UNIQUE INDEX int_dest_systems_pk ON
    int_dest_systems (
        int_dest_system_id
    ASC );

ALTER TABLE int_dest_systems ADD CONSTRAINT int_dest_systems_pk PRIMARY KEY ( int_dest_system_id );

CREATE TABLE integration_source_system (
    integration_source_system_id   NUMBER NOT NULL,
    source_system_show             VARCHAR2(255 CHAR) NOT NULL,
    source_system_desc             VARCHAR2(255 CHAR),
    lea_mc_system_id               NUMBER
);

CREATE UNIQUE INDEX integration_msg_source_pk ON
    integration_source_system (
        integration_source_system_id
    ASC );

ALTER TABLE integration_source_system ADD CONSTRAINT integration_msg_source_pk PRIMARY KEY ( integration_source_system_id );

CREATE TABLE interc_criteria_network_rels (
    interc_crit_net_rels_id   NUMBER NOT NULL,
    network_id                NUMBER NOT NULL,
    interc_crit_id            NUMBER NOT NULL
);

CREATE UNIQUE INDEX interc_criteria_network_re_pk ON
    interc_criteria_network_rels (
        interc_crit_net_rels_id
    ASC );

ALTER TABLE interc_criteria_network_rels ADD CONSTRAINT interc_criteria_network_re_pk PRIMARY KEY ( interc_crit_net_rels_id );

CREATE TABLE lea_department_mapping (
    lea_department_id      NUMBER NOT NULL,
    user_organization      VARCHAR2(100 CHAR),
    gaita_lea_group_name   VARCHAR2(200 CHAR)
);

ALTER TABLE lea_department_mapping ADD CONSTRAINT lea_department_mapping_pk PRIMARY KEY ( lea_department_id );

CREATE TABLE leas (
    lea_id                        NUMBER NOT NULL,
    lea_desc                      VARCHAR2(255 CHAR),
    lea_show                      VARCHAR2(255 CHAR),
    lea_alias                     VARCHAR2(255 CHAR) NOT NULL,
    lea_hi1_id_path_default       NUMBER,
    lea_hi1_id_path_integration   NUMBER,
    lea_hia_id_path_default       NUMBER,
    lea_hia_id_path_integration   NUMBER,
    module_id                     NUMBER,
    root_id                       NUMBER,
    lea_hib_id_path_integration   NUMBER,
    lea_hi1_omv_id_path_int       NUMBER,
    lea_mc_system_id              NUMBER,
    lea_department_id             NUMBER
);

COMMENT ON COLUMN leas.root_id IS
    'Columna para identificar el supergrupo u organización de la que forma parte un LEA.';

COMMENT ON COLUMN leas.lea_department_id IS
    'COLUMNA PARA IDENTIFICAR EL DEPARTAMENTO (ORGANIZACION DEL USUARIO) AL QUE PERTENECE UN LEA';

CREATE UNIQUE INDEX leas_pk ON
    leas (
        lea_id
    ASC );

ALTER TABLE leas ADD CONSTRAINT leas_pk PRIMARY KEY ( lea_id );

CREATE TABLE li001_api_reception_state (
    li001_id           NUMBER(1) NOT NULL,
    li001_state_desc   VARCHAR2(255 BYTE) NOT NULL
);

CREATE UNIQUE INDEX pk_li001 ON
    li001_api_reception_state (
        li001_id
    ASC );

ALTER TABLE li001_api_reception_state ADD CONSTRAINT pk_li001 PRIMARY KEY ( li001_id );

CREATE TABLE mc_status (
    mc_status_id      NUMBER NOT NULL,
    mc_status_value   VARCHAR2(255 CHAR) NOT NULL,
    mc_status_show    VARCHAR2(255 CHAR) NOT NULL,
    mc_status_desc    VARCHAR2(255 CHAR)
);

CREATE UNIQUE INDEX mc_states_pk ON
    mc_status (
        mc_status_id
    ASC );

ALTER TABLE mc_status ADD CONSTRAINT mc_states_pk PRIMARY KEY ( mc_status_id );

CREATE TABLE mlog$_sent_requests (
    sent_request_pk_id   NUMBER,
    m_row$$              VARCHAR2(255 BYTE),
    snaptime$$           DATE,
    dmltype$$            VARCHAR2(1 BYTE),
    old_new$$            VARCHAR2(1 BYTE),
    change_vector$$      RAW(255),
    xid$$                NUMBER
);

COMMENT ON TABLE mlog$_sent_requests IS
    'snapshot log for master table DWMS_TESTING_USER.SENT_REQUESTS';

CREATE TABLE path_types (
    path_type_id   NUMBER NOT NULL,
    description    VARCHAR2(255 CHAR)
);

CREATE UNIQUE INDEX path_types_pk ON
    path_types (
        path_type_id
    ASC );

ALTER TABLE path_types ADD CONSTRAINT path_types_pk PRIMARY KEY ( path_type_id );

CREATE TABLE prealta_doctext_desc (
    prealta_text_id   NUMBER NOT NULL,
    cr_id             NUMBER NOT NULL,
    doc_text          VARCHAR2(750 CHAR) NOT NULL
);

COMMENT ON COLUMN prealta_doctext_desc.doc_text IS
    'Texto que se usará en el documento word de preAltas para la descripción del mismo.';

ALTER TABLE prealta_doctext_desc ADD CONSTRAINT prealta_doctext_desc_pk PRIMARY KEY ( prealta_text_id );

CREATE TABLE prealta_doctext_title (
    prealta_title_id      NUMBER NOT NULL,
    input_field_type_id   NUMBER NOT NULL,
    doc_text_title        VARCHAR2(500 CHAR) NOT NULL
);

COMMENT ON COLUMN prealta_doctext_title.doc_text_title IS
    'Titulo que se usará en el documento word de preAltas';

ALTER TABLE prealta_doctext_title ADD CONSTRAINT prealta_doctext_title_pk PRIMARY KEY ( prealta_title_id );

CREATE TABLE prealta_request_states (
    prealta_request_state_id     NUMBER NOT NULL,
    prealta_request_state_name   VARCHAR2(255 CHAR)
);

CREATE UNIQUE INDEX prealta_request_states_pk ON
    prealta_request_states (
        prealta_request_state_id
    ASC );

ALTER TABLE prealta_request_states ADD CONSTRAINT prealta_request_states_pk PRIMARY KEY ( prealta_request_state_id );

CREATE TABLE prealta_requests (
    prealta_request_id         NUMBER NOT NULL,
    input_field_id             NUMBER NOT NULL,
    input_field_type_id        NUMBER NOT NULL,
    csp_id                     NUMBER NOT NULL,
    is_hia                     NUMBER NOT NULL,
    start_date                 VARCHAR2(255 CHAR),
    end_date                   VARCHAR2(255 CHAR),
    prealta_id                 NUMBER NOT NULL,
    cr_id                      NUMBER NOT NULL,
    prealta_request_state_id   NUMBER,
    comments_to_csp            VARCHAR2(500 CHAR),
    comments_to_admin          VARCHAR2(500 CHAR),
    additional_attachment_id   NUMBER
);

CREATE UNIQUE INDEX prealta_requests_pk ON
    prealta_requests (
        prealta_request_id
    ASC );

ALTER TABLE prealta_requests ADD CONSTRAINT prealta_requests_pk PRIMARY KEY ( prealta_request_id );

CREATE TABLE prealta_states (
    prealta_state_id     NUMBER NOT NULL,
    prealta_state_name   VARCHAR2(255 CHAR) NOT NULL
);

CREATE UNIQUE INDEX pre_alta_states_pk ON
    prealta_states (
        prealta_state_id
    ASC );

ALTER TABLE prealta_states ADD CONSTRAINT pre_alta_states_pk PRIMARY KEY ( prealta_state_id );

CREATE TABLE prealtas (
    prealta_pk_id        NUMBER NOT NULL,
    prealta_id           VARCHAR2(50 CHAR) NOT NULL,
    creation_date        VARCHAR2(255 CHAR) NOT NULL,
    csp_id               NUMBER,
    cod_grupo            VARCHAR2(500 CHAR),
    prealta_state_name   VARCHAR2(255 CHAR),
    editing_user_name    VARCHAR2(255 CHAR),
    ad_h_node_id         NUMBER
);

CREATE UNIQUE INDEX prealtas_pk ON
    prealtas (
        prealta_pk_id
    ASC );

ALTER TABLE prealtas ADD CONSTRAINT prealtas_pk PRIMARY KEY ( prealta_pk_id );

CREATE TABLE priorities (
    priority_id         NUMBER NOT NULL,
    priority_desc       VARCHAR2(255 CHAR) NOT NULL,
    priority_code_xml   VARCHAR2(10 CHAR) NOT NULL
);

CREATE UNIQUE INDEX priorities_pk ON
    priorities (
        priority_id
    ASC );

ALTER TABLE priorities ADD CONSTRAINT priorities_pk PRIMARY KEY ( priority_id );

CREATE TABLE procedure_types (
    procedure_type_id          NUMBER NOT NULL,
    procedure_type_desc        VARCHAR2(255 CHAR) NOT NULL,
    procedure_type_show        VARCHAR2(255 CHAR),
    procedure_types_initials   VARCHAR2(10 CHAR)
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

CREATE TABLE query_types (
    query_type_id      NUMBER NOT NULL,
    query_type_value   VARCHAR2(50 CHAR) NOT NULL,
    query_type_show    VARCHAR2(50 CHAR),
    query_type_desc    VARCHAR2(250 CHAR)
);

CREATE UNIQUE INDEX query_types_pk ON
    query_types (
        query_type_id
    ASC );

ALTER TABLE query_types ADD CONSTRAINT query_types_pk PRIMARY KEY ( query_type_id );

CREATE TABLE reception_mc_sources (
    reception_mc_source_id     NUMBER NOT NULL,
    int_dest_system_id         NUMBER,
    int_dest_system_path_cd    NUMBER,
    int_dest_system_path_ilc   NUMBER
);

CREATE UNIQUE INDEX reception_mc_sources_pk ON
    reception_mc_sources (
        reception_mc_source_id
    ASC );

ALTER TABLE reception_mc_sources ADD CONSTRAINT reception_mc_sources_pk PRIMARY KEY ( reception_mc_source_id );

CREATE TABLE rejection_causes (
    rejection_cause_id     NUMBER NOT NULL,
    rejection_cause_name   VARCHAR2(255 CHAR) NOT NULL,
    rejection_cause_code   VARCHAR2(255 CHAR)
);

CREATE UNIQUE INDEX rejection_causes_pk ON
    rejection_causes (
        rejection_cause_id
    ASC );

ALTER TABLE rejection_causes ADD CONSTRAINT rejection_causes_pk PRIMARY KEY ( rejection_cause_id );

CREATE TABLE request_field_types (
    req_field_type_id      NUMBER NOT NULL,
    req_field_type_value   VARCHAR2(50 CHAR) NOT NULL,
    req_field_type_show    VARCHAR2(50 CHAR),
    req_field_type_desc    VARCHAR2(250 CHAR)
);

CREATE UNIQUE INDEX request_fields_pk ON
    request_field_types (
        req_field_type_id
    ASC );

ALTER TABLE request_field_types ADD CONSTRAINT request_fields_pk PRIMARY KEY ( req_field_type_id );

CREATE TABLE request_response_data_types (
    req_rsp_data_type_id      NUMBER NOT NULL,
    req_rsp_data_type_value   VARCHAR2(50 CHAR) NOT NULL,
    req_rsp_data_type_show    VARCHAR2(50 CHAR),
    req_rsp_data_type_desc    VARCHAR2(250 CHAR)
);

CREATE UNIQUE INDEX request_response_data_types_pk ON
    request_response_data_types (
        req_rsp_data_type_id
    ASC );

ALTER TABLE request_response_data_types ADD CONSTRAINT request_response_data_types_pk PRIMARY KEY ( req_rsp_data_type_id );

CREATE TABLE request_status (
    request_status_id     NUMBER NOT NULL,
    request_status_name   VARCHAR2(255 CHAR) NOT NULL,
    request_status_show   VARCHAR2(100 CHAR)
);

CREATE UNIQUE INDEX request_status_pk ON
    request_status (
        request_status_id
    ASC );

ALTER TABLE request_status ADD CONSTRAINT request_status_pk PRIMARY KEY ( request_status_id );

CREATE TABLE role_action_permissions (
    role_action_permission_id   NUMBER NOT NULL,
    value                       NUMBER NOT NULL,
    role_name                   VARCHAR2(255 CHAR) NOT NULL,
    action_attr_name            VARCHAR2(255 CHAR) NOT NULL
);

CREATE UNIQUE INDEX role_action_permissions_pk ON
    role_action_permissions (
        role_action_permission_id
    ASC );

ALTER TABLE role_action_permissions ADD CONSTRAINT role_action_permissions_pk PRIMARY KEY ( role_action_permission_id );

CREATE TABLE rupd$_sent_requests (
    sent_request_pk_id   NUMBER,
    dmltype$$            VARCHAR2(1 BYTE),
    snapid               NUMBER(*,0),
    change_vector$$      RAW(255)
);

COMMENT ON TABLE rupd$_sent_requests IS
    'temporary updatable snapshot log';

CREATE TABLE sent_requests (
    sent_request_pk_id         NUMBER NOT NULL,
    sent_request_id            NUMBER NOT NULL,
    cr_id                      NUMBER NOT NULL,
    input_field_id             NUMBER NOT NULL,
    start_date                 VARCHAR2(255 CHAR),
    end_date                   VARCHAR2(255 CHAR),
    user_name                  VARCHAR2(255 CHAR),
    creation_date              VARCHAR2(255 CHAR) NOT NULL,
    modification_date          VARCHAR2(255 CHAR),
    rdhi_state                 NUMBER,
    flow_state_id              NUMBER,
    data_header_id             NUMBER NOT NULL,
    priority_id                NUMBER NOT NULL,
    additional_attachment_id   NUMBER,
    before_request_id          VARCHAR2(255 CHAR),
    delivery_point_hia         VARCHAR2(255 CHAR),
    delivery_point_hib         VARCHAR2(255 CHAR),
    rd_header_id               VARCHAR2(255 CHAR) NOT NULL,
    comments                   VARCHAR2(500 CHAR),
    request_number             VARCHAR2(255 CHAR) NOT NULL,
    cod_grupo                  VARCHAR2(500 CHAR),
    dilig_prev_id              NUMBER,
    rejection_cause            VARCHAR2(500 CHAR),
    editing_user_name          VARCHAR2(255 CHAR),
    warrant_attachment_id      NUMBER NOT NULL,
    comments_to_admin          VARCHAR2(500 CHAR),
    filepath                   VARCHAR2(255 CHAR),
    filename                   VARCHAR2(255 CHAR),
    is_deleted                 NUMBER(1) DEFAULT 0 NOT NULL,
    ad_h_node_id               NUMBER NOT NULL,
    co001_process_id           NUMBER(38) DEFAULT 0 NOT NULL
);

COMMENT ON COLUMN sent_requests.editing_user_name IS
    'Columna en la que almacenaremos el id del usuario que este editando actualmente una petición para no permitir que varios usuarios puedan editarla a la vez'
;

CREATE UNIQUE INDEX requests_pk ON
    sent_requests (
        sent_request_pk_id
    ASC );

ALTER TABLE sent_requests ADD CONSTRAINT requests_pk PRIMARY KEY ( sent_request_pk_id );

CREATE TABLE service_blocks (
    sb_id                 NUMBER NOT NULL,
    service_block_id      VARCHAR2(1 CHAR) NOT NULL,
    service_block_value   VARCHAR2(50 CHAR) NOT NULL,
    service_block_show    VARCHAR2(50 CHAR) NOT NULL,
    service_block_desc    VARCHAR2(250 CHAR),
    service_id            NUMBER
);

CREATE UNIQUE INDEX service_block_pk ON
    service_blocks (
        sb_id
    ASC );

CREATE UNIQUE INDEX uk_service_block_services ON
    service_blocks (
        service_block_id
    ASC,
        service_id
    ASC );

ALTER TABLE service_blocks ADD CONSTRAINT service_block_pk PRIMARY KEY ( sb_id );

ALTER TABLE service_blocks ADD CONSTRAINT uk_service_block_services UNIQUE ( service_block_id,
                                                                             service_id );

CREATE TABLE services (
    service_id      NUMBER NOT NULL,
    service_value   VARCHAR2(50 CHAR) NOT NULL,
    service_show    VARCHAR2(50 CHAR),
    service_desc    VARCHAR2(100 CHAR)
);

CREATE UNIQUE INDEX services_pk ON
    services (
        service_id
    ASC );

ALTER TABLE services ADD CONSTRAINT services_pk PRIMARY KEY ( service_id );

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

ALTER TABLE towns ADD CONSTRAINT town_code_unique UNIQUE ( town_code_xml );

CREATE TABLE user_actions (
    user_action_id          NUMBER NOT NULL,
    user_action_name        VARCHAR2(255 CHAR) NOT NULL,
    user_action_desc        VARCHAR2(255 CHAR),
    user_action_active      NUMBER NOT NULL,
    user_action_attr_name   VARCHAR2(255 CHAR)
);

CREATE UNIQUE INDEX user_actions_pk ON
    user_actions (
        user_action_id
    ASC );

ALTER TABLE user_actions ADD CONSTRAINT user_actions_pk PRIMARY KEY ( user_action_id );

CREATE TABLE user_req_permissions (
    user_req_perm_id   NUMBER NOT NULL,
    user_name          VARCHAR2(255 CHAR) NOT NULL,
    hi_request_id      NUMBER NOT NULL,
    module_req_id      NUMBER NOT NULL,
    visibility         NUMBER NOT NULL
);

COMMENT ON COLUMN user_req_permissions.visibility IS
    'Codigo para indicar si la peticion de la tabla puede o no ser vista por un usuario en concreto.';

CREATE INDEX user_req_perm_idx ON
    user_req_permissions (
        hi_request_id
    ASC,
        module_req_id
    ASC,
        user_name
    ASC,
        visibility
    ASC );

CREATE INDEX user_req_permissions_index ON
    user_req_permissions ( 'HI_REQUEST_ID' );

CREATE UNIQUE INDEX user_req_permissions_pk ON
    user_req_permissions (
        user_req_perm_id
    ASC );

ALTER TABLE user_req_permissions ADD CONSTRAINT user_req_permissions_pk PRIMARY KEY ( user_req_perm_id );

CREATE TABLE warrant_attachments (
    warrant_attachment_id     NUMBER NOT NULL,
    warrant_attachment_path   VARCHAR2(255 CHAR),
    warrant_filename          VARCHAR2(255 CHAR)
);

CREATE UNIQUE INDEX warrant_attachments_pk ON
    warrant_attachments (
        warrant_attachment_id
    ASC );

ALTER TABLE warrant_attachments ADD CONSTRAINT warrant_attachments_pk PRIMARY KEY ( warrant_attachment_id );

CREATE TABLE warrant_request_types (
    warrant_request_type_id     NUMBER NOT NULL,
    warrant_request_type_name   VARCHAR2(255 CHAR),
    warrant_request_type_desc   VARCHAR2(255 CHAR)
);

CREATE UNIQUE INDEX warrant_request_types_pk ON
    warrant_request_types (
        warrant_request_type_id
    ASC );

ALTER TABLE warrant_request_types ADD CONSTRAINT warrant_request_types_pk PRIMARY KEY ( warrant_request_type_id );

CREATE TABLE warrant_states (
    warrant_state_id     NUMBER NOT NULL,
    warrant_state_name   VARCHAR2(255 CHAR),
    warrant_state_desc   VARCHAR2(255 CHAR)
);

CREATE UNIQUE INDEX warrant_states_pk ON
    warrant_states (
        warrant_state_id
    ASC );

ALTER TABLE warrant_states ADD CONSTRAINT warrant_states_pk PRIMARY KEY ( warrant_state_id );

CREATE TABLE warrants (
    warrant_pk_id             NUMBER NOT NULL,
    warrant_id                NUMBER NOT NULL,
    warrant_id_xml            VARCHAR2(255 CHAR),
    warrant_creation_date     VARCHAR2(255 CHAR),
    procedure_type_id         NUMBER,
    procedure_number          VARCHAR2(16 CHAR),
    num_contained_requests    NUMBER NOT NULL,
    num_ref_interna           VARCHAR2(20 CHAR) NOT NULL,
    dilig_prev_id             NUMBER NOT NULL,
    court_id                  NUMBER NOT NULL,
    editing_user_name         VARCHAR2(255 CHAR),
    csp_id                    NUMBER,
    warrant_attachment_id     NUMBER,
    original_warrant_date     VARCHAR2(255 CHAR),
    warrant_state_id          NUMBER,
    warrant_request_type_id   NUMBER,
    warrant_document_date     VARCHAR2(255 CHAR),
    is_deleted                NUMBER,
    lea_id                    NUMBER,
    warrant_root_id           NUMBER(38) NOT NULL
);

COMMENT ON COLUMN warrants.editing_user_name IS
    'Columna en la que almacenaremos el id del usuario que este editando actualmente el mandamiento para no permitir que varios usuarios puedan editarlo a la vez'
;

CREATE UNIQUE INDEX warrant_id_xml_unique ON
    warrants (
        warrant_id_xml
    ASC );

CREATE UNIQUE INDEX warrants_pk ON
    warrants (
        warrant_pk_id
    ASC );

ALTER TABLE warrants ADD CONSTRAINT warrants_pk PRIMARY KEY ( warrant_pk_id );

ALTER TABLE warrants ADD CONSTRAINT warrant_id_xml_unique UNIQUE ( warrant_id_xml );

CREATE TABLE warrants_original_bck (
    warrant_pk_id             NUMBER NOT NULL,
    warrant_id                NUMBER NOT NULL,
    warrant_id_xml            VARCHAR2(255 CHAR),
    warrant_creation_date     VARCHAR2(255 CHAR),
    procedure_type_id         NUMBER,
    procedure_number          VARCHAR2(16 CHAR),
    num_contained_requests    NUMBER NOT NULL,
    num_ref_interna           VARCHAR2(20 CHAR) NOT NULL,
    dilig_prev_id             NUMBER NOT NULL,
    court_id                  NUMBER NOT NULL,
    editing_user_name         VARCHAR2(255 CHAR),
    csp_id                    NUMBER,
    warrant_attachment_id     NUMBER,
    original_warrant_date     VARCHAR2(255 CHAR),
    warrant_state_id          NUMBER,
    warrant_request_type_id   NUMBER,
    warrant_document_date     VARCHAR2(255 CHAR),
    is_deleted                NUMBER,
    lea_id                    NUMBER,
    warrant_root_id           NUMBER(38) NOT NULL
);

CREATE UNIQUE INDEX warrant_pk_id_orig ON
    warrants_original_bck (
        warrant_pk_id
    ASC );

ALTER TABLE warrants_original_bck ADD CONSTRAINT warrant_pk_id_orig PRIMARY KEY ( warrant_pk_id );

CREATE TABLE wms_status (
    wms_status_id      NUMBER NOT NULL,
    wms_status_value   VARCHAR2(255 CHAR) NOT NULL,
    wms_status_show    VARCHAR2(255 CHAR) NOT NULL,
    wms_status_desc    VARCHAR2(255 CHAR)
);

CREATE UNIQUE INDEX wms_state_pk ON
    wms_status (
        wms_status_id
    ASC );

ALTER TABLE wms_status ADD CONSTRAINT wms_state_pk PRIMARY KEY ( wms_status_id );

ALTER TABLE hi1_requests
    ADD CONSTRAINT fk_ad_h_node_id FOREIGN KEY ( ad_h_node_id )
        REFERENCES ad_hierarchy_nodes ( ad_h_node_pk_id );

ALTER TABLE diligencias_previas
    ADD CONSTRAINT fk_ad_h_node_id_dp FOREIGN KEY ( ad_h_node_id )
        REFERENCES ad_hierarchy_nodes ( ad_h_node_pk_id );

ALTER TABLE dwms_legal_evidences
    ADD CONSTRAINT fk_ad_h_node_id_le FOREIGN KEY ( ad_h_node_id )
        REFERENCES ad_hierarchy_nodes ( ad_h_node_pk_id );

ALTER TABLE prealtas
    ADD CONSTRAINT fk_ad_h_node_id_pre FOREIGN KEY ( ad_h_node_id )
        REFERENCES ad_hierarchy_nodes ( ad_h_node_pk_id );

ALTER TABLE csp_implements_csp_cases
    ADD CONSTRAINT fk_csps_related_csp_imp FOREIGN KEY ( csp_related_id )
        REFERENCES csps ( csp_id );

ALTER TABLE csp_implements_csp_cases
    ADD CONSTRAINT fk_csps_root_csp_imp FOREIGN KEY ( csp_root_id )
        REFERENCES csps ( csp_id );

ALTER TABLE hi1_requests
    ADD CONSTRAINT fk_hi1_requests_co001 FOREIGN KEY ( co001_process_id )
        REFERENCES co001_process_state ( co001_id );

ALTER TABLE hi1_requests_original_bck
    ADD CONSTRAINT fk_hi1_requests_ori_bck_co001 FOREIGN KEY ( co001_process_id )
        REFERENCES co001_process_state ( co001_id );

ALTER TABLE csp_implements_csp_cases
    ADD CONSTRAINT fk_module_id_csp_imp FOREIGN KEY ( module_id )
        REFERENCES audit_modules ( module_id );

ALTER TABLE sent_requests
    ADD CONSTRAINT fk_rdhi_state_id FOREIGN KEY ( rdhi_state )
        REFERENCES hi_states ( hi_state_id );

ALTER TABLE sent_requests
    ADD CONSTRAINT fk_sent_requests_co001 FOREIGN KEY ( co001_process_id )
        REFERENCES co001_process_state ( co001_id );

ALTER TABLE hi1_integration_messages
    ADD CONSTRAINT request_integration_pk_id FOREIGN KEY ( request_integration_id )
        REFERENCES hi1_requests ( hi1_request_pk_id );

ALTER TABLE ad_user_hierarchy_rels
    ADD FOREIGN KEY ( user_id )
        REFERENCES ad_users ( ad_user_pk_id );

ALTER TABLE ad_user_hierarchy_rels
    ADD FOREIGN KEY ( h_node_id )
        REFERENCES ad_hierarchy_nodes ( ad_h_node_pk_id );

CREATE OR REPLACE VIEW DUPLICATED_REQ_DATA_VIEW ( REQUEST_NUMBER, WARRANT_ID, COURT_ID, PROCEDURE_TYPE_ID, PROCEDURE_NUMBER, CSP_ID, STATUS, STATUS_SHOW, CREATION_DATE, CATALOGUE_REQUEST_ID, DELETED, REQUEST_PK_ID, WARRANT_NUMBER, WARRANT_DOCUMENT_DATE, USER_NAME, REQ_START_DATE, REQ_END_DATE, FLOW_STATE, FLOW_STATE_SHOW, CR_DESCRIPTION, INPUT_FIELD_TYPE, CSP_DESC, INPUT_FIELD_SHOW, COURT, PROVINCE, TOWN, DATO_APORTADO ) AS
SELECT dataHeader.REQUEST_NUMBER as REQUEST_NUMBER,
    dataHeader.WARRANT_ID,
    warrant.COURT_ID as COURT_ID,
    warrant.PROCEDURE_TYPE_ID as PROCEDURE_TYPE_ID,
    warrant.PROCEDURE_NUMBER,
    warrant.CSP_ID,
    sentReq.RDHI_STATE as STATUS,
    HI_STATES.HI_STATE_SHOW as STATUS_SHOW,
    --sentReq.INPUT_FIELD_ID,
    sentReq.CREATION_DATE,
    sentReq.CR_ID as CATALOGUE_REQUEST_ID,
    sentReq.IS_DELETED as DELETED,
    sentReq.SENT_REQUEST_PK_ID as REQUEST_PK_ID,
    --datos del mandamiento
    warrant.WARRANT_ID_XML as WARRANT_NUMBER,
    warrant.WARRANT_DOCUMENT_DATE,
    --Datos de la peticion
    sentReq.USER_NAME,
    sentReq.START_DATE as REQ_START_DATE,
    sentReq.END_DATE as REQ_END_DATE,
    sentReq.FLOW_STATE_ID as FLOW_STATE,
    FLOW_STATES.FLOW_STATE_SHOW as FLOW_STATE_SHOW,
    --Datos de la peticion del catalogo
    CATALOGUE_REQUESTS.CATALOGUE_REQUEST_SHOW as CR_DESCRIPTION,
    CATALOGUE_REQUESTS.IN_FIELD_TYPE_ID as INPUT_FIELD_TYPE,
    --Datos del csp
    CSPS.CSP_SHOW as CSP_DESC,
    INPUT_FIELD_TYPES.IN_FIELD_TYPE_SHOW as INPUT_FIELD_SHOW,
    --Juzgado
    COURTS.COURT_SHOW as COURT,
    --Provincia
    PROVINCES.PROVINCE_NAME as PROVINCE,
    --Ciudad
    TOWNS.TOWN_NAME as TOWN,
    (CASE
    --SI ES UN INPUT FIELD GENERICO Y ES DISTINTO DE 99
    WHEN sentReq.INPUT_FIELD_ID = INPUT_FIELDS.INPUT_FIELD_ID THEN INPUT_FIELDS.INPUT_FIELD_VALUE
    --SI EL INPUT ES DE TELEFONO
    WHEN sentReq.INPUT_FIELD_ID = INPUT_FIELD_TELEPHONY.INPUT_FIELD_TELEPHONY_ID THEN INPUT_FIELD_TELEPHONY.INPUT_FIELD_NUMBER
    --SI EL INPUT ES DE IP+PUERTO
    WHEN INPUT_FIELD_IP_PORT.IP_V4_BINARY_ADD IS NOT NULL THEN INPUT_FIELD_IP_PORT.IP_V4_BINARY_ADD || ':' || INPUT_FIELD_IP_PORT.PORT_NUMBER
    WHEN INPUT_FIELD_IP_PORT.IP_V4_BINARY_ADD IS NOT NULL THEN INPUT_FIELD_IP_PORT.IP_V6_BINARY_ADD  || ':' || INPUT_FIELD_IP_PORT.PORT_NUMBER
    WHEN INPUT_FIELD_IP_PORT.IP_TEXT_ADD IS NOT NULL THEN INPUT_FIELD_IP_PORT.IP_TEXT_ADD   || ':' || INPUT_FIELD_IP_PORT.PORT_NUMBER
    --SI EL INPUT FIELD ES DE NOMBRES
    WHEN sentReq.INPUT_FIELD_ID = INPUT_FIELD_NAMES.INPUT_FIELD_NAME_ID THEN INPUT_FIELD_NAMES.FIRSTNAME  || ' '|| INPUT_FIELD_NAMES.SURNAME
    --SI EL INPUT FIELD ES DE DIRECCION
    WHEN sentReq.INPUT_FIELD_ID = inputAddress.INPUT_FIELD_ADD_INF_ID THEN inputAddress.STREET_NAME  || ', '  || townAddress.TOWN_NAME
    --SI EL INPUT FIELD ES DE COORDENADAS
    WHEN sentReq.INPUT_FIELD_ID = INPUT_FIELD_COORDINATES.INPUT_FIELD_COORD_ID THEN INPUT_FIELD_COORDINATES.LONGITUDE || '-' || INPUT_FIELD_COORDINATES.LATITUDE || '/' || INPUT_FIELD_COORDINATES.MAP_DATUM || '/' || INPUT_FIELD_COORDINATES.AZIMUTH
    --SI EL INPUT ES DE NUM_SERIE 
    WHEN sentReq.INPUT_FIELD_ID = INPUT_FIELD_NUM_SERIE.INPUT_FIELD_NUM_SERIE_ID THEN INPUT_FIELD_NUM_SERIE.DEVICE_ID_TYPE || ':' || INPUT_FIELD_NUM_SERIE.TELEPHONY_DEVICE_ID
    --SI EL INPUT FIELD ES DE PAGOS
    WHEN sentReq.INPUT_FIELD_ID = INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_ID THEN INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_METHOD_NUM  || '-'|| INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_AMOUNT || '-' || INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_DATE
    --SI EL INPUT FIELD ES DE IDENTIFICACIONES
    WHEN sentReq.INPUT_FIELD_ID = INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_ID  THEN (INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_TYPE || '-'|| INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_DOCUMENT)
    END 
    ) as DATO_APORTADO
  FROM SENT_REQUESTS sentReq
  LEFT OUTER JOIN DATA_HEADERS dataHeader
  ON sentReq.DATA_HEADER_ID = dataHeader.DATA_HEADER_ID
  LEFT OUTER JOIN CSPS
  ON dataHeader.CSP_ID = CSPS.CSP_ID
  LEFT OUTER JOIN WARRANTS warrant
  ON dataHeader.WARRANT_ID = warrant.WARRANT_PK_ID
  LEFT OUTER JOIN COURTS 
  ON warrant.COURT_ID = COURTS.COURT_ID
  LEFT OUTER JOIN PROVINCES 
  ON COURTS.PROVINCE_ID = PROVINCES.PROVINCE_ID
  LEFT OUTER JOIN TOWNS 
  ON COURTS.TOWN_ID = TOWNS.TOWN_ID
  LEFT OUTER JOIN INPUT_FIELDS
  ON sentReq.INPUT_FIELD_ID = INPUT_FIELDS.INPUT_FIELD_ID
  LEFT OUTER JOIN INPUT_FIELD_ADDR_INF inputAddress
  ON sentReq.INPUT_FIELD_ID = inputAddress.INPUT_FIELD_ADD_INF_ID
  LEFT OUTER JOIN TOWNS townAddress
  ON inputAddress.TOWN_CODE = townAddress.TOWN_CODE_XML
  LEFT OUTER JOIN INPUT_FIELD_COORDINATES
  ON sentReq.INPUT_FIELD_ID = INPUT_FIELD_COORDINATES.INPUT_FIELD_COORD_ID
  LEFT OUTER JOIN INPUT_FIELD_NUM_SERIE
  ON sentReq.INPUT_FIELD_ID = INPUT_FIELD_NUM_SERIE.INPUT_FIELD_NUM_SERIE_ID
  LEFT OUTER JOIN INPUT_FIELD_IP_PORT
  ON sentReq.INPUT_FIELD_ID = INPUT_FIELD_IP_PORT.INPUT_FIELD_IP_PORT_ID
  LEFT OUTER JOIN INPUT_FIELD_NAMES
  ON sentReq.INPUT_FIELD_ID = INPUT_FIELD_NAMES.INPUT_FIELD_NAME_ID
  LEFT OUTER JOIN INPUT_FIELD_AUTH_INF
  ON sentReq.INPUT_FIELD_ID = INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_ID
  LEFT OUTER JOIN INPUT_FIELD_PAYMENTS
  ON sentReq.INPUT_FIELD_ID = INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_ID
  LEFT OUTER JOIN INPUT_FIELD_TELEPHONY
  ON sentReq.INPUT_FIELD_ID = INPUT_FIELD_TELEPHONY.INPUT_FIELD_TELEPHONY_ID
  LEFT OUTER JOIN CATALOGUE_REQUESTS
  ON sentReq.CR_ID = CATALOGUE_REQUESTS.CR_ID
  INNER JOIN INPUT_FIELD_TYPES 
  ON CATALOGUE_REQUESTS.IN_FIELD_TYPE_ID = INPUT_FIELD_TYPES.IN_FIELD_TYPE_ID
  LEFT OUTER JOIN PRIORITIES
  ON sentReq.PRIORITY_ID = PRIORITIES.PRIORITY_ID
  LEFT OUTER JOIN FLOW_STATES
  ON sentReq.FLOW_STATE_ID = FLOW_STATES.FLOW_STATE_ID
  LEFT OUTER JOIN HI_STATES
  ON sentReq.RDHI_STATE = HI_STATES.HI_STATE_ID 
;

CREATE OR REPLACE VIEW HI1_DUPLICATED_DATA_VIEW ( HI1_REQUEST_PK_ID, USER_NAME, LIID, NETWORK_ID, INPUT_FIELD_ID, WARRANT_ID, REJECTION_CAUSE, HI_STATE_ID, HI_STATE_SHOW, CREATION_DATE, START_DATE, END_DATE, START_HOUR, END_HOUR, CR_ID, COD_GRUPO, READABLE_COD_GRUPO, COMMENTS_TO_ADMIN, INTERCEPTION_MODE_ID, DELIVERY_AUDIO_TYPE_ID, CSP_MESSAGE, PRIORITY_ID, HI1_PRIORITY_DESC, HI1_FILE_TYPE_ID, HI1_FILE_TYPE_DESC, CR_SHOW, INPUT_FIELD_TYPE_ID, INPUT_FIELD_TYPE_VALUE, HI1_REQUEST_TYPE_NAME, HI1_REQUEST_TYPE_ID, CSP_STATUS_ID, WMS_STATUS_ID, MC_STATUS_ID, IS_DELETED, LEA_ALIAS, MC_STATUS_SHOW, CSP_STATUS_SHOW, WMS_STATUS_SHOW, IN_FIELD_VALUE, IN_FIELD_TELEPHONY_VALUE, INTERCEPTION_CRITERIA_ID, INT_CRIT_TELEPHONY_ID, API_STATUS_ID, INPUT_FIELD_VALUE ) AS
SELECT hi1_requests.HI1_REQUEST_PK_ID,
    hi1_requests.USER_NAME,
    hi1_requests.LIID,
    hi1_requests.NETWORK_ID,
    hi1_requests.INPUT_FIELD_ID,
    hi1_requests.WARRANT_ID,
    hi1_requests.REJECTION_CAUSE,
    hi1_requests.HI_STATE_ID,
    HI_STATES.HI_STATE_SHOW,
    hi1_requests.CREATION_DATE,
    hi1_requests.START_DATE,
    hi1_requests.END_DATE,
    hi1_requests.START_DATE AS START_HOUR,
    hi1_requests.END_DATE   AS END_HOUR,
    hi1_requests.CR_ID,
    hi1_requests.COD_GRUPO,
    REGEXP_SUBSTR(hi1_requests.COD_GRUPO,'OU=(.*?),',1,1, 'i', 1) AS READABLE_COD_GRUPO,
    hi1_requests.COMMENTS_TO_ADMIN,
    hi1_requests.INTERCEPTION_MODE_ID,
    hi1_requests.DELIVERY_AUDIO_TYPE_ID,
    hi1_requests.CSP_MESSAGE,
    hi1_requests.PRIORITY_ID,
    HI1_PRIORITIES.HI1_PRIORITY_DESC,
    hi1_requests.HI1_FILE_TYPE_ID,
    HI1_FILE_TYPES.HI1_FILE_TYPE_DESC,
    HI1_CATALOGUE_REQUESTS.CR_SHOW,
    HI1_CATALOGUE_REQUESTS.INPUT_FIELD_TYPE_ID,
    HI1_INTERCEPTION_CRITERIA.INPUT_FIELD_TYPE_VALUE,
    HI1_REQUEST_TYPE.HI1_REQUEST_TYPE_NAME,
    HI1_INTERCEPTION_CRITERIA.HI1_REQUEST_TYPE_ID,
    hi1_requests.CSP_STATUS_ID,
    hi1_requests.WMS_STATUS_ID,
    hi1_requests.MC_STATUS_ID,
    hi1_requests.IS_DELETED,
    LEAS.LEA_ALIAS,
    MC_STATUS.MC_STATUS_SHOW,
    CSP_STATUS.CSP_STATUS_SHOW,
    WMS_STATUS.WMS_STATUS_SHOW,
    HI1_INPUT_FIELD_VALUES.INPUT_FIELD_VALUE              AS IN_FIELD_VALUE,
    HI1_INPUT_FIELD_TELEPHONY.INPUT_FIELD_TELEPHONY_VALUE AS IN_FIELD_TELEPHONY_VALUE,
    HI1_INTERCEPTION_CRITERIA.INTERCEPTION_CRITERIA_ID,
    HI1_INPUT_FIELD_TELEPHONY.INTERCEPTION_CRITERIA_ID AS INT_CRIT_TELEPHONY_ID ,
    (
    CASE
      WHEN (hi1_requests.MC_STATUS_ID  = 2
      AND hi1_requests.WMS_STATUS_ID   = 2)
      AND (hi1_requests.CSP_STATUS_ID IN(2,6))
      THEN 1
      WHEN (hi1_requests.MC_STATUS_ID IN (0,1))
      AND (hi1_requests.WMS_STATUS_ID IN (0,1))
      AND (hi1_requests.CSP_STATUS_ID IN (0,3,6))
      THEN 3
      ELSE 2
    END) AS API_STATUS_ID ,
    (
    CASE
      WHEN HI1_INPUT_FIELD_TELEPHONY.INTERCEPTION_CRITERIA_ID IN (1,8)
      THEN HI1_INPUT_FIELD_TELEPHONY.INPUT_FIELD_TELEPHONY_VALUE
      WHEN HI1_INPUT_FIELD_VALUES.INTERCEPTION_CRITERIA_ID != 0
      THEN HI1_INPUT_FIELD_VALUES.INPUT_FIELD_VALUE
    END ) AS INPUT_FIELD_VALUE
  FROM HI1_REQUESTS hi1_requests
  LEFT OUTER JOIN WARRANTS warrants
  ON hi1_requests.WARRANT_ID = WARRANTS.WARRANT_PK_ID
  LEFT OUTER JOIN HI1_PRIORITIES
  ON hi1_requests.PRIORITY_ID = HI1_PRIORITIES.HI1_PRIORITY_ID
  LEFT OUTER JOIN CSPS csp
  ON hi1_requests.CSP_ID = csp.CSP_ID
  LEFT OUTER JOIN HI1_FILE_TYPES
  ON hi1_requests.HI1_FILE_TYPE_ID = HI1_FILE_TYPES.HI1_FILE_TYPE_ID
  LEFT OUTER JOIN HI_STATES
  ON hi1_requests.HI_STATE_ID = HI_STATES.HI_STATE_ID
  LEFT OUTER JOIN HI1_INPUT_FIELD_VALUES
  ON hi1_requests.INPUT_FIELD_ID = HI1_INPUT_FIELD_VALUES.INPUT_FIELD_ID
  LEFT OUTER JOIN HI1_INPUT_FIELD_TELEPHONY
  ON hi1_requests.INPUT_FIELD_ID = HI1_INPUT_FIELD_TELEPHONY.HI1_INPUT_FIELD_TELEPHONY_ID
  LEFT OUTER JOIN HI1_CATALOGUE_REQUESTS
  ON hi1_requests.CR_ID = HI1_CATALOGUE_REQUESTS.HI1_CATALOGUE_REQUEST_ID
  LEFT OUTER JOIN HI1_INTERCEPTION_CRITERIA
  ON HI1_CATALOGUE_REQUESTS.INTERCEPTION_CRITERIA_ID = HI1_INTERCEPTION_CRITERIA.INTERCEPTION_CRITERIA_ID
  LEFT OUTER JOIN HI1_REQUEST_TYPE
  ON HI1_CATALOGUE_REQUESTS.INPUT_FIELD_TYPE_ID = HI1_REQUEST_TYPE.HI1_REQUEST_TYPE_ID
  LEFT OUTER JOIN LEAS
  ON hi1_requests.LEA_ID = LEAS.LEA_ID
  LEFT OUTER JOIN MC_STATUS
  ON hi1_requests.MC_STATUS_ID = MC_STATUS.MC_STATUS_ID
  LEFT OUTER JOIN CSP_STATUS
  ON hi1_requests.CSP_STATUS_ID = CSP_STATUS.CSP_STATUS_ID
  LEFT OUTER JOIN WMS_STATUS
  ON hi1_requests.WMS_STATUS_ID = WMS_STATUS.WMS_STATUS_ID 
;

CREATE OR REPLACE VIEW HI1_REQUEST_GRID_VIEW ( HI1_REQUEST_PK_ID, USER_NAME, LIID, NETWORK_ID, INPUT_FIELD_ID, WARRANT_ID, REJECTION_CAUSE, HI_STATE_ID, HI_STATE_SHOW, CREATION_DATE, START_DATE, END_DATE, START_HOUR, END_HOUR, CR_ID, COD_GRUPO, READABLE_COD_GRUPO, COMMENTS_TO_ADMIN, INTERCEPTION_MODE_ID, DELIVERY_AUDIO_TYPE_ID, CSP_MESSAGE, AD_H_NODE_ID, HI1_ROOT_ID, WARRANT_PK_ID, WARRANT_CREATION_DATE, ORIGINAL_WARRANT_DATE, WARRANT_ATTACHMENT_ID, NUM_REF_INTERNA, PROCEDURE_NUMBER, WARRANT_DOCUMENT_DATE, WARRANT_ID_XML, WARRANT_ROOT_ID, CSP_ID, CSP_ALIAS, CSP_SHOW, CSP_STANDARD, HI1_PRIORITY_ID, HI1_PRIORITY_DESC, HI1_FILE_TYPE_ID, HI1_FILE_TYPE_DESC, CR_SHOW, INPUT_FIELD_TYPE_ID, INPUT_FIELD_TYPE_VALUE, HI1_REQUEST_TYPE_NAME, HI1_REQUEST_TYPE_ID, CSP_STATUS_ID, WMS_STATUS_ID, MC_STATUS_ID, IS_DELETED, LEA_ALIAS, MC_STATUS_SHOW, CSP_STATUS_SHOW, WMS_STATUS_SHOW, INT_MC_MESSAGE, INT_CSP_MESSAGE, INT_WMS_MESSAGE, IN_FIELD_VALUE, IN_FIELD_TELEPHONY_VALUE, INT_CRIT_ID, INT_CRIT_TELEPHONY_ID, INCIDENCE_COUNT, API_STATUS_ID, INPUT_FIELD_VALUE, INTERCEPTION_CRITERIA_ID ) AS
SELECT
--Datos de las peticiones de Hi1
HI1_REQUESTS.HI1_REQUEST_PK_ID, 
HI1_REQUESTS.USER_NAME, 
HI1_REQUESTS.LIID, 
HI1_REQUESTS.NETWORK_ID, 
HI1_REQUESTS.INPUT_FIELD_ID,
HI1_REQUESTS.WARRANT_ID, 
HI1_REQUESTS.REJECTION_CAUSE, 
HI1_REQUESTS.HI_STATE_ID, 
HI_STATES.HI_STATE_SHOW, 
HI1_REQUESTS.CREATION_DATE,
HI1_REQUESTS.START_DATE, 
HI1_REQUESTS.END_DATE, 
--RECUPERAMOS LAS HORAS DE LA FECHA INICIAL Y FINAL QUE PARSEAREMOS EN FRONT END
HI1_REQUESTS.START_DATE as START_HOUR,
HI1_REQUESTS.END_DATE as END_HOUR,
HI1_REQUESTS.CR_ID, 
HI1_REQUESTS.COD_GRUPO,
--REGEXP_SUBSTR(HI1_REQUESTS.COD_GRUPO,'OU=(.*?),',1,1, 'i', 1) as READABLE_COD_GRUPO,
AD_HIERARCHY_NODES.COD_H_NODE_STR AS READABLE_COD_GRUPO,
HI1_REQUESTS.COMMENTS_TO_ADMIN,
HI1_REQUESTS.INTERCEPTION_MODE_ID, 
HI1_REQUESTS.DELIVERY_AUDIO_TYPE_ID, 
HI1_REQUESTS.CSP_MESSAGE,
HI1_REQUESTS.AD_H_NODE_ID,
HI1_REQUESTS.HI1_ROOT_ID,
--Datos del mandamiento
WARRANTS.WARRANT_PK_ID,
WARRANTS.WARRANT_CREATION_DATE, 
WARRANTS.ORIGINAL_WARRANT_DATE, 
WARRANTS.WARRANT_ATTACHMENT_ID, 
WARRANTS.NUM_REF_INTERNA, 
WARRANTS.PROCEDURE_NUMBER, 
WARRANTS.WARRANT_DOCUMENT_DATE, 
WARRANTS.WARRANT_ID_XML,
WARRANTS.WARRANT_ROOT_ID,
--Datos de la operadora
CSPS.CSP_ID, 
CSPS.CSP_ALIAS, 
CSPS.CSP_SHOW,
CSPS.CSP_STANDARD,
--HI1_PRIORITIES.HI1_PRIORITY_ID, 
HI1_REQUESTS.PRIORITY_ID as HI1_PRIORITY_ID,
HI1_PRIORITIES.HI1_PRIORITY_DESC, 
HI1_REQUESTS.HI1_FILE_TYPE_ID, 
HI1_FILE_TYPES.HI1_FILE_TYPE_DESC, 
HI1_CATALOGUE_REQUESTS.CR_SHOW, 
HI1_CATALOGUE_REQUESTS.INPUT_FIELD_TYPE_ID, 
HI1_INTERCEPTION_CRITERIA.INPUT_FIELD_TYPE_VALUE, 
HI1_REQUEST_TYPE.HI1_REQUEST_TYPE_NAME, 
HI1_INTERCEPTION_CRITERIA.HI1_REQUEST_TYPE_ID, 
HI1_REQUESTS.CSP_STATUS_ID, 
HI1_REQUESTS.WMS_STATUS_ID, 
HI1_REQUESTS.MC_STATUS_ID,
HI1_REQUESTS.IS_DELETED,
LEAS.LEA_ALIAS, 
MC_STATUS.MC_STATUS_SHOW, 
CSP_STATUS.CSP_STATUS_SHOW, 
WMS_STATUS.WMS_STATUS_SHOW,
--Motivo del rechazo de la peticion
HI1_INTEGRATION_MESSAGES.MC_MESSAGE AS INT_MC_MESSAGE,
HI1_INTEGRATION_MESSAGES.CSP_MESSAGE AS INT_CSP_MESSAGE,
HI1_INTEGRATION_MESSAGES.WMS_MESSAGE AS INT_WMS_MESSAGE,
--Datos del inputField
HI1_INPUT_FIELD_VALUES.INPUT_FIELD_VALUE AS IN_FIELD_VALUE, 
HI1_INPUT_FIELD_TELEPHONY.INPUT_FIELD_TELEPHONY_VALUE AS IN_FIELD_TELEPHONY_VALUE, 
HI1_INPUT_FIELD_VALUES.INTERCEPTION_CRITERIA_ID AS INT_CRIT_ID, 
HI1_INPUT_FIELD_TELEPHONY.INTERCEPTION_CRITERIA_ID AS INT_CRIT_TELEPHONY_ID,
(SELECT COUNT(*) FROM INC_FIELD_DATA_HI1 WHERE HI1_REQUEST_ID = HI1_REQUESTS.HI1_REQUEST_PK_ID) AS INCIDENCE_COUNT

-- CALCULAMOS Y SETEAMOS LOS VALORES CORRESPONDIENTES A LOS DIFERENTES ESTADOS DE LA PETICION (API STATUS VERDE, NARANJA, ROJO)
,(
 CASE 
 WHEN (HI1_REQUESTS.MC_STATUS_ID = 2 AND HI1_REQUESTS.WMS_STATUS_ID = 2) AND (HI1_REQUESTS.CSP_STATUS_ID IN(2,6)) THEN 1 --API_STATUS GREEN (bolita de estado del grid)
 WHEN (HI1_REQUESTS.MC_STATUS_ID IN (0,1)) AND (HI1_REQUESTS.WMS_STATUS_ID IN (0,1)) AND (HI1_REQUESTS.CSP_STATUS_ID IN (0,3,6)) THEN 3 --API_STATUS RED (bolita de estado del grid)
 ELSE 2 --API_STATUS ORANGE (bolita de estado del grid)
 END
) as API_STATUS_ID

-- CALCULAMOS DE QUE TABLA TENEMOS QUE OBTENER EL INPUT_FIELD_VALUE
,(
CASE
WHEN HI1_INPUT_FIELD_TELEPHONY.INTERCEPTION_CRITERIA_ID IN (1,8) THEN HI1_INPUT_FIELD_TELEPHONY.INPUT_FIELD_TELEPHONY_VALUE
WHEN HI1_INPUT_FIELD_VALUES.INTERCEPTION_CRITERIA_ID != 0 THEN HI1_INPUT_FIELD_VALUES.INPUT_FIELD_VALUE
END
) AS INPUT_FIELD_VALUE

,(
-- CALCULAMOS EL VALOR DEL INTERCEPTION_CRITERIA_ID
CASE 
WHEN HI1_INPUT_FIELD_TELEPHONY.INTERCEPTION_CRITERIA_ID IN (1,8) THEN HI1_INPUT_FIELD_TELEPHONY.INTERCEPTION_CRITERIA_ID
WHEN HI1_INPUT_FIELD_VALUES.INTERCEPTION_CRITERIA_ID != 0 THEN HI1_INPUT_FIELD_VALUES.INTERCEPTION_CRITERIA_ID
END 
) as INTERCEPTION_CRITERIA_ID

FROM  HI1_REQUESTS
LEFT OUTER JOIN WARRANTS on HI1_REQUESTS.WARRANT_ID = WARRANTS.WARRANT_PK_ID 
LEFT OUTER JOIN HI1_PRIORITIES on HI1_REQUESTS.PRIORITY_ID = HI1_PRIORITIES.HI1_PRIORITY_ID
LEFT OUTER JOIN CSPS on HI1_REQUESTS.CSP_ID = CSPS.CSP_ID 
LEFT OUTER JOIN AD_HIERARCHY_NODES ON HI1_REQUESTS.AD_H_NODE_ID = AD_HIERARCHY_NODES.AD_H_NODE_PK_ID
LEFT OUTER JOIN HI1_FILE_TYPES on HI1_REQUESTS.HI1_FILE_TYPE_ID = HI1_FILE_TYPES.HI1_FILE_TYPE_ID 
LEFT OUTER JOIN HI_STATES on HI1_REQUESTS.HI_STATE_ID = HI_STATES.HI_STATE_ID 
LEFT OUTER JOIN HI1_INPUT_FIELD_VALUES on HI1_REQUESTS.INPUT_FIELD_ID = HI1_INPUT_FIELD_VALUES.INPUT_FIELD_ID 
LEFT OUTER JOIN HI1_INPUT_FIELD_TELEPHONY on HI1_REQUESTS.INPUT_FIELD_ID = HI1_INPUT_FIELD_TELEPHONY.HI1_INPUT_FIELD_TELEPHONY_ID 
LEFT OUTER JOIN HI1_CATALOGUE_REQUESTS on HI1_REQUESTS.CR_ID = HI1_CATALOGUE_REQUESTS.HI1_CATALOGUE_REQUEST_ID 
LEFT OUTER JOIN HI1_INTERCEPTION_CRITERIA on HI1_CATALOGUE_REQUESTS.INTERCEPTION_CRITERIA_ID = HI1_INTERCEPTION_CRITERIA.INTERCEPTION_CRITERIA_ID 
LEFT OUTER JOIN HI1_REQUEST_TYPE on HI1_CATALOGUE_REQUESTS.INPUT_FIELD_TYPE_ID = HI1_REQUEST_TYPE.HI1_REQUEST_TYPE_ID 
LEFT OUTER JOIN LEAS on HI1_REQUESTS.LEA_ID = LEAS.LEA_ID 
LEFT OUTER JOIN MC_STATUS on HI1_REQUESTS.MC_STATUS_ID = MC_STATUS.MC_STATUS_ID 
LEFT OUTER JOIN CSP_STATUS on HI1_REQUESTS.CSP_STATUS_ID = CSP_STATUS.CSP_STATUS_ID 
LEFT OUTER JOIN WMS_STATUS on HI1_REQUESTS.WMS_STATUS_ID = WMS_STATUS.WMS_STATUS_ID 
LEFT OUTER JOIN HI1_INTEGRATION_MESSAGES ON HI1_REQUESTS.HI1_REQUEST_PK_ID = HI1_INTEGRATION_MESSAGES.REQUEST_INTEGRATION_ID 
;

CREATE OR REPLACE VIEW REQUEST_DATA_VIEW ( REQUEST_NUMBER, WARRANT_ID, COURT_ID, PROCEDURE_TYPE_ID, PROCEDURE_NUMBER, CSP_ID, STATUS, REQUEST_PK_ID, CREATION_DATE, CATALOGUE_REQUEST_ID, DELETED, INPUT_FIELD_TYPE, DATO_APORTADO ) AS
SELECT dataHeader.REQUEST_NUMBER as REQUEST_NUMBER,
    dataHeader.WARRANT_ID,
    warrant.COURT_ID as COURT_ID,
    warrant.PROCEDURE_TYPE_ID as PROCEDURE_TYPE_ID,
    warrant.PROCEDURE_NUMBER,
    warrant.CSP_ID,
    sentReq.RDHI_STATE as STATUS,
    sentReq.SENT_REQUEST_PK_ID as REQUEST_PK_ID,
    --sentReq.INPUT_FIELD_ID,
    sentReq.CREATION_DATE,
    sentReq.CR_ID as CATALOGUE_REQUEST_ID,
    sentReq.IS_DELETED as DELETED,
    CATALOGUE_REQUESTS.IN_FIELD_TYPE_ID as INPUT_FIELD_TYPE,
    (CASE
    --SI ES UN INPUT FIELD GENERICO Y ES DISTINTO DE 99
    WHEN sentReq.INPUT_FIELD_ID = INPUT_FIELDS.INPUT_FIELD_ID THEN INPUT_FIELDS.INPUT_FIELD_VALUE
    --SI EL INPUT ES DE TELEFONO
    WHEN sentReq.INPUT_FIELD_ID = INPUT_FIELD_TELEPHONY.INPUT_FIELD_TELEPHONY_ID THEN INPUT_FIELD_TELEPHONY.INPUT_FIELD_NUMBER
    --SI EL INPUT ES DE IP+PUERTO
    WHEN INPUT_FIELD_IP_PORT.IP_V4_BINARY_ADD IS NOT NULL THEN INPUT_FIELD_IP_PORT.IP_V4_BINARY_ADD || ':' || INPUT_FIELD_IP_PORT.PORT_NUMBER
    WHEN INPUT_FIELD_IP_PORT.IP_V4_BINARY_ADD IS NOT NULL THEN INPUT_FIELD_IP_PORT.IP_V6_BINARY_ADD  || ':' || INPUT_FIELD_IP_PORT.PORT_NUMBER
    WHEN INPUT_FIELD_IP_PORT.IP_TEXT_ADD IS NOT NULL THEN INPUT_FIELD_IP_PORT.IP_TEXT_ADD   || ':' || INPUT_FIELD_IP_PORT.PORT_NUMBER
    --SI EL INPUT FIELD ES DE NOMBRES
    WHEN sentReq.INPUT_FIELD_ID = INPUT_FIELD_NAMES.INPUT_FIELD_NAME_ID THEN INPUT_FIELD_NAMES.FIRSTNAME  || ' '|| INPUT_FIELD_NAMES.SURNAME
    --SI EL INPUT FIELD ES DE DIRECCION
    WHEN sentReq.INPUT_FIELD_ID = inputAddress.INPUT_FIELD_ADD_INF_ID THEN inputAddress.STREET_NAME  || ', '  || townAddress.TOWN_NAME
    --SI EL INPUT FIELD ES DE COORDENADAS
    WHEN sentReq.INPUT_FIELD_ID = INPUT_FIELD_COORDINATES.INPUT_FIELD_COORD_ID THEN INPUT_FIELD_COORDINATES.LONGITUDE || '-' || INPUT_FIELD_COORDINATES.LATITUDE || '/' || INPUT_FIELD_COORDINATES.MAP_DATUM || '/' || INPUT_FIELD_COORDINATES.AZIMUTH
    --SI EL INPUT ES DE NUM_SERIE 
    WHEN sentReq.INPUT_FIELD_ID = INPUT_FIELD_NUM_SERIE.INPUT_FIELD_NUM_SERIE_ID THEN INPUT_FIELD_NUM_SERIE.DEVICE_ID_TYPE || ':' || INPUT_FIELD_NUM_SERIE.TELEPHONY_DEVICE_ID
    --SI EL INPUT FIELD ES DE PAGOS
    WHEN sentReq.INPUT_FIELD_ID = INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_ID THEN INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_METHOD_NUM  || '-'|| INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_AMOUNT || '-' || INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_DATE
    --SI EL INPUT FIELD ES DE IDENTIFICACIONES
    WHEN sentReq.INPUT_FIELD_ID = INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_ID  THEN (INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_TYPE || '-'|| INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_DOCUMENT)
    END 
    ) as DATO_APORTADO
  FROM SENT_REQUESTS sentReq
  LEFT OUTER JOIN DATA_HEADERS dataHeader
  ON sentReq.DATA_HEADER_ID = dataHeader.DATA_HEADER_ID
  LEFT OUTER JOIN CSPS
  ON dataHeader.CSP_ID = CSPS.CSP_ID
  LEFT OUTER JOIN WARRANTS warrant
  ON dataHeader.WARRANT_ID = warrant.WARRANT_PK_ID
  LEFT OUTER JOIN COURTS 
  ON warrant.COURT_ID = COURTS.COURT_ID
  /* LEFT OUTER JOIN PROVINCES 
  ON COURTS.PROVINCE_ID = PROVINCES.PROVINCE_ID
  LEFT OUTER JOIN TOWNS 
  ON COURTS.TOWN_ID = TOWNS.TOWN_ID */
  LEFT OUTER JOIN INPUT_FIELDS
  ON sentReq.INPUT_FIELD_ID = INPUT_FIELDS.INPUT_FIELD_ID
  LEFT OUTER JOIN INPUT_FIELD_ADDR_INF inputAddress
  ON sentReq.INPUT_FIELD_ID = inputAddress.INPUT_FIELD_ADD_INF_ID
  LEFT OUTER JOIN TOWNS townAddress
  ON inputAddress.TOWN_CODE = townAddress.TOWN_CODE_XML
  LEFT OUTER JOIN INPUT_FIELD_COORDINATES
  ON sentReq.INPUT_FIELD_ID = INPUT_FIELD_COORDINATES.INPUT_FIELD_COORD_ID
  LEFT OUTER JOIN INPUT_FIELD_NUM_SERIE
  ON sentReq.INPUT_FIELD_ID = INPUT_FIELD_NUM_SERIE.INPUT_FIELD_NUM_SERIE_ID
  LEFT OUTER JOIN INPUT_FIELD_IP_PORT
  ON sentReq.INPUT_FIELD_ID = INPUT_FIELD_IP_PORT.INPUT_FIELD_IP_PORT_ID
  LEFT OUTER JOIN INPUT_FIELD_NAMES
  ON sentReq.INPUT_FIELD_ID = INPUT_FIELD_NAMES.INPUT_FIELD_NAME_ID
  LEFT OUTER JOIN INPUT_FIELD_AUTH_INF
  ON sentReq.INPUT_FIELD_ID = INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_ID
  LEFT OUTER JOIN INPUT_FIELD_PAYMENTS
  ON sentReq.INPUT_FIELD_ID = INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_ID
  LEFT OUTER JOIN INPUT_FIELD_TELEPHONY
  ON sentReq.INPUT_FIELD_ID = INPUT_FIELD_TELEPHONY.INPUT_FIELD_TELEPHONY_ID
  LEFT OUTER JOIN CATALOGUE_REQUESTS
  ON sentReq.CR_ID = CATALOGUE_REQUESTS.CR_ID
  INNER JOIN INPUT_FIELD_TYPES 
  ON CATALOGUE_REQUESTS.IN_FIELD_TYPE_ID = INPUT_FIELD_TYPES.IN_FIELD_TYPE_ID 
;

CREATE OR REPLACE VIEW SENT_REQUEST_GRID_VIEW ( SENT_REQUEST_PK_ID, SENT_REQUEST_ID, CR_ID, INPUT_FIELD_ID, START_DATE, END_DATE, USER_NAME, CREATION_DATE, MODIFICATION_DATE, RDHI_STATE, FLOW_STATE_ID, DATA_HEADER_ID, PRIORITY_ID, ADDITIONAL_ATTACHMENT_ID, BEFORE_REQUEST_ID, DELIVERY_POINT_HIA, DELIVERY_POINT_HIB, RD_HEADER_ID, COMMENTS, REQUEST_NUMBER, COD_GRUPO, DILIG_PREV_ID, REJECTION_CAUSE, EDITING_USER_NAME, WARRANT_ATTACHMENT_ID, COMMENTS_TO_ADMIN, FILEPATH, FILENAME, IS_DELETED, AD_H_NODE_ID, CO001_PROCESS_ID, START_HOUR, END_HOUR, REQUEST_STATUS_ID, REQUEST_STATUS_NAME, REQUEST_STATUS_SHOW, WARRANT_PK_ID, WARRANT_ID_XML, PROCEDURE_NUMBER, NUM_REF_INTERNA, WARRANT_CREATION_DATE, ORIGINAL_WARRANT_DATE, WARRANT_DOCUMENT_DATE, WARRANT_ROOT_ID, REQ_RSP_DATA_TYPE_ID, CR_PREALTA, CATALOGUE_REQUEST_SHOW, IN_FIELD_TYPE_ID, HI_STATE_SHOW, FLOW_STATE_SHOW, PRIORITY_DESC, CSP_ALIAS, CSP_SHOW, CSP_ID, CSP_STANDARD, CSP_HOST_ALIAS, IN_FIELD_TYPE_VALUE, IN_FIELD_TYPE_SHOW, READABLE_COD_GRUPO, INCIDENCE_COUNT, INPUT_FIELD_VALUE, QTIP ) AS
SELECT
sentReq."SENT_REQUEST_PK_ID",sentReq."SENT_REQUEST_ID",sentReq."CR_ID",sentReq."INPUT_FIELD_ID",sentReq."START_DATE",sentReq."END_DATE",sentReq."USER_NAME",sentReq."CREATION_DATE",sentReq."MODIFICATION_DATE",sentReq."RDHI_STATE",sentReq."FLOW_STATE_ID",sentReq."DATA_HEADER_ID",sentReq."PRIORITY_ID",sentReq."ADDITIONAL_ATTACHMENT_ID",sentReq."BEFORE_REQUEST_ID",sentReq."DELIVERY_POINT_HIA",sentReq."DELIVERY_POINT_HIB",sentReq."RD_HEADER_ID",sentReq."COMMENTS",sentReq."REQUEST_NUMBER",sentReq."COD_GRUPO",sentReq."DILIG_PREV_ID",sentReq."REJECTION_CAUSE",sentReq."EDITING_USER_NAME",sentReq."WARRANT_ATTACHMENT_ID",sentReq."COMMENTS_TO_ADMIN",sentReq."FILEPATH",sentReq."FILENAME",sentReq."IS_DELETED",sentReq."AD_H_NODE_ID",sentReq."CO001_PROCESS_ID",
sentReq.START_DATE as START_HOUR,
sentReq.END_DATE as END_HOUR,
REQUEST_STATUS."REQUEST_STATUS_ID",REQUEST_STATUS."REQUEST_STATUS_NAME",REQUEST_STATUS."REQUEST_STATUS_SHOW",
WARRANTS.WARRANT_PK_ID,
WARRANTS.WARRANT_ID_XML,
WARRANTS.PROCEDURE_NUMBER,
WARRANTS.NUM_REF_INTERNA,
WARRANTS.WARRANT_CREATION_DATE,
WARRANTS.ORIGINAL_WARRANT_DATE,
WARRANTS.WARRANT_DOCUMENT_DATE,
WARRANTS.WARRANT_ROOT_ID,
CATALOGUE_REQUESTS.REQ_RSP_DATA_TYPE_ID,
CATALOGUE_REQUESTS.CR_PREALTA, 
CATALOGUE_REQUESTS.CATALOGUE_REQUEST_SHOW,
CATALOGUE_REQUESTS.IN_FIELD_TYPE_ID,
HI_STATES.HI_STATE_SHOW, 
FLOW_STATES.FLOW_STATE_SHOW, 
PRIORITIES.PRIORITY_DESC,
CSPS.CSP_ALIAS, 
CSPS.CSP_SHOW, 
CSPS.CSP_ID, 
CSPS.CSP_STANDARD, 
CSPS.CSP_HOST_ALIAS,
INPUT_FIELD_TYPES.IN_FIELD_TYPE_VALUE, 
INPUT_FIELD_TYPES.IN_FIELD_TYPE_SHOW,
AD_HIERARCHY_NODES.COD_H_NODE_STR AS READABLE_COD_GRUPO,
(SELECT COUNT(*) FROM INC_FIELD_DATA_CD WHERE CD_REQUEST_ID = sentReq.SENT_REQUEST_PK_ID) AS INCIDENCE_COUNT,
   (CASE
    WHEN sentReq.INPUT_FIELD_ID = INPUT_FIELDS.INPUT_FIELD_ID AND INPUT_FIELDS.INPUT_FIELD_TYPE_ID = 99 THEN 'Datos no estructurados'
    WHEN sentReq.INPUT_FIELD_ID = INPUT_FIELDS.INPUT_FIELD_ID THEN INPUT_FIELDS.INPUT_FIELD_VALUE
    WHEN sentReq.INPUT_FIELD_ID = INPUT_FIELD_TELEPHONY.INPUT_FIELD_TELEPHONY_ID THEN INPUT_FIELD_TELEPHONY.INPUT_FIELD_NUMBER
    WHEN INPUT_FIELD_IP_PORT.IP_V4_BINARY_ADD IS NOT NULL THEN INPUT_FIELD_IP_PORT.IP_V4_BINARY_ADD || ':' || INPUT_FIELD_IP_PORT.PORT_NUMBER
    WHEN INPUT_FIELD_IP_PORT.IP_V6_BINARY_ADD IS NOT NULL THEN INPUT_FIELD_IP_PORT.IP_V6_BINARY_ADD  || ':' || INPUT_FIELD_IP_PORT.PORT_NUMBER
    WHEN INPUT_FIELD_IP_PORT.IP_TEXT_ADD IS NOT NULL THEN INPUT_FIELD_IP_PORT.IP_TEXT_ADD   || ':' || INPUT_FIELD_IP_PORT.PORT_NUMBER
    WHEN sentReq.INPUT_FIELD_ID = INPUT_FIELD_NAMES.INPUT_FIELD_NAME_ID THEN INPUT_FIELD_NAMES.FIRSTNAME  || ' '|| INPUT_FIELD_NAMES.SURNAME
    WHEN sentReq.INPUT_FIELD_ID = INPUT_FIELD_ADDR_INF.INPUT_FIELD_ADD_INF_ID THEN INPUT_FIELD_ADDR_INF.STREET_NAME  || ', '  || TOWNS.TOWN_NAME
    WHEN sentReq.INPUT_FIELD_ID = INPUT_FIELD_COORDINATES.INPUT_FIELD_COORD_ID THEN INPUT_FIELD_COORDINATES.LONGITUDE || '-' || INPUT_FIELD_COORDINATES.LATITUDE || '/' || INPUT_FIELD_COORDINATES.MAP_DATUM || '/' || INPUT_FIELD_COORDINATES.AZIMUTH
    WHEN sentReq.INPUT_FIELD_ID = INPUT_FIELD_NUM_SERIE.INPUT_FIELD_NUM_SERIE_ID THEN INPUT_FIELD_NUM_SERIE.DEVICE_ID_TYPE || ':' || INPUT_FIELD_NUM_SERIE.TELEPHONY_DEVICE_ID
    WHEN sentReq.INPUT_FIELD_ID = INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_ID THEN INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_METHOD_NUM  || '-'|| INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_AMOUNT || '-' || INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_DATE
    WHEN sentReq.INPUT_FIELD_ID = INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_ID  THEN (INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_TYPE || '-'|| INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_DOCUMENT)
    END 
    ) as INPUT_FIELD_VALUE
    ,(CASE
    WHEN sentReq.INPUT_FIELD_ID = INPUT_FIELDS.INPUT_FIELD_ID AND INPUT_FIELDS.INPUT_FIELD_TYPE_ID = 17 THEN '<b>IP:</b> ' || INPUT_FIELDS.INPUT_FIELD_VALUE
    WHEN sentReq.INPUT_FIELD_ID = INPUT_FIELDS.INPUT_FIELD_ID AND INPUT_FIELDS.INPUT_FIELD_TYPE_ID = 99 THEN 'Datos no estructurados'
    WHEN sentReq.INPUT_FIELD_ID = INPUT_FIELDS.INPUT_FIELD_ID THEN INPUT_FIELDS.INPUT_FIELD_VALUE
    WHEN sentReq.INPUT_FIELD_ID = INPUT_FIELD_TELEPHONY.INPUT_FIELD_TELEPHONY_ID THEN '<b>Numero:</b> ' || INPUT_FIELD_TELEPHONY.INPUT_FIELD_NUMBER
    WHEN INPUT_FIELD_IP_PORT.IP_V4_BINARY_ADD IS NOT NULL THEN  '<b>IP V4: </b> ' || INPUT_FIELD_IP_PORT.IP_V4_BINARY_ADD || ':' || INPUT_FIELD_IP_PORT.PORT_NUMBER
    WHEN INPUT_FIELD_IP_PORT.IP_V6_BINARY_ADD IS NOT NULL THEN '<b>IP V6:</b> ' || INPUT_FIELD_IP_PORT.IP_V6_BINARY_ADD  || ':' || INPUT_FIELD_IP_PORT.PORT_NUMBER
    WHEN INPUT_FIELD_IP_PORT.IP_TEXT_ADD IS NOT NULL THEN '<b>IP:</b> ' || INPUT_FIELD_IP_PORT.IP_TEXT_ADD   || ':' || INPUT_FIELD_IP_PORT.PORT_NUMBER
    WHEN sentReq.INPUT_FIELD_ID = INPUT_FIELD_NAMES.INPUT_FIELD_NAME_ID THEN '<b>Nombre:</b> '|| INPUT_FIELD_NAMES.FIRSTNAME  || ' '|| INPUT_FIELD_NAMES.SURNAME
    WHEN sentReq.INPUT_FIELD_ID = INPUT_FIELD_ADDR_INF.INPUT_FIELD_ADD_INF_ID THEN '<b>Direccion:</b> ' || INPUT_FIELD_ADDR_INF.STREET_NAME  || ', '  || TOWNS.TOWN_NAME
    WHEN sentReq.INPUT_FIELD_ID = INPUT_FIELD_COORDINATES.INPUT_FIELD_COORD_ID THEN '<b>Longitud:</b> ' || INPUT_FIELD_COORDINATES.LONGITUDE || '
' || '<b>Latitud:</b> ' || INPUT_FIELD_COORDINATES.LATITUDE || '
' || '<b>MapDatum:</b> ' || INPUT_FIELD_COORDINATES.MAP_DATUM || '
' || '<b>Azimuth:</b> ' || INPUT_FIELD_COORDINATES.AZIMUTH
    WHEN sentReq.INPUT_FIELD_ID = INPUT_FIELD_NUM_SERIE.INPUT_FIELD_NUM_SERIE_ID THEN '<b>Numero de serie:</b> ' || INPUT_FIELD_NUM_SERIE.DEVICE_ID_TYPE || ':' || INPUT_FIELD_NUM_SERIE.TELEPHONY_DEVICE_ID
    WHEN sentReq.INPUT_FIELD_ID = INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_ID THEN '<b>Cuenta bancaria:</b> ' || INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_METHOD_NUM ||'
'|| '<b>Importe:</b> ' || INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_AMOUNT||'¿' ||'
'|| '<b>Fecha</b> : ' || TO_CHAR(TO_DATE(SUBSTR(INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_DATE,1,14), 'YYYYMMDDHH24MISS'), 'DD/MM/YYYY HH24:MI:SS')
    WHEN sentReq.INPUT_FIELD_ID = INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_ID  THEN '<b>Numero autenticacion:</b> ' ||(INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_TYPE || '-'|| INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_DOCUMENT)
    END 
    ) as QTIP
FROM SENT_REQUESTS sentReq
INNER JOIN DATA_HEADERS ON sentReq.DATA_HEADER_ID = DATA_HEADERS.DATA_HEADER_ID
LEFT JOIN CSPS ON DATA_HEADERS.CSP_ID = CSPS.CSP_ID
INNER JOIN WARRANTS ON DATA_HEADERS.WARRANT_ID = WARRANTS.WARRANT_PK_ID
LEFT JOIN CATALOGUE_REQUESTS ON sentReq.CR_ID = CATALOGUE_REQUESTS.CR_ID

LEFT OUTER JOIN INPUT_FIELDS ON sentReq.INPUT_FIELD_ID = INPUT_FIELDS.INPUT_FIELD_ID
LEFT OUTER JOIN INPUT_FIELD_ADDR_INF ON sentReq.INPUT_FIELD_ID = INPUT_FIELD_ADDR_INF.INPUT_FIELD_ADD_INF_ID
LEFT OUTER JOIN TOWNS ON INPUT_FIELD_ADDR_INF.TOWN_CODE = TOWNS.TOWN_CODE_XML
LEFT OUTER JOIN INPUT_FIELD_COORDINATES ON sentReq.INPUT_FIELD_ID = INPUT_FIELD_COORDINATES.INPUT_FIELD_COORD_ID
LEFT OUTER JOIN INPUT_FIELD_NUM_SERIE ON sentReq.INPUT_FIELD_ID = INPUT_FIELD_NUM_SERIE.INPUT_FIELD_NUM_SERIE_ID
LEFT OUTER JOIN INPUT_FIELD_IP_PORT ON sentReq.INPUT_FIELD_ID = INPUT_FIELD_IP_PORT.INPUT_FIELD_IP_PORT_ID
LEFT OUTER JOIN INPUT_FIELD_NAMES ON sentReq.INPUT_FIELD_ID = INPUT_FIELD_NAMES.INPUT_FIELD_NAME_ID
LEFT OUTER JOIN INPUT_FIELD_AUTH_INF ON sentReq.INPUT_FIELD_ID = INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_ID
LEFT OUTER JOIN INPUT_FIELD_PAYMENTS ON sentReq.INPUT_FIELD_ID = INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_ID
LEFT OUTER JOIN INPUT_FIELD_TELEPHONY ON sentReq.INPUT_FIELD_ID = INPUT_FIELD_TELEPHONY.INPUT_FIELD_TELEPHONY_ID
LEFT JOIN AD_HIERARCHY_NODES ON sentReq.AD_H_NODE_ID = AD_HIERARCHY_NODES.AD_H_NODE_PK_ID
LEFT JOIN INPUT_FIELD_TYPES ON CATALOGUE_REQUESTS.IN_FIELD_TYPE_ID = INPUT_FIELD_TYPES.IN_FIELD_TYPE_ID
LEFT JOIN FLOW_STATES ON sentReq.FLOW_STATE_ID = FLOW_STATES.FLOW_STATE_ID
LEFT OUTER JOIN (SELECT MAX(REQUEST_STATUS_ID) AS REQUEST_STATUS_ID, SENT_REQUEST_ID, MAX(GET_STATUS_REQUEST_ID) GET_STATUS_REQUEST_ID FROM GET_STATUS_REQUESTS GROUP BY SENT_REQUEST_ID, REQUEST_STATUS_ID) GSR ON sentReq.SENT_REQUEST_PK_ID = GSR.SENT_REQUEST_ID
LEFT OUTER JOIN REQUEST_STATUS ON GSR.REQUEST_STATUS_ID = REQUEST_STATUS.REQUEST_STATUS_ID
LEFT JOIN HI_STATES ON sentReq.RDHI_STATE = HI_STATES.HI_STATE_ID 
LEFT OUTER JOIN PRIORITIES ON sentReq.PRIORITY_ID = PRIORITIES.PRIORITY_ID 
;

CREATE OR REPLACE VIEW WARRANTS_GRID_VIEW ( WARRANT_PK_ID, WARRANT_ID, WARRANT_ID_XML, WARRANT_CREATION_DATE, WARRANT_DOCUMENT_DATE, PROCEDURE_TYPE_ID, PROCEDURE_NUMBER, NUM_CONTAINED_REQUESTS, NUM_REF_INTERNA, DILIG_PREV_ID, COURT_ID, EDITING_USER_NAME, CSP_ID, WARRANT_ATTACHMENT_ID, ORIGINAL_WARRANT_DATE, CSP_ALIAS, CSP_SHOW, WARRANT_FILENAME, WARRANT_STATE_ID, WARRANT_STATE_NAME, WARRANT_REQUEST_TYPE_ID, IS_DELETED, WARRANT_ROOT_ID, WARRANT_REQUEST_TYPE_NAME, COD_GRUPO, PROCEDURE_TYPE_DESC, COURT_DESC, READABLE_COD_GRUPO ) AS
SELECT 
 WARRANTS.WARRANT_PK_ID,
    WARRANTS.WARRANT_ID,
    WARRANTS.WARRANT_ID_XML,
    WARRANTS.WARRANT_CREATION_DATE,
    WARRANTS.WARRANT_DOCUMENT_DATE,
    WARRANTS.PROCEDURE_TYPE_ID,
    WARRANTS.PROCEDURE_NUMBER,
    WARRANTS.NUM_CONTAINED_REQUESTS,
    WARRANTS.NUM_REF_INTERNA,
    WARRANTS.DILIG_PREV_ID,
    WARRANTS.COURT_ID,
    WARRANTS.EDITING_USER_NAME,
    WARRANTS.CSP_ID,
    WARRANTS.WARRANT_ATTACHMENT_ID,
    WARRANTS.ORIGINAL_WARRANT_DATE,
    CSPS.CSP_ALIAS,
    CSPS.CSP_SHOW,
    WARRANT_ATTACHMENTS.WARRANT_FILENAME,
    WARRANTS.WARRANT_STATE_ID,
    WARRANT_STATES.WARRANT_STATE_NAME,
    WARRANTS.WARRANT_REQUEST_TYPE_ID,
    WARRANTS.IS_DELETED,
    WARRANTS.WARRANT_ROOT_ID,
    WARRANT_REQUEST_TYPES.WARRANT_REQUEST_TYPE_NAME,
    DILIGENCIAS_PREVIAS.COD_GRUPO,
    PROCEDURE_TYPES.PROCEDURE_TYPE_DESC,
    COURTS.COURT_DESC,
    REGEXP_SUBSTR( DILIGENCIAS_PREVIAS.COD_GRUPO ,'OU=(.*?),',1,1, 'i', 1) as READABLE_COD_GRUPO
  FROM WARRANTS
  LEFT OUTER JOIN CSPS
  ON WARRANTS.CSP_ID = CSPS.CSP_ID
  LEFT OUTER JOIN WARRANT_ATTACHMENTS
  ON WARRANTS.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENTS.WARRANT_ATTACHMENT_ID
  LEFT OUTER JOIN DILIGENCIAS_PREVIAS
  ON DILIGENCIAS_PREVIAS.DILIG_PREV_ID = WARRANTS.DILIG_PREV_ID
  LEFT OUTER JOIN PROCEDURE_TYPES
  ON PROCEDURE_TYPES.PROCEDURE_TYPE_ID = WARRANTS.PROCEDURE_TYPE_ID
  LEFT OUTER JOIN COURTS
  ON COURTS.COURT_ID = WARRANTS.COURT_ID
  LEFT OUTER JOIN WARRANT_STATES
  ON WARRANTS.WARRANT_STATE_ID = WARRANT_STATES.WARRANT_STATE_ID
  LEFT OUTER JOIN WARRANT_REQUEST_TYPES
  ON WARRANTS.WARRANT_REQUEST_TYPE_ID = WARRANT_REQUEST_TYPES.WARRANT_REQUEST_TYPE_ID 
;



-- Informe de Resumen de Oracle SQL Developer Data Modeler: 
-- 
-- CREATE TABLE                            98
-- CREATE INDEX                            99
-- ALTER TABLE                            116
-- CREATE VIEW                              6
-- ALTER VIEW                               0
-- CREATE PACKAGE                           0
-- CREATE PACKAGE BODY                      0
-- CREATE PROCEDURE                         0
-- CREATE FUNCTION                          0
-- CREATE TRIGGER                           0
-- ALTER TRIGGER                            0
-- CREATE COLLECTION TYPE                   3
-- CREATE STRUCTURED TYPE                   1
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
