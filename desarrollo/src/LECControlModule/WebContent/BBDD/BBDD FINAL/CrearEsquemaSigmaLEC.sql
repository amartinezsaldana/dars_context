CREATE OR REPLACE TYPE number_array IS
    TABLE OF NUMBER;
/

CREATE OR REPLACE TYPE string_array IS
    TABLE OF VARCHAR2(255);
/

CREATE OR REPLACE TYPE t_groups_array IS
    TABLE OF VARCHAR2(500);
/


CREATE SEQUENCE seq_lc001_id INCREMENT BY 1 MAXVALUE 9999999999999999999 MINVALUE 1 NOCACHE ORDER;

CREATE SEQUENCE seq_lc002_id INCREMENT BY 1 MAXVALUE 9999999999999999999 MINVALUE 1 NOCACHE ORDER;

CREATE SEQUENCE seq_lc003_id INCREMENT BY 1 MAXVALUE 9999999999999999999 MINVALUE 1 NOCACHE ORDER;

CREATE SEQUENCE seq_lc005_id INCREMENT BY 1 MAXVALUE 9999999999999999999 MINVALUE 1 NOCACHE ORDER;

CREATE SEQUENCE seq_lc007_id INCREMENT BY 1 MAXVALUE 9999999999999999999 MINVALUE 1 NOCACHE ORDER;

CREATE SEQUENCE seq_lc022_id INCREMENT BY 1 MAXVALUE 9999999999999999999 MINVALUE 1 NOCACHE ORDER;

CREATE TABLE lc002_oficios (
    lc002_id                NUMBER(19) NOT NULL,
    lc002_oficio_xml_id     VARCHAR2(30 CHAR),
    lc002_creation_date     TIMESTAMP WITH TIME ZONE,
    lc002_document_date     TIMESTAMP WITH TIME ZONE,
    lc002_csp_id            NUMBER NOT NULL,
    lc002_lc001_id          NUMBER(19) NOT NULL,
    lc002_court_id          NUMBER NOT NULL,
    lc002_proc_number       VARCHAR2(30 CHAR),
    lc002_proc_type_pk_id   NUMBER NOT NULL,
    lc002_editing_user      NUMBER(1),
    lc002_is_deleted        NUMBER(1),
    lc002_partition_date    DATE NOT NULL,
    lc002_ad_h_node_id      NUMBER,
    lc002_lea_id            NUMBER(19)
)
    PARTITION BY RANGE ( lc002_partition_date ) INTERVAL ( numtoyminterval(1,'MONTH') )
        SUBPARTITION BY HASH ( lc002_id )
        --Creamos una particion inicial 
    ( PARTITION lc001_200001
        VALUES LESS THAN ( TO_DATE(' 2000-02-01 00:00:00','YYYY-MM-DD HH24:MI:SS') )
    );

CREATE INDEX idx_lc002 ON
    lc002_oficios ( lc002_court_id ASC );

CREATE INDEX idx_lc002v1 ON
    lc002_oficios ( lc002_csp_id ASC );

CREATE INDEX idx_lc002v2 ON
    lc002_oficios ( lc002_lc001_id ASC );

CREATE INDEX idx_lc002v3 ON
    lc002_oficios ( lc002_proc_type_pk_id ASC );

CREATE UNIQUE INDEX pk_lc002 ON
    lc002_oficios ( lc002_id ASC );

ALTER TABLE lc002_oficios
    ADD CONSTRAINT pk_lc002 PRIMARY KEY ( lc002_id )
        USING INDEX pk_lc002;

CREATE TABLE lc003_requests (
    lc003_id                  NUMBER(19) NOT NULL,
    lc003_lec_number          VARCHAR2(30 CHAR),
    lc003_lc002_id            NUMBER(19) NOT NULL,
    lc003_creation_date       TIMESTAMP WITH TIME ZONE,
    lc003_modification_date   TIMESTAMP WITH TIME ZONE,
    lc003_start_date          TIMESTAMP WITH TIME ZONE,
    lc003_end_date            TIMESTAMP WITH TIME ZONE,
    lc003_hi_state_id         NUMBER NOT NULL,
    lc003_flow_state_id       NUMBER NOT NULL,
    lc003_lc009_id            NUMBER(19) NOT NULL,
    lc003_ad_h_node_id        NUMBER NOT NULL,
    lc003_create_user         NUMBER NOT NULL,
    lc003_editing_user        VARCHAR2(255 CHAR),
    lc003_is_deleted          NUMBER(1),
    lc003_lc002_date          DATE NOT NULL,
    lc003_priority_id         NUMBER NOT NULL,
    lc003_co001_id            NUMBER NOT NULL
    --lc003_lc032_id        	  NUMBER(19) NOT NULL
)
    PARTITION BY RANGE ( lc003_lc002_date ) INTERVAL ( numtoyminterval(1,'MONTH') )
        SUBPARTITION BY HASH ( lc003_id )
    ( PARTITION pt_lc003_200001
        VALUES LESS THAN ( TO_DATE(' 2000-02-01 00:00:00','YYYY-MM-DD HH24:MI:SS') )
    );

CREATE INDEX idx_lc003 ON
    lc003_requests ( lc003_flow_state_id ASC );

CREATE INDEX idx_lc003v2 ON
    lc003_requests ( lc003_lc009_id ASC );

CREATE INDEX idx_lc003v3 ON
    lc003_requests ( lc003_hi_state_id ASC );

CREATE UNIQUE INDEX pk_lc003 ON
    lc003_requests ( lc003_id ASC );

ALTER TABLE lc003_requests
    ADD CONSTRAINT pk_lc003 PRIMARY KEY ( lc003_id )
        USING INDEX pk_lc003;

CREATE TABLE lc001_diligencias (
    lc001_id              NUMBER(19) NOT NULL,
    lc001_dil_prev_code   VARCHAR2(255 CHAR) NOT NULL,
    lc001_year            NUMBER NOT NULL,
    lc001_ad_h_node_id    NUMBER NOT NULL,
    lc001_creation_date   DATE NOT NULL,
    lc001_lc024_id        NUMBER NOT NULL
)
--Particionado de la tabla de diligencias.
    PARTITION BY RANGE ( lc001_creation_date ) INTERVAL ( numtoyminterval(1,'MONTH') )
        SUBPARTITION BY HASH ( lc001_id )
        --Creamos una particion inicial 
    ( PARTITION lc001_200001
        VALUES LESS THAN ( TO_DATE(' 2000-02-01 00:00:00','YYYY-MM-DD HH24:MI:SS') )
    );

