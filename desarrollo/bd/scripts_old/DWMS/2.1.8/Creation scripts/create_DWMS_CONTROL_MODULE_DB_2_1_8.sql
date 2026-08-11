--------------------------------------------------------
-- Archivo creado  - jueves-mayo-10-2018   
--------------------------------------------------------
--------------------------------------------------------
--  DDL for Type NUMBER_ARRAY
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TYPE "NUMBER_ARRAY" as table of number;

/
--------------------------------------------------------
--  DDL for Type STRING_ARRAY
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TYPE "STRING_ARRAY" as table of VARCHAR2(255);

/
--------------------------------------------------------
--  DDL for Type T_GROUPS_ARRAY
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TYPE "T_GROUPS_ARRAY" AS TABLE OF VARCHAR2(500 CHAR);

/
--------------------------------------------------------
--  DDL for Table ACCESS_LOG
--------------------------------------------------------

  CREATE TABLE "ACCESS_LOG" 
   (	"ACCESS_LOG_ID" NUMBER, 
	"SILC_USER_ID" NUMBER, 
	"ACCESS_IP" VARCHAR2(25 CHAR), 
	"ACCESS_DATE_TIME" DATE
   ) ;
--------------------------------------------------------
--  DDL for Table ADDITIONAL_ATTACHMENTS
--------------------------------------------------------

  CREATE TABLE "ADDITIONAL_ATTACHMENTS" 
   (	"ADDITIONAL_ATTACHMENT_ID" NUMBER, 
	"ADDITIONAL_ATTACHMENT_PATH" VARCHAR2(255 CHAR), 
	"ADDITIONAL_ATTACHMENT_FILENAME" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table AD_HIERARCHY_NODES
--------------------------------------------------------

  CREATE TABLE "AD_HIERARCHY_NODES" 
   (	"AD_H_NODE_PK_ID" NUMBER GENERATED ALWAYS AS IDENTITY MINVALUE 1 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 CACHE 20 NOORDER  NOCYCLE , 
	"AD_H_NODE_STR" VARCHAR2(500 CHAR), 
	"COD_H_NODE_STR" VARCHAR2(500 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table ADMIN_COMMENTS_HISTORY
--------------------------------------------------------

  CREATE TABLE "ADMIN_COMMENTS_HISTORY" 
   (	"ADM_COMMENT_ID" NUMBER, 
	"SENT_REQUEST_PK_ID" NUMBER, 
	"USER_NAME" VARCHAR2(255 CHAR), 
	"COMMENT_TEXT" VARCHAR2(500 CHAR), 
	"CREATION_DATE" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table AD_USER_HIERARCHY_RELS
--------------------------------------------------------

  CREATE TABLE "AD_USER_HIERARCHY_RELS" 
   (	"USER_ID" NUMBER, 
	"H_NODE_ID" NUMBER
   ) ;
--------------------------------------------------------
--  DDL for Table AD_USERS
--------------------------------------------------------

  CREATE TABLE "AD_USERS" 
   (	"AD_USER_PK_ID" NUMBER, 
	"USER_CODE" VARCHAR2(100 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table AUDIT_ACTIONS
--------------------------------------------------------

  CREATE TABLE "AUDIT_ACTIONS" 
   (	"ACTION_ID" NUMBER, 
	"MODULE_ID" NUMBER, 
	"ACTION_NAME" VARCHAR2(255 CHAR), 
	"ACTION_DESC" VARCHAR2(255 CHAR), 
	"ACTION_SHOW" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table AUDIT_MODULES
--------------------------------------------------------

  CREATE TABLE "AUDIT_MODULES" 
   (	"MODULE_ID" NUMBER, 
	"MODULE_NAME" VARCHAR2(50 CHAR), 
	"MODULE_SHOW" VARCHAR2(50 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table AUDIT_REGISTER
--------------------------------------------------------

  CREATE TABLE "AUDIT_REGISTER" 
   (	"AUDIT_ID" NUMBER, 
	"ACTION_ID" NUMBER, 
	"SENT_REQUEST_ID" NUMBER, 
	"SILC_USER_ID" NUMBER, 
	"AUDIT_DESC" VARCHAR2(255 CHAR), 
	"AUDIT_DATE_TIME" DATE, 
	"CANCEL_REQUEST_ID" NUMBER, 
	"GET_STATUS_REQUEST_ID" NUMBER, 
	"WARRANT_PROCEDURE_NUMBER" VARCHAR2(16 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table CACHE_USER_GROUPS
--------------------------------------------------------

  CREATE TABLE "CACHE_USER_GROUPS" 
   (	"CACHE_USER_GROUPS_ID" NUMBER, 
	"CACHE_USER_NAME" VARCHAR2(255 CHAR), 
	"CACHE_USER_GROUPS" BLOB
   ) ;
--------------------------------------------------------
--  DDL for Table CANCEL_REQUESTS
--------------------------------------------------------

  CREATE TABLE "CANCEL_REQUESTS" 
   (	"CANCEL_REQUEST_ID" NUMBER, 
	"RD_HEADER_ID" VARCHAR2(255 CHAR), 
	"DATA_HEADER_ID" NUMBER, 
	"SENT_REQUEST_ID" NUMBER
   ) ;
--------------------------------------------------------
--  DDL for Table CATALOGUE_REQUESTS
--------------------------------------------------------

  CREATE TABLE "CATALOGUE_REQUESTS" 
   (	"CR_ID" NUMBER, 
	"CATALOGUE_REQUEST_ID" NUMBER, 
	"CATALOGUE_REQUEST_VALUE" VARCHAR2(250 CHAR), 
	"CATALOGUE_REQUEST_SHOW" VARCHAR2(250 CHAR), 
	"IN_FIELD_TYPE_ID" NUMBER, 
	"CATALOGUE_REQUEST_DESC" VARCHAR2(250 CHAR), 
	"SERVICE_ID" NUMBER, 
	"SERVICE_BLOCK_ID" VARCHAR2(1 CHAR), 
	"DATA_CATEGORY_ID" NUMBER, 
	"QUERY_TYPE_ID" NUMBER, 
	"REQ_FIELD_TYPE_ID" NUMBER, 
	"REQ_RSP_DATA_TYPE_ID" NUMBER, 
	"CR_PREALTA" VARCHAR2(250 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table COUNTRIES
--------------------------------------------------------

  CREATE TABLE "COUNTRIES" 
   (	"COUNTRY_CODE" VARCHAR2(2 CHAR), 
	"COUNTRY_NAME" VARCHAR2(50 CHAR), 
	"COUNTRY_ID" NUMBER, 
	"PHONE_CODE" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table COURTS
--------------------------------------------------------

  CREATE TABLE "COURTS" 
   (	"COURT_ID" NUMBER, 
	"COURT_CODE" VARCHAR2(255 CHAR), 
	"COURT_DESC" VARCHAR2(255 CHAR), 
	"COURT_SHOW" VARCHAR2(255 CHAR), 
	"COURT_NUMBER" VARCHAR2(4 CHAR), 
	"COURT_TYPE_ID" NUMBER, 
	"TOWN_ID" NUMBER, 
	"PROVINCE_ID" NUMBER, 
	"FUNCTIONAL_UNIT_CODE" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table COURT_TYPES
--------------------------------------------------------

  CREATE TABLE "COURT_TYPES" 
   (	"COURT_TYPE_ID" NUMBER, 
	"COURT_TYPE_NAME" VARCHAR2(255 CHAR), 
	"COURT_TYPE_CODE" VARCHAR2(255 CHAR), 
	"COURT_INITIALS" VARCHAR2(10 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table CSP_IMPLEMENTS_CR
--------------------------------------------------------

  CREATE TABLE "CSP_IMPLEMENTS_CR" 
   (	"CSP_IMPLEMENTS_CR_ID" NUMBER, 
	"CSP_ID" NUMBER, 
	"CR_ID" NUMBER, 
	"CR_IMPLEMENTED" NUMBER(*,0)
   ) ;
--------------------------------------------------------
--  DDL for Table CSP_IMPLEMENTS_CR_HI1
--------------------------------------------------------

  CREATE TABLE "CSP_IMPLEMENTS_CR_HI1" 
   (	"CSP_IMPLEMENTS_CR_HI1_PK_ID" NUMBER, 
	"CSP_ID" NUMBER, 
	"HI1_CR_ID" NUMBER, 
	"HI1_CR_IMPL" NUMBER(1,0) DEFAULT 0
   ) ;
--------------------------------------------------------
--  DDL for Table CSP_IMPLEMENTS_CSP_CASES
--------------------------------------------------------

  CREATE TABLE "CSP_IMPLEMENTS_CSP_CASES" 
   (	"CSP_IMP_CSP_CASES_PK_ID" NUMBER, 
	"CSP_ROOT_ID" NUMBER, 
	"CSP_RELATED_ID" NUMBER, 
	"CATALOG_REQ_ID" NUMBER, 
	"MODULE_ID" NUMBER
   ) ;
--------------------------------------------------------
--  DDL for Table CSPS
--------------------------------------------------------

  CREATE TABLE "CSPS" 
   (	"CSP_ID" NUMBER, 
	"CSP_DESC" VARCHAR2(255 CHAR), 
	"CSP_SHOW" VARCHAR2(255 CHAR), 
	"CSP_ALIAS" VARCHAR2(255 CHAR), 
	"CSP_HOST_ALIAS" VARCHAR2(255 CHAR), 
	"CSP_HIDDEN" NUMBER(*,0) DEFAULT 1, 
	"CSP_HIDDEN_HI1" NUMBER DEFAULT 1, 
	"CSP_STANDARD" NUMBER, 
	"CSP_ADDRESS" VARCHAR2(500 CHAR), 
	"CSP_STANDARD_HI1" NUMBER, 
	"CSP_HOST_ALIAS_HI1" VARCHAR2(255 CHAR)
   ) ;

   COMMENT ON COLUMN "CSPS"."CSP_STANDARD" IS 'Columna que indica si la operadora es virtual 0 o no 1';
--------------------------------------------------------
--  DDL for Table CSP_STATUS
--------------------------------------------------------

  CREATE TABLE "CSP_STATUS" 
   (	"CSP_STATUS_ID" NUMBER, 
	"CSP_STATUS_VALUE" VARCHAR2(255 CHAR), 
	"CSP_STATUS_SHOW" VARCHAR2(255 CHAR), 
	"CSP_STATUS_DESC" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table DATA_CATEGORIES
--------------------------------------------------------

  CREATE TABLE "DATA_CATEGORIES" 
   (	"DATA_CATEGORY_ID" NUMBER, 
	"DATA_CATEGORY_VALUE" VARCHAR2(50 CHAR), 
	"DATA_CATEGORY_SHOW" VARCHAR2(50 CHAR), 
	"DATA_CATEGORY_DESC" VARCHAR2(250 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table DATA_HEADERS
--------------------------------------------------------

  CREATE TABLE "DATA_HEADERS" 
   (	"DATA_HEADER_ID" NUMBER, 
	"COUNTRY_ID" NUMBER, 
	"REQUEST_NUMBER" VARCHAR2(255 CHAR), 
	"CSP_ID" NUMBER, 
	"TIMESTAMP" VARCHAR2(255 CHAR), 
	"WARRANT_ID" NUMBER
   ) ;
--------------------------------------------------------
--  DDL for Table DB_VERSION
--------------------------------------------------------

  CREATE TABLE "DB_VERSION" 
   (	"DB_VERSION" VARCHAR2(10 BYTE), 
	"DATE_VERSION" DATE
   ) ;
--------------------------------------------------------
--  DDL for Table DILIGENCIAS_PREVIAS
--------------------------------------------------------

  CREATE TABLE "DILIGENCIAS_PREVIAS" 
   (	"DILIG_PREV_ID" NUMBER, 
	"DILIG_PREV_NAME" VARCHAR2(255 CHAR), 
	"COD_GRUPO" VARCHAR2(500 CHAR), 
	"YEAR" NUMBER, 
	"AD_H_NODE_ID" NUMBER
   ) ;
--------------------------------------------------------
--  DDL for Table DWMS_LEGAL_EVIDENCES
--------------------------------------------------------

  CREATE TABLE "DWMS_LEGAL_EVIDENCES" 
   (	"LE_PK_ID" NUMBER, 
	"LE_REFERENCE_NUMBER" VARCHAR2(150 CHAR), 
	"LE_DATE" VARCHAR2(255 CHAR), 
	"LE_STATE_ID" NUMBER, 
	"LE_USER_NAME" VARCHAR2(255 CHAR), 
	"LE_FILE_PATH" VARCHAR2(255 CHAR), 
	"LE_FILE_NAME" VARCHAR2(255 CHAR), 
	"COD_GRUPO" VARCHAR2(500 CHAR), 
	"AD_H_NODE_ID" NUMBER
   ) ;
--------------------------------------------------------
--  DDL for Table DWMS_LEGAL_EVIDENCE_STATE
--------------------------------------------------------

  CREATE TABLE "DWMS_LEGAL_EVIDENCE_STATE" 
   (	"LE_STATE_ID" NUMBER, 
	"LE_STATE_DESCRIPTION" VARCHAR2(150 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table DWMS_LE_PETITIONS
--------------------------------------------------------

  CREATE TABLE "DWMS_LE_PETITIONS" 
   (	"LEP_ID" NUMBER, 
	"LEP_LE_PK_ID" NUMBER, 
	"LEP_SENT_REQUEST_PK_ID" NUMBER
   ) ;
--------------------------------------------------------
--  DDL for Table FILES_WITH_ACK
--------------------------------------------------------

  CREATE TABLE "FILES_WITH_ACK" 
   (	"FILENAME_ID" NUMBER, 
	"FILENAME" VARCHAR2(60 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table FLOW_STATES
--------------------------------------------------------

  CREATE TABLE "FLOW_STATES" 
   (	"FLOW_STATE_ID" NUMBER, 
	"FLOW_STATE_SHOW" VARCHAR2(50 CHAR), 
	"FLOW_STATE_DESC" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table GET_STATUS_REQUESTS
--------------------------------------------------------

  CREATE TABLE "GET_STATUS_REQUESTS" 
   (	"GET_STATUS_REQUEST_ID" NUMBER, 
	"RD_HEADER_ID" VARCHAR2(255 CHAR), 
	"DATA_HEADER_ID" NUMBER, 
	"SENT_REQUEST_ID" NUMBER, 
	"REQUEST_STATUS_ID" NUMBER
   ) ;
--------------------------------------------------------
--  DDL for Table HI_INTEGRATION_STATES
--------------------------------------------------------

  CREATE TABLE "HI_INTEGRATION_STATES" 
   (	"INTEGRATION_REQUESTS_STATE_ID" NUMBER, 
	"REQUEST_STATE_RECEPTION_DATE" VARCHAR2(255 CHAR), 
	"REQUEST_INTEGRATION_ID" NUMBER, 
	"CSP_STATUS_ID" NUMBER, 
	"CSP_MESSAGE" VARCHAR2(500 CHAR), 
	"WMS_STATUS_ID" NUMBER, 
	"WMS_MESSAGE" VARCHAR2(500 CHAR), 
	"MC_STATUS_ID" NUMBER, 
	"MC_MESSAGE" VARCHAR2(500 CHAR), 
	"INTEGRATION_STATE_FILENAME" VARCHAR2(255 CHAR), 
	"INTEGRATION_FILE_PATH" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table HI_REJECTIONS
--------------------------------------------------------

  CREATE TABLE "HI_REJECTIONS" 
   (	"REJECTION_ID" NUMBER, 
	"REJECTION_CAUSE" VARCHAR2(500 CHAR), 
	"HI_REQUEST_ID" NUMBER, 
	"HI_USER_NAME" VARCHAR2(255 CHAR), 
	"CREATION_DATE" VARCHAR2(255 CHAR), 
	"MODULE_ID" NUMBER
   ) ;
--------------------------------------------------------
--  DDL for Table HI_STATES
--------------------------------------------------------

  CREATE TABLE "HI_STATES" 
   (	"HI_STATE_ID" NUMBER, 
	"HI_STATE_SHOW" VARCHAR2(255 CHAR), 
	"HI_STATE_DESC" VARCHAR2(255 CHAR), 
	"HI1_STATE_SHOW" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table HI_STATES_BCK
--------------------------------------------------------

  CREATE TABLE "HI_STATES_BCK" 
   (	"HI_STATES_BCK_TMP_ID" NUMBER, 
	"PK_ID" NUMBER, 
	"HI_STATE_ID" NUMBER, 
	"MODULE_ID" NUMBER
   ) ;
--------------------------------------------------------
--  DDL for Table HISTORICAL_FLOW_STATE
--------------------------------------------------------

  CREATE TABLE "HISTORICAL_FLOW_STATE" 
   (	"HISTORICAL_FLOW_STATE_ID" NUMBER, 
	"HI_REQUEST_ID" NUMBER, 
	"MODULE_ID" NUMBER, 
	"FILE_PATH" VARCHAR2(255 CHAR), 
	"FILE_NAME" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table HI1_CATALOGUE_REQUESTS
--------------------------------------------------------

  CREATE TABLE "HI1_CATALOGUE_REQUESTS" 
   (	"HI1_CATALOGUE_REQUEST_ID" NUMBER, 
	"CR_VALUE" VARCHAR2(255 CHAR), 
	"CR_SHOW" VARCHAR2(255 CHAR), 
	"HI1_FILE_TYPE_ID" NUMBER, 
	"INPUT_FIELD_TYPE_ID" NUMBER, 
	"INTERCEPTION_CRITERIA_ID" NUMBER
   ) ;
--------------------------------------------------------
--  DDL for Table HI1_DELIVERY_AUDIO_TYPE
--------------------------------------------------------

  CREATE TABLE "HI1_DELIVERY_AUDIO_TYPE" 
   (	"HI1_DELIVERY_AUDIO_TYPE_ID" NUMBER, 
	"HI1_DELIVERY_AUDIO_TYPE_SHOW" VARCHAR2(255 CHAR), 
	"HI1_DELIVERY_AUDIO_TYPE_DESC" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table HI1_FILE_TYPES
--------------------------------------------------------

  CREATE TABLE "HI1_FILE_TYPES" 
   (	"HI1_FILE_TYPE_ID" NUMBER(*,0), 
	"HI1_FILE_TYPE_DESC" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table HI1_INPUT_FIELD_TELEPHONY
--------------------------------------------------------

  CREATE TABLE "HI1_INPUT_FIELD_TELEPHONY" 
   (	"HI1_INPUT_FIELD_TELEPHONY_ID" NUMBER, 
	"COUNTRY_ID" NUMBER, 
	"INPUT_FIELD_TELEPHONY_VALUE" VARCHAR2(255 CHAR), 
	"INTERCEPTION_CRITERIA_ID" NUMBER
   ) ;
--------------------------------------------------------
--  DDL for Table HI1_INPUT_FIELD_VALUES
--------------------------------------------------------

  CREATE TABLE "HI1_INPUT_FIELD_VALUES" 
   (	"INPUT_FIELD_ID" NUMBER, 
	"INPUT_FIELD_VALUE" VARCHAR2(255 CHAR), 
	"INTERCEPTION_CRITERIA_ID" NUMBER
   ) ;
--------------------------------------------------------
--  DDL for Table HI1_INTEGRATION_MESSAGES
--------------------------------------------------------

  CREATE TABLE "HI1_INTEGRATION_MESSAGES" 
   (	"HI1_INTEGRATION_MESSAGES_PK_ID" NUMBER, 
	"REQUEST_INTEGRATION_ID" NUMBER, 
	"CSP_MESSAGE" VARCHAR2(500 CHAR), 
	"WMS_MESSAGE" VARCHAR2(500 CHAR), 
	"MC_MESSAGE" VARCHAR2(500 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table HI1_INTERCEPTION_CRITERIA
--------------------------------------------------------

  CREATE TABLE "HI1_INTERCEPTION_CRITERIA" 
   (	"INTERCEPTION_CRITERIA_ID" NUMBER, 
	"INTERCEPTION_CRITERIA_DESC" VARCHAR2(255 CHAR), 
	"INPUT_FIELD_TYPE_VALUE" VARCHAR2(100 CHAR), 
	"INPUT_FIELD_TYPE_DESC" VARCHAR2(255 CHAR), 
	"HI1_REQUEST_TYPE_ID" NUMBER
   ) ;
--------------------------------------------------------
--  DDL for Table HI1_INTERCEPTION_MODE_TYPES
--------------------------------------------------------

  CREATE TABLE "HI1_INTERCEPTION_MODE_TYPES" 
   (	"INTERCEPTION_MODE_ID" NUMBER(*,0), 
	"INTERCEPTION_MODE_DESC" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table HI1_NETWORK_TYPES
--------------------------------------------------------

  CREATE TABLE "HI1_NETWORK_TYPES" 
   (	"NETWORK_ID" NUMBER, 
	"NETWORK_DESC" VARCHAR2(255 CHAR), 
	"NETWORK_SHOW" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table HI1_PRIORITIES
--------------------------------------------------------

  CREATE TABLE "HI1_PRIORITIES" 
   (	"HI1_PRIORITY_ID" NUMBER, 
	"HI1_PRIORITY_DESC" VARCHAR2(255 BYTE)
   ) ;
--------------------------------------------------------
--  DDL for Table HI1_REQUESTS
--------------------------------------------------------

  CREATE TABLE "HI1_REQUESTS" 
   (	"HI1_REQUEST_ID" NUMBER, 
	"START_DATE" VARCHAR2(255 CHAR), 
	"END_DATE" VARCHAR2(255 CHAR), 
	"USER_NAME" VARCHAR2(255 CHAR), 
	"CREATION_DATE" VARCHAR2(255 CHAR), 
	"PRIORITY_ID" NUMBER, 
	"WARRANT_ID" NUMBER, 
	"CSP_ID" NUMBER, 
	"INPUT_FIELD_ID" NUMBER, 
	"CONTACT_INFO" VARCHAR2(255 CHAR), 
	"HI_STATE_ID" NUMBER, 
	"REJECTION_CAUSE" VARCHAR2(500 CHAR), 
	"COD_GRUPO" VARCHAR2(500 CHAR), 
	"DILIG_PREV_ID" NUMBER, 
	"EDITING_USER_NAME" VARCHAR2(255 CHAR), 
	"MODIFICATION_DATE" VARCHAR2(255 CHAR), 
	"HI1_REQUEST_PK_ID" NUMBER, 
	"INTERCEPTION_MODE_ID" NUMBER(20,0), 
	"HI1_FILE_TYPE_ID" NUMBER(*,0), 
	"NETWORK_ID" NUMBER(*,0), 
	"FILE_PATH" VARCHAR2(255 BYTE), 
	"FILE_NAME" VARCHAR2(255 BYTE), 
	"IS_DELETED" NUMBER(1,0) DEFAULT 0, 
	"COMMENTS_TO_ADMIN" VARCHAR2(255 CHAR), 
	"CSP_STATUS_ID" NUMBER, 
	"MC_STATUS_ID" NUMBER, 
	"WMS_STATUS_ID" NUMBER, 
	"REQUEST_ID" VARCHAR2(255 CHAR), 
	"DELIVERY_AUDIO_TYPE_ID" NUMBER, 
	"CSP_MESSAGE" VARCHAR2(255 CHAR), 
	"SOURCE_SYSTEM_ID" NUMBER, 
	"SYSTEM_USERS" BLOB, 
	"LIID" VARCHAR2(255 CHAR), 
	"CR_ID" NUMBER, 
	"LEA_ID" NUMBER, 
	"FLAG_CLOSER" NUMBER, 
	"AD_H_NODE_ID" NUMBER
   ) ;
--------------------------------------------------------
--  DDL for Table HI1_REQUESTS_ORIGINAL_BCK
--------------------------------------------------------

  CREATE TABLE "HI1_REQUESTS_ORIGINAL_BCK" 
   (	"HI1_REQUEST_ID" NUMBER, 
	"START_DATE" VARCHAR2(255 CHAR), 
	"END_DATE" VARCHAR2(255 CHAR), 
	"USER_NAME" VARCHAR2(255 CHAR), 
	"CREATION_DATE" VARCHAR2(255 CHAR), 
	"PRIORITY_ID" NUMBER, 
	"WARRANT_ID" NUMBER, 
	"CSP_ID" NUMBER, 
	"INPUT_FIELD_ID" NUMBER, 
	"CONTACT_INFO" VARCHAR2(255 CHAR), 
	"HI_STATE_ID" NUMBER, 
	"REJECTION_CAUSE" VARCHAR2(500 CHAR), 
	"COD_GRUPO" VARCHAR2(500 CHAR), 
	"DILIG_PREV_ID" NUMBER, 
	"EDITING_USER_NAME" VARCHAR2(255 CHAR), 
	"MODIFICATION_DATE" VARCHAR2(255 CHAR), 
	"HI1_REQUEST_PK_ID" NUMBER, 
	"INTERCEPTION_MODE_ID" NUMBER(20,0), 
	"HI1_FILE_TYPE_ID" NUMBER(*,0), 
	"NETWORK_ID" NUMBER(*,0), 
	"FILE_PATH" VARCHAR2(255 BYTE), 
	"FILE_NAME" VARCHAR2(255 BYTE), 
	"IS_DELETED" NUMBER(1,0) DEFAULT 0, 
	"COMMENTS_TO_ADMIN" VARCHAR2(255 CHAR), 
	"CSP_STATUS_ID" NUMBER, 
	"MC_STATUS_ID" NUMBER, 
	"WMS_STATUS_ID" NUMBER, 
	"REQUEST_ID" VARCHAR2(255 CHAR), 
	"DELIVERY_AUDIO_TYPE_ID" NUMBER, 
	"CSP_MESSAGE" VARCHAR2(255 CHAR), 
	"SOURCE_SYSTEM_ID" NUMBER, 
	"SYSTEM_USERS" BLOB, 
	"LIID" VARCHAR2(255 CHAR), 
	"CR_ID" NUMBER, 
	"LEA_ID" NUMBER, 
	"FLAG_CLOSER" NUMBER, 
	"AD_H_NODE_ID" NUMBER
   ) ;
--------------------------------------------------------
--  DDL for Table HI1_REQUEST_TYPE
--------------------------------------------------------

  CREATE TABLE "HI1_REQUEST_TYPE" 
   (	"HI1_REQUEST_TYPE_ID" NUMBER, 
	"HI1_REQUEST_TYPE_NAME" VARCHAR2(255 BYTE), 
	"HI1_REQUEST_TYPE_ENABLE" NUMBER(1,0)
   ) ;
--------------------------------------------------------
--  DDL for Table INFO_FTP
--------------------------------------------------------

  CREATE TABLE "INFO_FTP" 
   (	"INFO_FTP_ID" NUMBER, 
	"URL_DATA" VARCHAR2(255 CHAR), 
	"PORT_NUMBER" VARCHAR2(255 CHAR), 
	"PROTOCOL" VARCHAR2(255 CHAR), 
	"USER_FTP" VARCHAR2(255 CHAR), 
	"PASS_FTP" VARCHAR2(255 CHAR), 
	"FTP_DESCRIPTION" VARCHAR2(250 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table INFO_PATH
--------------------------------------------------------

  CREATE TABLE "INFO_PATH" 
   (	"INFO_PATH_ID" NUMBER, 
	"INFO_FTP_ID" NUMBER, 
	"PATH_STRING" VARCHAR2(255 CHAR), 
	"PATH_TYPE_ID" NUMBER
   ) ;
--------------------------------------------------------
--  DDL for Table INPUT_FIELD_ADDR_INF
--------------------------------------------------------

  CREATE TABLE "INPUT_FIELD_ADDR_INF" 
   (	"INPUT_FIELD_ADD_INF_ID" NUMBER, 
	"INPUT_FIELD_TYPE_ID" NUMBER, 
	"FLAT_NUMBER" VARCHAR2(255 CHAR), 
	"BUILDING_NAME" VARCHAR2(255 CHAR), 
	"BUILDING_NUMBER" VARCHAR2(255 CHAR), 
	"STREET_NAME" VARCHAR2(255 CHAR), 
	"PO_BOX" VARCHAR2(255 CHAR), 
	"POSTAL_CODE" VARCHAR2(255 CHAR), 
	"PROVINCE_CODE" VARCHAR2(255 CHAR), 
	"TOWN_CODE" VARCHAR2(255 CHAR), 
	"COUNTRY_CODE" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table INPUT_FIELD_AUTH_INF
--------------------------------------------------------

  CREATE TABLE "INPUT_FIELD_AUTH_INF" 
   (	"INPUT_FIELD_AUTH_INF_ID" NUMBER(*,0), 
	"INPUT_FIELD_AUTH_INF_DOCUMENT" VARCHAR2(200 CHAR), 
	"INPUT_FIELD_AUTH_INF_TYPE" VARCHAR2(30 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table INPUT_FIELD_COORDINATES
--------------------------------------------------------

  CREATE TABLE "INPUT_FIELD_COORDINATES" 
   (	"INPUT_FIELD_COORD_ID" NUMBER, 
	"INPUT_FIELD_TYPE_ID" NUMBER, 
	"LATITUDE" VARCHAR2(10 CHAR), 
	"LONGITUDE" VARCHAR2(11 CHAR), 
	"MAP_DATUM" VARCHAR2(12 CHAR), 
	"AZIMUTH" VARCHAR2(3 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table INPUT_FIELD_IP_PORT
--------------------------------------------------------

  CREATE TABLE "INPUT_FIELD_IP_PORT" 
   (	"INPUT_FIELD_IP_PORT_ID" NUMBER, 
	"INPUT_FIELD_TYPE_ID" NUMBER, 
	"IP_V4_BINARY_ADD" VARCHAR2(255 CHAR), 
	"IP_V6_BINARY_ADD" VARCHAR2(255 CHAR), 
	"IP_TEXT_ADD" VARCHAR2(45 CHAR), 
	"PORT_NUMBER" NUMBER(*,0)
   ) ;
--------------------------------------------------------
--  DDL for Table INPUT_FIELD_NAMES
--------------------------------------------------------

  CREATE TABLE "INPUT_FIELD_NAMES" 
   (	"INPUT_FIELD_NAME_ID" NUMBER, 
	"INPUT_FIELD_TYPE_ID" NUMBER DEFAULT 10, 
	"SALUTATION" VARCHAR2(100 CHAR), 
	"SURNAME" VARCHAR2(255 CHAR), 
	"SURNAME_PREFIX" VARCHAR2(100 CHAR), 
	"SURNAME_SUFIX" VARCHAR2(100 CHAR), 
	"MIDDLE_NAMES" VARCHAR2(100 CHAR), 
	"FIRSTNAME" VARCHAR2(255 CHAR), 
	"SECOND_SURNAME" VARCHAR2(255 CHAR), 
	"SECOND_SURNAME_PREFIX" VARCHAR2(100 CHAR), 
	"SECOND_SURNAME_SUFFIX" VARCHAR2(100 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table INPUT_FIELD_NUM_SERIE
--------------------------------------------------------

  CREATE TABLE "INPUT_FIELD_NUM_SERIE" 
   (	"INPUT_FIELD_NUM_SERIE_ID" NUMBER, 
	"INPUT_FIELD_TYPE_ID" NUMBER, 
	"DEVICE_ID_TYPE" VARCHAR2(50 CHAR), 
	"TELEPHONY_DEVICE_ID" VARCHAR2(50 CHAR), 
	"SUBSCRIBER_ID" VARCHAR2(50 CHAR), 
	"NATIONAL_TELEPHONY_DEVICE" VARCHAR2(2 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table INPUT_FIELD_PAYMENTS
--------------------------------------------------------

  CREATE TABLE "INPUT_FIELD_PAYMENTS" 
   (	"INPUT_FIELD_PAYMENT_ID" NUMBER, 
	"INPUT_FIELD_TYPE_ID" NUMBER, 
	"INPUT_FIELD_PAYMENT_METHOD_NUM" VARCHAR2(255 CHAR), 
	"INPUT_FIELD_PAYMENT_AMOUNT" VARCHAR2(255 CHAR), 
	"INPUT_FIELD_PAYMENT_DATE" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table INPUT_FIELDS
--------------------------------------------------------

  CREATE TABLE "INPUT_FIELDS" 
   (	"INPUT_FIELD_ID" NUMBER, 
	"INPUT_FIELD_TYPE_ID" NUMBER, 
	"INPUT_FIELD_VALUE" VARCHAR2(250 CHAR), 
	"FIELD_TYPE_DESC" VARCHAR2(100 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table INPUT_FIELD_TELEPHONY
--------------------------------------------------------

  CREATE TABLE "INPUT_FIELD_TELEPHONY" 
   (	"INPUT_FIELD_TELEPHONY_ID" NUMBER, 
	"INPUT_FIELD_TYPE_ID" NUMBER, 
	"COUNTRY_ID" NUMBER, 
	"INPUT_FIELD_NUMBER" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table INPUT_FIELD_TYPES
--------------------------------------------------------

  CREATE TABLE "INPUT_FIELD_TYPES" 
   (	"IN_FIELD_TYPE_ID" NUMBER, 
	"IN_FIELD_TYPE_VALUE" VARCHAR2(50 CHAR), 
	"IN_FIELD_TYPE_SHOW" VARCHAR2(50 CHAR), 
	"IN_FIELD_TYPE_DESC" VARCHAR2(250 CHAR), 
	"IN_FIELD_TYPE_PREALTA" VARCHAR2(250 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table INT_DEST_SYSTEMS
--------------------------------------------------------

  CREATE TABLE "INT_DEST_SYSTEMS" 
   (	"INT_DEST_SYSTEM_ID" NUMBER, 
	"INT_MC_SYSTEM_PATH" VARCHAR2(255 CHAR), 
	"INT_DEST_SYSTEM_DESC" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table INTEGRATION_SOURCE_SYSTEM
--------------------------------------------------------

  CREATE TABLE "INTEGRATION_SOURCE_SYSTEM" 
   (	"INTEGRATION_SOURCE_SYSTEM_ID" NUMBER, 
	"SOURCE_SYSTEM_SHOW" VARCHAR2(255 CHAR), 
	"SOURCE_SYSTEM_DESC" VARCHAR2(255 CHAR), 
	"LEA_MC_SYSTEM_ID" NUMBER
   ) ;
--------------------------------------------------------
--  DDL for Table INTERC_CRITERIA_NETWORK_RELS
--------------------------------------------------------

  CREATE TABLE "INTERC_CRITERIA_NETWORK_RELS" 
   (	"INTERC_CRIT_NET_RELS_ID" NUMBER, 
	"NETWORK_ID" NUMBER, 
	"INTERC_CRIT_ID" NUMBER
   ) ;
--------------------------------------------------------
--  DDL for Table LEA_DEPARTMENT_MAPPING
--------------------------------------------------------

  CREATE TABLE "LEA_DEPARTMENT_MAPPING" 
   (	"LEA_DEPARTMENT_ID" NUMBER, 
	"USER_ORGANIZATION" VARCHAR2(100 CHAR), 
	"GAITA_LEA_GROUP_NAME" VARCHAR2(200 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table LEAS
--------------------------------------------------------

  CREATE TABLE "LEAS" 
   (	"LEA_ID" NUMBER, 
	"LEA_DESC" VARCHAR2(255 CHAR), 
	"LEA_SHOW" VARCHAR2(255 CHAR), 
	"LEA_ALIAS" VARCHAR2(255 CHAR), 
	"LEA_HI1_ID_PATH_DEFAULT" NUMBER, 
	"LEA_HI1_ID_PATH_INTEGRATION" NUMBER, 
	"LEA_HIA_ID_PATH_DEFAULT" NUMBER, 
	"LEA_HIA_ID_PATH_INTEGRATION" NUMBER, 
	"MODULE_ID" NUMBER, 
	"ROOT_ID" NUMBER, 
	"LEA_HIB_ID_PATH_INTEGRATION" NUMBER, 
	"LEA_HI1_OMV_ID_PATH_INT" NUMBER, 
	"LEA_MC_SYSTEM_ID" NUMBER, 
	"LEA_DEPARTMENT_ID" NUMBER
   ) ;

   COMMENT ON COLUMN "LEAS"."ROOT_ID" IS 'Columna para identificar el supergrupo u organización de la que forma parte un LEA.';
   COMMENT ON COLUMN "LEAS"."LEA_DEPARTMENT_ID" IS 'COLUMNA PARA IDENTIFICAR EL DEPARTAMENTO (ORGANIZACION DEL USUARIO) AL QUE PERTENECE UN LEA';
--------------------------------------------------------
--  DDL for Table MC_STATUS
--------------------------------------------------------

  CREATE TABLE "MC_STATUS" 
   (	"MC_STATUS_ID" NUMBER, 
	"MC_STATUS_VALUE" VARCHAR2(255 CHAR), 
	"MC_STATUS_SHOW" VARCHAR2(255 CHAR), 
	"MC_STATUS_DESC" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table PATH_TYPES
--------------------------------------------------------

  CREATE TABLE "PATH_TYPES" 
   (	"PATH_TYPE_ID" NUMBER, 
	"DESCRIPTION" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table PREALTA_DOCTEXT_DESC
--------------------------------------------------------

  CREATE TABLE "PREALTA_DOCTEXT_DESC" 
   (	"PREALTA_TEXT_ID" NUMBER, 
	"CR_ID" NUMBER, 
	"DOC_TEXT" VARCHAR2(750 CHAR)
   ) ;

   COMMENT ON COLUMN "PREALTA_DOCTEXT_DESC"."DOC_TEXT" IS 'Texto que se usará en el documento word de preAltas para la descripción del mismo.';
--------------------------------------------------------
--  DDL for Table PREALTA_DOCTEXT_TITLE
--------------------------------------------------------

  CREATE TABLE "PREALTA_DOCTEXT_TITLE" 
   (	"PREALTA_TITLE_ID" NUMBER, 
	"INPUT_FIELD_TYPE_ID" NUMBER, 
	"DOC_TEXT_TITLE" VARCHAR2(500 CHAR)
   ) ;

   COMMENT ON COLUMN "PREALTA_DOCTEXT_TITLE"."DOC_TEXT_TITLE" IS 'Titulo que se usará en el documento word de preAltas';
--------------------------------------------------------
--  DDL for Table PREALTA_REQUESTS
--------------------------------------------------------

  CREATE TABLE "PREALTA_REQUESTS" 
   (	"PREALTA_REQUEST_ID" NUMBER, 
	"INPUT_FIELD_ID" NUMBER, 
	"INPUT_FIELD_TYPE_ID" NUMBER, 
	"CSP_ID" NUMBER, 
	"IS_HIA" NUMBER, 
	"START_DATE" VARCHAR2(255 CHAR), 
	"END_DATE" VARCHAR2(255 CHAR), 
	"PREALTA_ID" NUMBER, 
	"CR_ID" NUMBER, 
	"PREALTA_REQUEST_STATE_ID" NUMBER, 
	"COMMENTS_TO_CSP" VARCHAR2(500 CHAR), 
	"COMMENTS_TO_ADMIN" VARCHAR2(500 CHAR), 
	"ADDITIONAL_ATTACHMENT_ID" NUMBER
   ) ;
--------------------------------------------------------
--  DDL for Table PREALTA_REQUEST_STATES
--------------------------------------------------------

  CREATE TABLE "PREALTA_REQUEST_STATES" 
   (	"PREALTA_REQUEST_STATE_ID" NUMBER, 
	"PREALTA_REQUEST_STATE_NAME" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table PREALTAS
--------------------------------------------------------

  CREATE TABLE "PREALTAS" 
   (	"PREALTA_PK_ID" NUMBER, 
	"PREALTA_ID" VARCHAR2(50 CHAR), 
	"CREATION_DATE" VARCHAR2(255 CHAR), 
	"CSP_ID" NUMBER, 
	"COD_GRUPO" VARCHAR2(500 CHAR), 
	"PREALTA_STATE_NAME" VARCHAR2(255 CHAR), 
	"EDITING_USER_NAME" VARCHAR2(255 CHAR), 
	"AD_H_NODE_ID" NUMBER
   ) ;
--------------------------------------------------------
--  DDL for Table PREALTA_STATES
--------------------------------------------------------

  CREATE TABLE "PREALTA_STATES" 
   (	"PREALTA_STATE_ID" NUMBER, 
	"PREALTA_STATE_NAME" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table PRIORITIES
--------------------------------------------------------

  CREATE TABLE "PRIORITIES" 
   (	"PRIORITY_ID" NUMBER, 
	"PRIORITY_DESC" VARCHAR2(255 CHAR), 
	"PRIORITY_CODE_XML" VARCHAR2(10 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table PROCEDURE_TYPES
--------------------------------------------------------

  CREATE TABLE "PROCEDURE_TYPES" 
   (	"PROCEDURE_TYPE_ID" NUMBER, 
	"PROCEDURE_TYPE_DESC" VARCHAR2(255 CHAR), 
	"PROCEDURE_TYPE_SHOW" VARCHAR2(255 CHAR), 
	"PROCEDURE_TYPES_INITIALS" VARCHAR2(10 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table PROVINCES
--------------------------------------------------------

  CREATE TABLE "PROVINCES" 
   (	"PROVINCE_ID" NUMBER, 
	"PROVINCE_NAME" VARCHAR2(50 CHAR), 
	"COUNTRY_ID" NUMBER, 
	"PROVINCE_CODE" VARCHAR2(50 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table QUERY_TYPES
--------------------------------------------------------

  CREATE TABLE "QUERY_TYPES" 
   (	"QUERY_TYPE_ID" NUMBER, 
	"QUERY_TYPE_VALUE" VARCHAR2(50 CHAR), 
	"QUERY_TYPE_SHOW" VARCHAR2(50 CHAR), 
	"QUERY_TYPE_DESC" VARCHAR2(250 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table RECEPTION_MC_SOURCES
--------------------------------------------------------

  CREATE TABLE "RECEPTION_MC_SOURCES" 
   (	"RECEPTION_MC_SOURCE_ID" NUMBER, 
	"INT_DEST_SYSTEM_ID" NUMBER, 
	"INT_DEST_SYSTEM_PATH_CD" NUMBER, 
	"INT_DEST_SYSTEM_PATH_ILC" NUMBER
   ) ;
--------------------------------------------------------
--  DDL for Table REJECTION_CAUSES
--------------------------------------------------------

  CREATE TABLE "REJECTION_CAUSES" 
   (	"REJECTION_CAUSE_ID" NUMBER, 
	"REJECTION_CAUSE_NAME" VARCHAR2(255 CHAR), 
	"REJECTION_CAUSE_CODE" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table REQUEST_FIELD_TYPES
--------------------------------------------------------

  CREATE TABLE "REQUEST_FIELD_TYPES" 
   (	"REQ_FIELD_TYPE_ID" NUMBER, 
	"REQ_FIELD_TYPE_VALUE" VARCHAR2(50 CHAR), 
	"REQ_FIELD_TYPE_SHOW" VARCHAR2(50 CHAR), 
	"REQ_FIELD_TYPE_DESC" VARCHAR2(250 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table REQUEST_RESPONSE_DATA_TYPES
--------------------------------------------------------

  CREATE TABLE "REQUEST_RESPONSE_DATA_TYPES" 
   (	"REQ_RSP_DATA_TYPE_ID" NUMBER, 
	"REQ_RSP_DATA_TYPE_VALUE" VARCHAR2(50 CHAR), 
	"REQ_RSP_DATA_TYPE_SHOW" VARCHAR2(50 CHAR), 
	"REQ_RSP_DATA_TYPE_DESC" VARCHAR2(250 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table REQUEST_STATUS
--------------------------------------------------------

  CREATE TABLE "REQUEST_STATUS" 
   (	"REQUEST_STATUS_ID" NUMBER, 
	"REQUEST_STATUS_NAME" VARCHAR2(255 CHAR), 
	"REQUEST_STATUS_SHOW" VARCHAR2(100 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table ROLE_ACTION_PERMISSIONS
--------------------------------------------------------

  CREATE TABLE "ROLE_ACTION_PERMISSIONS" 
   (	"ROLE_ACTION_PERMISSION_ID" NUMBER, 
	"VALUE" NUMBER, 
	"ROLE_NAME" VARCHAR2(255 CHAR), 
	"ACTION_ATTR_NAME" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table SENT_REQUESTS
--------------------------------------------------------

  CREATE TABLE "SENT_REQUESTS" 
   (	"SENT_REQUEST_PK_ID" NUMBER, 
	"SENT_REQUEST_ID" NUMBER, 
	"CR_ID" NUMBER, 
	"INPUT_FIELD_ID" NUMBER, 
	"START_DATE" VARCHAR2(255 CHAR), 
	"END_DATE" VARCHAR2(255 CHAR), 
	"USER_NAME" VARCHAR2(255 CHAR), 
	"CREATION_DATE" VARCHAR2(255 CHAR), 
	"MODIFICATION_DATE" VARCHAR2(255 CHAR), 
	"RDHI_STATE" NUMBER, 
	"FLOW_STATE_ID" NUMBER, 
	"DATA_HEADER_ID" NUMBER, 
	"PRIORITY_ID" NUMBER, 
	"ADDITIONAL_ATTACHMENT_ID" NUMBER, 
	"BEFORE_REQUEST_ID" VARCHAR2(255 CHAR), 
	"DELIVERY_POINT_HIA" VARCHAR2(255 CHAR), 
	"DELIVERY_POINT_HIB" VARCHAR2(255 CHAR), 
	"RD_HEADER_ID" VARCHAR2(255 CHAR), 
	"COMMENTS" VARCHAR2(500 CHAR), 
	"REQUEST_NUMBER" VARCHAR2(255 CHAR), 
	"COD_GRUPO" VARCHAR2(500 CHAR), 
	"DILIG_PREV_ID" NUMBER, 
	"REJECTION_CAUSE" VARCHAR2(500 CHAR), 
	"EDITING_USER_NAME" VARCHAR2(255 CHAR), 
	"WARRANT_ATTACHMENT_ID" NUMBER, 
	"COMMENTS_TO_ADMIN" VARCHAR2(500 CHAR), 
	"FILEPATH" VARCHAR2(255 CHAR), 
	"FILENAME" VARCHAR2(255 CHAR), 
	"IS_DELETED" NUMBER(1,0) DEFAULT 0, 
	"AD_H_NODE_ID" NUMBER
   ) ;

   COMMENT ON COLUMN "SENT_REQUESTS"."EDITING_USER_NAME" IS 'Columna en la que almacenaremos el id del usuario que este editando actualmente una petición para no permitir que varios usuarios puedan editarla a la vez';
--------------------------------------------------------
--  DDL for Table SERVICE_BLOCKS
--------------------------------------------------------

  CREATE TABLE "SERVICE_BLOCKS" 
   (	"SB_ID" NUMBER, 
	"SERVICE_BLOCK_ID" VARCHAR2(1 CHAR), 
	"SERVICE_BLOCK_VALUE" VARCHAR2(50 CHAR), 
	"SERVICE_BLOCK_SHOW" VARCHAR2(50 CHAR), 
	"SERVICE_BLOCK_DESC" VARCHAR2(250 CHAR), 
	"SERVICE_ID" NUMBER
   ) ;
--------------------------------------------------------
--  DDL for Table SERVICES
--------------------------------------------------------

  CREATE TABLE "SERVICES" 
   (	"SERVICE_ID" NUMBER, 
	"SERVICE_VALUE" VARCHAR2(50 CHAR), 
	"SERVICE_SHOW" VARCHAR2(50 CHAR), 
	"SERVICE_DESC" VARCHAR2(100 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table TOWNS
--------------------------------------------------------

  CREATE TABLE "TOWNS" 
   (	"TOWN_ID" NUMBER, 
	"TOWN_NAME" VARCHAR2(100 CHAR), 
	"HAS_COURT" NUMBER, 
	"TOWN_SHOW" VARCHAR2(100 CHAR), 
	"PROVINCE_CODE" VARCHAR2(50 CHAR), 
	"TOWN_CODE" VARCHAR2(50 CHAR), 
	"TOWN_CODE_XML" VARCHAR2(50 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table USER_ACTIONS
--------------------------------------------------------

  CREATE TABLE "USER_ACTIONS" 
   (	"USER_ACTION_ID" NUMBER, 
	"USER_ACTION_NAME" VARCHAR2(255 CHAR), 
	"USER_ACTION_DESC" VARCHAR2(255 CHAR), 
	"USER_ACTION_ACTIVE" NUMBER, 
	"USER_ACTION_ATTR_NAME" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table USER_REQ_PERMISSIONS
--------------------------------------------------------

  CREATE TABLE "USER_REQ_PERMISSIONS" 
   (	"USER_REQ_PERM_ID" NUMBER, 
	"USER_NAME" VARCHAR2(255 CHAR), 
	"HI_REQUEST_ID" NUMBER, 
	"MODULE_REQ_ID" NUMBER, 
	"VISIBILITY" NUMBER
   ) ;

   COMMENT ON COLUMN "USER_REQ_PERMISSIONS"."VISIBILITY" IS 'Codigo para indicar si la peticion de la tabla puede o no ser vista por un usuario en concreto.';
--------------------------------------------------------
--  DDL for Table WARRANT_ATTACHMENTS
--------------------------------------------------------

  CREATE TABLE "WARRANT_ATTACHMENTS" 
   (	"WARRANT_ATTACHMENT_ID" NUMBER, 
	"WARRANT_ATTACHMENT_PATH" VARCHAR2(255 CHAR), 
	"WARRANT_FILENAME" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table WARRANT_REQUEST_TYPES
--------------------------------------------------------

  CREATE TABLE "WARRANT_REQUEST_TYPES" 
   (	"WARRANT_REQUEST_TYPE_ID" NUMBER, 
	"WARRANT_REQUEST_TYPE_NAME" VARCHAR2(255 CHAR), 
	"WARRANT_REQUEST_TYPE_DESC" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table WARRANTS
--------------------------------------------------------

  CREATE TABLE "WARRANTS" 
   (	"WARRANT_PK_ID" NUMBER, 
	"WARRANT_ID" NUMBER, 
	"WARRANT_ID_XML" VARCHAR2(255 CHAR), 
	"WARRANT_CREATION_DATE" VARCHAR2(255 CHAR), 
	"PROCEDURE_TYPE_ID" NUMBER, 
	"PROCEDURE_NUMBER" VARCHAR2(16 CHAR), 
	"NUM_CONTAINED_REQUESTS" NUMBER, 
	"NUM_REF_INTERNA" VARCHAR2(20 CHAR), 
	"DILIG_PREV_ID" NUMBER, 
	"COURT_ID" NUMBER, 
	"EDITING_USER_NAME" VARCHAR2(255 CHAR), 
	"CSP_ID" NUMBER, 
	"WARRANT_ATTACHMENT_ID" NUMBER, 
	"ORIGINAL_WARRANT_DATE" VARCHAR2(255 CHAR), 
	"WARRANT_STATE_ID" NUMBER, 
	"WARRANT_REQUEST_TYPE_ID" NUMBER, 
	"WARRANT_DOCUMENT_DATE" VARCHAR2(255 CHAR), 
	"IS_DELETED" NUMBER, 
	"LEA_ID" NUMBER
   ) ;

   COMMENT ON COLUMN "WARRANTS"."EDITING_USER_NAME" IS 'Columna en la que almacenaremos el id del usuario que este editando actualmente el mandamiento para no permitir que varios usuarios puedan editarlo a la vez';
--------------------------------------------------------
--  DDL for Table WARRANTS_ORIGINAL_BCK
--------------------------------------------------------

  CREATE TABLE "WARRANTS_ORIGINAL_BCK" 
   (	"WARRANT_PK_ID" NUMBER, 
	"WARRANT_ID" NUMBER, 
	"WARRANT_ID_XML" VARCHAR2(255 CHAR), 
	"WARRANT_CREATION_DATE" VARCHAR2(255 CHAR), 
	"PROCEDURE_TYPE_ID" NUMBER, 
	"PROCEDURE_NUMBER" VARCHAR2(16 CHAR), 
	"NUM_CONTAINED_REQUESTS" NUMBER, 
	"NUM_REF_INTERNA" VARCHAR2(20 CHAR), 
	"DILIG_PREV_ID" NUMBER, 
	"COURT_ID" NUMBER, 
	"EDITING_USER_NAME" VARCHAR2(255 CHAR), 
	"CSP_ID" NUMBER, 
	"WARRANT_ATTACHMENT_ID" NUMBER, 
	"ORIGINAL_WARRANT_DATE" VARCHAR2(255 CHAR), 
	"WARRANT_STATE_ID" NUMBER, 
	"WARRANT_REQUEST_TYPE_ID" NUMBER, 
	"WARRANT_DOCUMENT_DATE" VARCHAR2(255 CHAR), 
	"IS_DELETED" NUMBER, 
	"LEA_ID" NUMBER
   ) ;
--------------------------------------------------------
--  DDL for Table WARRANT_STATES
--------------------------------------------------------

  CREATE TABLE "WARRANT_STATES" 
   (	"WARRANT_STATE_ID" NUMBER, 
	"WARRANT_STATE_NAME" VARCHAR2(255 CHAR), 
	"WARRANT_STATE_DESC" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table WMS_STATUS
--------------------------------------------------------

  CREATE TABLE "WMS_STATUS" 
   (	"WMS_STATUS_ID" NUMBER, 
	"WMS_STATUS_VALUE" VARCHAR2(255 CHAR), 
	"WMS_STATUS_SHOW" VARCHAR2(255 CHAR), 
	"WMS_STATUS_DESC" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Sequence ACCESS_LOG_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "ACCESS_LOG_SEQ"  MINVALUE 0 MAXVALUE 9999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence ADDITIONAL_ATTACHMENTS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "ADDITIONAL_ATTACHMENTS_SEQ"  MINVALUE 0 MAXVALUE 99999999999999999 INCREMENT BY 1 START WITH 77 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence ADMIN_COMMENTS_HISTORY_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "ADMIN_COMMENTS_HISTORY_SEQ"  MINVALUE 0 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 10 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence AD_USERS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "AD_USERS_SEQ"  MINVALUE 1 MAXVALUE 99999999999999 INCREMENT BY 1 START WITH 21 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence AUDIT_REGISTER_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "AUDIT_REGISTER_SEQ"  MINVALUE 0 MAXVALUE 99999999999999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence CACHE_USER_GROUPS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "CACHE_USER_GROUPS_SEQ"  MINVALUE 0 MAXVALUE 9999999999999999 INCREMENT BY 1 START WITH 51 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence CANCEL_REQUESTS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "CANCEL_REQUESTS_SEQ"  MINVALUE 0 MAXVALUE 99999999999999999 INCREMENT BY 1 START WITH 2 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence CATALOGUE_REQUESTS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "CATALOGUE_REQUESTS_SEQ"  MINVALUE 0 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence DATA_CATEGORIES_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "DATA_CATEGORIES_SEQ"  MINVALUE 0 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence DATA_HEADERS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "DATA_HEADERS_SEQ"  MINVALUE 0 MAXVALUE 999999999999999999999999999 INCREMENT BY 1 START WITH 62157 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence DILIG_PREV_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "DILIG_PREV_SEQ"  MINVALUE 1 MAXVALUE 999999999999999999999999999 INCREMENT BY 1 START WITH 344 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence DWMS_LEGAL_EVIDENCES_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "DWMS_LEGAL_EVIDENCES_SEQ"  MINVALUE 1 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 7001 CACHE 1000 NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence DWMS_LE_PETITIONS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "DWMS_LE_PETITIONS_SEQ"  MINVALUE 1 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 7001 CACHE 1000 NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence FILES_WITH_ACK_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "FILES_WITH_ACK_SEQ"  MINVALUE 1 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 36 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence GET_STATUS_REQUESTS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "GET_STATUS_REQUESTS_SEQ"  MINVALUE 0 MAXVALUE 999999999999999999999 INCREMENT BY 1 START WITH 4 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence HI_INTEGRATION_STATES_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "HI_INTEGRATION_STATES_SEQ"  MINVALUE 1 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 3001 CACHE 1000 NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence HI_REJECTIONS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "HI_REJECTIONS_SEQ"  MINVALUE 1 MAXVALUE 999999999999999999999999999 INCREMENT BY 1 START WITH 3 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence HI_STATES_BCK_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "HI_STATES_BCK_SEQ"  MINVALUE 1 MAXVALUE 999999999999999999999999999 INCREMENT BY 1 START WITH 45 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence HISTORICAL_FLOW_STATE_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "HISTORICAL_FLOW_STATE_SEQ"  MINVALUE 1 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 62444 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence HI1_CESSATION_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "HI1_CESSATION_SEQ"  MINVALUE 1 MAXVALUE 999999999999999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence HI1_EXTENSION_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "HI1_EXTENSION_SEQ"  MINVALUE 1 MAXVALUE 999999999999999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence HI1_INPUT_FIELDS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "HI1_INPUT_FIELDS_SEQ"  MINVALUE 1 MAXVALUE 999999999999999999999999999 INCREMENT BY 1 START WITH 273 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence HI1_INTEGRATION_MESSAGES_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "HI1_INTEGRATION_MESSAGES_SEQ"  MINVALUE 1 MAXVALUE 999999999999999999999999999 INCREMENT BY 1 START WITH 7 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence HI1_REQUESTS_PK_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "HI1_REQUESTS_PK_SEQ"  MINVALUE 1 MAXVALUE 999999999999999999999999999 INCREMENT BY 1 START WITH 308 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence HI1_REQUESTS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "HI1_REQUESTS_SEQ"  MINVALUE 1 MAXVALUE 999999 INCREMENT BY 1 START WITH 1000000 NOCACHE  NOORDER  CYCLE   ;
--------------------------------------------------------
--  DDL for Sequence INFO_FTP_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "INFO_FTP_SEQ"  MINVALUE 0 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence INFO_PATH_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "INFO_PATH_SEQ"  MINVALUE 0 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence INPUT_FIELDS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "INPUT_FIELDS_SEQ"  MINVALUE 0 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 62265 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence LEA_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "LEA_SEQ"  MINVALUE 1 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence PREALTA_ID_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "PREALTA_ID_SEQ"  MINVALUE 0 MAXVALUE 999999 INCREMENT BY 1 START WITH 42 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence PREALTA_PK_ID_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "PREALTA_PK_ID_SEQ"  MINVALUE 0 MAXVALUE 999999999999999 INCREMENT BY 1 START WITH 42 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence PREALTA_REQUEST_ID_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "PREALTA_REQUEST_ID_SEQ"  MINVALUE 0 MAXVALUE 999999999999999 INCREMENT BY 1 START WITH 236 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence QUERY_TYPES_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "QUERY_TYPES_SEQ"  MINVALUE 1 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence REQUEST_FIELDS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "REQUEST_FIELDS_SEQ"  MINVALUE 1 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence REQUEST_RESPONSE_DATA_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "REQUEST_RESPONSE_DATA_SEQ"  MINVALUE 1 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence ROLE_ACTION_PERMISSIONS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "ROLE_ACTION_PERMISSIONS_SEQ"  MINVALUE 0 MAXVALUE 9999999999999999 INCREMENT BY 1 START WITH 71 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence SENT_REQUESTS_PK_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "SENT_REQUESTS_PK_SEQ"  MINVALUE 1 MAXVALUE 999999999999999999999999999 INCREMENT BY 1 START WITH 62153 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence SENT_REQUESTS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "SENT_REQUESTS_SEQ"  MINVALUE 1 MAXVALUE 999999 INCREMENT BY 1 START WITH 110 NOCACHE  NOORDER  CYCLE   ;
--------------------------------------------------------
--  DDL for Sequence SERVICE_BLOCKS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "SERVICE_BLOCKS_SEQ"  MINVALUE 1 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence SERVICES_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "SERVICES_SEQ"  MINVALUE 1 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence TOWNS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "TOWNS_SEQ"  MINVALUE 0 MAXVALUE 999999999999999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence USER_REQ_PERMISSIONS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "USER_REQ_PERMISSIONS_SEQ"  MINVALUE 1 MAXVALUE 999999999999999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence WARRANT_ATTACHMENTS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "WARRANT_ATTACHMENTS_SEQ"  MINVALUE 0 MAXVALUE 99999999999999999999 INCREMENT BY 1 START WITH 3954 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence WARRANTS_PK_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "WARRANTS_PK_SEQ"  MINVALUE 1 MAXVALUE 999999999999999999999999999 INCREMENT BY 1 START WITH 3803 NOCACHE  NOORDER  NOCYCLE   ;
--------------------------------------------------------
--  DDL for Sequence WARRANTS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "WARRANTS_SEQ"  MINVALUE 1 MAXVALUE 9999999 INCREMENT BY 1 START WITH 179 NOCACHE  NOORDER  CYCLE   ;
--------------------------------------------------------
--  DDL for Index REJECTION_CAUSES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "REJECTION_CAUSES_PK" ON "REJECTION_CAUSES" ("REJECTION_CAUSE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index WARRANT_PK_ID_ORIG
--------------------------------------------------------

  CREATE UNIQUE INDEX "WARRANT_PK_ID_ORIG" ON "WARRANTS_ORIGINAL_BCK" ("WARRANT_PK_ID") 
  ;
--------------------------------------------------------
--  DDL for Index PRIORITIES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "PRIORITIES_PK" ON "PRIORITIES" ("PRIORITY_ID") 
  ;
--------------------------------------------------------
--  DDL for Index HI1_REQUEST_TYPE_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "HI1_REQUEST_TYPE_PK" ON "HI1_REQUEST_TYPE" ("HI1_REQUEST_TYPE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index REQUEST_RESPONSE_DATA_TYPES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "REQUEST_RESPONSE_DATA_TYPES_PK" ON "REQUEST_RESPONSE_DATA_TYPES" ("REQ_RSP_DATA_TYPE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index AD_HIERARCHY_NODE
--------------------------------------------------------

  CREATE UNIQUE INDEX "AD_HIERARCHY_NODE" ON "AD_HIERARCHY_NODES" ("AD_H_NODE_PK_ID") 
  ;
--------------------------------------------------------
--  DDL for Index HI1_INTERCEPTION_MODE_TYPES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "HI1_INTERCEPTION_MODE_TYPES_PK" ON "HI1_INTERCEPTION_MODE_TYPES" ("INTERCEPTION_MODE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index HI_STATES_BCK_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "HI_STATES_BCK_PK" ON "HI_STATES_BCK" ("HI_STATES_BCK_TMP_ID") 
  ;
--------------------------------------------------------
--  DDL for Index TOWNS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "TOWNS_PK" ON "TOWNS" ("TOWN_ID") 
  ;
--------------------------------------------------------
--  DDL for Index USER_REQ_PERMISSIONS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "USER_REQ_PERMISSIONS_PK" ON "USER_REQ_PERMISSIONS" ("USER_REQ_PERM_ID") 
  ;
--------------------------------------------------------
--  DDL for Index HI1_NETWORK_TYPES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "HI1_NETWORK_TYPES_PK" ON "HI1_NETWORK_TYPES" ("NETWORK_ID") 
  ;
--------------------------------------------------------
--  DDL for Index DATA_CATEGORIES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "DATA_CATEGORIES_PK" ON "DATA_CATEGORIES" ("DATA_CATEGORY_ID") 
  ;
--------------------------------------------------------
--  DDL for Index INPUT_FIELD_AUTH_INF_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "INPUT_FIELD_AUTH_INF_PK" ON "INPUT_FIELD_AUTH_INF" ("INPUT_FIELD_AUTH_INF_ID") 
  ;
--------------------------------------------------------
--  DDL for Index WARRANT_ATTACHMENTS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "WARRANT_ATTACHMENTS_PK" ON "WARRANT_ATTACHMENTS" ("WARRANT_ATTACHMENT_ID") 
  ;
--------------------------------------------------------
--  DDL for Index UK_SERVICE_BLOCK_SERVICES
--------------------------------------------------------

  CREATE UNIQUE INDEX "UK_SERVICE_BLOCK_SERVICES" ON "SERVICE_BLOCKS" ("SERVICE_BLOCK_ID", "SERVICE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index SERVICES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "SERVICES_PK" ON "SERVICES" ("SERVICE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index AUDIT_MODULES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "AUDIT_MODULES_PK" ON "AUDIT_MODULES" ("MODULE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index COUNTRIES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "COUNTRIES_PK" ON "COUNTRIES" ("COUNTRY_ID") 
  ;
--------------------------------------------------------
--  DDL for Index ROLE_ACTION_PERMISSIONS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "ROLE_ACTION_PERMISSIONS_PK" ON "ROLE_ACTION_PERMISSIONS" ("ROLE_ACTION_PERMISSION_ID") 
  ;
--------------------------------------------------------
--  DDL for Index LEAS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "LEAS_PK" ON "LEAS" ("LEA_ID") 
  ;
--------------------------------------------------------
--  DDL for Index MC_STATES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "MC_STATES_PK" ON "MC_STATUS" ("MC_STATUS_ID") 
  ;
--------------------------------------------------------
--  DDL for Index HI1_DELIVERY_AUDIO_TYPE_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "HI1_DELIVERY_AUDIO_TYPE_PK" ON "HI1_DELIVERY_AUDIO_TYPE" ("HI1_DELIVERY_AUDIO_TYPE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index INPUT_FIELDS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "INPUT_FIELDS_PK" ON "INPUT_FIELD_TYPES" ("IN_FIELD_TYPE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index INPUT_FIELD_SIMPLES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "INPUT_FIELD_SIMPLES_PK" ON "INPUT_FIELDS" ("INPUT_FIELD_ID") 
  ;
--------------------------------------------------------
--  DDL for Index RECEPTION_MC_SOURCES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RECEPTION_MC_SOURCES_PK" ON "RECEPTION_MC_SOURCES" ("RECEPTION_MC_SOURCE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index HI1_REQUESTS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "HI1_REQUESTS_PK" ON "HI1_REQUESTS" ("HI1_REQUEST_PK_ID") 
  ;
--------------------------------------------------------
--  DDL for Index PATH_TYPES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "PATH_TYPES_PK" ON "PATH_TYPES" ("PATH_TYPE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index PROVINCE_CODE_UNIQUE
--------------------------------------------------------

  CREATE UNIQUE INDEX "PROVINCE_CODE_UNIQUE" ON "PROVINCES" ("PROVINCE_CODE") 
  ;
--------------------------------------------------------
--  DDL for Index INPUT_FIELD_UTM_COORD_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "INPUT_FIELD_UTM_COORD_PK" ON "INPUT_FIELD_COORDINATES" ("INPUT_FIELD_COORD_ID") 
  ;
--------------------------------------------------------
--  DDL for Index CSPS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "CSPS_PK" ON "CSPS" ("CSP_ID") 
  ;
--------------------------------------------------------
--  DDL for Index HI1_REQUESTS_PK_ORIGINAL
--------------------------------------------------------

  CREATE UNIQUE INDEX "HI1_REQUESTS_PK_ORIGINAL" ON "HI1_REQUESTS_ORIGINAL_BCK" ("HI1_REQUEST_PK_ID") 
  ;
--------------------------------------------------------
--  DDL for Index CSP_ALIAS_UNIQUE
--------------------------------------------------------

  CREATE UNIQUE INDEX "CSP_ALIAS_UNIQUE" ON "CSPS" ("CSP_ALIAS") 
  ;
--------------------------------------------------------
--  DDL for Index COURT_TYPES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "COURT_TYPES_PK" ON "COURT_TYPES" ("COURT_TYPE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index INT_DEST_SYSTEMS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "INT_DEST_SYSTEMS_PK" ON "INT_DEST_SYSTEMS" ("INT_DEST_SYSTEM_ID") 
  ;
--------------------------------------------------------
--  DDL for Index ACCESS_LOG_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "ACCESS_LOG_PK" ON "ACCESS_LOG" ("ACCESS_LOG_ID") 
  ;
--------------------------------------------------------
--  DDL for Index INTEGRATION_REQUESTS_STATE_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "INTEGRATION_REQUESTS_STATE_PK" ON "HI_INTEGRATION_STATES" ("INTEGRATION_REQUESTS_STATE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index CSP_STATES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "CSP_STATES_PK" ON "CSP_STATUS" ("CSP_STATUS_ID") 
  ;
--------------------------------------------------------
--  DDL for Index HI1_INTERCEPTION_CRITERIA_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "HI1_INTERCEPTION_CRITERIA_PK" ON "HI1_INTERCEPTION_CRITERIA" ("INTERCEPTION_CRITERIA_ID") 
  ;
--------------------------------------------------------
--  DDL for Index CANCEL_REQUESTS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "CANCEL_REQUESTS_PK" ON "CANCEL_REQUESTS" ("CANCEL_REQUEST_ID") 
  ;
--------------------------------------------------------
--  DDL for Index PRE_ALTA_STATES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "PRE_ALTA_STATES_PK" ON "PREALTA_STATES" ("PREALTA_STATE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index REQUEST_FIELDS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "REQUEST_FIELDS_PK" ON "REQUEST_FIELD_TYPES" ("REQ_FIELD_TYPE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index PREALTA_REQUESTS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "PREALTA_REQUESTS_PK" ON "PREALTA_REQUESTS" ("PREALTA_REQUEST_ID") 
  ;
--------------------------------------------------------
--  DDL for Index QUERY_TYPES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "QUERY_TYPES_PK" ON "QUERY_TYPES" ("QUERY_TYPE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index INTEGRATION_MSG_SOURCE_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "INTEGRATION_MSG_SOURCE_PK" ON "INTEGRATION_SOURCE_SYSTEM" ("INTEGRATION_SOURCE_SYSTEM_ID") 
  ;
--------------------------------------------------------
--  DDL for Index USER_GROUPS_RELS
--------------------------------------------------------

  CREATE UNIQUE INDEX "USER_GROUPS_RELS" ON "AD_USER_HIERARCHY_RELS" ("USER_ID", "H_NODE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index GST_REQ_DUAL_IDX
--------------------------------------------------------

  CREATE INDEX "GST_REQ_DUAL_IDX" ON "GET_STATUS_REQUESTS" ("SENT_REQUEST_ID", "REQUEST_STATUS_ID") 
  ;
--------------------------------------------------------
--  DDL for Index DWMS_LEGAL_EVIDENCES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "DWMS_LEGAL_EVIDENCES_PK" ON "DWMS_LEGAL_EVIDENCES" ("LE_PK_ID") 
  ;
--------------------------------------------------------
--  DDL for Index HI1_FILE_TYPES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "HI1_FILE_TYPES_PK" ON "HI1_FILE_TYPES" ("HI1_FILE_TYPE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index SERVICE_BLOCK_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "SERVICE_BLOCK_PK" ON "SERVICE_BLOCKS" ("SB_ID") 
  ;
--------------------------------------------------------
--  DDL for Index HI1_INPUT_FIELD_TELEPHONY_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "HI1_INPUT_FIELD_TELEPHONY_PK" ON "HI1_INPUT_FIELD_TELEPHONY" ("HI1_INPUT_FIELD_TELEPHONY_ID") 
  ;
--------------------------------------------------------
--  DDL for Index DATA_HEADERS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "DATA_HEADERS_PK" ON "DATA_HEADERS" ("DATA_HEADER_ID") 
  ;
--------------------------------------------------------
--  DDL for Index HI1_INTEGRATION_MESSAGES_PK_ID
--------------------------------------------------------

  CREATE UNIQUE INDEX "HI1_INTEGRATION_MESSAGES_PK_ID" ON "HI1_INTEGRATION_MESSAGES" ("HI1_INTEGRATION_MESSAGES_PK_ID") 
  ;
--------------------------------------------------------
--  DDL for Index HI1_INPUT_FIELD_VALUES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "HI1_INPUT_FIELD_VALUES_PK" ON "HI1_INPUT_FIELD_VALUES" ("INPUT_FIELD_ID") 
  ;
--------------------------------------------------------
--  DDL for Index SUBCASES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "SUBCASES_PK" ON "DILIGENCIAS_PREVIAS" ("DILIG_PREV_ID") 
  ;
--------------------------------------------------------
--  DDL for Index FLOW_STATES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "FLOW_STATES_PK" ON "FLOW_STATES" ("FLOW_STATE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index USER_REQ_PERM_IDX
--------------------------------------------------------

  CREATE INDEX "USER_REQ_PERM_IDX" ON "USER_REQ_PERMISSIONS" ("HI_REQUEST_ID", "MODULE_REQ_ID", "USER_NAME", "VISIBILITY") 
  ;
--------------------------------------------------------
--  DDL for Index WARRANT_ID_XML_UNIQUE
--------------------------------------------------------

  CREATE UNIQUE INDEX "WARRANT_ID_XML_UNIQUE" ON "WARRANTS" ("WARRANT_ID_XML") 
  ;
--------------------------------------------------------
--  DDL for Index HI1_STATES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "HI1_STATES_PK" ON "HI_STATES" ("HI_STATE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index CSP_IMPLEMENTS_CR_HI1_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "CSP_IMPLEMENTS_CR_HI1_PK" ON "CSP_IMPLEMENTS_CR_HI1" ("CSP_IMPLEMENTS_CR_HI1_PK_ID") 
  ;
--------------------------------------------------------
--  DDL for Index DWMS_LEGAL_EVIDENCE_STATEE_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "DWMS_LEGAL_EVIDENCE_STATEE_PK" ON "DWMS_LEGAL_EVIDENCE_STATE" ("LE_STATE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index PROCEDURE_TYPES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "PROCEDURE_TYPES_PK" ON "PROCEDURE_TYPES" ("PROCEDURE_TYPE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index INPUT_FIELD_IP_PORT_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "INPUT_FIELD_IP_PORT_PK" ON "INPUT_FIELD_IP_PORT" ("INPUT_FIELD_IP_PORT_ID") 
  ;
--------------------------------------------------------
--  DDL for Index INPUT_FIELD_NAMES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "INPUT_FIELD_NAMES_PK" ON "INPUT_FIELD_NAMES" ("INPUT_FIELD_NAME_ID") 
  ;
--------------------------------------------------------
--  DDL for Index INFO_FTP_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "INFO_FTP_PK" ON "INFO_FTP" ("INFO_FTP_ID") 
  ;
--------------------------------------------------------
--  DDL for Index CACHE_USER_GROUPS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "CACHE_USER_GROUPS_PK" ON "CACHE_USER_GROUPS" ("CACHE_USER_GROUPS_ID") 
  ;
--------------------------------------------------------
--  DDL for Index PREALTA_REQUEST_STATES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "PREALTA_REQUEST_STATES_PK" ON "PREALTA_REQUEST_STATES" ("PREALTA_REQUEST_STATE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index CATALOGUE_REQUESTS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "CATALOGUE_REQUESTS_PK" ON "CATALOGUE_REQUESTS" ("CR_ID") 
  ;
--------------------------------------------------------
--  DDL for Index USER_ACTIONS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "USER_ACTIONS_PK" ON "USER_ACTIONS" ("USER_ACTION_ID") 
  ;
--------------------------------------------------------
--  DDL for Index WARRANT_STATES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "WARRANT_STATES_PK" ON "WARRANT_STATES" ("WARRANT_STATE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index FILES_WITH_ACK_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "FILES_WITH_ACK_PK" ON "FILES_WITH_ACK" ("FILENAME_ID") 
  ;
--------------------------------------------------------
--  DDL for Index INPUT_FIELD_PAYMENTS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "INPUT_FIELD_PAYMENTS_PK" ON "INPUT_FIELD_PAYMENTS" ("INPUT_FIELD_PAYMENT_ID") 
  ;
--------------------------------------------------------
--  DDL for Index TOWN_CODE_UNIQUE
--------------------------------------------------------

  CREATE UNIQUE INDEX "TOWN_CODE_UNIQUE" ON "TOWNS" ("TOWN_CODE_XML") 
  ;
--------------------------------------------------------
--  DDL for Index HI1_PRIORITIES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "HI1_PRIORITIES_PK" ON "HI1_PRIORITIES" ("HI1_PRIORITY_ID") 
  ;
--------------------------------------------------------
--  DDL for Index NR_INTERNA_UNIQUE
--------------------------------------------------------

  CREATE UNIQUE INDEX "NR_INTERNA_UNIQUE" ON "WARRANTS" ("NUM_REF_INTERNA") 
  ;
--------------------------------------------------------
--  DDL for Index WARRANT_REQUEST_TYPES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "WARRANT_REQUEST_TYPES_PK" ON "WARRANT_REQUEST_TYPES" ("WARRANT_REQUEST_TYPE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index HISTORICAL_FLOW_STATE_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "HISTORICAL_FLOW_STATE_PK" ON "HISTORICAL_FLOW_STATE" ("HISTORICAL_FLOW_STATE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index PREALTAS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "PREALTAS_PK" ON "PREALTAS" ("PREALTA_PK_ID") 
  ;
--------------------------------------------------------
--  DDL for Index REQUESTS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "REQUESTS_PK" ON "SENT_REQUESTS" ("SENT_REQUEST_PK_ID") 
  ;
--------------------------------------------------------
--  DDL for Index WMS_STATE_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "WMS_STATE_PK" ON "WMS_STATUS" ("WMS_STATUS_ID") 
  ;
--------------------------------------------------------
--  DDL for Index AD_USERS
--------------------------------------------------------

  CREATE UNIQUE INDEX "AD_USERS" ON "AD_USERS" ("AD_USER_PK_ID") 
  ;
--------------------------------------------------------
--  DDL for Index DWMS_LE_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "DWMS_LE_PK" ON "DWMS_LE_PETITIONS" ("LEP_ID") 
  ;
--------------------------------------------------------
--  DDL for Index INTERC_CRITERIA_NETWORK_RE_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "INTERC_CRITERIA_NETWORK_RE_PK" ON "INTERC_CRITERIA_NETWORK_RELS" ("INTERC_CRIT_NET_RELS_ID") 
  ;
--------------------------------------------------------
--  DDL for Index COURTS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "COURTS_PK" ON "COURTS" ("COURT_ID") 
  ;
--------------------------------------------------------
--  DDL for Index AUDIT_ACTIONS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "AUDIT_ACTIONS_PK" ON "AUDIT_ACTIONS" ("ACTION_ID") 
  ;
--------------------------------------------------------
--  DDL for Index INPUT_FIELD_ADD_INF_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "INPUT_FIELD_ADD_INF_PK" ON "INPUT_FIELD_ADDR_INF" ("INPUT_FIELD_ADD_INF_ID") 
  ;
--------------------------------------------------------
--  DDL for Index UNIQUE_CSP_CR
--------------------------------------------------------

  CREATE UNIQUE INDEX "UNIQUE_CSP_CR" ON "CSP_IMPLEMENTS_CR" ("CSP_ID", "CR_ID") 
  ;
--------------------------------------------------------
--  DDL for Index TABLE1_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "TABLE1_PK" ON "AUDIT_REGISTER" ("AUDIT_ID") 
  ;
--------------------------------------------------------
--  DDL for Index CSP_IMPLEMENTS_CR_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "CSP_IMPLEMENTS_CR_PK" ON "CSP_IMPLEMENTS_CR" ("CSP_IMPLEMENTS_CR_ID") 
  ;
--------------------------------------------------------
--  DDL for Index INFO_PATH_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "INFO_PATH_PK" ON "INFO_PATH" ("INFO_PATH_ID") 
  ;
--------------------------------------------------------
--  DDL for Index INPUT_FIELD_TELEPHONY_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "INPUT_FIELD_TELEPHONY_PK" ON "INPUT_FIELD_TELEPHONY" ("INPUT_FIELD_TELEPHONY_ID") 
  ;
--------------------------------------------------------
--  DDL for Index REQUEST_STATUS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "REQUEST_STATUS_PK" ON "REQUEST_STATUS" ("REQUEST_STATUS_ID") 
  ;
--------------------------------------------------------
--  DDL for Index INPUT_FIELD_TEL_DEV_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "INPUT_FIELD_TEL_DEV_PK" ON "INPUT_FIELD_NUM_SERIE" ("INPUT_FIELD_NUM_SERIE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index GET_STATUS_REQUESTS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "GET_STATUS_REQUESTS_PK" ON "GET_STATUS_REQUESTS" ("GET_STATUS_REQUEST_ID") 
  ;
--------------------------------------------------------
--  DDL for Index HI1_REJECTIONS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "HI1_REJECTIONS_PK" ON "HI_REJECTIONS" ("REJECTION_ID") 
  ;
--------------------------------------------------------
--  DDL for Index HI1_CATALOGUE_REQUEST_ID_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "HI1_CATALOGUE_REQUEST_ID_PK" ON "HI1_CATALOGUE_REQUESTS" ("HI1_CATALOGUE_REQUEST_ID") 
  ;
--------------------------------------------------------
--  DDL for Index ADM_COMMENT_ID_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "ADM_COMMENT_ID_PK" ON "ADMIN_COMMENTS_HISTORY" ("ADM_COMMENT_ID") 
  ;
--------------------------------------------------------
--  DDL for Index WARRANTS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "WARRANTS_PK" ON "WARRANTS" ("WARRANT_PK_ID") 
  ;
--------------------------------------------------------
--  DDL for Index PROVINCES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "PROVINCES_PK" ON "PROVINCES" ("PROVINCE_ID") 
  ;
--------------------------------------------------------
--  DDL for Trigger ACCESS_LOG_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "ACCESS_LOG_TRG_AI" 
  before insert on ACCESS_LOG     
  for each row
begin   
  if (:NEW.ACCESS_LOG_ID is null or :NEW.ACCESS_LOG_ID = '0') then 
    :new.ACCESS_LOG_ID := ACCESS_LOG_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "ACCESS_LOG_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger ADDITIONAL_ATTACHMENTS_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "ADDITIONAL_ATTACHMENTS_TRG_AI" 
  before insert ON ADDITIONAL_ATTACHMENTS     
  for each row
begin   
  if (:NEW.ADDITIONAL_ATTACHMENT_ID is null or :NEW.ADDITIONAL_ATTACHMENT_ID = '0') then 
    :new.ADDITIONAL_ATTACHMENT_ID := ADDITIONAL_ATTACHMENTS_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "ADDITIONAL_ATTACHMENTS_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger ADMIN_COMMENTS_HISTORY_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "ADMIN_COMMENTS_HISTORY_TRG_AI" 
  before insert on ADMIN_COMMENTS_HISTORY         
  for each row
begin   
  if (:NEW.ADM_COMMENT_ID  is null or :NEW.ADM_COMMENT_ID  = '0') then 
    :new.ADM_COMMENT_ID  := ADMIN_COMMENTS_HISTORY_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "ADMIN_COMMENTS_HISTORY_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger AD_USERS_TGR_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "AD_USERS_TGR_AI" 
  before insert on AD_USERS         
  for each row
begin   
  if (:NEW.AD_USER_PK_ID is null or :NEW.AD_USER_PK_ID = '0') then 
    :new.AD_USER_PK_ID := AD_USERS_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "AD_USERS_TGR_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger AUDIT_REGISTER_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "AUDIT_REGISTER_TRG_AI" 
  before insert on AUDIT_REGISTER     
  for each row
begin   
  if (:NEW.AUDIT_ID is null or :NEW.AUDIT_ID = '0') then 
    :new.AUDIT_ID := AUDIT_REGISTER_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "AUDIT_REGISTER_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger CACHE_USER_GROUPS_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "CACHE_USER_GROUPS_TRG_AI" 
  before insert on CACHE_USER_GROUPS         
  for each row
begin   
  if (:NEW.CACHE_USER_GROUPS_ID is null or :NEW.CACHE_USER_GROUPS_ID = '0') then 
    :new.CACHE_USER_GROUPS_ID := CACHE_USER_GROUPS_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "CACHE_USER_GROUPS_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger CANCEL_REQUESTS_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "CANCEL_REQUESTS_TRG_AI" 
  before insert on CANCEL_REQUESTS        
  for each row
begin   
  if (:NEW.CANCEL_REQUEST_ID is null or :NEW.CANCEL_REQUEST_ID = '0') then 
    :new.CANCEL_REQUEST_ID := CANCEL_REQUESTS_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "CANCEL_REQUESTS_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger CATALOGUE_REQUESTS_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "CATALOGUE_REQUESTS_TRG_AI" 
  before insert on CATALOGUE_REQUESTS         
  for each row
begin   
  if (:NEW.CR_ID is null or :NEW.CR_ID = '0') then 
    :new.CR_ID := CATALOGUE_REQUESTS_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "CATALOGUE_REQUESTS_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger DATA_CATEGORIES_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "DATA_CATEGORIES_TRG_AI" 
  before insert on DATA_CATEGORIES         
  for each row
begin   
  if (:NEW.DATA_CATEGORY_ID is null or :NEW.DATA_CATEGORY_ID = '0') then 
    :new.DATA_CATEGORY_ID := DATA_CATEGORIES_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "DATA_CATEGORIES_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger DATA_HEADERS_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "DATA_HEADERS_TRG_AI" 
  before insert ON DATA_HEADERS     
  for each row
begin   
  if (:NEW.DATA_HEADER_ID is null or :NEW.DATA_HEADER_ID = '0') then 
    :new.DATA_HEADER_ID := DATA_HEADERS_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "DATA_HEADERS_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger DILIG_PREV_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "DILIG_PREV_TRG_AI" 
  before insert on DILIGENCIAS_PREVIAS     
  for each row
begin   
  if (:NEW.DILIG_PREV_ID is null or :NEW.DILIG_PREV_ID = '0') then 
    :new.DILIG_PREV_ID := DILIG_PREV_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "DILIG_PREV_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger DWMS_LEGAL_EVIDENCES_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "DWMS_LEGAL_EVIDENCES_AI" 
	before insert ON DWMS_LEGAL_EVIDENCES 
	  	for each row 
	  	begin  
		  	if (:NEW.LE_PK_ID is null or :NEW.LE_PK_ID = '0') then
		  	:new.LE_PK_ID := DWMS_LEGAL_EVIDENCES_SEQ.nextval;
		end if;
	end;
/
ALTER TRIGGER "DWMS_LEGAL_EVIDENCES_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger DWMS_LE_PETITIONS_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "DWMS_LE_PETITIONS_AI" 
	before insert ON DWMS_LE_PETITIONS 
	  	for each row 
	  	begin  
		  	if (:NEW.LEP_ID is null or :NEW.LEP_ID = '0') then
		  	:new.LEP_ID := DWMS_LE_PETITIONS_SEQ.nextval;
		end if;
	end;
/
ALTER TRIGGER "DWMS_LE_PETITIONS_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger FILES_WITH_ACK_TRIGGER
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "FILES_WITH_ACK_TRIGGER" 
BEFORE INSERT
ON FILES_WITH_ACK 
REFERENCING NEW AS New OLD AS Old
FOR EACH ROW
begin   
  if (:NEW.FILENAME_ID is null or :NEW.FILENAME_ID = '0') then 
    :new.FILENAME_ID := FILES_WITH_ACK_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "FILES_WITH_ACK_TRIGGER" ENABLE;
--------------------------------------------------------
--  DDL for Trigger GET_STATUS_REQUESTS_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "GET_STATUS_REQUESTS_TRG_AI" 
  before insert on GET_STATUS_REQUESTS        
  for each row
begin   
  if (:NEW.GET_STATUS_REQUEST_ID is null or :NEW.GET_STATUS_REQUEST_ID = '0') then 
    :new.GET_STATUS_REQUEST_ID := GET_STATUS_REQUESTS_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "GET_STATUS_REQUESTS_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger HI_INTEGR_STATES_ID_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "HI_INTEGR_STATES_ID_TRG_AI" 
  before insert on "HI_INTEGRATION_STATES"        
  for each row
begin   
  if (:NEW.INTEGRATION_REQUESTS_STATE_ID is null or :NEW.INTEGRATION_REQUESTS_STATE_ID = '0') then 
    :new.INTEGRATION_REQUESTS_STATE_ID := HI_INTEGRATION_STATES_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "HI_INTEGR_STATES_ID_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger HI_REJECTIONS_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "HI_REJECTIONS_TRG_AI" 
  before insert on HI_REJECTIONS     
  for each row
begin   
  if (:NEW.REJECTION_ID is null or :NEW.REJECTION_ID = '0') then 
    :new.REJECTION_ID := HI_REJECTIONS_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "HI_REJECTIONS_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger HI_STATES_BCK_TMP_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "HI_STATES_BCK_TMP_AI" 
   before insert on "HI_STATES_BCK" 
   for each row 
begin  
   if inserting then 
      if (:NEW."HI_STATES_BCK_TMP_ID" is null or :NEW."HI_STATES_BCK_TMP_ID" = '0') then 
         select HI_STATES_BCK_SEQ.nextval into :NEW."HI_STATES_BCK_TMP_ID" from dual; 
      end if; 
   end if; 
end;
/
ALTER TRIGGER "HI_STATES_BCK_TMP_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger HISTORICAL_FLOW_STATE_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "HISTORICAL_FLOW_STATE_AI" before insert ON HISTORICAL_FLOW_STATE for each row begin  if (:NEW.HISTORICAL_FLOW_STATE_ID is null or :NEW.HISTORICAL_FLOW_STATE_ID = '0') then     :new.HISTORICAL_FLOW_STATE_ID := HISTORICAL_FLOW_STATE_SEQ.nextval;  end if;end;
/
ALTER TRIGGER "HISTORICAL_FLOW_STATE_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger HI1_INPUT_FIELD_VALUE_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "HI1_INPUT_FIELD_VALUE_TRG_AI" 
  before insert on HI1_INPUT_FIELD_VALUES        
  for each row
begin   
  if (:NEW.INPUT_FIELD_ID is null or :NEW.INPUT_FIELD_ID = '0') then 
    :new.INPUT_FIELD_ID := HI1_INPUT_FIELDS_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "HI1_INPUT_FIELD_VALUE_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger HI1_INTEGRATION_MESSAGES_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "HI1_INTEGRATION_MESSAGES_AI" 
   before insert on "HI1_INTEGRATION_MESSAGES" 
   for each row 
begin  
   if inserting then 
      if (:NEW."HI1_INTEGRATION_MESSAGES_PK_ID" is null or :NEW."HI1_INTEGRATION_MESSAGES_PK_ID" = '0') then 
         select HI1_INTEGRATION_MESSAGES_SEQ.nextval into :NEW."HI1_INTEGRATION_MESSAGES_PK_ID" from dual; 
      end if; 
   end if; 
end;
/
ALTER TRIGGER "HI1_INTEGRATION_MESSAGES_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger HI1_REQUESTS_PK_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "HI1_REQUESTS_PK_TRG_AI" 
  before insert on HI1_REQUESTS     
  for each row
begin   
  if (:NEW.HI1_REQUEST_PK_ID is null or :NEW.HI1_REQUEST_PK_ID = '0') then 
    :new.HI1_REQUEST_PK_ID := HI1_REQUESTS_PK_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "HI1_REQUESTS_PK_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger HI1_REQUESTS_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "HI1_REQUESTS_TRG_AI" 
  before insert on HI1_REQUESTS     
  for each row
begin   
  if (:NEW.HI1_REQUEST_ID is null or :NEW.HI1_REQUEST_ID = '0') then 
    :new.HI1_REQUEST_ID := HI1_REQUESTS_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "HI1_REQUESTS_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger HI1_TELEPHONY_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "HI1_TELEPHONY_TRG_AI" 
  before insert on HI1_INPUT_FIELD_TELEPHONY     
  for each row
begin   
  if (:NEW.HI1_INPUT_FIELD_TELEPHONY_ID is null or :NEW.HI1_INPUT_FIELD_TELEPHONY_ID = '0') then 
    :new.HI1_INPUT_FIELD_TELEPHONY_ID := HI1_INPUT_FIELDS_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "HI1_TELEPHONY_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger INFO_FTP_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "INFO_FTP_TRG_AI" 
  before insert on INFO_FTP         
  for each row
begin   
  if (:NEW.INFO_FTP_ID  is null or :NEW.INFO_FTP_ID  = '0') then 
    :new.INFO_FTP_ID  := INFO_FTP_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "INFO_FTP_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger INFO_PATH_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "INFO_PATH_TRG_AI" 
  before insert on INFO_PATH         
  for each row
begin   
  if (:NEW.INFO_PATH_ID  is null or :NEW.INFO_PATH_ID  = '0') then 
    :new.INFO_PATH_ID  := INFO_PATH_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "INFO_PATH_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger INPUT_FIELD_ADDR_INF_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "INPUT_FIELD_ADDR_INF_TRG_AI" 
BEFORE INSERT
ON INPUT_FIELD_ADDR_INF 
REFERENCING NEW AS NEW OLD AS OLD
FOR EACH ROW
begin   
  if (:NEW.INPUT_FIELD_ADD_INF_ID is null or :NEW.INPUT_FIELD_ADD_INF_ID = '0') then 
    :new.INPUT_FIELD_ADD_INF_ID := INPUT_FIELDS_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "INPUT_FIELD_ADDR_INF_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger INPUT_FIELD_AUTH_INF_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "INPUT_FIELD_AUTH_INF_TRG_AI" 
BEFORE INSERT
ON INPUT_FIELD_AUTH_INF 
REFERENCING NEW AS NEW OLD AS OLD
FOR EACH ROW
begin   
  if (:NEW.INPUT_FIELD_AUTH_INF_ID is null or :NEW.INPUT_FIELD_AUTH_INF_ID = '0') then 
    :new.INPUT_FIELD_AUTH_INF_ID := INPUT_FIELDS_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "INPUT_FIELD_AUTH_INF_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger INPUT_FIELD_COORDINATES_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "INPUT_FIELD_COORDINATES_TRG_AI" 
BEFORE INSERT
ON INPUT_FIELD_COORDINATES 
REFERENCING NEW AS NEW OLD AS OLD
FOR EACH ROW
begin   
  if (:NEW.INPUT_FIELD_COORD_ID is null or :NEW.INPUT_FIELD_COORD_ID = '0') then 
    :new.INPUT_FIELD_COORD_ID := INPUT_FIELDS_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "INPUT_FIELD_COORDINATES_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger INPUT_FIELD_IP_PORT_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "INPUT_FIELD_IP_PORT_TRG_AI" 
BEFORE INSERT
ON INPUT_FIELD_IP_PORT 
REFERENCING NEW AS NEW OLD AS OLD
FOR EACH ROW
begin   
  if (:NEW.INPUT_FIELD_IP_PORT_ID is null or :NEW.INPUT_FIELD_IP_PORT_ID = '0') then 
    :new.INPUT_FIELD_IP_PORT_ID := INPUT_FIELDS_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "INPUT_FIELD_IP_PORT_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger INPUT_FIELD_NAMES_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "INPUT_FIELD_NAMES_TRG_AI" 
BEFORE INSERT
ON INPUT_FIELD_NAMES 
REFERENCING NEW AS NEW OLD AS OLD
FOR EACH ROW
begin   
  if (:NEW.INPUT_FIELD_NAME_ID is null or :NEW.INPUT_FIELD_NAME_ID = '0') then 
    :new.INPUT_FIELD_NAME_ID := INPUT_FIELDS_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "INPUT_FIELD_NAMES_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger INPUT_FIELD_NUM_SERIE_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "INPUT_FIELD_NUM_SERIE_TRG_AI" 
BEFORE INSERT
ON INPUT_FIELD_NUM_SERIE 
REFERENCING NEW AS NEW OLD AS OLD
FOR EACH ROW
begin   
  if (:NEW.INPUT_FIELD_NUM_SERIE_ID is null or :NEW.INPUT_FIELD_NUM_SERIE_ID = '0') then 
    :new.INPUT_FIELD_NUM_SERIE_ID := INPUT_FIELDS_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "INPUT_FIELD_NUM_SERIE_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger INPUT_FIELD_PAYMENT_ID
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "INPUT_FIELD_PAYMENT_ID" 
BEFORE INSERT
ON INPUT_FIELD_PAYMENTS 
REFERENCING NEW AS New OLD AS Old
FOR EACH ROW
begin   
  if (:NEW.INPUT_FIELD_PAYMENT_ID is null or :NEW.INPUT_FIELD_PAYMENT_ID = '0') then 
    :new.INPUT_FIELD_PAYMENT_ID := INPUT_FIELDS_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "INPUT_FIELD_PAYMENT_ID" ENABLE;
--------------------------------------------------------
--  DDL for Trigger INPUT_FIELD_SIMPLE_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "INPUT_FIELD_SIMPLE_TRG_AI" 
BEFORE INSERT
ON INPUT_FIELDS 
REFERENCING NEW AS NEW OLD AS OLD
FOR EACH ROW
begin   
  if (:NEW.INPUT_FIELD_ID is null or :NEW.INPUT_FIELD_ID = '0') then 
    :new.INPUT_FIELD_ID := INPUT_FIELDS_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "INPUT_FIELD_SIMPLE_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger INPUT_FIELDS_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "INPUT_FIELDS_TRG_AI" 
  before insert on INPUT_FIELD_TYPES         
  for each row
begin   
  if (:NEW.IN_FIELD_TYPE_ID is null or :NEW.IN_FIELD_TYPE_ID = '0') then 
    :new.IN_FIELD_TYPE_ID := INPUT_FIELDS_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "INPUT_FIELDS_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger INPUT_FIELD_TELEPHONY_PK_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "INPUT_FIELD_TELEPHONY_PK_AI" 
BEFORE INSERT
ON INPUT_FIELD_TELEPHONY 
REFERENCING NEW AS NEW OLD AS OLD
FOR EACH ROW
begin   
  if (:NEW.INPUT_FIELD_TELEPHONY_ID is null or :NEW.INPUT_FIELD_TELEPHONY_ID = '0') then 
    :new.INPUT_FIELD_TELEPHONY_ID := INPUT_FIELDS_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "INPUT_FIELD_TELEPHONY_PK_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger INTEGR_REQ_STATE_ID_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "INTEGR_REQ_STATE_ID_TRG_AI" 
  before insert on "HI_INTEGRATION_STATES"        
  for each row
begin   
  if (:NEW.INTEGRATION_REQUESTS_STATE_ID is null or :NEW.INTEGRATION_REQUESTS_STATE_ID = '0') then 
    :new.INTEGRATION_REQUESTS_STATE_ID := HI_INTEGRATION_STATES_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "INTEGR_REQ_STATE_ID_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger PREALTA_PK_ID_TRG
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "PREALTA_PK_ID_TRG" 
BEFORE INSERT ON PREALTAS
  for each row
begin   
  if (:NEW.PREALTA_PK_ID is null or :NEW.PREALTA_PK_ID = '0') then 
    :new.PREALTA_PK_ID := PREALTA_PK_ID_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "PREALTA_PK_ID_TRG" ENABLE;
--------------------------------------------------------
--  DDL for Trigger PREALTA_REQUEST_ID_TRG
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "PREALTA_REQUEST_ID_TRG" 
BEFORE INSERT ON PREALTA_REQUESTS 
  for each row
begin   
  if (:NEW.PREALTA_REQUEST_ID is null or :NEW.PREALTA_REQUEST_ID = '0') then 
    :new.PREALTA_REQUEST_ID := PREALTA_REQUEST_ID_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "PREALTA_REQUEST_ID_TRG" ENABLE;
--------------------------------------------------------
--  DDL for Trigger QUERY_TYPES_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "QUERY_TYPES_TRG_AI" 
  before insert on QUERY_TYPES        
  for each row
begin   
  if (:NEW.QUERY_TYPE_ID is null or :NEW.QUERY_TYPE_ID = '0') then 
    :new.QUERY_TYPE_ID := QUERY_TYPES_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "QUERY_TYPES_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger REQUEST_FIELDS_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "REQUEST_FIELDS_TRG_AI" 
  before insert on REQUEST_FIELD_TYPES         
  for each row
begin   
  if (:NEW.REQ_FIELD_TYPE_ID is null or :NEW.REQ_FIELD_TYPE_ID = '0') then 
    :new.REQ_FIELD_TYPE_ID := REQUEST_FIELDS_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "REQUEST_FIELDS_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger REQUEST_RESPONSE_DATA_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "REQUEST_RESPONSE_DATA_TRG_AI" 
  before insert on REQUEST_RESPONSE_DATA_TYPES         
  for each row
begin   
  if (:NEW.REQ_RSP_DATA_TYPE_ID is null or :NEW.REQ_RSP_DATA_TYPE_ID = '0') then 
    :new.REQ_RSP_DATA_TYPE_ID := REQUEST_RESPONSE_DATA_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "REQUEST_RESPONSE_DATA_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger REQUESTS_PK_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "REQUESTS_PK_TRG_AI" 
  before insert on SENT_REQUESTS        
  for each row
begin   
  if (:NEW.SENT_REQUEST_PK_ID is null or :NEW.SENT_REQUEST_PK_ID = '0') then 
    :new.SENT_REQUEST_PK_ID := SENT_REQUESTS_PK_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "REQUESTS_PK_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger REQUESTS_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "REQUESTS_TRG_AI" 
  before insert on SENT_REQUESTS        
  for each row
begin   
  if (:NEW.SENT_REQUEST_ID is null or :NEW.SENT_REQUEST_ID = '0') then 
    :new.SENT_REQUEST_ID := SENT_REQUESTS_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "REQUESTS_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger ROLE_ACTION_PERMISSIONS_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "ROLE_ACTION_PERMISSIONS_TRG_AI" 
  before insert on ROLE_ACTION_PERMISSIONS         
  for each row
begin   
  if (:NEW.ROLE_ACTION_PERMISSION_ID is null or :NEW.ROLE_ACTION_PERMISSION_ID = '0') then 
    :new.ROLE_ACTION_PERMISSION_ID := ROLE_ACTION_PERMISSIONS_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "ROLE_ACTION_PERMISSIONS_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger SERVICE_BLOCKS_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "SERVICE_BLOCKS_TRG_AI" 
  before insert on SERVICE_BLOCKS         
  for each row
begin   
  if (:NEW.SB_ID is null or :NEW.SB_ID = '0') then 
    :new.SB_ID := SERVICE_BLOCKS_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "SERVICE_BLOCKS_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger SERVICES_TRG_AUTOINCREMENT
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "SERVICES_TRG_AUTOINCREMENT" 
  before insert on SERVICES          
  for each row
begin   
  if (:NEW.SERVICE_ID is null or :NEW.SERVICE_ID = '0') then 
    :new.SERVICE_ID := SERVICES_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "SERVICES_TRG_AUTOINCREMENT" ENABLE;
--------------------------------------------------------
--  DDL for Trigger TOWNS_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "TOWNS_TRG_AI" 
  before insert on TOWNS     
  for each row
begin   
  if (:NEW.TOWN_ID is null or :NEW.TOWN_ID = '0') then 
    :new.TOWN_ID := TOWNS_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "TOWNS_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger USER_REQ_PERMISSIONS_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "USER_REQ_PERMISSIONS_TRG_AI" 
  before insert on USER_REQ_PERMISSIONS     
  for each row
begin   
  if (:NEW.USER_REQ_PERM_ID is null or :NEW.USER_REQ_PERM_ID = '0') then 
    :new.USER_REQ_PERM_ID := USER_REQ_PERMISSIONS_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "USER_REQ_PERMISSIONS_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger WARRANT_ATTACHMENTS_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "WARRANT_ATTACHMENTS_TRG_AI" 
  before insert ON WARRANT_ATTACHMENTS     
  for each row
begin   
  if (:NEW.WARRANT_ATTACHMENT_ID is null or :NEW.WARRANT_ATTACHMENT_ID = '0') then 
    :new.WARRANT_ATTACHMENT_ID := WARRANT_ATTACHMENTS_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "WARRANT_ATTACHMENTS_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger WARRANTS_PK_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "WARRANTS_PK_TRG_AI" 
  before insert ON WARRANTS   
  for each row
begin   
  if (:NEW.WARRANT_PK_ID is null or :NEW.WARRANT_PK_ID = '0') then 
    :new.WARRANT_PK_ID := WARRANTS_PK_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "WARRANTS_PK_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger WARRANTS_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "WARRANTS_TRG_AI" 
  before insert ON WARRANTS   
  for each row
begin   
  if (:NEW.WARRANT_ID is null or :NEW.WARRANT_ID = '0') then 
    :new.WARRANT_ID := WARRANTS_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "WARRANTS_TRG_AI" ENABLE;
--------------------------------------------------------
--  Constraints for Table ADMIN_COMMENTS_HISTORY
--------------------------------------------------------

  ALTER TABLE "ADMIN_COMMENTS_HISTORY" MODIFY ("CREATION_DATE" NOT NULL ENABLE);
  ALTER TABLE "ADMIN_COMMENTS_HISTORY" MODIFY ("COMMENT_TEXT" NOT NULL ENABLE);
  ALTER TABLE "ADMIN_COMMENTS_HISTORY" MODIFY ("USER_NAME" NOT NULL ENABLE);
  ALTER TABLE "ADMIN_COMMENTS_HISTORY" MODIFY ("SENT_REQUEST_PK_ID" NOT NULL ENABLE);
  ALTER TABLE "ADMIN_COMMENTS_HISTORY" MODIFY ("ADM_COMMENT_ID" NOT NULL ENABLE);
  ALTER TABLE "ADMIN_COMMENTS_HISTORY" ADD CONSTRAINT "ADM_COMMENT_ID_PK" PRIMARY KEY ("ADM_COMMENT_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table REJECTION_CAUSES
--------------------------------------------------------

  ALTER TABLE "REJECTION_CAUSES" MODIFY ("REJECTION_CAUSE_NAME" NOT NULL ENABLE);
  ALTER TABLE "REJECTION_CAUSES" MODIFY ("REJECTION_CAUSE_ID" NOT NULL ENABLE);
  ALTER TABLE "REJECTION_CAUSES" ADD CONSTRAINT "REJECTION_CAUSES_PK" PRIMARY KEY ("REJECTION_CAUSE_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table AD_USER_HIERARCHY_RELS
--------------------------------------------------------

  ALTER TABLE "AD_USER_HIERARCHY_RELS" ADD CONSTRAINT "USER_GROUPS_RELS" PRIMARY KEY ("USER_ID", "H_NODE_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "AD_USER_HIERARCHY_RELS" MODIFY ("H_NODE_ID" NOT NULL ENABLE);
  ALTER TABLE "AD_USER_HIERARCHY_RELS" MODIFY ("USER_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table DB_VERSION
--------------------------------------------------------

  ALTER TABLE "DB_VERSION" MODIFY ("DB_VERSION" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table REQUEST_FIELD_TYPES
--------------------------------------------------------

  ALTER TABLE "REQUEST_FIELD_TYPES" MODIFY ("REQ_FIELD_TYPE_VALUE" NOT NULL ENABLE);
  ALTER TABLE "REQUEST_FIELD_TYPES" MODIFY ("REQ_FIELD_TYPE_ID" NOT NULL ENABLE);
  ALTER TABLE "REQUEST_FIELD_TYPES" ADD CONSTRAINT "REQUEST_FIELDS_PK" PRIMARY KEY ("REQ_FIELD_TYPE_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table AUDIT_REGISTER
--------------------------------------------------------

  ALTER TABLE "AUDIT_REGISTER" ADD CONSTRAINT "TABLE1_PK" PRIMARY KEY ("AUDIT_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "AUDIT_REGISTER" MODIFY ("AUDIT_DATE_TIME" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_REGISTER" MODIFY ("ACTION_ID" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_REGISTER" MODIFY ("AUDIT_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table CSP_IMPLEMENTS_CSP_CASES
--------------------------------------------------------

  ALTER TABLE "CSP_IMPLEMENTS_CSP_CASES" ADD PRIMARY KEY ("CSP_IMP_CSP_CASES_PK_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table SENT_REQUESTS
--------------------------------------------------------

  ALTER TABLE "SENT_REQUESTS" MODIFY ("IS_DELETED" NOT NULL ENABLE);
  ALTER TABLE "SENT_REQUESTS" MODIFY ("WARRANT_ATTACHMENT_ID" NOT NULL ENABLE);
  ALTER TABLE "SENT_REQUESTS" MODIFY ("REQUEST_NUMBER" NOT NULL ENABLE);
  ALTER TABLE "SENT_REQUESTS" MODIFY ("RD_HEADER_ID" NOT NULL ENABLE);
  ALTER TABLE "SENT_REQUESTS" MODIFY ("PRIORITY_ID" NOT NULL ENABLE);
  ALTER TABLE "SENT_REQUESTS" MODIFY ("DATA_HEADER_ID" NOT NULL ENABLE);
  ALTER TABLE "SENT_REQUESTS" MODIFY ("CREATION_DATE" NOT NULL ENABLE);
  ALTER TABLE "SENT_REQUESTS" MODIFY ("INPUT_FIELD_ID" NOT NULL ENABLE);
  ALTER TABLE "SENT_REQUESTS" MODIFY ("CR_ID" NOT NULL ENABLE);
  ALTER TABLE "SENT_REQUESTS" MODIFY ("SENT_REQUEST_ID" NOT NULL ENABLE);
  ALTER TABLE "SENT_REQUESTS" MODIFY ("SENT_REQUEST_PK_ID" NOT NULL ENABLE);
  ALTER TABLE "SENT_REQUESTS" ADD CONSTRAINT "REQUESTS_PK" PRIMARY KEY ("SENT_REQUEST_PK_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table AUDIT_MODULES
--------------------------------------------------------

  ALTER TABLE "AUDIT_MODULES" MODIFY ("MODULE_NAME" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_MODULES" MODIFY ("MODULE_ID" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_MODULES" ADD CONSTRAINT "AUDIT_MODULES_PK" PRIMARY KEY ("MODULE_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table INPUT_FIELD_ADDR_INF
--------------------------------------------------------

  ALTER TABLE "INPUT_FIELD_ADDR_INF" MODIFY ("INPUT_FIELD_TYPE_ID" NOT NULL ENABLE);
  ALTER TABLE "INPUT_FIELD_ADDR_INF" MODIFY ("INPUT_FIELD_ADD_INF_ID" NOT NULL ENABLE);
  ALTER TABLE "INPUT_FIELD_ADDR_INF" ADD CONSTRAINT "INPUT_FIELD_ADD_INF_PK" PRIMARY KEY ("INPUT_FIELD_ADD_INF_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table DWMS_LEGAL_EVIDENCES
--------------------------------------------------------

  ALTER TABLE "DWMS_LEGAL_EVIDENCES" MODIFY ("LE_USER_NAME" NOT NULL ENABLE);
  ALTER TABLE "DWMS_LEGAL_EVIDENCES" MODIFY ("LE_STATE_ID" NOT NULL ENABLE);
  ALTER TABLE "DWMS_LEGAL_EVIDENCES" MODIFY ("LE_DATE" NOT NULL ENABLE);
  ALTER TABLE "DWMS_LEGAL_EVIDENCES" MODIFY ("LE_REFERENCE_NUMBER" NOT NULL ENABLE);
  ALTER TABLE "DWMS_LEGAL_EVIDENCES" MODIFY ("LE_PK_ID" NOT NULL ENABLE);
  ALTER TABLE "DWMS_LEGAL_EVIDENCES" ADD CONSTRAINT "DWMS_LEGAL_EVIDENCES_PK" PRIMARY KEY ("LE_PK_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table INPUT_FIELDS
--------------------------------------------------------

  ALTER TABLE "INPUT_FIELDS" MODIFY ("FIELD_TYPE_DESC" NOT NULL ENABLE);
  ALTER TABLE "INPUT_FIELDS" MODIFY ("INPUT_FIELD_VALUE" NOT NULL ENABLE);
  ALTER TABLE "INPUT_FIELDS" MODIFY ("INPUT_FIELD_TYPE_ID" NOT NULL ENABLE);
  ALTER TABLE "INPUT_FIELDS" MODIFY ("INPUT_FIELD_ID" NOT NULL ENABLE);
  ALTER TABLE "INPUT_FIELDS" ADD CONSTRAINT "INPUT_FIELD_SIMPLES_PK" PRIMARY KEY ("INPUT_FIELD_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table HI1_INTERCEPTION_MODE_TYPES
--------------------------------------------------------

  ALTER TABLE "HI1_INTERCEPTION_MODE_TYPES" MODIFY ("INTERCEPTION_MODE_ID" NOT NULL ENABLE);
  ALTER TABLE "HI1_INTERCEPTION_MODE_TYPES" ADD CONSTRAINT "HI1_INTERCEPTION_MODE_TYPES_PK" PRIMARY KEY ("INTERCEPTION_MODE_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table CSP_IMPLEMENTS_CR_HI1
--------------------------------------------------------

  ALTER TABLE "CSP_IMPLEMENTS_CR_HI1" ADD CONSTRAINT "CSP_IMPLEMENTS_CR_HI1_PK" PRIMARY KEY ("CSP_IMPLEMENTS_CR_HI1_PK_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "CSP_IMPLEMENTS_CR_HI1" MODIFY ("HI1_CR_ID" NOT NULL ENABLE);
  ALTER TABLE "CSP_IMPLEMENTS_CR_HI1" MODIFY ("CSP_ID" NOT NULL ENABLE);
  ALTER TABLE "CSP_IMPLEMENTS_CR_HI1" MODIFY ("CSP_IMPLEMENTS_CR_HI1_PK_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table DWMS_LE_PETITIONS
--------------------------------------------------------

  ALTER TABLE "DWMS_LE_PETITIONS" MODIFY ("LEP_SENT_REQUEST_PK_ID" NOT NULL ENABLE);
  ALTER TABLE "DWMS_LE_PETITIONS" MODIFY ("LEP_LE_PK_ID" NOT NULL ENABLE);
  ALTER TABLE "DWMS_LE_PETITIONS" MODIFY ("LEP_ID" NOT NULL ENABLE);
  ALTER TABLE "DWMS_LE_PETITIONS" ADD CONSTRAINT "DWMS_LE_PETITIONS_PK" PRIMARY KEY ("LEP_ID")
  USING INDEX (CREATE UNIQUE INDEX "DWMS_LE_PK" ON "DWMS_LE_PETITIONS" ("LEP_ID") 
  )  ENABLE;
--------------------------------------------------------
--  Constraints for Table HI_REJECTIONS
--------------------------------------------------------

  ALTER TABLE "HI_REJECTIONS" MODIFY ("HI_REQUEST_ID" NOT NULL ENABLE);
  ALTER TABLE "HI_REJECTIONS" MODIFY ("REJECTION_CAUSE" NOT NULL ENABLE);
  ALTER TABLE "HI_REJECTIONS" MODIFY ("REJECTION_ID" NOT NULL ENABLE);
  ALTER TABLE "HI_REJECTIONS" ADD CONSTRAINT "HI1_REJECTIONS_PK" PRIMARY KEY ("REJECTION_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table PREALTA_STATES
--------------------------------------------------------

  ALTER TABLE "PREALTA_STATES" MODIFY ("PREALTA_STATE_NAME" NOT NULL ENABLE);
  ALTER TABLE "PREALTA_STATES" MODIFY ("PREALTA_STATE_ID" NOT NULL ENABLE);
  ALTER TABLE "PREALTA_STATES" ADD CONSTRAINT "PRE_ALTA_STATES_PK" PRIMARY KEY ("PREALTA_STATE_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table DWMS_LEGAL_EVIDENCE_STATE
--------------------------------------------------------

  ALTER TABLE "DWMS_LEGAL_EVIDENCE_STATE" MODIFY ("LE_STATE_DESCRIPTION" NOT NULL ENABLE);
  ALTER TABLE "DWMS_LEGAL_EVIDENCE_STATE" MODIFY ("LE_STATE_ID" NOT NULL ENABLE);
  ALTER TABLE "DWMS_LEGAL_EVIDENCE_STATE" ADD CONSTRAINT "DWMS_LEGAL_EVIDENCE_STATE_PK" PRIMARY KEY ("LE_STATE_ID")
  USING INDEX (CREATE UNIQUE INDEX "DWMS_LEGAL_EVIDENCE_STATEE_PK" ON "DWMS_LEGAL_EVIDENCE_STATE" ("LE_STATE_ID") 
  )  ENABLE;
--------------------------------------------------------
--  Constraints for Table USER_REQ_PERMISSIONS
--------------------------------------------------------

  ALTER TABLE "USER_REQ_PERMISSIONS" ADD CONSTRAINT "USER_REQ_PERMISSIONS_PK" PRIMARY KEY ("USER_REQ_PERM_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "USER_REQ_PERMISSIONS" MODIFY ("VISIBILITY" NOT NULL ENABLE);
  ALTER TABLE "USER_REQ_PERMISSIONS" MODIFY ("MODULE_REQ_ID" NOT NULL ENABLE);
  ALTER TABLE "USER_REQ_PERMISSIONS" MODIFY ("HI_REQUEST_ID" NOT NULL ENABLE);
  ALTER TABLE "USER_REQ_PERMISSIONS" MODIFY ("USER_NAME" NOT NULL ENABLE);
  ALTER TABLE "USER_REQ_PERMISSIONS" MODIFY ("USER_REQ_PERM_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table PRIORITIES
--------------------------------------------------------

  ALTER TABLE "PRIORITIES" MODIFY ("PRIORITY_CODE_XML" NOT NULL ENABLE);
  ALTER TABLE "PRIORITIES" MODIFY ("PRIORITY_DESC" NOT NULL ENABLE);
  ALTER TABLE "PRIORITIES" MODIFY ("PRIORITY_ID" NOT NULL ENABLE);
  ALTER TABLE "PRIORITIES" ADD CONSTRAINT "PRIORITIES_PK" PRIMARY KEY ("PRIORITY_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table INPUT_FIELD_TYPES
--------------------------------------------------------

  ALTER TABLE "INPUT_FIELD_TYPES" MODIFY ("IN_FIELD_TYPE_VALUE" NOT NULL ENABLE);
  ALTER TABLE "INPUT_FIELD_TYPES" MODIFY ("IN_FIELD_TYPE_ID" NOT NULL ENABLE);
  ALTER TABLE "INPUT_FIELD_TYPES" ADD CONSTRAINT "INPUT_FIELDS_PK" PRIMARY KEY ("IN_FIELD_TYPE_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table HI1_INPUT_FIELD_VALUES
--------------------------------------------------------

  ALTER TABLE "HI1_INPUT_FIELD_VALUES" ADD CONSTRAINT "HI1_INPUT_FIELD_VALUES_PK" PRIMARY KEY ("INPUT_FIELD_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "HI1_INPUT_FIELD_VALUES" MODIFY ("INPUT_FIELD_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table WARRANT_ATTACHMENTS
--------------------------------------------------------

  ALTER TABLE "WARRANT_ATTACHMENTS" ADD CONSTRAINT "WARRANT_ATTACHMENTS_PK" PRIMARY KEY ("WARRANT_ATTACHMENT_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "WARRANT_ATTACHMENTS" MODIFY ("WARRANT_ATTACHMENT_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table PATH_TYPES
--------------------------------------------------------

  ALTER TABLE "PATH_TYPES" MODIFY ("PATH_TYPE_ID" NOT NULL ENABLE);
  ALTER TABLE "PATH_TYPES" ADD CONSTRAINT "PATH_TYPES_PK" PRIMARY KEY ("PATH_TYPE_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table HISTORICAL_FLOW_STATE
--------------------------------------------------------

  ALTER TABLE "HISTORICAL_FLOW_STATE" ADD CONSTRAINT "HISTORICAL_FLOW_STATE_PK" PRIMARY KEY ("HISTORICAL_FLOW_STATE_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table AD_HIERARCHY_NODES
--------------------------------------------------------

  ALTER TABLE "AD_HIERARCHY_NODES" ADD CONSTRAINT "AD_HIERARCHY_NODE" PRIMARY KEY ("AD_H_NODE_PK_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "AD_HIERARCHY_NODES" MODIFY ("COD_H_NODE_STR" NOT NULL ENABLE);
  ALTER TABLE "AD_HIERARCHY_NODES" MODIFY ("AD_H_NODE_STR" NOT NULL ENABLE);
  ALTER TABLE "AD_HIERARCHY_NODES" MODIFY ("AD_H_NODE_PK_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table INPUT_FIELD_NAMES
--------------------------------------------------------

  ALTER TABLE "INPUT_FIELD_NAMES" MODIFY ("FIRSTNAME" NOT NULL ENABLE);
  ALTER TABLE "INPUT_FIELD_NAMES" MODIFY ("SURNAME" NOT NULL ENABLE);
  ALTER TABLE "INPUT_FIELD_NAMES" MODIFY ("INPUT_FIELD_TYPE_ID" NOT NULL ENABLE);
  ALTER TABLE "INPUT_FIELD_NAMES" MODIFY ("INPUT_FIELD_NAME_ID" NOT NULL ENABLE);
  ALTER TABLE "INPUT_FIELD_NAMES" ADD CONSTRAINT "INPUT_FIELD_NAMES_PK" PRIMARY KEY ("INPUT_FIELD_NAME_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table INPUT_FIELD_PAYMENTS
--------------------------------------------------------

  ALTER TABLE "INPUT_FIELD_PAYMENTS" MODIFY ("INPUT_FIELD_TYPE_ID" NOT NULL ENABLE);
  ALTER TABLE "INPUT_FIELD_PAYMENTS" MODIFY ("INPUT_FIELD_PAYMENT_DATE" NOT NULL ENABLE);
  ALTER TABLE "INPUT_FIELD_PAYMENTS" MODIFY ("INPUT_FIELD_PAYMENT_AMOUNT" NOT NULL ENABLE);
  ALTER TABLE "INPUT_FIELD_PAYMENTS" MODIFY ("INPUT_FIELD_PAYMENT_METHOD_NUM" NOT NULL ENABLE);
  ALTER TABLE "INPUT_FIELD_PAYMENTS" ADD CONSTRAINT "INPUT_FIELD_PAYMENTS_PK" PRIMARY KEY ("INPUT_FIELD_PAYMENT_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table HI1_CATALOGUE_REQUESTS
--------------------------------------------------------

  ALTER TABLE "HI1_CATALOGUE_REQUESTS" ADD CONSTRAINT "HI1_CATALOGUE_REQUEST_ID_PK" PRIMARY KEY ("HI1_CATALOGUE_REQUEST_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "HI1_CATALOGUE_REQUESTS" MODIFY ("HI1_CATALOGUE_REQUEST_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table FLOW_STATES
--------------------------------------------------------

  ALTER TABLE "FLOW_STATES" MODIFY ("FLOW_STATE_SHOW" NOT NULL ENABLE);
  ALTER TABLE "FLOW_STATES" MODIFY ("FLOW_STATE_ID" NOT NULL ENABLE);
  ALTER TABLE "FLOW_STATES" ADD CONSTRAINT "FLOW_STATES_PK" PRIMARY KEY ("FLOW_STATE_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table HI1_DELIVERY_AUDIO_TYPE
--------------------------------------------------------

  ALTER TABLE "HI1_DELIVERY_AUDIO_TYPE" ADD CONSTRAINT "HI1_DELIVERY_AUDIO_TYPE_PK" PRIMARY KEY ("HI1_DELIVERY_AUDIO_TYPE_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "HI1_DELIVERY_AUDIO_TYPE" MODIFY ("HI1_DELIVERY_AUDIO_TYPE_SHOW" NOT NULL ENABLE);
  ALTER TABLE "HI1_DELIVERY_AUDIO_TYPE" MODIFY ("HI1_DELIVERY_AUDIO_TYPE_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table INT_DEST_SYSTEMS
--------------------------------------------------------

  ALTER TABLE "INT_DEST_SYSTEMS" ADD CONSTRAINT "INT_DEST_SYSTEMS_PK" PRIMARY KEY ("INT_DEST_SYSTEM_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "INT_DEST_SYSTEMS" MODIFY ("INT_DEST_SYSTEM_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table DATA_HEADERS
--------------------------------------------------------

  ALTER TABLE "DATA_HEADERS" MODIFY ("TIMESTAMP" NOT NULL ENABLE);
  ALTER TABLE "DATA_HEADERS" MODIFY ("CSP_ID" NOT NULL ENABLE);
  ALTER TABLE "DATA_HEADERS" MODIFY ("COUNTRY_ID" NOT NULL ENABLE);
  ALTER TABLE "DATA_HEADERS" MODIFY ("DATA_HEADER_ID" NOT NULL ENABLE);
  ALTER TABLE "DATA_HEADERS" ADD CONSTRAINT "DATA_HEADERS_PK" PRIMARY KEY ("DATA_HEADER_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table HI1_REQUESTS
--------------------------------------------------------

  ALTER TABLE "HI1_REQUESTS" MODIFY ("CSP_ID" NOT NULL ENABLE);
  ALTER TABLE "HI1_REQUESTS" MODIFY ("WARRANT_ID" NOT NULL ENABLE);
  ALTER TABLE "HI1_REQUESTS" MODIFY ("USER_NAME" NOT NULL ENABLE);
  ALTER TABLE "HI1_REQUESTS" MODIFY ("END_DATE" NOT NULL ENABLE);
  ALTER TABLE "HI1_REQUESTS" MODIFY ("START_DATE" NOT NULL ENABLE);
  ALTER TABLE "HI1_REQUESTS" MODIFY ("HI1_REQUEST_ID" NOT NULL ENABLE);
  ALTER TABLE "HI1_REQUESTS" ADD CONSTRAINT "HI1_REQUESTS_PK" PRIMARY KEY ("HI1_REQUEST_PK_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "HI1_REQUESTS" MODIFY ("IS_DELETED" NOT NULL ENABLE);
  ALTER TABLE "HI1_REQUESTS" MODIFY ("HI1_REQUEST_PK_ID" NOT NULL ENABLE);
  ALTER TABLE "HI1_REQUESTS" MODIFY ("HI_STATE_ID" NOT NULL ENABLE);
  ALTER TABLE "HI1_REQUESTS" MODIFY ("INPUT_FIELD_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table GET_STATUS_REQUESTS
--------------------------------------------------------

  ALTER TABLE "GET_STATUS_REQUESTS" MODIFY ("SENT_REQUEST_ID" NOT NULL ENABLE);
  ALTER TABLE "GET_STATUS_REQUESTS" MODIFY ("DATA_HEADER_ID" NOT NULL ENABLE);
  ALTER TABLE "GET_STATUS_REQUESTS" MODIFY ("RD_HEADER_ID" NOT NULL ENABLE);
  ALTER TABLE "GET_STATUS_REQUESTS" MODIFY ("GET_STATUS_REQUEST_ID" NOT NULL ENABLE);
  ALTER TABLE "GET_STATUS_REQUESTS" ADD CONSTRAINT "GET_STATUS_REQUESTS_PK" PRIMARY KEY ("GET_STATUS_REQUEST_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table INPUT_FIELD_COORDINATES
--------------------------------------------------------

  ALTER TABLE "INPUT_FIELD_COORDINATES" MODIFY ("INPUT_FIELD_TYPE_ID" NOT NULL ENABLE);
  ALTER TABLE "INPUT_FIELD_COORDINATES" MODIFY ("INPUT_FIELD_COORD_ID" NOT NULL ENABLE);
  ALTER TABLE "INPUT_FIELD_COORDINATES" ADD CONSTRAINT "INPUT_FIELD_UTM_COORD_PK" PRIMARY KEY ("INPUT_FIELD_COORD_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table ADDITIONAL_ATTACHMENTS
--------------------------------------------------------

  ALTER TABLE "ADDITIONAL_ATTACHMENTS" ADD PRIMARY KEY ("ADDITIONAL_ATTACHMENT_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "ADDITIONAL_ATTACHMENTS" MODIFY ("ADDITIONAL_ATTACHMENT_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table AUDIT_ACTIONS
--------------------------------------------------------

  ALTER TABLE "AUDIT_ACTIONS" MODIFY ("ACTION_NAME" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_ACTIONS" MODIFY ("MODULE_ID" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_ACTIONS" MODIFY ("ACTION_ID" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_ACTIONS" ADD CONSTRAINT "AUDIT_ACTIONS_PK" PRIMARY KEY ("ACTION_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table PREALTA_REQUEST_STATES
--------------------------------------------------------

  ALTER TABLE "PREALTA_REQUEST_STATES" MODIFY ("PREALTA_REQUEST_STATE_ID" NOT NULL ENABLE);
  ALTER TABLE "PREALTA_REQUEST_STATES" ADD CONSTRAINT "PREALTA_REQUEST_STATES_PK" PRIMARY KEY ("PREALTA_REQUEST_STATE_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table COURTS
--------------------------------------------------------

  ALTER TABLE "COURTS" MODIFY ("PROVINCE_ID" NOT NULL ENABLE);
  ALTER TABLE "COURTS" MODIFY ("TOWN_ID" NOT NULL ENABLE);
  ALTER TABLE "COURTS" MODIFY ("COURT_TYPE_ID" NOT NULL ENABLE);
  ALTER TABLE "COURTS" MODIFY ("COURT_DESC" NOT NULL ENABLE);
  ALTER TABLE "COURTS" MODIFY ("COURT_ID" NOT NULL ENABLE);
  ALTER TABLE "COURTS" ADD CONSTRAINT "COURTS_PK" PRIMARY KEY ("COURT_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table RECEPTION_MC_SOURCES
--------------------------------------------------------

  ALTER TABLE "RECEPTION_MC_SOURCES" ADD CONSTRAINT "RECEPTION_MC_SOURCES_PK" PRIMARY KEY ("RECEPTION_MC_SOURCE_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "RECEPTION_MC_SOURCES" MODIFY ("RECEPTION_MC_SOURCE_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table HI1_INPUT_FIELD_TELEPHONY
--------------------------------------------------------

  ALTER TABLE "HI1_INPUT_FIELD_TELEPHONY" ADD CONSTRAINT "HI1_INPUT_FIELD_TELEPHONY_PK" PRIMARY KEY ("HI1_INPUT_FIELD_TELEPHONY_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table PREALTA_DOCTEXT_DESC
--------------------------------------------------------

  ALTER TABLE "PREALTA_DOCTEXT_DESC" ADD PRIMARY KEY ("PREALTA_TEXT_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "PREALTA_DOCTEXT_DESC" MODIFY ("DOC_TEXT" NOT NULL ENABLE);
  ALTER TABLE "PREALTA_DOCTEXT_DESC" MODIFY ("CR_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table COURT_TYPES
--------------------------------------------------------

  ALTER TABLE "COURT_TYPES" MODIFY ("COURT_TYPE_NAME" NOT NULL ENABLE);
  ALTER TABLE "COURT_TYPES" MODIFY ("COURT_TYPE_ID" NOT NULL ENABLE);
  ALTER TABLE "COURT_TYPES" ADD CONSTRAINT "COURT_TYPES_PK" PRIMARY KEY ("COURT_TYPE_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table PROCEDURE_TYPES
--------------------------------------------------------

  ALTER TABLE "PROCEDURE_TYPES" MODIFY ("PROCEDURE_TYPE_DESC" NOT NULL ENABLE);
  ALTER TABLE "PROCEDURE_TYPES" MODIFY ("PROCEDURE_TYPE_ID" NOT NULL ENABLE);
  ALTER TABLE "PROCEDURE_TYPES" ADD CONSTRAINT "PROCEDURE_TYPES_PK" PRIMARY KEY ("PROCEDURE_TYPE_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table DILIGENCIAS_PREVIAS
--------------------------------------------------------

  ALTER TABLE "DILIGENCIAS_PREVIAS" MODIFY ("DILIG_PREV_NAME" NOT NULL ENABLE);
  ALTER TABLE "DILIGENCIAS_PREVIAS" MODIFY ("DILIG_PREV_ID" NOT NULL ENABLE);
  ALTER TABLE "DILIGENCIAS_PREVIAS" ADD CONSTRAINT "SUBCASES_PK" PRIMARY KEY ("DILIG_PREV_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table INFO_PATH
--------------------------------------------------------

  ALTER TABLE "INFO_PATH" MODIFY ("PATH_TYPE_ID" NOT NULL ENABLE);
  ALTER TABLE "INFO_PATH" MODIFY ("INFO_PATH_ID" NOT NULL ENABLE);
  ALTER TABLE "INFO_PATH" ADD CONSTRAINT "INFO_PATH_PK" PRIMARY KEY ("INFO_PATH_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table REQUEST_RESPONSE_DATA_TYPES
--------------------------------------------------------

  ALTER TABLE "REQUEST_RESPONSE_DATA_TYPES" MODIFY ("REQ_RSP_DATA_TYPE_VALUE" NOT NULL ENABLE);
  ALTER TABLE "REQUEST_RESPONSE_DATA_TYPES" MODIFY ("REQ_RSP_DATA_TYPE_ID" NOT NULL ENABLE);
  ALTER TABLE "REQUEST_RESPONSE_DATA_TYPES" ADD CONSTRAINT "REQUEST_RESPONSE_DATA_TYPES_PK" PRIMARY KEY ("REQ_RSP_DATA_TYPE_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table LEA_DEPARTMENT_MAPPING
--------------------------------------------------------

  ALTER TABLE "LEA_DEPARTMENT_MAPPING" ADD PRIMARY KEY ("LEA_DEPARTMENT_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table CANCEL_REQUESTS
--------------------------------------------------------

  ALTER TABLE "CANCEL_REQUESTS" MODIFY ("SENT_REQUEST_ID" NOT NULL ENABLE);
  ALTER TABLE "CANCEL_REQUESTS" MODIFY ("DATA_HEADER_ID" NOT NULL ENABLE);
  ALTER TABLE "CANCEL_REQUESTS" MODIFY ("CANCEL_REQUEST_ID" NOT NULL ENABLE);
  ALTER TABLE "CANCEL_REQUESTS" ADD CONSTRAINT "CANCEL_REQUESTS_PK" PRIMARY KEY ("CANCEL_REQUEST_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table ACCESS_LOG
--------------------------------------------------------

  ALTER TABLE "ACCESS_LOG" MODIFY ("SILC_USER_ID" NOT NULL ENABLE);
  ALTER TABLE "ACCESS_LOG" MODIFY ("ACCESS_LOG_ID" NOT NULL ENABLE);
  ALTER TABLE "ACCESS_LOG" ADD CONSTRAINT "ACCESS_LOG_PK" PRIMARY KEY ("ACCESS_LOG_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "ACCESS_LOG" MODIFY ("ACCESS_DATE_TIME" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table INFO_FTP
--------------------------------------------------------

  ALTER TABLE "INFO_FTP" MODIFY ("INFO_FTP_ID" NOT NULL ENABLE);
  ALTER TABLE "INFO_FTP" ADD CONSTRAINT "INFO_FTP_PK" PRIMARY KEY ("INFO_FTP_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table HI_INTEGRATION_STATES
--------------------------------------------------------

  ALTER TABLE "HI_INTEGRATION_STATES" ADD CONSTRAINT "INTEGRATION_REQUESTS_STATE_PK" PRIMARY KEY ("INTEGRATION_REQUESTS_STATE_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "HI_INTEGRATION_STATES" MODIFY ("REQUEST_STATE_RECEPTION_DATE" NOT NULL ENABLE);
  ALTER TABLE "HI_INTEGRATION_STATES" MODIFY ("INTEGRATION_REQUESTS_STATE_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table HI1_REQUESTS_ORIGINAL_BCK
--------------------------------------------------------

  ALTER TABLE "HI1_REQUESTS_ORIGINAL_BCK" ADD CONSTRAINT "HI1_REQUESTS_PK_ORIGINAL" PRIMARY KEY ("HI1_REQUEST_PK_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "HI1_REQUESTS_ORIGINAL_BCK" MODIFY ("IS_DELETED" NOT NULL ENABLE);
  ALTER TABLE "HI1_REQUESTS_ORIGINAL_BCK" MODIFY ("HI1_REQUEST_PK_ID" NOT NULL ENABLE);
  ALTER TABLE "HI1_REQUESTS_ORIGINAL_BCK" MODIFY ("HI_STATE_ID" NOT NULL ENABLE);
  ALTER TABLE "HI1_REQUESTS_ORIGINAL_BCK" MODIFY ("INPUT_FIELD_ID" NOT NULL ENABLE);
  ALTER TABLE "HI1_REQUESTS_ORIGINAL_BCK" MODIFY ("CSP_ID" NOT NULL ENABLE);
  ALTER TABLE "HI1_REQUESTS_ORIGINAL_BCK" MODIFY ("WARRANT_ID" NOT NULL ENABLE);
  ALTER TABLE "HI1_REQUESTS_ORIGINAL_BCK" MODIFY ("USER_NAME" NOT NULL ENABLE);
  ALTER TABLE "HI1_REQUESTS_ORIGINAL_BCK" MODIFY ("END_DATE" NOT NULL ENABLE);
  ALTER TABLE "HI1_REQUESTS_ORIGINAL_BCK" MODIFY ("START_DATE" NOT NULL ENABLE);
  ALTER TABLE "HI1_REQUESTS_ORIGINAL_BCK" MODIFY ("HI1_REQUEST_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table MC_STATUS
--------------------------------------------------------

  ALTER TABLE "MC_STATUS" ADD CONSTRAINT "MC_STATES_PK" PRIMARY KEY ("MC_STATUS_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "MC_STATUS" MODIFY ("MC_STATUS_SHOW" NOT NULL ENABLE);
  ALTER TABLE "MC_STATUS" MODIFY ("MC_STATUS_VALUE" NOT NULL ENABLE);
  ALTER TABLE "MC_STATUS" MODIFY ("MC_STATUS_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table INPUT_FIELD_IP_PORT
--------------------------------------------------------

  ALTER TABLE "INPUT_FIELD_IP_PORT" MODIFY ("INPUT_FIELD_TYPE_ID" NOT NULL ENABLE);
  ALTER TABLE "INPUT_FIELD_IP_PORT" MODIFY ("INPUT_FIELD_IP_PORT_ID" NOT NULL ENABLE);
  ALTER TABLE "INPUT_FIELD_IP_PORT" ADD CONSTRAINT "INPUT_FIELD_IP_PORT_PK" PRIMARY KEY ("INPUT_FIELD_IP_PORT_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table INPUT_FIELD_AUTH_INF
--------------------------------------------------------

  ALTER TABLE "INPUT_FIELD_AUTH_INF" MODIFY ("INPUT_FIELD_AUTH_INF_TYPE" NOT NULL ENABLE);
  ALTER TABLE "INPUT_FIELD_AUTH_INF" MODIFY ("INPUT_FIELD_AUTH_INF_DOCUMENT" NOT NULL ENABLE);
  ALTER TABLE "INPUT_FIELD_AUTH_INF" MODIFY ("INPUT_FIELD_AUTH_INF_ID" NOT NULL ENABLE);
  ALTER TABLE "INPUT_FIELD_AUTH_INF" ADD CONSTRAINT "INPUT_FIELD_AUTH_INF_PK" PRIMARY KEY ("INPUT_FIELD_AUTH_INF_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table HI1_FILE_TYPES
--------------------------------------------------------

  ALTER TABLE "HI1_FILE_TYPES" ADD CONSTRAINT "HI1_FILE_TYPES_PK" PRIMARY KEY ("HI1_FILE_TYPE_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table CSP_IMPLEMENTS_CR
--------------------------------------------------------

  ALTER TABLE "CSP_IMPLEMENTS_CR" ADD CONSTRAINT "UNIQUE_CSP_CR" UNIQUE ("CSP_ID", "CR_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "CSP_IMPLEMENTS_CR" MODIFY ("CR_IMPLEMENTED" NOT NULL ENABLE);
  ALTER TABLE "CSP_IMPLEMENTS_CR" MODIFY ("CR_ID" NOT NULL ENABLE);
  ALTER TABLE "CSP_IMPLEMENTS_CR" MODIFY ("CSP_ID" NOT NULL ENABLE);
  ALTER TABLE "CSP_IMPLEMENTS_CR" MODIFY ("CSP_IMPLEMENTS_CR_ID" NOT NULL ENABLE);
  ALTER TABLE "CSP_IMPLEMENTS_CR" ADD CONSTRAINT "CSP_IMPLEMENTS_CR_PK" PRIMARY KEY ("CSP_IMPLEMENTS_CR_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "CSP_IMPLEMENTS_CR" ADD CONSTRAINT "CHK_CR_IMPL" CHECK (CR_IMPLEMENTED IN (0,1)) ENABLE;
--------------------------------------------------------
--  Constraints for Table INPUT_FIELD_NUM_SERIE
--------------------------------------------------------

  ALTER TABLE "INPUT_FIELD_NUM_SERIE" MODIFY ("INPUT_FIELD_TYPE_ID" NOT NULL ENABLE);
  ALTER TABLE "INPUT_FIELD_NUM_SERIE" MODIFY ("INPUT_FIELD_NUM_SERIE_ID" NOT NULL ENABLE);
  ALTER TABLE "INPUT_FIELD_NUM_SERIE" ADD CONSTRAINT "INPUT_FIELD_TEL_DEV_PK" PRIMARY KEY ("INPUT_FIELD_NUM_SERIE_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table AD_USERS
--------------------------------------------------------

  ALTER TABLE "AD_USERS" ADD CONSTRAINT "AD_USERS" PRIMARY KEY ("AD_USER_PK_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "AD_USERS" MODIFY ("USER_CODE" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table PREALTAS
--------------------------------------------------------

  ALTER TABLE "PREALTAS" MODIFY ("CREATION_DATE" NOT NULL ENABLE);
  ALTER TABLE "PREALTAS" MODIFY ("PREALTA_ID" NOT NULL ENABLE);
  ALTER TABLE "PREALTAS" MODIFY ("PREALTA_PK_ID" NOT NULL ENABLE);
  ALTER TABLE "PREALTAS" ADD CONSTRAINT "PREALTAS_PK" PRIMARY KEY ("PREALTA_PK_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table DATA_CATEGORIES
--------------------------------------------------------

  ALTER TABLE "DATA_CATEGORIES" MODIFY ("DATA_CATEGORY_SHOW" NOT NULL ENABLE);
  ALTER TABLE "DATA_CATEGORIES" MODIFY ("DATA_CATEGORY_VALUE" NOT NULL ENABLE);
  ALTER TABLE "DATA_CATEGORIES" MODIFY ("DATA_CATEGORY_ID" NOT NULL ENABLE);
  ALTER TABLE "DATA_CATEGORIES" ADD CONSTRAINT "DATA_CATEGORIES_PK" PRIMARY KEY ("DATA_CATEGORY_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table PROVINCES
--------------------------------------------------------

  ALTER TABLE "PROVINCES" MODIFY ("PROVINCE_CODE" NOT NULL ENABLE);
  ALTER TABLE "PROVINCES" MODIFY ("COUNTRY_ID" NOT NULL ENABLE);
  ALTER TABLE "PROVINCES" MODIFY ("PROVINCE_NAME" NOT NULL ENABLE);
  ALTER TABLE "PROVINCES" MODIFY ("PROVINCE_ID" NOT NULL ENABLE);
  ALTER TABLE "PROVINCES" ADD CONSTRAINT "PROVINCE_CODE_UNIQUE" UNIQUE ("PROVINCE_CODE")
  USING INDEX  ENABLE;
  ALTER TABLE "PROVINCES" ADD CONSTRAINT "PROVINCES_PK" PRIMARY KEY ("PROVINCE_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table HI1_REQUEST_TYPE
--------------------------------------------------------

  ALTER TABLE "HI1_REQUEST_TYPE" MODIFY ("HI1_REQUEST_TYPE_ID" NOT NULL ENABLE);
  ALTER TABLE "HI1_REQUEST_TYPE" ADD CONSTRAINT "HI1_REQUEST_TYPE_PK" PRIMARY KEY ("HI1_REQUEST_TYPE_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table USER_ACTIONS
--------------------------------------------------------

  ALTER TABLE "USER_ACTIONS" ADD CONSTRAINT "USER_ACTIONS_PK" PRIMARY KEY ("USER_ACTION_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "USER_ACTIONS" MODIFY ("USER_ACTION_ACTIVE" NOT NULL ENABLE);
  ALTER TABLE "USER_ACTIONS" MODIFY ("USER_ACTION_NAME" NOT NULL ENABLE);
  ALTER TABLE "USER_ACTIONS" MODIFY ("USER_ACTION_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table SERVICES
--------------------------------------------------------

  ALTER TABLE "SERVICES" MODIFY ("SERVICE_VALUE" NOT NULL ENABLE);
  ALTER TABLE "SERVICES" MODIFY ("SERVICE_ID" NOT NULL ENABLE);
  ALTER TABLE "SERVICES" ADD CONSTRAINT "SERVICES_PK" PRIMARY KEY ("SERVICE_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table CACHE_USER_GROUPS
--------------------------------------------------------

  ALTER TABLE "CACHE_USER_GROUPS" ADD CONSTRAINT "CACHE_USER_GROUPS_PK" PRIMARY KEY ("CACHE_USER_GROUPS_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "CACHE_USER_GROUPS" MODIFY ("CACHE_USER_GROUPS" NOT NULL ENABLE);
  ALTER TABLE "CACHE_USER_GROUPS" MODIFY ("CACHE_USER_NAME" NOT NULL ENABLE);
  ALTER TABLE "CACHE_USER_GROUPS" MODIFY ("CACHE_USER_GROUPS_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table WMS_STATUS
--------------------------------------------------------

  ALTER TABLE "WMS_STATUS" ADD CONSTRAINT "WMS_STATE_PK" PRIMARY KEY ("WMS_STATUS_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "WMS_STATUS" MODIFY ("WMS_STATUS_SHOW" NOT NULL ENABLE);
  ALTER TABLE "WMS_STATUS" MODIFY ("WMS_STATUS_VALUE" NOT NULL ENABLE);
  ALTER TABLE "WMS_STATUS" MODIFY ("WMS_STATUS_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table HI1_PRIORITIES
--------------------------------------------------------

  ALTER TABLE "HI1_PRIORITIES" MODIFY ("HI1_PRIORITY_ID" NOT NULL ENABLE);
  ALTER TABLE "HI1_PRIORITIES" ADD CONSTRAINT "HI1_PRIORITIES_PK" PRIMARY KEY ("HI1_PRIORITY_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table INTEGRATION_SOURCE_SYSTEM
--------------------------------------------------------

  ALTER TABLE "INTEGRATION_SOURCE_SYSTEM" ADD CONSTRAINT "INTEGRATION_MSG_SOURCE_PK" PRIMARY KEY ("INTEGRATION_SOURCE_SYSTEM_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "INTEGRATION_SOURCE_SYSTEM" MODIFY ("SOURCE_SYSTEM_SHOW" NOT NULL ENABLE);
  ALTER TABLE "INTEGRATION_SOURCE_SYSTEM" MODIFY ("INTEGRATION_SOURCE_SYSTEM_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table COUNTRIES
--------------------------------------------------------

  ALTER TABLE "COUNTRIES" MODIFY ("COUNTRY_ID" NOT NULL ENABLE);
  ALTER TABLE "COUNTRIES" MODIFY ("COUNTRY_NAME" NOT NULL ENABLE);
  ALTER TABLE "COUNTRIES" MODIFY ("COUNTRY_CODE" NOT NULL ENABLE);
  ALTER TABLE "COUNTRIES" ADD CONSTRAINT "COUNTRIES_PK" PRIMARY KEY ("COUNTRY_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table WARRANT_STATES
--------------------------------------------------------

  ALTER TABLE "WARRANT_STATES" ADD CONSTRAINT "WARRANT_STATES_PK" PRIMARY KEY ("WARRANT_STATE_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "WARRANT_STATES" MODIFY ("WARRANT_STATE_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table CATALOGUE_REQUESTS
--------------------------------------------------------

  ALTER TABLE "CATALOGUE_REQUESTS" MODIFY ("CATALOGUE_REQUEST_VALUE" NOT NULL ENABLE);
  ALTER TABLE "CATALOGUE_REQUESTS" MODIFY ("CATALOGUE_REQUEST_ID" NOT NULL ENABLE);
  ALTER TABLE "CATALOGUE_REQUESTS" MODIFY ("CR_ID" NOT NULL ENABLE);
  ALTER TABLE "CATALOGUE_REQUESTS" ADD CONSTRAINT "CATALOGUE_REQUESTS_PK" PRIMARY KEY ("CR_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table FILES_WITH_ACK
--------------------------------------------------------

  ALTER TABLE "FILES_WITH_ACK" MODIFY ("FILENAME" NOT NULL ENABLE);
  ALTER TABLE "FILES_WITH_ACK" MODIFY ("FILENAME_ID" NOT NULL ENABLE);
  ALTER TABLE "FILES_WITH_ACK" ADD CONSTRAINT "FILES_WITH_ACK_PK" PRIMARY KEY ("FILENAME_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table ROLE_ACTION_PERMISSIONS
--------------------------------------------------------

  ALTER TABLE "ROLE_ACTION_PERMISSIONS" ADD CONSTRAINT "ROLE_ACTION_PERMISSIONS_PK" PRIMARY KEY ("ROLE_ACTION_PERMISSION_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "ROLE_ACTION_PERMISSIONS" MODIFY ("ACTION_ATTR_NAME" NOT NULL ENABLE);
  ALTER TABLE "ROLE_ACTION_PERMISSIONS" MODIFY ("ROLE_NAME" NOT NULL ENABLE);
  ALTER TABLE "ROLE_ACTION_PERMISSIONS" MODIFY ("VALUE" NOT NULL ENABLE);
  ALTER TABLE "ROLE_ACTION_PERMISSIONS" MODIFY ("ROLE_ACTION_PERMISSION_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table WARRANTS
--------------------------------------------------------

  ALTER TABLE "WARRANTS" MODIFY ("WARRANT_ID" NOT NULL ENABLE);
  ALTER TABLE "WARRANTS" MODIFY ("WARRANT_PK_ID" NOT NULL ENABLE);
  ALTER TABLE "WARRANTS" ADD CONSTRAINT "NR_INTERNA_UNIQUE" UNIQUE ("NUM_REF_INTERNA")
  USING INDEX  ENABLE;
  ALTER TABLE "WARRANTS" ADD CONSTRAINT "WARRANT_ID_XML_UNIQUE" UNIQUE ("WARRANT_ID_XML")
  USING INDEX  ENABLE;
  ALTER TABLE "WARRANTS" ADD CONSTRAINT "WARRANTS_PK" PRIMARY KEY ("WARRANT_PK_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "WARRANTS" MODIFY ("COURT_ID" NOT NULL ENABLE);
  ALTER TABLE "WARRANTS" MODIFY ("DILIG_PREV_ID" NOT NULL ENABLE);
  ALTER TABLE "WARRANTS" MODIFY ("NUM_REF_INTERNA" NOT NULL ENABLE);
  ALTER TABLE "WARRANTS" MODIFY ("NUM_CONTAINED_REQUESTS" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table HI1_INTEGRATION_MESSAGES
--------------------------------------------------------

  ALTER TABLE "HI1_INTEGRATION_MESSAGES" ADD CONSTRAINT "HI1_INTEGRATION_MESSAGES_PK_ID" PRIMARY KEY ("HI1_INTEGRATION_MESSAGES_PK_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "HI1_INTEGRATION_MESSAGES" MODIFY ("REQUEST_INTEGRATION_ID" NOT NULL ENABLE);
  ALTER TABLE "HI1_INTEGRATION_MESSAGES" MODIFY ("HI1_INTEGRATION_MESSAGES_PK_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table HI1_NETWORK_TYPES
--------------------------------------------------------

  ALTER TABLE "HI1_NETWORK_TYPES" ADD CONSTRAINT "HI1_NETWORK_TYPES_PK" PRIMARY KEY ("NETWORK_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table REQUEST_STATUS
--------------------------------------------------------

  ALTER TABLE "REQUEST_STATUS" MODIFY ("REQUEST_STATUS_NAME" NOT NULL ENABLE);
  ALTER TABLE "REQUEST_STATUS" MODIFY ("REQUEST_STATUS_ID" NOT NULL ENABLE);
  ALTER TABLE "REQUEST_STATUS" ADD CONSTRAINT "REQUEST_STATUS_PK" PRIMARY KEY ("REQUEST_STATUS_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table WARRANT_REQUEST_TYPES
--------------------------------------------------------

  ALTER TABLE "WARRANT_REQUEST_TYPES" ADD CONSTRAINT "WARRANT_REQUEST_TYPES_PK" PRIMARY KEY ("WARRANT_REQUEST_TYPE_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "WARRANT_REQUEST_TYPES" MODIFY ("WARRANT_REQUEST_TYPE_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table QUERY_TYPES
--------------------------------------------------------

  ALTER TABLE "QUERY_TYPES" MODIFY ("QUERY_TYPE_VALUE" NOT NULL ENABLE);
  ALTER TABLE "QUERY_TYPES" MODIFY ("QUERY_TYPE_ID" NOT NULL ENABLE);
  ALTER TABLE "QUERY_TYPES" ADD CONSTRAINT "QUERY_TYPES_PK" PRIMARY KEY ("QUERY_TYPE_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table HI_STATES
--------------------------------------------------------

  ALTER TABLE "HI_STATES" MODIFY ("HI_STATE_SHOW" NOT NULL ENABLE);
  ALTER TABLE "HI_STATES" MODIFY ("HI_STATE_ID" NOT NULL ENABLE);
  ALTER TABLE "HI_STATES" ADD CONSTRAINT "HI1_STATES_PK" PRIMARY KEY ("HI_STATE_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table SERVICE_BLOCKS
--------------------------------------------------------

  ALTER TABLE "SERVICE_BLOCKS" ADD CONSTRAINT "UK_SERVICE_BLOCK_SERVICES" UNIQUE ("SERVICE_BLOCK_ID", "SERVICE_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "SERVICE_BLOCKS" MODIFY ("SERVICE_BLOCK_SHOW" NOT NULL ENABLE);
  ALTER TABLE "SERVICE_BLOCKS" MODIFY ("SERVICE_BLOCK_VALUE" NOT NULL ENABLE);
  ALTER TABLE "SERVICE_BLOCKS" MODIFY ("SERVICE_BLOCK_ID" NOT NULL ENABLE);
  ALTER TABLE "SERVICE_BLOCKS" MODIFY ("SB_ID" NOT NULL ENABLE);
  ALTER TABLE "SERVICE_BLOCKS" ADD CONSTRAINT "SERVICE_BLOCK_PK" PRIMARY KEY ("SB_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table PREALTA_REQUESTS
--------------------------------------------------------

  ALTER TABLE "PREALTA_REQUESTS" MODIFY ("CR_ID" NOT NULL ENABLE);
  ALTER TABLE "PREALTA_REQUESTS" MODIFY ("PREALTA_ID" NOT NULL ENABLE);
  ALTER TABLE "PREALTA_REQUESTS" MODIFY ("IS_HIA" NOT NULL ENABLE);
  ALTER TABLE "PREALTA_REQUESTS" MODIFY ("CSP_ID" NOT NULL ENABLE);
  ALTER TABLE "PREALTA_REQUESTS" MODIFY ("INPUT_FIELD_TYPE_ID" NOT NULL ENABLE);
  ALTER TABLE "PREALTA_REQUESTS" MODIFY ("INPUT_FIELD_ID" NOT NULL ENABLE);
  ALTER TABLE "PREALTA_REQUESTS" MODIFY ("PREALTA_REQUEST_ID" NOT NULL ENABLE);
  ALTER TABLE "PREALTA_REQUESTS" ADD CONSTRAINT "PREALTA_REQUESTS_PK" PRIMARY KEY ("PREALTA_REQUEST_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table LEAS
--------------------------------------------------------

  ALTER TABLE "LEAS" MODIFY ("LEA_ALIAS" NOT NULL ENABLE);
  ALTER TABLE "LEAS" MODIFY ("LEA_ID" NOT NULL ENABLE);
  ALTER TABLE "LEAS" ADD CONSTRAINT "LEAS_PK" PRIMARY KEY ("LEA_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table TOWNS
--------------------------------------------------------

  ALTER TABLE "TOWNS" ADD CONSTRAINT "TOWN_CODE_UNIQUE" UNIQUE ("TOWN_CODE_XML")
  USING INDEX  ENABLE;
  ALTER TABLE "TOWNS" ADD CONSTRAINT "TOWNS_PK" PRIMARY KEY ("TOWN_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "TOWNS" MODIFY ("TOWN_CODE" NOT NULL ENABLE);
  ALTER TABLE "TOWNS" MODIFY ("PROVINCE_CODE" NOT NULL ENABLE);
  ALTER TABLE "TOWNS" MODIFY ("TOWN_SHOW" NOT NULL ENABLE);
  ALTER TABLE "TOWNS" MODIFY ("HAS_COURT" NOT NULL ENABLE);
  ALTER TABLE "TOWNS" MODIFY ("TOWN_NAME" NOT NULL ENABLE);
  ALTER TABLE "TOWNS" MODIFY ("TOWN_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table INTERC_CRITERIA_NETWORK_RELS
--------------------------------------------------------

  ALTER TABLE "INTERC_CRITERIA_NETWORK_RELS" ADD CONSTRAINT "INTERC_CRITERIA_NETWORK_RE_PK" PRIMARY KEY ("INTERC_CRIT_NET_RELS_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "INTERC_CRITERIA_NETWORK_RELS" MODIFY ("INTERC_CRIT_ID" NOT NULL ENABLE);
  ALTER TABLE "INTERC_CRITERIA_NETWORK_RELS" MODIFY ("NETWORK_ID" NOT NULL ENABLE);
  ALTER TABLE "INTERC_CRITERIA_NETWORK_RELS" MODIFY ("INTERC_CRIT_NET_RELS_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table WARRANTS_ORIGINAL_BCK
--------------------------------------------------------

  ALTER TABLE "WARRANTS_ORIGINAL_BCK" ADD CONSTRAINT "WARRANT_PK_ID_ORIG" PRIMARY KEY ("WARRANT_PK_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "WARRANTS_ORIGINAL_BCK" MODIFY ("COURT_ID" NOT NULL ENABLE);
  ALTER TABLE "WARRANTS_ORIGINAL_BCK" MODIFY ("DILIG_PREV_ID" NOT NULL ENABLE);
  ALTER TABLE "WARRANTS_ORIGINAL_BCK" MODIFY ("NUM_REF_INTERNA" NOT NULL ENABLE);
  ALTER TABLE "WARRANTS_ORIGINAL_BCK" MODIFY ("NUM_CONTAINED_REQUESTS" NOT NULL ENABLE);
  ALTER TABLE "WARRANTS_ORIGINAL_BCK" MODIFY ("WARRANT_ID" NOT NULL ENABLE);
  ALTER TABLE "WARRANTS_ORIGINAL_BCK" MODIFY ("WARRANT_PK_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table PREALTA_DOCTEXT_TITLE
--------------------------------------------------------

  ALTER TABLE "PREALTA_DOCTEXT_TITLE" ADD PRIMARY KEY ("PREALTA_TITLE_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "PREALTA_DOCTEXT_TITLE" MODIFY ("DOC_TEXT_TITLE" NOT NULL ENABLE);
  ALTER TABLE "PREALTA_DOCTEXT_TITLE" MODIFY ("INPUT_FIELD_TYPE_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table HI_STATES_BCK
--------------------------------------------------------

  ALTER TABLE "HI_STATES_BCK" ADD CONSTRAINT "HI_STATES_BCK_PK" PRIMARY KEY ("HI_STATES_BCK_TMP_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "HI_STATES_BCK" MODIFY ("MODULE_ID" NOT NULL ENABLE);
  ALTER TABLE "HI_STATES_BCK" MODIFY ("HI_STATE_ID" NOT NULL ENABLE);
  ALTER TABLE "HI_STATES_BCK" MODIFY ("PK_ID" NOT NULL ENABLE);
  ALTER TABLE "HI_STATES_BCK" MODIFY ("HI_STATES_BCK_TMP_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table INPUT_FIELD_TELEPHONY
--------------------------------------------------------

  ALTER TABLE "INPUT_FIELD_TELEPHONY" ADD CONSTRAINT "INPUT_FIELD_TELEPHONY_PK" PRIMARY KEY ("INPUT_FIELD_TELEPHONY_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "INPUT_FIELD_TELEPHONY" MODIFY ("INPUT_FIELD_NUMBER" NOT NULL ENABLE);
  ALTER TABLE "INPUT_FIELD_TELEPHONY" MODIFY ("COUNTRY_ID" NOT NULL ENABLE);
  ALTER TABLE "INPUT_FIELD_TELEPHONY" MODIFY ("INPUT_FIELD_TYPE_ID" NOT NULL ENABLE);
  ALTER TABLE "INPUT_FIELD_TELEPHONY" MODIFY ("INPUT_FIELD_TELEPHONY_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table HI1_INTERCEPTION_CRITERIA
--------------------------------------------------------

  ALTER TABLE "HI1_INTERCEPTION_CRITERIA" ADD CONSTRAINT "HI1_INTERCEPTION_CRITERIA_PK" PRIMARY KEY ("INTERCEPTION_CRITERIA_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table CSPS
--------------------------------------------------------

  ALTER TABLE "CSPS" MODIFY ("CSP_HIDDEN" NOT NULL ENABLE);
  ALTER TABLE "CSPS" MODIFY ("CSP_DESC" NOT NULL ENABLE);
  ALTER TABLE "CSPS" MODIFY ("CSP_ID" NOT NULL ENABLE);
  ALTER TABLE "CSPS" ADD CONSTRAINT "CSP_ALIAS_UNIQUE" UNIQUE ("CSP_ALIAS")
  USING INDEX  ENABLE;
  ALTER TABLE "CSPS" ADD CONSTRAINT "CSPS_PK" PRIMARY KEY ("CSP_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table CSP_STATUS
--------------------------------------------------------

  ALTER TABLE "CSP_STATUS" ADD CONSTRAINT "CSP_STATES_PK" PRIMARY KEY ("CSP_STATUS_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "CSP_STATUS" MODIFY ("CSP_STATUS_SHOW" NOT NULL ENABLE);
  ALTER TABLE "CSP_STATUS" MODIFY ("CSP_STATUS_VALUE" NOT NULL ENABLE);
  ALTER TABLE "CSP_STATUS" MODIFY ("CSP_STATUS_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Ref Constraints for Table AD_USER_HIERARCHY_RELS
--------------------------------------------------------

  ALTER TABLE "AD_USER_HIERARCHY_RELS" ADD FOREIGN KEY ("USER_ID")
	  REFERENCES "AD_USERS" ("AD_USER_PK_ID") ENABLE;
  ALTER TABLE "AD_USER_HIERARCHY_RELS" ADD FOREIGN KEY ("H_NODE_ID")
	  REFERENCES "AD_HIERARCHY_NODES" ("AD_H_NODE_PK_ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table CSP_IMPLEMENTS_CR_HI1
--------------------------------------------------------

  ALTER TABLE "CSP_IMPLEMENTS_CR_HI1" ADD CONSTRAINT "FK_HI1_CR_ID_IMP" FOREIGN KEY ("HI1_CR_ID")
	  REFERENCES "HI1_CATALOGUE_REQUESTS" ("HI1_CATALOGUE_REQUEST_ID") ENABLE;
  ALTER TABLE "CSP_IMPLEMENTS_CR_HI1" ADD CONSTRAINT "FK_HI1_CSPS_ID_IMP" FOREIGN KEY ("CSP_ID")
	  REFERENCES "CSPS" ("CSP_ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table DILIGENCIAS_PREVIAS
--------------------------------------------------------

  ALTER TABLE "DILIGENCIAS_PREVIAS" ADD CONSTRAINT "FK_AD_H_NODE_ID_DP" FOREIGN KEY ("AD_H_NODE_ID")
	  REFERENCES "AD_HIERARCHY_NODES" ("AD_H_NODE_PK_ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table DWMS_LEGAL_EVIDENCES
--------------------------------------------------------

  ALTER TABLE "DWMS_LEGAL_EVIDENCES" ADD CONSTRAINT "FK_AD_H_NODE_ID_LE" FOREIGN KEY ("AD_H_NODE_ID")
	  REFERENCES "AD_HIERARCHY_NODES" ("AD_H_NODE_PK_ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table HI1_INTEGRATION_MESSAGES
--------------------------------------------------------

  ALTER TABLE "HI1_INTEGRATION_MESSAGES" ADD CONSTRAINT "REQUEST_INTEGRATION_PK_ID" FOREIGN KEY ("REQUEST_INTEGRATION_ID")
	  REFERENCES "HI1_REQUESTS" ("HI1_REQUEST_PK_ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table HI1_REQUESTS
--------------------------------------------------------

  ALTER TABLE "HI1_REQUESTS" ADD CONSTRAINT "FK_AD_H_NODE_ID_HI1" FOREIGN KEY ("AD_H_NODE_ID")
	  REFERENCES "AD_HIERARCHY_NODES" ("AD_H_NODE_PK_ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table PREALTAS
--------------------------------------------------------

  ALTER TABLE "PREALTAS" ADD CONSTRAINT "FK_AD_H_NODE_ID_PRE" FOREIGN KEY ("AD_H_NODE_ID")
	  REFERENCES "AD_HIERARCHY_NODES" ("AD_H_NODE_PK_ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table SENT_REQUESTS
--------------------------------------------------------

  ALTER TABLE "SENT_REQUESTS" ADD CONSTRAINT "FK_AD_H_NODE_ID" FOREIGN KEY ("AD_H_NODE_ID")
	  REFERENCES "AD_HIERARCHY_NODES" ("AD_H_NODE_PK_ID") ENABLE;
  ALTER TABLE "SENT_REQUESTS" ADD CONSTRAINT "FK_RDHI_STATE_ID" FOREIGN KEY ("RDHI_STATE")
	  REFERENCES "HI_STATES" ("HI_STATE_ID") ENABLE;
