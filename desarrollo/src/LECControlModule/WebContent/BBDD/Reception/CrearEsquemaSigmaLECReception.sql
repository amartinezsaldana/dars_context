CREATE TABLE lc025_responses (
    lc025_id                        NUMBER(19) NOT NULL,
    lc025_lc003_id                  NUMBER(19) NOT NULL,
    lc025_reception_date            TIMESTAMP WITH TIME ZONE NOT NULL,
    lc025_creation_date             DATE NOT NULL,
    lc025_rsp_status_id                    NUMBER(10),
    lc025_rsp_proc_state_id                NUMBER(10),
    lc025_data_type                 NUMBER(10) NOT NULL,
    lc025_additional_other_info     VARCHAR2(500 CHAR),
    lc025_additional_contact_info   VARCHAR2(500 CHAR),
    lc025_filename                  VARCHAR2(255 CHAR) NOT NULL,
    lc025_filepath                  VARCHAR2(255 CHAR),
    lc025_lc027_id                  NUMBER(10) NOT NULL,
    lc025_etsi_type                 NUMBER(10)
    ,
     CONSTRAINT fk_lc025_rsp_status FOREIGN KEY ( lc025_rsp_status_id )
     REFERENCES RESPONSE_STATUS ( RESPONSE_STATUS_ID )
    ,
    CONSTRAINT fk_lc025_rsp_proc_state FOREIGN KEY ( lc025_rsp_proc_state_id )
     REFERENCES RESPONSE_PROCESS_STATE ( RESPONSE_PROCESS_STATE_ID )
)
PARTITION BY RANGE ( lc025_creation_date ) INTERVAL ( numtoyminterval(1,'MONTH') )
        SUBPARTITION BY HASH ( lc025_id )
        --Creamos una particion inicial 
    ( PARTITION lc025_200001
        VALUES LESS THAN ( TO_DATE(' 2000-02-01 00:00:00','YYYY-MM-DD HH24:MI:SS') ) )
;

CREATE UNIQUE INDEX idx_lc025 ON
    lc025_responses (
        lc025_id
    ASC );

ALTER TABLE lc025_responses ADD CONSTRAINT pk_lc025 PRIMARY KEY ( lc025_id );

CREATE TABLE lc026_response_attachments (
    lc026_id                     NUMBER(19) NOT NULL,
    lc026_lc025_id               NUMBER(19) NOT NULL,
    lc026_attachment_path        VARCHAR2(250 CHAR),
    lc026_attachment_file_name   VARCHAR2(250 CHAR),
    CONSTRAINT fk_lc026_lc025 FOREIGN KEY ( lc026_lc025_id )
        REFERENCES lc025_responses ( lc025_id )
)
PARTITION BY REFERENCE(fk_lc026_lc025)
;
ALTER TABLE lc026_response_attachments ADD CONSTRAINT pk_lc026 PRIMARY KEY ( lc026_id );

CREATE TABLE lc027_responses_types (
    lc027_id                 NUMBER(10) NOT NULL,
    lc027_desc               VARCHAR2(255 CHAR),
    lc027_module_id          NUMBER(10),
    lc027_suffix_extension   VARCHAR2(255 CHAR)
);

ALTER TABLE lc027_responses_types ADD CONSTRAINT pk_lc027 PRIMARY KEY ( lc027_id );

CREATE TABLE lc028_response_error_info (
	lc0028_id NUMBER(19) NOT NULL,
    lc0028_lc025_id            NUMBER(19) NOT NULL,
    lc028_error_info           VARCHAR2(500 CHAR),
    lc028_error_contact_info   VARCHAR2(250 CHAR),
    CONSTRAINT fk_lc028_lc0025 FOREIGN KEY ( lc0028_lc025_id )
        REFERENCES lc025_responses ( lc025_id )
)PARTITION BY REFERENCE(fk_lc028_lc0025)
;

ALTER TABLE lc028_response_error_info ADD CONSTRAINT pk_lc028 PRIMARY KEY ( lc0028_id );

ALTER TABLE lc025_responses
    ADD CONSTRAINT fk_lc025_lc027 FOREIGN KEY ( lc025_lc027_id )
        REFERENCES lc027_responses_types ( lc027_id );

/*ALTER TABLE lc026_response_attachments
    ADD CONSTRAINT fk_lc026_lc025 FOREIGN KEY ( lc026_lc025_id )
        REFERENCES lc025_responses ( lc025_id );*/

/*ALTER TABLE lc028_response_error_info
    ADD CONSTRAINT fk_lc028_lc0025 FOREIGN KEY ( lc0028_lc025_id )
        REFERENCES lc025_responses ( lc025_id );*/


CREATE SEQUENCE seq_lc025_id START WITH 1 MAXVALUE 9999999999999999999 NOCACHE ORDER;


CREATE OR REPLACE TRIGGER tg_lc025_id BEFORE
    INSERT ON lc025_Responses
    FOR EACH ROW
    WHEN ( new.lc025_id IS NULL )
BEGIN
    :new.lc025_id := seq_lc025_id.nextval;
END;
/


CREATE SEQUENCE seq_lc026_id START WITH 1 MAXVALUE 9999999999999999999 NOCACHE ORDER;


CREATE OR REPLACE TRIGGER tg_lc026_id BEFORE
    INSERT ON lc026_response_attachments
    FOR EACH ROW
    WHEN ( new.lc026_id IS NULL )
BEGIN
    :new.lc026_id := seq_lc026_id.nextval;
END;
/