CREATE INDEX idx_lc001 ON
    lc001_diligencias ( lc001_id ASC );

ALTER TABLE lc001_diligencias
    ADD CONSTRAINT pk_lc001 PRIMARY KEY ( lc001_id )
        USING INDEX idx_lc001;

CREATE TABLE lc019_in_field_core (
    lc019_lc003_id         NUMBER(19) NOT NULL,
    CONSTRAINT fk_lc019_lc003 FOREIGN KEY ( lc019_lc003_id )
        REFERENCES lc003_requests ( lc003_id ),
    lc019_in_field_value   VARCHAR2(500 CHAR),
    lc019_in_field_show    VARCHAR2(500 CHAR),
    lc019_if_type_pk_id    NUMBER NOT NULL
)
    PARTITION BY REFERENCE ( fk_lc019_lc003 );

CREATE INDEX idx_lc019 ON
    lc019_in_field_core ( lc019_if_type_pk_id ASC );

CREATE UNIQUE INDEX pk_lc019 ON
    lc019_in_field_core ( lc019_lc003_id ASC );

ALTER TABLE lc019_in_field_core
    ADD CONSTRAINT pk_lc019 PRIMARY KEY ( lc019_lc003_id )
        USING INDEX pk_lc019;

CREATE TABLE lc012_in_field_phone (
    lc012_lc019_id       NUMBER(19) NOT NULL,
    CONSTRAINT fk_lc012_lc019 FOREIGN KEY ( lc012_lc019_id )
        REFERENCES lc019_in_field_core ( lc019_lc003_id ),
    lc012_country_id     NUMBER NOT NULL,
    lc012_phone_number   VARCHAR2(255 CHAR)
)
    PARTITION BY REFERENCE ( fk_lc012_lc019 );

CREATE INDEX idx_lc012 ON
    lc012_in_field_phone ( lc012_lc019_id ASC );

ALTER TABLE lc012_in_field_phone
    ADD CONSTRAINT pk_lc012 PRIMARY KEY ( lc012_lc019_id )
        USING INDEX idx_lc012;

CREATE TABLE lc011_in_field (
    lc011_lc019_id   NUMBER(19) NOT NULL,
    CONSTRAINT fk_lc011_lc019 FOREIGN KEY ( lc011_lc019_id )
        REFERENCES lc019_in_field_core ( lc019_lc003_id ),
    lc011_value      VARCHAR2(255 CHAR)
)
    PARTITION BY REFERENCE ( fk_lc011_lc019 );

CREATE INDEX idx_lc011 ON
    lc011_in_field ( lc011_lc019_id ASC );

ALTER TABLE lc011_in_field
    ADD CONSTRAINT pk_lc011 PRIMARY KEY ( lc011_lc019_id )
        USING INDEX idx_lc011;

CREATE TABLE lc015_in_field_auth_inf (
    lc015_lc019_id            NUMBER(19) NOT NULL,
    CONSTRAINT fk_l015_lc019 FOREIGN KEY ( lc015_lc019_id )
        REFERENCES lc019_in_field_core ( lc019_lc003_id ),
    lc015_auth_inf_document   VARCHAR2(255 CHAR) NOT NULL,
    lc015_auth_inf_type       VARCHAR2(255 CHAR) NOT NULL
)
    PARTITION BY REFERENCE ( fk_l015_lc019 );

CREATE INDEX idx_lc015 ON
    lc015_in_field_auth_inf ( lc015_lc019_id ASC );

ALTER TABLE lc015_in_field_auth_inf
    ADD CONSTRAINT pk_l015 PRIMARY KEY ( lc015_lc019_id )
        USING INDEX idx_lc015;

CREATE TABLE lc005_req_attachments (
    lc005_id             NUMBER(19) NOT NULL,
    CONSTRAINT fk_lc005_lc003 FOREIGN KEY ( lc005_lc003_id )
        REFERENCES lc003_requests ( lc003_id ),
    lc005_att_filename   VARCHAR2(255 CHAR),
    lc005_att_filepath   VARCHAR2(255 CHAR),
    lc005_lc003_id       NUMBER(19) NOT NULL
)
    PARTITION BY REFERENCE ( fk_lc005_lc003 );

CREATE UNIQUE INDEX idx_lc005 ON
    lc005_req_attachments ( lc005_id ASC );

ALTER TABLE lc005_req_attachments
    ADD CONSTRAINT pk_lc005 PRIMARY KEY ( lc005_id )
        USING INDEX idx_lc005;

CREATE TABLE lc004_request_files (
    lc004_lc003_id    NUMBER(19) NOT NULL,
    CONSTRAINT fk_lc004_lc003_id FOREIGN KEY ( lc004_lc003_id )
        REFERENCES lc003_requests ( lc003_id ),
    lc004_fc002_id    NUMBER NOT NULL,
    lc004_file_name   VARCHAR2(500 CHAR),
    lc004_file_path   VARCHAR2(500 CHAR),
    lc004_fc001_id    NUMBER NOT NULL,
    lc004_co001_id    NUMBER NOT NULL
)
    PARTITION BY REFERENCE ( fk_lc004_lc003_id );

CREATE UNIQUE INDEX pk_lc004 ON
    lc004_request_files ( lc004_fc002_id ASC,
    lc004_lc003_id ASC );


/*CREATE TABLE co001_process_state (
    co001_id                   NUMBER(38) NOT NULL,
    co001_process_state_desc   VARCHAR2(255 CHAR) NOT NULL
);

CREATE UNIQUE INDEX pk_co001 ON
    co001_process_state ( co001_id ASC );

ALTER TABLE co001_process_state
    ADD CONSTRAINT pk_co001 PRIMARY KEY ( co001_id )
        USING INDEX pk_co001;*/

CREATE TABLE co002_services (
    co002_id     NUMBER(10) NOT NULL,
    co002_name   VARCHAR2(100 BYTE) NOT NULL
);

CREATE UNIQUE INDEX pk_co002 ON
    co002_services ( co002_id ASC );

ALTER TABLE co002_services
    ADD CONSTRAINT pk_co002 PRIMARY KEY ( co002_id )
        USING INDEX pk_co002;

CREATE TABLE co003_modules (
    co003_id         NUMBER(10) NOT NULL,
    co003_co002_id   NUMBER(10) NOT NULL,
    co003_name       VARCHAR2(100 BYTE) NOT NULL
);

CREATE UNIQUE INDEX pk_co003 ON
    co003_modules ( co003_id ASC );

ALTER TABLE co003_modules
    ADD CONSTRAINT pk_co003 PRIMARY KEY ( co003_id )
        USING INDEX pk_co003;

CREATE TABLE co004_module_csp_config (
    co004_co003_id      NUMBER(10) NOT NULL,
    co004_csp_id        NUMBER(10) NOT NULL,
    co004_hidden        NUMBER(1) NOT NULL,
    co004_standard      NUMBER(1) NOT NULL,
    co004_csp_host_id   NUMBER(10)
);

CREATE UNIQUE INDEX pk_co004 ON
    co004_module_csp_config ( co004_co003_id ASC,
    co004_csp_id ASC );

ALTER TABLE co004_module_csp_config
    ADD CONSTRAINT pk_co004 PRIMARY KEY ( co004_co003_id,
    co004_csp_id )
        USING INDEX pk_co004;

CREATE TABLE co005_module_input_config (
    co005_co003_id     NUMBER(10) NOT NULL,
    co005_input_id     NUMBER(10) NOT NULL,
    co005_implements   NUMBER(1)
);

CREATE UNIQUE INDEX pk_co005 ON
    co005_module_input_config ( co005_co003_id ASC,
    co005_input_id ASC );

ALTER TABLE co005_module_input_config
    ADD CONSTRAINT pk_co005 PRIMARY KEY ( co005_co003_id,
    co005_input_id )
        USING INDEX pk_co005;

CREATE TABLE fc001_file_generation (
    fc001_id           NUMBER NOT NULL,
    fc001_module_id    NUMBER,
    fc001_csp_id       NUMBER,
    fc001_lea_id       NUMBER,
    fc001_catalog_id   NUMBER
)
 PARTITION BY LIST ( fc001_module_id )
        SUBPARTITION BY HASH ( fc001_csp_id )
    ( PARTITION p_dataretention VALUES ( 3 ),PARTITION p_legalintervention VALUES ( 4 ),PARTITION p_lecrim VALUES ( 9 ) );

CREATE UNIQUE INDEX pk_fc001 ON
    fc001_file_generation ( fc001_id ASC );

ALTER TABLE fc001_file_generation
    ADD CONSTRAINT pk_fc001 PRIMARY KEY ( fc001_id )
        USING INDEX pk_fc001;

CREATE TABLE fc002_file_modes (
    fc002_id                 NUMBER NOT NULL,
    fc002_f_modes_desc       VARCHAR2(255 CHAR),
    fc002_info_path_id       NUMBER,
    fc002_file_type          VARCHAR2(255 CHAR),
    fc002_info_path_backup   NUMBER
);

CREATE UNIQUE INDEX pk_fc002 ON
    fc002_file_modes ( fc002_id ASC );

ALTER TABLE fc002_file_modes
    ADD CONSTRAINT pk_fc002 PRIMARY KEY ( fc002_id )
        USING INDEX pk_fc002;

CREATE TABLE fc003_destinatarios (
    fc003_id             NUMBER NOT NULL,
    fc003_csp_id         NUMBER,
    fc003_mc_id          NUMBER,
    fc003_fc001_id       NUMBER NOT NULL,
    fc003_info_path_id   NUMBER NOT NULL,
    fc003_fc002_id       NUMBER NOT NULL,
    CONSTRAINT fk_fc003_fc001 FOREIGN KEY ( fc003_fc001_id )
        REFERENCES fc001_file_generation ( fc001_id )
    NOT DEFERRABLE
)
LOGGING
    PARTITION BY REFERENCE ( fk_fc003_fc001 );

CREATE UNIQUE INDEX pk_fc003 ON
    fc003_destinatarios ( fc003_id ASC );

ALTER TABLE fc003_destinatarios
    ADD CONSTRAINT pk_fc003 PRIMARY KEY ( fc003_id )
        USING INDEX pk_fc003;

CREATE TABLE fc004_file_gen_modes (
    fc004_fc002_id         NUMBER NOT NULL,
    fc004_fc001_id         NUMBER NOT NULL,
    fc004_csp_info_value   NUMBER(1) NOT NULL,
    fc004_fc005_id         NUMBER(19) NOT NULL,
    CONSTRAINT fk_fc004_fc001 FOREIGN KEY ( fc004_fc001_id )
        REFERENCES fc001_file_generation ( fc001_id )
    NOT DEFERRABLE
)
LOGGING
    PARTITION BY REFERENCE ( fk_fc004_fc001 );

CREATE UNIQUE INDEX pk_fc004 ON
    fc004_file_gen_modes (
        fc004_fc001_id
    ASC,
        fc004_fc002_id
    ASC,
        fc004_fc005_id
    ASC );

ALTER TABLE fc004_file_gen_modes
    ADD CONSTRAINT pk_fc004 PRIMARY KEY ( fc004_fc001_id,
    fc004_fc002_id,
    fc004_fc005_id )
        USING INDEX pk_fc004;

CREATE TABLE fc005_extra_config (
    fc005_id     NUMBER(19) NOT NULL,
    fc005_desc   VARCHAR2(500 CHAR)
);

CREATE UNIQUE INDEX pk_fc005 ON
    fc005_extra_config ( fc005_id ASC );

ALTER TABLE fc005_extra_config
    ADD CONSTRAINT pk_fc005 PRIMARY KEY ( fc005_id )
        USING INDEX pk_fc005;
/*ALTER TABLE fc005_lec_gen_files
    ADD CONSTRAINT pk_fc005 PRIMARY KEY ( fc005_fc002_id,
                                          fc005_lc003_id )
        USING INDEX pk_fc005;*/

--OLD TABLE FCG
/*CREATE TABLE fc005_lec_gen_files (
    fc005_lc003_id    NUMBER(19) NOT NULL,
    CONSTRAINT fk_fc005_lc003_id FOREIGN KEY ( fc005_lc003_id )
        REFERENCES lc003_requests ( lc003_id ),
    fc005_fc002_id    NUMBER NOT NULL,
    fc005_file_name   VARCHAR2(500 CHAR),
    fc005_file_path   VARCHAR2(500 CHAR),
    fc005_fc001_id    NUMBER NOT NULL
)*/
/*PARTITION BY REFERENCE(fk_fc005_lc003_id)
;*/

/*CREATE UNIQUE INDEX pk_fc005 ON
    fc005_lec_gen_files (
        fc005_fc002_id
    ASC,
        fc005_lc003_id
    ASC )
        ;*/

/*ALTER TABLE fc005_lec_gen_files
    ADD CONSTRAINT pk_fc005 PRIMARY KEY ( fc005_fc002_id,
                                          fc005_lc003_id )
        USING INDEX pk_fc005;*/

CREATE TABLE lc006_permissions (
    lc006_user_id      NUMBER NOT NULL,
    CONSTRAINT fk_lc006_lc003 FOREIGN KEY ( lc006_lc003_id )
        REFERENCES lc003_requests ( lc003_id ),
    lc006_lc003_id     NUMBER(19) NOT NULL,
    lc006_visibility   NUMBER(1)
)
    PARTITION BY REFERENCE ( fk_lc006_lc003 );

CREATE INDEX idx_lc006 ON
    lc006_permissions ( lc006_lc003_id ASC );

CREATE INDEX idx_lc006v1 ON
    lc006_permissions ( lc006_user_id ASC );

CREATE UNIQUE INDEX pk_lc006 ON
    lc006_permissions ( lc006_user_id ASC,
    lc006_lc003_id ASC );

ALTER TABLE lc006_permissions
    ADD CONSTRAINT pk_lc006 PRIMARY KEY ( lc006_user_id,
    lc006_lc003_id )
        USING INDEX pk_lc006;

CREATE TABLE lc007_historical (
    lc007_id                NUMBER(19) NOT NULL,
    lc007_lc003_id          NUMBER(19) NOT NULL,
    lc007_user_id           VARCHAR2(255 CHAR),
    lc007_action_date       TIMESTAMP WITH TIME ZONE,
    lc007_additional_info   VARCHAR2(255 CHAR),
    lc007_lc008_id          NUMBER(19) NOT NULL,
    CONSTRAINT fk_lc007_lc003 FOREIGN KEY ( lc007_lc003_id )
        REFERENCES lc003_requests ( lc003_id )
)
    PARTITION BY REFERENCE ( fk_lc007_lc003 );

CREATE INDEX idx_lc007 ON
    lc007_historical ( lc007_lc008_id ASC );

CREATE UNIQUE INDEX pk_lc007 ON
    lc007_historical ( lc007_id ASC );

ALTER TABLE lc007_historical
    ADD CONSTRAINT pk_lc007 PRIMARY KEY ( lc007_id )
        USING INDEX pk_lc007;

CREATE TABLE lc008_hist_action_types (
    lc008_id            NUMBER(19) NOT NULL,
    lc008_action_desc   VARCHAR2(255 CHAR)
);

CREATE INDEX idx_lc008 ON
    lc008_hist_action_types ( lc008_id ASC );

ALTER TABLE lc008_hist_action_types
    ADD CONSTRAINT pk_lc008 PRIMARY KEY ( lc008_id )
        USING INDEX idx_lc008;

CREATE TABLE lc009_catalogue (
    lc009_id                     NUMBER(19) NOT NULL,
    lc009_catalog_type_id        NUMBER NOT NULL,
    lc009_catalog_value          VARCHAR2(255 CHAR),
    lc009_catalog_show           VARCHAR2(255 CHAR),
    lc009_catalog_desc           VARCHAR2(255 CHAR),
    lc009_in_field_typ_id        NUMBER,
    lc009_service_id             NUMBER,
    lc009_service_block_id       NUMBER,
    lc009_data_category_id       NUMBER,
    lc009_query_type_id          NUMBER,
    lc009_req_field_type_id      NUMBER,
    lc009_req_rsp_data_type_id   NUMBER,
    lc009_catalogue_code         VARCHAR2(4 BYTE)
);

CREATE INDEX idx_lc009 ON
    lc009_catalogue ( lc009_id ASC );

ALTER TABLE lc009_catalogue
    ADD CONSTRAINT pk_lc009 PRIMARY KEY ( lc009_id )
        USING INDEX idx_lc009;

CREATE TABLE lc010_csps_imp_cr (
    lc010_csp_pk_id    NUMBER NOT NULL,
    lc010_lc009_id     NUMBER(19) NOT NULL,
    lc010_implements   NUMBER
);

CREATE INDEX idx_lc010 ON
    lc010_csps_imp_cr ( lc010_csp_pk_id ASC,
    lc010_lc009_id ASC );

ALTER TABLE lc010_csps_imp_cr
    ADD CONSTRAINT pk_lc010 PRIMARY KEY ( lc010_csp_pk_id,
    lc010_lc009_id )
        USING INDEX idx_lc010;

CREATE TABLE lc013_in_field_payments (
    lc013_lc019_id             NUMBER(19) NOT NULL,
    lc013_payment_method_num   VARCHAR2(255 CHAR),
    lc013_payment_amount       VARCHAR2(255 CHAR),
    lc013_payment_date         TIMESTAMP WITH TIME ZONE,
    CONSTRAINT fk_lc013_lc019 FOREIGN KEY ( lc013_lc019_id )
        REFERENCES lc019_in_field_core ( lc019_lc003_id )
)
    PARTITION BY REFERENCE ( fk_lc013_lc019 );

CREATE INDEX idx_lc013 ON
    lc013_in_field_payments ( lc013_lc019_id ASC );

ALTER TABLE lc013_in_field_payments
    ADD CONSTRAINT pk_lc013 PRIMARY KEY ( lc013_lc019_id )
        USING INDEX idx_lc013;

CREATE TABLE lc014_in_field_ip_port (
    lc014_lc019_id           NUMBER(19) NOT NULL,
    lc014_ip_v4_binary_add   VARCHAR2(255 CHAR),
    lc014_ip_v6_binary_add   VARCHAR2(255 CHAR),
    lc014_ip_text_add        VARCHAR2(45 CHAR),
    lc014_port_number        NUMBER,
    lc014_lc020_id           NUMBER(10) NOT NULL,
    CONSTRAINT fk_lc014_lc019 FOREIGN KEY ( lc014_lc019_id )
        REFERENCES lc019_in_field_core ( lc019_lc003_id )
)
    PARTITION BY REFERENCE ( fk_lc014_lc019 );

CREATE INDEX idx_lc014 ON
    lc014_in_field_ip_port ( lc014_lc019_id ASC );

ALTER TABLE lc014_in_field_ip_port
    ADD CONSTRAINT pk_lc014 PRIMARY KEY ( lc014_lc019_id )
        USING INDEX idx_lc014;

CREATE TABLE lc016_in_field_num_serie (
    lc016_lc019_id                NUMBER(19) NOT NULL,
    lc016_device_id_type          VARCHAR2(50 CHAR),
    lc016_phone_device_id         VARCHAR2(50 CHAR) NOT NULL,
    lc016_subscriber_id           VARCHAR2(50 CHAR),
    lc016_national_phone_device   VARCHAR2(2 CHAR),
    CONSTRAINT fk_lc016_lc019 FOREIGN KEY ( lc016_lc019_id )
        REFERENCES lc019_in_field_core ( lc019_lc003_id )
)
    PARTITION BY REFERENCE ( fk_lc016_lc019 );

CREATE INDEX idx_lc016 ON
    lc016_in_field_num_serie ( lc016_lc019_id ASC );

ALTER TABLE lc016_in_field_num_serie
    ADD CONSTRAINT pk_lc016 PRIMARY KEY ( lc016_lc019_id )
        USING INDEX idx_lc016;

CREATE TABLE lc017_in_field_coordinates (
    lc017_lc019_id    NUMBER(19) NOT NULL,
    lc017_latitude    VARCHAR2(10 CHAR),
    lc017_longitude   VARCHAR2(11 CHAR),
    lc017_map_datum   VARCHAR2(12 CHAR),
    lc017_azimuth     VARCHAR2(3 CHAR),
    CONSTRAINT fk_lc017_lc019 FOREIGN KEY ( lc017_lc019_id )
        REFERENCES lc019_in_field_core ( lc019_lc003_id )
)
    PARTITION BY REFERENCE ( fk_lc017_lc019 );

CREATE INDEX idx_lc017 ON
    lc017_in_field_coordinates ( lc017_lc019_id ASC );

ALTER TABLE lc017_in_field_coordinates
    ADD CONSTRAINT pk_lc017 PRIMARY KEY ( lc017_lc019_id )
        USING INDEX idx_lc017;

CREATE TABLE lc018_in_field_names (
    lc019_lc003_id                NUMBER(19) NOT NULL,
    lc018_salutation              VARCHAR2(100 CHAR),
    lc018_firstname               VARCHAR2(255 BYTE) NOT NULL,
    lc018_middle_names            VARCHAR2(100 CHAR),
    lc018_surname                 VARCHAR2(255 CHAR) NOT NULL,
    lc018_surname_prefix          VARCHAR2(100 CHAR),
    lc018_surname_sufix           VARCHAR2(100 CHAR),
    lc018_second_surname          VARCHAR2(255 CHAR),
    lc018_second_surname_prefix   VARCHAR2(100 BYTE),
    lc018_second_surname_suffix   VARCHAR2(100 CHAR),
    CONSTRAINT fk_lc018_lc019 FOREIGN KEY ( lc019_lc003_id )
        REFERENCES lc019_in_field_core ( lc019_lc003_id )
)
    PARTITION BY REFERENCE ( fk_lc018_lc019 );

CREATE INDEX idx_lc018 ON
    lc018_in_field_names ( lc019_lc003_id ASC );

ALTER TABLE lc018_in_field_names
    ADD CONSTRAINT pk_lc018 PRIMARY KEY ( lc019_lc003_id )
        USING INDEX idx_lc018;

CREATE TABLE lc020_ip_types (
    lc020_id          NUMBER(10) NOT NULL,
    lc020_type_desc   NUMBER
);

CREATE INDEX idx_lc020 ON
    lc020_ip_types ( lc020_id ASC );

ALTER TABLE lc020_ip_types
    ADD CONSTRAINT pk_lc020 PRIMARY KEY ( lc020_id )
        USING INDEX idx_lc020;

CREATE TABLE lc022_oficio_attachment (
    lc022_id             NUMBER(19) NOT NULL,
    CONSTRAINT fk_lc022_lc002 FOREIGN KEY ( lc022_lc002_id )
        REFERENCES lc002_oficios ( lc002_id ),
    lc022_att_filename   VARCHAR2(255 CHAR),
    lc022_att_filepath   VARCHAR2(255 CHAR),
    lc022_lc002_id       NUMBER(19) NOT NULL
)
    PARTITION BY REFERENCE ( fk_lc022_lc002 );

CREATE UNIQUE INDEX idx_lc022 ON
    lc022_oficio_attachment ( lc022_id ASC );

ALTER TABLE lc022_oficio_attachment
    ADD CONSTRAINT pk_lc022 PRIMARY KEY ( lc022_id )
        USING INDEX idx_lc022;

CREATE TABLE lc023_in_field_address (
    lc023_lc019_id          NUMBER(19) NOT NULL,
    CONSTRAINT fk_lc023_lc003 FOREIGN KEY ( lc023_lc019_id )
        REFERENCES lc003_requests ( lc003_id ),
    lc023_flat_number       VARCHAR2(255 CHAR),
    lc023_building_name     VARCHAR2(255 CHAR),
    lc023_building_number   VARCHAR2(255 CHAR),
    lc023_street_name       VARCHAR2(255 CHAR),
    lc023_po_box            VARCHAR2(255 CHAR),
    lc023_postal_code       VARCHAR2(255 CHAR),
    lc023_province_code     VARCHAR2(255 CHAR),
    lc023_town_code         VARCHAR2(255 CHAR),
    lc023_country_code      VARCHAR2(255 CHAR)
)
    PARTITION BY REFERENCE ( fk_lc023_lc003 );

CREATE UNIQUE INDEX idx_lc023 ON
    lc023_in_field_address ( lc023_lc019_id ASC );

ALTER TABLE lc023_in_field_address
    ADD CONSTRAINT pk_lc023 PRIMARY KEY ( lc023_lc019_id )
        USING INDEX idx_lc023;

CREATE TABLE lc024_diligencia_type (
    lc024_id          NUMBER NOT NULL,
    lc024_type_desc   VARCHAR2(255 BYTE)
);

CREATE UNIQUE INDEX idx_lc024 ON
    lc024_diligencia_type ( lc024_id ASC );

ALTER TABLE lc024_diligencia_type
    ADD CONSTRAINT pk_lc024 PRIMARY KEY ( lc024_id )
        USING INDEX idx_lc024;

CREATE TABLE lc032_contact_data (
    lc032_lc003_id        NUMBER(19) NOT NULL,
    lc032_contact_phone   VARCHAR2(50 CHAR),
    lc032_contact_email   VARCHAR2(50 CHAR),
    CONSTRAINT fk_lc032_lc003 FOREIGN KEY ( lc032_lc003_id )
        REFERENCES lc003_requests ( lc003_id )
)
    PARTITION BY REFERENCE ( fk_lc032_lc003 );

CREATE UNIQUE INDEX idx_lc032 ON
    lc032_contact_data ( lc032_lc003_id ASC );

ALTER TABLE lc032_contact_data
    ADD CONSTRAINT pk_lc032 PRIMARY KEY ( lc032_lc003_id )
        USING INDEX idx_lc032;

ALTER TABLE co003_modules
    ADD CONSTRAINT fk_co003_co002 FOREIGN KEY ( co003_co002_id )
        REFERENCES co002_services ( co002_id )
    NOT DEFERRABLE;

-- Error - Foreign Key FK_CO004_CO003_ID has no columns

--ALTER TABLE co004_module_csp_config
  --  ADD CONSTRAINT fk_co004_csp_host FOREIGN KEY ( co004_csp_host_id )
    --    REFERENCES csps ( csp_id )
    --NOT DEFERRABLE;

ALTER TABLE fc003_destinatarios
    ADD CONSTRAINT fk_fc003_fc002 FOREIGN KEY ( fc003_fc002_id )
        REFERENCES fc002_file_modes ( fc002_id )
    NOT DEFERRABLE;

ALTER TABLE fc004_file_gen_modes
    ADD CONSTRAINT fk_fc004_fc002 FOREIGN KEY ( fc004_fc002_id )
        REFERENCES fc002_file_modes ( fc002_id )
    NOT DEFERRABLE;

ALTER TABLE fc004_file_gen_modes
    ADD CONSTRAINT fk_fc004_fc005 FOREIGN KEY ( fc004_fc005_id )
        REFERENCES fc005_extra_config ( fc005_id )
    NOT DEFERRABLE;    

/*ALTER TABLE fc005_lec_gen_files
    ADD CONSTRAINT fk_fc005_fc001 FOREIGN KEY ( fc005_fc001_id )
        REFERENCES fc001_file_generation ( fc001_id )
    NOT DEFERRABLE;

ALTER TABLE fc005_lec_gen_files
    ADD CONSTRAINT fk_fc005_fc002 FOREIGN KEY ( fc005_fc002_id )
        REFERENCES fc002_file_modes ( fc002_id )
    NOT DEFERRABLE;*/

/*ALTER TABLE fc005_lec_gen_files
    ADD CONSTRAINT fk_fc005_lc003_id FOREIGN KEY ( fc005_lc003_id )
        REFERENCES lc003_requests ( lc003_id )
    NOT DEFERRABLE;*/

/*ALTER TABLE lc015_in_field_auth_inf
    ADD CONSTRAINT fk_l015_lc019 FOREIGN KEY ( lc015_lc019_id )
        REFERENCES lc019_in_field_core ( lc019_lc003_id )
    NOT DEFERRABLE;*/

ALTER TABLE lc002_oficios
    ADD CONSTRAINT fk_lc002_courts FOREIGN KEY ( lc002_court_id )
        REFERENCES courts ( court_id )
    NOT DEFERRABLE;

ALTER TABLE lc002_oficios
    ADD CONSTRAINT fk_lc002_csps FOREIGN KEY ( lc002_csp_id )
        REFERENCES csps ( csp_id )
    NOT DEFERRABLE;

ALTER TABLE lc002_oficios
    ADD CONSTRAINT fk_lc002_lc001 FOREIGN KEY ( lc002_lc001_id )
        REFERENCES lc001_diligencias ( lc001_id )
    NOT DEFERRABLE;

ALTER TABLE lc002_oficios
    ADD CONSTRAINT fk_lc002_lea_id FOREIGN KEY ( lc002_lea_id )
        REFERENCES leas ( lea_id )
    NOT DEFERRABLE;

ALTER TABLE lc002_oficios
    ADD CONSTRAINT fk_lc002_proc_types FOREIGN KEY ( lc002_proc_type_pk_id )
        REFERENCES procedure_types ( procedure_type_id )
    NOT DEFERRABLE;

ALTER TABLE lc003_requests
    ADD CONSTRAINT fk_lc003_flow_states FOREIGN KEY ( lc003_flow_state_id )
        REFERENCES flow_states ( flow_state_id )
    NOT DEFERRABLE;

ALTER TABLE lc003_requests
    ADD CONSTRAINT fk_lc003_hi_states FOREIGN KEY ( lc003_hi_state_id )
        REFERENCES hi_states ( hi_state_id )
    NOT DEFERRABLE;

ALTER TABLE lc003_requests
    ADD CONSTRAINT fk_lc003_lc002 FOREIGN KEY ( lc003_lc002_id )
        REFERENCES lc002_oficios ( lc002_id )
    NOT DEFERRABLE;

ALTER TABLE lc003_requests
    ADD CONSTRAINT fk_lc003_lc009 FOREIGN KEY ( lc003_lc009_id )
        REFERENCES lc009_catalogue ( lc009_id )
    NOT DEFERRABLE;

ALTER TABLE lc003_requests
    ADD CONSTRAINT fk_lc003_priority_id FOREIGN KEY ( lc003_priority_id )
        REFERENCES priorities ( priority_id )
    NOT DEFERRABLE;

ALTER TABLE lc003_requests
    ADD CONSTRAINT fk_lc003_co001_id FOREIGN KEY ( lc003_co001_id )
        REFERENCES co001_process_state ( co001_id )
    NOT DEFERRABLE;    
    
/*ALTER TABLE lc003_requests
    ADD CONSTRAINT fk_lc003_lc032 FOREIGN KEY ( lc003_lc032_id )
        REFERENCES lc032_contact_data ( lc032_lc003_id )
    NOT DEFERRABLE;*/

ALTER TABLE lc004_request_files
    ADD CONSTRAINT fk_lc004_fc001 FOREIGN KEY ( lc004_fc001_id )
        REFERENCES fc001_file_generation ( fc001_id )
    NOT DEFERRABLE;

ALTER TABLE lc004_request_files
    ADD CONSTRAINT fk_lc004_fc002 FOREIGN KEY ( lc004_fc002_id )
        REFERENCES fc002_file_modes ( fc002_id )
    NOT DEFERRABLE;

ALTER TABLE lc004_request_files
    ADD CONSTRAINT fk_lc004_co001_id FOREIGN KEY ( lc004_co001_id )
        REFERENCES co001_process_state ( co001_id )
    NOT DEFERRABLE; 

/*ALTER TABLE lc004_req_files
    ADD CONSTRAINT fk_lc004_lc003 FOREIGN KEY ( lc004_lc003_id )
        REFERENCES lc003_requests ( lc003_id )
    NOT DEFERRABLE;*/

/*ALTER TABLE lc005_req_attachments
    ADD CONSTRAINT fk_lc005_lc003 FOREIGN KEY ( lc005_lc003_id )
        REFERENCES lc003_requests ( lc003_id )
    NOT DEFERRABLE;*/

/*ALTER TABLE lc006_permissions
    ADD CONSTRAINT fk_lc006_lc003 FOREIGN KEY ( lc006_lc003_id )
        REFERENCES lc003_requests ( lc003_id )
    NOT DEFERRABLE;*/

ALTER TABLE lc006_permissions
    ADD CONSTRAINT fk_lc006_users FOREIGN KEY ( lc006_user_id )
        REFERENCES ad_users ( ad_user_pk_id )
    NOT DEFERRABLE;

/*ALTER TABLE lc007_historical
    ADD CONSTRAINT fk_lc007_lc003 FOREIGN KEY ( lc007_lc003_id )
        REFERENCES lc003_requests ( lc003_id )
    NOT DEFERRABLE;*/

ALTER TABLE lc007_historical
    ADD CONSTRAINT fk_lc007_lc008 FOREIGN KEY ( lc007_lc008_id )
        REFERENCES lc008_hist_action_types ( lc008_id )
    NOT DEFERRABLE;

ALTER TABLE lc009_catalogue
    ADD CONSTRAINT fk_lc009_data_categories FOREIGN KEY ( lc009_data_category_id )
        REFERENCES data_categories ( data_category_id )
    NOT DEFERRABLE;

ALTER TABLE lc009_catalogue
    ADD CONSTRAINT fk_lc009_in_field_type FOREIGN KEY ( lc009_in_field_typ_id )
        REFERENCES input_field_types ( in_field_type_id )
    NOT DEFERRABLE;

ALTER TABLE lc009_catalogue
    ADD CONSTRAINT fk_lc009_query_types FOREIGN KEY ( lc009_query_type_id )
        REFERENCES query_types ( query_type_id )
    NOT DEFERRABLE;

ALTER TABLE lc009_catalogue
    ADD CONSTRAINT fk_lc009_req_field_types FOREIGN KEY ( lc009_req_field_type_id )
        REFERENCES request_field_types ( req_field_type_id )
    NOT DEFERRABLE;

ALTER TABLE lc009_catalogue
    ADD CONSTRAINT fk_lc009_req_rsp_data_types FOREIGN KEY ( lc009_req_rsp_data_type_id )
        REFERENCES request_response_data_types ( req_rsp_data_type_id )
    NOT DEFERRABLE;

ALTER TABLE lc009_catalogue
    ADD CONSTRAINT fk_lc009_service_blocks FOREIGN KEY ( lc009_service_block_id )
        REFERENCES service_blocks ( sb_id )
    NOT DEFERRABLE;

ALTER TABLE lc009_catalogue
    ADD CONSTRAINT fk_lc009_services FOREIGN KEY ( lc009_service_id )
        REFERENCES services ( service_id )
    NOT DEFERRABLE;

ALTER TABLE lc010_csps_imp_cr
    ADD CONSTRAINT fk_lc010_csps FOREIGN KEY ( lc010_csp_pk_id )
        REFERENCES csps ( csp_id )
    NOT DEFERRABLE;

ALTER TABLE lc010_csps_imp_cr
    ADD CONSTRAINT fk_lc010_lc009 FOREIGN KEY ( lc010_lc009_id )
        REFERENCES lc009_catalogue ( lc009_id )
    NOT DEFERRABLE;

/*ALTER TABLE lc011_in_field
    ADD CONSTRAINT fk_lc011_lc019 FOREIGN KEY ( lc011_lc019_id )
        REFERENCES lc019_in_field_core ( lc019_lc003_id )
    NOT DEFERRABLE;*/

/*ALTER TABLE lc012_in_field_phone
    ADD CONSTRAINT fk_lc012_lc019 FOREIGN KEY ( lc012_lc019_id )
        REFERENCES lc019_in_field_core ( lc019_lc003_id )
    NOT DEFERRABLE;*/

/*ALTER TABLE lc013_in_field_payments
    ADD CONSTRAINT fk_lc013_lc019 FOREIGN KEY ( lc013_lc019_id )
        REFERENCES lc019_in_field_core ( lc019_lc003_id )
    NOT DEFERRABLE;*/

/*ALTER TABLE lc014_in_field_ip_port
    ADD CONSTRAINT fk_lc014_lc019 FOREIGN KEY ( lc014_lc019_id )
        REFERENCES lc019_in_field_core ( lc019_lc003_id )
    NOT DEFERRABLE;*/

ALTER TABLE lc014_in_field_ip_port
    ADD CONSTRAINT fk_lc014_lc020 FOREIGN KEY ( lc014_lc020_id )
        REFERENCES lc020_ip_types ( lc020_id )
    NOT DEFERRABLE;

/*ALTER TABLE lc016_in_field_num_serie
    ADD CONSTRAINT fk_lc016_lc019 FOREIGN KEY ( lc016_lc019_id )
        REFERENCES lc019_in_field_core ( lc019_lc003_id )
    NOT DEFERRABLE;*/

/*ALTER TABLE lc017_in_field_coordinates
    ADD CONSTRAINT fk_lc017_lc019 FOREIGN KEY ( lc017_lc019_id )
        REFERENCES lc019_in_field_core ( lc019_lc003_id )
    NOT DEFERRABLE;*/

/*ALTER TABLE lc018_in_field_names
    ADD CONSTRAINT fk_lc018_lc019 FOREIGN KEY ( lc019_lc003_id )
        REFERENCES lc019_in_field_core ( lc019_lc003_id )
    NOT DEFERRABLE;*/

/*ALTER TABLE lc019_in_field_core
    ADD CONSTRAINT fk_lc019_in_field_types FOREIGN KEY ( lc019_if_type_pk_id )
        REFERENCES input_field_types ( in_field_type_id )
    NOT DEFERRABLE;*/

/*ALTER TABLE lc019_in_field_core
    ADD CONSTRAINT fk_lc019_lc003 FOREIGN KEY ( lc019_lc003_id )
        REFERENCES lc003_requests ( lc003_id )
    NOT DEFERRABLE;*/

/*ALTER TABLE lc022_oficio_attachment
    ADD CONSTRAINT fk_lc022_lc002 FOREIGN KEY ( lc022_lc002_id )
        REFERENCES lc002_oficios ( lc002_id )
    NOT DEFERRABLE;*/

/*ALTER TABLE lc023_in_field_address
    ADD CONSTRAINT fk_lc023_lc003 FOREIGN KEY ( lc023_lc019_id )
        REFERENCES lc003_requests ( lc003_id )
    NOT DEFERRABLE;*/

ALTER TABLE lc001_diligencias
    ADD CONSTRAINT fk_lc001_lc024_id FOREIGN KEY ( lc001_lc024_id )
        REFERENCES lc024_diligencia_type ( lc024_id )
    NOT DEFERRABLE;


  CREATE OR REPLACE FORCE EDITIONABLE VIEW V001_LECRIM_REQUESTS ("LC003_ID", "LC003_LEC_NUMBER", "LC003_HI_STATE_ID", "LC003_CREATION_DATE", "LC003_FLOW_STATE_ID", "LC003_START_DATE", "LC003_END_DATE", "LC003_IS_DELETED", "LC003_AD_H_NODE_ID", "LC002_OFICIO_XML_ID", "LC002_PROC_NUMBER", "LC019_IN_FIELD_VALUE", "LC019_IN_FIELD_SHOW", "CSP_SHOW", "COD_H_NODE_STR", "IN_FIELD_TYPE_VALUE", "PRIORITY_ID", "PRIORITY_DESC", "USER_CODE", "HI_STATE_SHOW", "FLOW_STATE_SHOW", 
	 CONSTRAINT "PK_V001" PRIMARY KEY ("LC003_ID") DISABLE) AS 
  SELECT
        LC003_REQUESTS.LC003_ID,
        LC003_REQUESTS.LC003_LEC_NUMBER,
        LC003_REQUESTS.LC003_HI_STATE_ID,
        LC003_REQUESTS.LC003_CREATION_DATE,
        LC003_REQUESTS.LC003_FLOW_STATE_ID,
        LC003_REQUESTS.LC003_START_DATE,
        LC003_REQUESTS.LC003_END_DATE,
		LC003_REQUESTS.LC003_IS_DELETED,
		LC003_REQUESTS.LC003_AD_H_NODE_ID,
        LC002_OFICIOS.LC002_OFICIO_XML_ID,
        LC002_OFICIOS.LC002_PROC_NUMBER,
        LC019_IN_FIELD_CORE.LC019_IN_FIELD_VALUE,
        LC019_IN_FIELD_CORE.LC019_IN_FIELD_SHOW,
        CSPS.CSP_SHOW,
        AD_HIERARCHY_NODES.COD_H_NODE_STR,
        INPUT_FIELD_TYPES.IN_FIELD_TYPE_VALUE,
        PRIORITIES.PRIORITY_ID,
        PRIORITIES.PRIORITY_DESC,
		AD_USERS.USER_CODE,
		HI_STATES.HI_STATE_SHOW,
		FLOW_STATES.FLOW_STATE_SHOW
    FROM
        LC003_REQUESTS
        INNER JOIN LC019_IN_FIELD_CORE ON LC003_REQUESTS.LC003_ID = LC019_IN_FIELD_CORE.LC019_LC003_ID
        INNER JOIN LC002_OFICIOS ON LC003_REQUESTS.LC003_LC002_ID = LC002_OFICIOS.LC002_ID
        INNER JOIN CSPS ON LC002_OFICIOS.LC002_CSP_ID = CSPS.CSP_ID
        INNER JOIN AD_HIERARCHY_NODES ON LC003_REQUESTS.LC003_AD_H_NODE_ID = AD_HIERARCHY_NODES.AD_H_NODE_PK_ID
        INNER JOIN LC009_CATALOGUE ON LC003_REQUESTS.LC003_LC009_ID = LC009_ID
        INNER JOIN INPUT_FIELD_TYPES ON LC009_CATALOGUE.LC009_IN_FIELD_TYP_ID = INPUT_FIELD_TYPES.IN_FIELD_TYPE_ID
        INNER JOIN PRIORITIES ON LC003_REQUESTS.LC003_PRIORITY_ID = PRIORITIES.PRIORITY_ID
		INNER JOIN AD_USERS ON LC003_REQUESTS.LC003_CREATE_USER = AD_USERS.AD_USER_PK_ID
		INNER JOIN HI_STATES ON LC003_REQUESTS.LC003_HI_STATE_ID = HI_STATES.HI_STATE_ID
		INNER JOIN FLOW_STATES ON LC003_REQUESTS.LC003_FLOW_STATE_ID = FLOW_STATES.FLOW_STATE_ID;



CREATE OR REPLACE TRIGGER tg_lc001_id BEFORE
    INSERT ON lc001_diligencias
    FOR EACH ROW
    WHEN ( new.lc001_id IS NULL )
BEGIN
    :new.lc001_id := seq_lc001_id.nextval;
END;
/

CREATE OR REPLACE TRIGGER tg_lc002_id BEFORE
    INSERT ON lc002_oficios
    FOR EACH ROW
    WHEN ( new.lc002_id IS NULL )
BEGIN
    :new.lc002_id := seq_lc002_id.nextval;
END;
/

CREATE OR REPLACE TRIGGER tg_lc003_id BEFORE
    INSERT ON lc003_requests
    FOR EACH ROW
    WHEN ( new.lc003_id IS NULL )
BEGIN
    :new.lc003_id := seq_lc003_id.nextval;
END;
/

CREATE OR REPLACE TRIGGER tg_lc005_id BEFORE
    INSERT ON lc005_req_attachments
    FOR EACH ROW
    WHEN ( new.lc005_id IS NULL )
BEGIN
    :new.lc005_id := seq_lc005_id.nextval;
END;
/

CREATE OR REPLACE TRIGGER tg_lc007_id BEFORE
    INSERT ON lc007_historical
    FOR EACH ROW
    WHEN ( new.lc007_id IS NULL )
BEGIN
    :new.lc007_id := seq_lc007_id.nextval;
END;
/

CREATE OR REPLACE TRIGGER tg_lc022_id BEFORE
    INSERT ON lc022_oficio_attachment
    FOR EACH ROW
    WHEN ( new.lc022_id IS NULL )
BEGIN
    :new.lc022_id := seq_lc022_id.nextval;
END;
/