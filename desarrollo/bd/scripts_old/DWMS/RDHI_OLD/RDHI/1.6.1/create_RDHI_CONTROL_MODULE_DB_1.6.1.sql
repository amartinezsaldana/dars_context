--------------------------------------------------------
--  File created - lunes-octubre-26-2015   
--------------------------------------------------------
--------------------------------------------------------
--  DDL for Sequence ACCESS_LOG_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "ACCESS_LOG_SEQ"  MINVALUE 0 MAXVALUE 9999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  NOCYCLE ;
--------------------------------------------------------
--  DDL for Sequence ADDITIONAL_ATTACHMENTS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "ADDITIONAL_ATTACHMENTS_SEQ"  MINVALUE 0 MAXVALUE 99999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  NOCYCLE ;
--------------------------------------------------------
--  DDL for Sequence AUDIT_REGISTER_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "AUDIT_REGISTER_SEQ"  MINVALUE 0 MAXVALUE 99999999999999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  NOCYCLE ;
--------------------------------------------------------
--  DDL for Sequence CANCEL_REQUESTS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "CANCEL_REQUESTS_SEQ"  MINVALUE 0 MAXVALUE 99999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  NOCYCLE ;
--------------------------------------------------------
--  DDL for Sequence CATALOGUE_REQUESTS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "CATALOGUE_REQUESTS_SEQ"  MINVALUE 0 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  NOCYCLE ;
--------------------------------------------------------
--  DDL for Sequence DATA_CATEGORIES_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "DATA_CATEGORIES_SEQ"  MINVALUE 0 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  NOCYCLE ;
--------------------------------------------------------
--  DDL for Sequence DATA_HEADERS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "DATA_HEADERS_SEQ"  MINVALUE 0 MAXVALUE 999999999999999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  NOCYCLE ;
--------------------------------------------------------
--  DDL for Sequence FILES_WITH_ACK_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "FILES_WITH_ACK_SEQ"  MINVALUE 1 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  NOCYCLE ;
--------------------------------------------------------
--  DDL for Sequence GET_STATUS_REQUESTS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "GET_STATUS_REQUESTS_SEQ"  MINVALUE 0 MAXVALUE 999999999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  NOCYCLE ;
--------------------------------------------------------
--  DDL for Sequence INPUT_FIELDS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "INPUT_FIELDS_SEQ"  MINVALUE 0 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 CACHE 20 NOORDER  NOCYCLE ;
--------------------------------------------------------
--  DDL for Sequence LEA_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "LEA_SEQ"  MINVALUE 0 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 CACHE 20 NOORDER  NOCYCLE ;
--------------------------------------------------------
--  DDL for Sequence QUERY_TYPES_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "QUERY_TYPES_SEQ"  MINVALUE 1 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 CACHE 20 NOORDER  NOCYCLE ;
--------------------------------------------------------
--  DDL for Sequence REQUEST_FIELDS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "REQUEST_FIELDS_SEQ"  MINVALUE 1 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 CACHE 20 NOORDER  NOCYCLE ;
--------------------------------------------------------
--  DDL for Sequence REQUEST_RESPONSE_DATA_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "REQUEST_RESPONSE_DATA_SEQ"  MINVALUE 0 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 CACHE 20 NOORDER  NOCYCLE ;
--------------------------------------------------------
--  DDL for Sequence RESPONSES_TEMP_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "RESPONSES_TEMP_SEQ"  MINVALUE 1 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  NOCYCLE ;
--------------------------------------------------------
--  DDL for Sequence SENT_REQUESTS_PK_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "SENT_REQUESTS_PK_SEQ"  MINVALUE 1 MAXVALUE 999999999999999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  NOCYCLE ;
--------------------------------------------------------
--  DDL for Sequence SENT_REQUESTS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "SENT_REQUESTS_SEQ"  MINVALUE 1 MAXVALUE 999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  CYCLE ;
--------------------------------------------------------
--  DDL for Sequence SERVICE_BLOCKS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "SERVICE_BLOCKS_SEQ"  MINVALUE 1 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 CACHE 20 NOORDER  NOCYCLE ;
--------------------------------------------------------
--  DDL for Sequence SERVICES_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "SERVICES_SEQ"  MINVALUE 1 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 CACHE 20 NOORDER  NOCYCLE ;
--------------------------------------------------------
--  DDL for Sequence TOWNS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "TOWNS_SEQ"  MINVALUE 0 MAXVALUE 999999999999999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  NOCYCLE ;
--------------------------------------------------------
--  DDL for Sequence USERS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "USERS_SEQ"  MINVALUE 1 MAXVALUE 9999999999999999999 INCREMENT BY 1 START WITH 1 CACHE 20 NOORDER  NOCYCLE ;
--------------------------------------------------------
--  DDL for Sequence WARRANT_ATTACHMENTS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "WARRANT_ATTACHMENTS_SEQ"  MINVALUE 0 MAXVALUE 99999999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  NOCYCLE ;
--------------------------------------------------------
--  DDL for Sequence WARRANTS_PK_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "WARRANTS_PK_SEQ"  MINVALUE 1 MAXVALUE 999999999999999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  NOCYCLE ;
--------------------------------------------------------
--  DDL for Sequence WARRANTS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "WARRANTS_SEQ"  MINVALUE 1 MAXVALUE 9999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  CYCLE ;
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
	"ADDITIONAL_ATTACHMENT_CONTENT" BLOB, 
	"ADDITIONAL_ATTACHMENT_FILENAME" VARCHAR2(255)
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
	"MODULE_SOW" VARCHAR2(50 CHAR)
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
	"REQ_RSP_DATA_TYPE_ID" NUMBER
   ) ;
--------------------------------------------------------
--  DDL for Table COUNTRIES
--------------------------------------------------------

  CREATE TABLE "COUNTRIES" 
   (	"COUNTRY_CODE" VARCHAR2(2 CHAR), 
	"COUNTRY_NAME" VARCHAR2(50 CHAR), 
	"COUNTRY_ID" NUMBER
   ) ;
--------------------------------------------------------
--  DDL for Table COURTS
--------------------------------------------------------

  CREATE TABLE "COURTS" 
   (	"COURT_ID" NUMBER, 
	"COURT_CODE" VARCHAR2(255 CHAR), 
	"COURT_DESC" VARCHAR2(255 CHAR), 
	"COURT_SHOW" VARCHAR2(255 CHAR), 
	"COURT_NUMBER" VARCHAR2(255 CHAR), 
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
	"COURT_TYPE_CODE" VARCHAR2(255 CHAR)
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
--  DDL for Table CSPS
--------------------------------------------------------

  CREATE TABLE "CSPS" 
   (	"CSP_ID" NUMBER, 
	"CSP_DESC" VARCHAR2(255 CHAR), 
	"CSP_SHOW" VARCHAR2(255 CHAR), 
	"CSP_ALIAS" VARCHAR2(255 CHAR), 
	"CSP_HOST_ALIAS" VARCHAR2(255 CHAR), 
	"CSP_HIDDEN" NUMBER(*,0) DEFAULT 1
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
	"WARRANT_ID" NUMBER, 
	"COURT_ID" NUMBER
   ) ;
--------------------------------------------------------
--  DDL for Table DB_VERSION
--------------------------------------------------------

  CREATE TABLE "DB_VERSION" 
   (	"DB_VERSION" VARCHAR2(10), 
	"DATE_VERSION" DATE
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
--  DDL for Table INPUT_FIELD_TYPES
--------------------------------------------------------

  CREATE TABLE "INPUT_FIELD_TYPES" 
   (	"IN_FIELD_TYPE_ID" NUMBER, 
	"IN_FIELD_TYPE_VALUE" VARCHAR2(50 CHAR), 
	"IN_FIELD_TYPE_SHOW" VARCHAR2(50 CHAR), 
	"IN_FIELD_TYPE_DESC" VARCHAR2(250 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table LEAS
--------------------------------------------------------

  CREATE TABLE "LEAS" 
   (	"LEA_ID" NUMBER, 
	"LEA_DESC" VARCHAR2(255 CHAR), 
	"LEA_SHOW" VARCHAR2(255 CHAR), 
	"LEA_ALIAS" VARCHAR2(255 CHAR), 
	"LEA_PATH_DEFAULT" VARCHAR2(255 CHAR), 
	"LEA_PATH_INTEGRATION" VARCHAR2(255 CHAR)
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
	"PROCEDURE_TYPE_SHOW" VARCHAR2(255 CHAR)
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
--  DDL for Table SENT_REQUESTS
--------------------------------------------------------

  CREATE TABLE "SENT_REQUESTS" 
   (	"SENT_REQUEST_PK_ID" NUMBER, 
	"SENT_REQUEST_ID" NUMBER, 
	"CR_ID" NUMBER, 
	"INPUT_FIELD_ID" NUMBER, 
	"START_DATE" VARCHAR2(255 CHAR), 
	"END_DATE" VARCHAR2(255 CHAR), 
	"USER_ID" NUMBER, 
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
	"REQUEST_NUMBER" VARCHAR2(255 CHAR)
   ) ;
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
--  DDL for Table USERS
--------------------------------------------------------

  CREATE TABLE "USERS" 
   (	"USER_ID" NUMBER, 
	"USER_NAME" VARCHAR2(255 CHAR), 
	"USER_PASS" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table WARRANT_ATTACHMENTS
--------------------------------------------------------

  CREATE TABLE "WARRANT_ATTACHMENTS" 
   (	"WARRANT_ATTACHMENT_ID" NUMBER, 
	"WARRANT_ATTACHMENT_CONTENT" BLOB, 
	"WARRANT_FILENAME" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table WARRANTS
--------------------------------------------------------

  CREATE TABLE "WARRANTS" 
   (	"WARRANT_PK_ID" NUMBER, 
	"WARRANT_ID" NUMBER, 
	"WARRANT_ID_XML" VARCHAR2(255 CHAR), 
	"WARRANT_CREATION_DATE" VARCHAR2(255 CHAR), 
	"WARRANT_ATTACHMENT_ID" NUMBER, 
	"PROCEDURE_TYPE_ID" NUMBER, 
	"PROCEDURE_NUMBER" VARCHAR2(16 CHAR), 
	"NUM_CONTAINED_REQUESTS" NUMBER, 
	"NUM_REF_INTERNA" VARCHAR2(20 CHAR)
   ) ;
   
   
   
--------------------------------------------------------
--  DDL for Index REJECTION_CAUSES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "REJECTION_CAUSES_PK" ON "REJECTION_CAUSES" ("REJECTION_CAUSE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index COUNTRIES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "COUNTRIES_PK" ON "COUNTRIES" ("COUNTRY_ID") 
  ;
--------------------------------------------------------
--  DDL for Index FLOW_STATES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "FLOW_STATES_PK" ON "FLOW_STATES" ("FLOW_STATE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index INPUT_FIELD_NAMES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "INPUT_FIELD_NAMES_PK" ON "INPUT_FIELD_NAMES" ("INPUT_FIELD_NAME_ID") 
  ;
--------------------------------------------------------
--  DDL for Index WARRANTS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "WARRANTS_PK" ON "WARRANTS" ("WARRANT_PK_ID") 
  ;
--------------------------------------------------------
--  DDL for Index REQUEST_STATUS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "REQUEST_STATUS_PK" ON "REQUEST_STATUS" ("REQUEST_STATUS_ID") 
  ;
--------------------------------------------------------
--  DDL for Index UNIQUE_CSP_CR
--------------------------------------------------------

  CREATE UNIQUE INDEX "UNIQUE_CSP_CR" ON "CSP_IMPLEMENTS_CR" ("CSP_ID", "CR_ID") 
  ;
--------------------------------------------------------
--  DDL for Index SERVICE_BLOCK_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "SERVICE_BLOCK_PK" ON "SERVICE_BLOCKS" ("SB_ID") 
  ;
--------------------------------------------------------
--  DDL for Index INPUT_FIELDS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "INPUT_FIELDS_PK" ON "INPUT_FIELD_TYPES" ("IN_FIELD_TYPE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index AUDIT_MODULES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "AUDIT_MODULES_PK" ON "AUDIT_MODULES" ("MODULE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index INPUT_FIELD_SIMPLES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "INPUT_FIELD_SIMPLES_PK" ON "INPUT_FIELDS" ("INPUT_FIELD_ID") 
  ;
--------------------------------------------------------
--  DDL for Index USERS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "USERS_PK" ON "USERS" ("USER_ID") 
  ;
--------------------------------------------------------
--  DDL for Index CSPS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "CSPS_PK" ON "CSPS" ("CSP_ID") 
  ;
--------------------------------------------------------
--  DDL for Index INPUT_FIELD_PAYMENTS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "INPUT_FIELD_PAYMENTS_PK" ON "INPUT_FIELD_PAYMENTS" ("INPUT_FIELD_PAYMENT_ID") 
  ;
--------------------------------------------------------
--  DDL for Index GET_STATUS_REQUESTS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "GET_STATUS_REQUESTS_PK" ON "GET_STATUS_REQUESTS" ("GET_STATUS_REQUEST_ID") 
  ;
--------------------------------------------------------
--  DDL for Index DATA_CATEGORIES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "DATA_CATEGORIES_PK" ON "DATA_CATEGORIES" ("DATA_CATEGORY_ID") 
  ;
--------------------------------------------------------
--  DDL for Index PROCEDURE_TYPES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "PROCEDURE_TYPES_PK" ON "PROCEDURE_TYPES" ("PROCEDURE_TYPE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index UK_SERVICE_BLOCK_SERVICES
--------------------------------------------------------

  CREATE UNIQUE INDEX "UK_SERVICE_BLOCK_SERVICES" ON "SERVICE_BLOCKS" ("SERVICE_BLOCK_ID", "SERVICE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index INPUT_FIELD_AUTH_INF_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "INPUT_FIELD_AUTH_INF_PK" ON "INPUT_FIELD_AUTH_INF" ("INPUT_FIELD_AUTH_INF_ID") 
  ;
--------------------------------------------------------
--  DDL for Index INPUT_FIELD_UTM_COORD_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "INPUT_FIELD_UTM_COORD_PK" ON "INPUT_FIELD_COORDINATES" ("INPUT_FIELD_COORD_ID") 
  ;
--------------------------------------------------------
--  DDL for Index FILES_WITH_ACK_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "FILES_WITH_ACK_PK" ON "FILES_WITH_ACK" ("FILENAME_ID") 
  ;
--------------------------------------------------------
--  DDL for Index DATA_HEADERS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "DATA_HEADERS_PK" ON "DATA_HEADERS" ("DATA_HEADER_ID") 
  ;
--------------------------------------------------------
--  DDL for Index PROVINCES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "PROVINCES_PK" ON "PROVINCES" ("PROVINCE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index COURT_TYPES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "COURT_TYPES_PK" ON "COURT_TYPES" ("COURT_TYPE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index CANCEL_REQUESTS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "CANCEL_REQUESTS_PK" ON "CANCEL_REQUESTS" ("CANCEL_REQUEST_ID") 
  ;
--------------------------------------------------------
--  DDL for Index NR_INTERNA_UNIQUE
--------------------------------------------------------

  CREATE UNIQUE INDEX "NR_INTERNA_UNIQUE" ON "WARRANTS" ("NUM_REF_INTERNA") 
  ;
--------------------------------------------------------
--  DDL for Index TOWNS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "TOWNS_PK" ON "TOWNS" ("TOWN_ID") 
  ;
--------------------------------------------------------
--  DDL for Index ACCESS_LOG_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "ACCESS_LOG_PK" ON "ACCESS_LOG" ("ACCESS_LOG_ID") 
  ;
--------------------------------------------------------
--  DDL for Index TOWN_CODE_UNIQUE
--------------------------------------------------------

  CREATE UNIQUE INDEX "TOWN_CODE_UNIQUE" ON "TOWNS" ("TOWN_CODE_XML") 
  ;
--------------------------------------------------------
--  DDL for Index REQUESTS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "REQUESTS_PK" ON "SENT_REQUESTS" ("SENT_REQUEST_PK_ID") 
  ;
--------------------------------------------------------
--  DDL for Index AUDIT_ACTIONS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "AUDIT_ACTIONS_PK" ON "AUDIT_ACTIONS" ("ACTION_ID") 
  ;
--------------------------------------------------------
--  DDL for Index SERVICES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "SERVICES_PK" ON "SERVICES" ("SERVICE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index REQUEST_RESPONSE_DATA_TYPES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "REQUEST_RESPONSE_DATA_TYPES_PK" ON "REQUEST_RESPONSE_DATA_TYPES" ("REQ_RSP_DATA_TYPE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index INPUT_FIELD_IP_PORT_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "INPUT_FIELD_IP_PORT_PK" ON "INPUT_FIELD_IP_PORT" ("INPUT_FIELD_IP_PORT_ID") 
  ;
--------------------------------------------------------
--  DDL for Index CSP_IMPLEMENTS_CR_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "CSP_IMPLEMENTS_CR_PK" ON "CSP_IMPLEMENTS_CR" ("CSP_IMPLEMENTS_CR_ID") 
  ;
--------------------------------------------------------
--  DDL for Index WARRANT_ID_XML_UNIQUE
--------------------------------------------------------

  CREATE UNIQUE INDEX "WARRANT_ID_XML_UNIQUE" ON "WARRANTS" ("WARRANT_ID_XML") 
  ;
--------------------------------------------------------
--  DDL for Index REQUEST_FIELDS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "REQUEST_FIELDS_PK" ON "REQUEST_FIELD_TYPES" ("REQ_FIELD_TYPE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index QUERY_TYPES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "QUERY_TYPES_PK" ON "QUERY_TYPES" ("QUERY_TYPE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index INPUT_FIELD_ADD_INF_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "INPUT_FIELD_ADD_INF_PK" ON "INPUT_FIELD_ADDR_INF" ("INPUT_FIELD_ADD_INF_ID") 
  ;
--------------------------------------------------------
--  DDL for Index PROVINCE_CODE_UNIQUE
--------------------------------------------------------

  CREATE UNIQUE INDEX "PROVINCE_CODE_UNIQUE" ON "PROVINCES" ("PROVINCE_CODE") 
  ;
--------------------------------------------------------
--  DDL for Index COURTS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "COURTS_PK" ON "COURTS" ("COURT_ID") 
  ;
--------------------------------------------------------
--  DDL for Index WARRANT_ATTACHMENTS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "WARRANT_ATTACHMENTS_PK" ON "WARRANT_ATTACHMENTS" ("WARRANT_ATTACHMENT_ID") 
  ;
--------------------------------------------------------
--  DDL for Index CATALOGUE_REQUESTS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "CATALOGUE_REQUESTS_PK" ON "CATALOGUE_REQUESTS" ("CR_ID") 
  ;
--------------------------------------------------------
--  DDL for Index PRIORITIES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "PRIORITIES_PK" ON "PRIORITIES" ("PRIORITY_ID") 
  ;
--------------------------------------------------------
--  DDL for Index INPUT_FIELD_TEL_DEV_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "INPUT_FIELD_TEL_DEV_PK" ON "INPUT_FIELD_NUM_SERIE" ("INPUT_FIELD_NUM_SERIE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index TABLE1_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "TABLE1_PK" ON "AUDIT_REGISTER" ("AUDIT_ID") 
  ;
--------------------------------------------------------
--  DDL for Index LEAS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "LEAS_PK" ON "LEAS" ("LEA_ID") 
  ;

--------------------------------------------------------
--  Constraints for Table INPUT_FIELD_IP_PORT
--------------------------------------------------------

  ALTER TABLE "INPUT_FIELD_IP_PORT" ADD CONSTRAINT "INPUT_FIELD_IP_PORT_PK" PRIMARY KEY ("INPUT_FIELD_IP_PORT_ID") ENABLE;
 
  ALTER TABLE "INPUT_FIELD_IP_PORT" MODIFY ("INPUT_FIELD_IP_PORT_ID" NOT NULL ENABLE);
 
  ALTER TABLE "INPUT_FIELD_IP_PORT" MODIFY ("INPUT_FIELD_TYPE_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table COURTS
--------------------------------------------------------

  ALTER TABLE "COURTS" ADD CONSTRAINT "COURTS_PK" PRIMARY KEY ("COURT_ID") ENABLE;
 
  ALTER TABLE "COURTS" MODIFY ("COURT_ID" NOT NULL ENABLE);
 
  ALTER TABLE "COURTS" MODIFY ("COURT_DESC" NOT NULL ENABLE);
 
  ALTER TABLE "COURTS" MODIFY ("COURT_TYPE_ID" NOT NULL ENABLE);
 
  ALTER TABLE "COURTS" MODIFY ("TOWN_ID" NOT NULL ENABLE);
 
  ALTER TABLE "COURTS" MODIFY ("PROVINCE_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table DATA_CATEGORIES
--------------------------------------------------------

  ALTER TABLE "DATA_CATEGORIES" ADD CONSTRAINT "DATA_CATEGORIES_PK" PRIMARY KEY ("DATA_CATEGORY_ID") ENABLE;
 
  ALTER TABLE "DATA_CATEGORIES" MODIFY ("DATA_CATEGORY_ID" NOT NULL ENABLE);
 
  ALTER TABLE "DATA_CATEGORIES" MODIFY ("DATA_CATEGORY_VALUE" NOT NULL ENABLE);
 
  ALTER TABLE "DATA_CATEGORIES" MODIFY ("DATA_CATEGORY_SHOW" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table SERVICES
--------------------------------------------------------

  ALTER TABLE "SERVICES" ADD CONSTRAINT "SERVICES_PK" PRIMARY KEY ("SERVICE_ID") ENABLE;
 
  ALTER TABLE "SERVICES" MODIFY ("SERVICE_ID" NOT NULL ENABLE);
 
  ALTER TABLE "SERVICES" MODIFY ("SERVICE_VALUE" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table CSPS
--------------------------------------------------------

  ALTER TABLE "CSPS" ADD CONSTRAINT "CSPS_PK" PRIMARY KEY ("CSP_ID") ENABLE;
 
  ALTER TABLE "CSPS" MODIFY ("CSP_ID" NOT NULL ENABLE);
 
  ALTER TABLE "CSPS" MODIFY ("CSP_DESC" NOT NULL ENABLE);
 
  ALTER TABLE "CSPS" MODIFY ("CSP_HIDDEN" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table SENT_REQUESTS
--------------------------------------------------------

  ALTER TABLE "SENT_REQUESTS" ADD CONSTRAINT "REQUESTS_PK" PRIMARY KEY ("SENT_REQUEST_PK_ID") ENABLE;
 
  ALTER TABLE "SENT_REQUESTS" MODIFY ("SENT_REQUEST_PK_ID" NOT NULL ENABLE);
 
  ALTER TABLE "SENT_REQUESTS" MODIFY ("SENT_REQUEST_ID" NOT NULL ENABLE);
 
  ALTER TABLE "SENT_REQUESTS" MODIFY ("CR_ID" NOT NULL ENABLE);
 
  ALTER TABLE "SENT_REQUESTS" MODIFY ("INPUT_FIELD_ID" NOT NULL ENABLE);
 
  ALTER TABLE "SENT_REQUESTS" MODIFY ("CREATION_DATE" NOT NULL ENABLE);
 
  ALTER TABLE "SENT_REQUESTS" MODIFY ("DATA_HEADER_ID" NOT NULL ENABLE);
 
  ALTER TABLE "SENT_REQUESTS" MODIFY ("PRIORITY_ID" NOT NULL ENABLE);
 
  ALTER TABLE "SENT_REQUESTS" MODIFY ("RD_HEADER_ID" NOT NULL ENABLE);
 
  ALTER TABLE "SENT_REQUESTS" MODIFY ("REQUEST_NUMBER" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table INPUT_FIELD_AUTH_INF
--------------------------------------------------------

  ALTER TABLE "INPUT_FIELD_AUTH_INF" ADD CONSTRAINT "INPUT_FIELD_AUTH_INF_PK" PRIMARY KEY ("INPUT_FIELD_AUTH_INF_ID") ENABLE;
 
  ALTER TABLE "INPUT_FIELD_AUTH_INF" MODIFY ("INPUT_FIELD_AUTH_INF_ID" NOT NULL ENABLE);
 
  ALTER TABLE "INPUT_FIELD_AUTH_INF" MODIFY ("INPUT_FIELD_AUTH_INF_DOCUMENT" NOT NULL ENABLE);
 
  ALTER TABLE "INPUT_FIELD_AUTH_INF" MODIFY ("INPUT_FIELD_AUTH_INF_TYPE" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table CSP_IMPLEMENTS_CR
--------------------------------------------------------

  ALTER TABLE "CSP_IMPLEMENTS_CR" ADD CONSTRAINT "CHK_CR_IMPL" CHECK (CR_IMPLEMENTED IN (0,1)) ENABLE;
 
  ALTER TABLE "CSP_IMPLEMENTS_CR" ADD CONSTRAINT "CSP_IMPLEMENTS_CR_PK" PRIMARY KEY ("CSP_IMPLEMENTS_CR_ID") ENABLE;
 
  ALTER TABLE "CSP_IMPLEMENTS_CR" MODIFY ("CSP_IMPLEMENTS_CR_ID" NOT NULL ENABLE);
 
  ALTER TABLE "CSP_IMPLEMENTS_CR" MODIFY ("CSP_ID" NOT NULL ENABLE);
 
  ALTER TABLE "CSP_IMPLEMENTS_CR" MODIFY ("CR_ID" NOT NULL ENABLE);
 
  ALTER TABLE "CSP_IMPLEMENTS_CR" MODIFY ("CR_IMPLEMENTED" NOT NULL ENABLE);
 
  ALTER TABLE "CSP_IMPLEMENTS_CR" ADD CONSTRAINT "UNIQUE_CSP_CR" UNIQUE ("CSP_ID", "CR_ID") ENABLE;
--------------------------------------------------------
--  Constraints for Table USERS
--------------------------------------------------------

  ALTER TABLE "USERS" MODIFY ("USER_ID" NOT NULL ENABLE);
 
  ALTER TABLE "USERS" MODIFY ("USER_NAME" NOT NULL ENABLE);
 
  ALTER TABLE "USERS" ADD CONSTRAINT "USERS_PK" PRIMARY KEY ("USER_ID") ENABLE;
--------------------------------------------------------
--  Constraints for Table AUDIT_MODULES
--------------------------------------------------------

  ALTER TABLE "AUDIT_MODULES" ADD CONSTRAINT "AUDIT_MODULES_PK" PRIMARY KEY ("MODULE_ID") ENABLE;
 
  ALTER TABLE "AUDIT_MODULES" MODIFY ("MODULE_ID" NOT NULL ENABLE);
 
  ALTER TABLE "AUDIT_MODULES" MODIFY ("MODULE_NAME" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table REQUEST_RESPONSE_DATA_TYPES
--------------------------------------------------------

  ALTER TABLE "REQUEST_RESPONSE_DATA_TYPES" ADD CONSTRAINT "REQUEST_RESPONSE_DATA_TYPES_PK" PRIMARY KEY ("REQ_RSP_DATA_TYPE_ID") ENABLE;
 
  ALTER TABLE "REQUEST_RESPONSE_DATA_TYPES" MODIFY ("REQ_RSP_DATA_TYPE_ID" NOT NULL ENABLE);
 
  ALTER TABLE "REQUEST_RESPONSE_DATA_TYPES" MODIFY ("REQ_RSP_DATA_TYPE_VALUE" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table REJECTION_CAUSES
--------------------------------------------------------

  ALTER TABLE "REJECTION_CAUSES" ADD CONSTRAINT "REJECTION_CAUSES_PK" PRIMARY KEY ("REJECTION_CAUSE_ID") ENABLE;
 
  ALTER TABLE "REJECTION_CAUSES" MODIFY ("REJECTION_CAUSE_ID" NOT NULL ENABLE);
 
  ALTER TABLE "REJECTION_CAUSES" MODIFY ("REJECTION_CAUSE_NAME" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table PROCEDURE_TYPES
--------------------------------------------------------

  ALTER TABLE "PROCEDURE_TYPES" ADD CONSTRAINT "PROCEDURE_TYPES_PK" PRIMARY KEY ("PROCEDURE_TYPE_ID") ENABLE;
 
  ALTER TABLE "PROCEDURE_TYPES" MODIFY ("PROCEDURE_TYPE_ID" NOT NULL ENABLE);
 
  ALTER TABLE "PROCEDURE_TYPES" MODIFY ("PROCEDURE_TYPE_DESC" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table INPUT_FIELD_PAYMENTS
--------------------------------------------------------

  ALTER TABLE "INPUT_FIELD_PAYMENTS" ADD CONSTRAINT "INPUT_FIELD_PAYMENTS_PK" PRIMARY KEY ("INPUT_FIELD_PAYMENT_ID") ENABLE;
 
  ALTER TABLE "INPUT_FIELD_PAYMENTS" MODIFY ("INPUT_FIELD_PAYMENT_METHOD_NUM" NOT NULL ENABLE);
 
  ALTER TABLE "INPUT_FIELD_PAYMENTS" MODIFY ("INPUT_FIELD_PAYMENT_AMOUNT" NOT NULL ENABLE);
 
  ALTER TABLE "INPUT_FIELD_PAYMENTS" MODIFY ("INPUT_FIELD_PAYMENT_DATE" NOT NULL ENABLE);
 
  ALTER TABLE "INPUT_FIELD_PAYMENTS" MODIFY ("INPUT_FIELD_TYPE_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table FLOW_STATES
--------------------------------------------------------

  ALTER TABLE "FLOW_STATES" ADD CONSTRAINT "FLOW_STATES_PK" PRIMARY KEY ("FLOW_STATE_ID") ENABLE;
 
  ALTER TABLE "FLOW_STATES" MODIFY ("FLOW_STATE_ID" NOT NULL ENABLE);
 
  ALTER TABLE "FLOW_STATES" MODIFY ("FLOW_STATE_SHOW" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table SERVICE_BLOCKS
--------------------------------------------------------

  ALTER TABLE "SERVICE_BLOCKS" ADD CONSTRAINT "SERVICE_BLOCK_PK" PRIMARY KEY ("SB_ID") ENABLE;
 
  ALTER TABLE "SERVICE_BLOCKS" MODIFY ("SB_ID" NOT NULL ENABLE);
 
  ALTER TABLE "SERVICE_BLOCKS" MODIFY ("SERVICE_BLOCK_ID" NOT NULL ENABLE);
 
  ALTER TABLE "SERVICE_BLOCKS" MODIFY ("SERVICE_BLOCK_VALUE" NOT NULL ENABLE);
 
  ALTER TABLE "SERVICE_BLOCKS" MODIFY ("SERVICE_BLOCK_SHOW" NOT NULL ENABLE);
 
  ALTER TABLE "SERVICE_BLOCKS" ADD CONSTRAINT "UK_SERVICE_BLOCK_SERVICES" UNIQUE ("SERVICE_BLOCK_ID", "SERVICE_ID") ENABLE;
--------------------------------------------------------
--  Constraints for Table INPUT_FIELDS
--------------------------------------------------------

  ALTER TABLE "INPUT_FIELDS" ADD CONSTRAINT "INPUT_FIELD_SIMPLES_PK" PRIMARY KEY ("INPUT_FIELD_ID") ENABLE;
 
  ALTER TABLE "INPUT_FIELDS" MODIFY ("INPUT_FIELD_ID" NOT NULL ENABLE);
 
  ALTER TABLE "INPUT_FIELDS" MODIFY ("INPUT_FIELD_TYPE_ID" NOT NULL ENABLE);
 
  ALTER TABLE "INPUT_FIELDS" MODIFY ("INPUT_FIELD_VALUE" NOT NULL ENABLE);
 
  ALTER TABLE "INPUT_FIELDS" MODIFY ("FIELD_TYPE_DESC" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table REQUEST_STATUS
--------------------------------------------------------

  ALTER TABLE "REQUEST_STATUS" ADD CONSTRAINT "REQUEST_STATUS_PK" PRIMARY KEY ("REQUEST_STATUS_ID") ENABLE;
 
  ALTER TABLE "REQUEST_STATUS" MODIFY ("REQUEST_STATUS_ID" NOT NULL ENABLE);
 
  ALTER TABLE "REQUEST_STATUS" MODIFY ("REQUEST_STATUS_NAME" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table CATALOGUE_REQUESTS
--------------------------------------------------------

  ALTER TABLE "CATALOGUE_REQUESTS" ADD CONSTRAINT "CATALOGUE_REQUESTS_PK" PRIMARY KEY ("CR_ID") ENABLE;
 
  ALTER TABLE "CATALOGUE_REQUESTS" MODIFY ("CR_ID" NOT NULL ENABLE);
 
  ALTER TABLE "CATALOGUE_REQUESTS" MODIFY ("CATALOGUE_REQUEST_ID" NOT NULL ENABLE);
 
  ALTER TABLE "CATALOGUE_REQUESTS" MODIFY ("CATALOGUE_REQUEST_VALUE" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table AUDIT_ACTIONS
--------------------------------------------------------

  ALTER TABLE "AUDIT_ACTIONS" ADD CONSTRAINT "AUDIT_ACTIONS_PK" PRIMARY KEY ("ACTION_ID") ENABLE;
 
  ALTER TABLE "AUDIT_ACTIONS" MODIFY ("ACTION_ID" NOT NULL ENABLE);
 
  ALTER TABLE "AUDIT_ACTIONS" MODIFY ("MODULE_ID" NOT NULL ENABLE);
 
  ALTER TABLE "AUDIT_ACTIONS" MODIFY ("ACTION_NAME" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table INPUT_FIELD_NAMES
--------------------------------------------------------

  ALTER TABLE "INPUT_FIELD_NAMES" ADD CONSTRAINT "INPUT_FIELD_NAMES_PK" PRIMARY KEY ("INPUT_FIELD_NAME_ID") ENABLE;
 
  ALTER TABLE "INPUT_FIELD_NAMES" MODIFY ("INPUT_FIELD_NAME_ID" NOT NULL ENABLE);
 
  ALTER TABLE "INPUT_FIELD_NAMES" MODIFY ("INPUT_FIELD_TYPE_ID" NOT NULL ENABLE);
 
  ALTER TABLE "INPUT_FIELD_NAMES" MODIFY ("SURNAME" NOT NULL ENABLE);
 
  ALTER TABLE "INPUT_FIELD_NAMES" MODIFY ("FIRSTNAME" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table COURT_TYPES
--------------------------------------------------------

  ALTER TABLE "COURT_TYPES" ADD CONSTRAINT "COURT_TYPES_PK" PRIMARY KEY ("COURT_TYPE_ID") ENABLE;
 
  ALTER TABLE "COURT_TYPES" MODIFY ("COURT_TYPE_ID" NOT NULL ENABLE);
 
  ALTER TABLE "COURT_TYPES" MODIFY ("COURT_TYPE_NAME" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table ACCESS_LOG
--------------------------------------------------------

  ALTER TABLE "ACCESS_LOG" ADD CONSTRAINT "ACCESS_LOG_PK" PRIMARY KEY ("ACCESS_LOG_ID") ENABLE;
 
  ALTER TABLE "ACCESS_LOG" MODIFY ("ACCESS_LOG_ID" NOT NULL ENABLE);
 
  ALTER TABLE "ACCESS_LOG" MODIFY ("SILC_USER_ID" NOT NULL ENABLE);
 
  ALTER TABLE "ACCESS_LOG" MODIFY ("ACCESS_DATE_TIME" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table INPUT_FIELD_COORDINATES
--------------------------------------------------------

  ALTER TABLE "INPUT_FIELD_COORDINATES" ADD CONSTRAINT "INPUT_FIELD_UTM_COORD_PK" PRIMARY KEY ("INPUT_FIELD_COORD_ID") ENABLE;
 
  ALTER TABLE "INPUT_FIELD_COORDINATES" MODIFY ("INPUT_FIELD_COORD_ID" NOT NULL ENABLE);
 
  ALTER TABLE "INPUT_FIELD_COORDINATES" MODIFY ("INPUT_FIELD_TYPE_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table INPUT_FIELD_ADDR_INF
--------------------------------------------------------

  ALTER TABLE "INPUT_FIELD_ADDR_INF" ADD CONSTRAINT "INPUT_FIELD_ADD_INF_PK" PRIMARY KEY ("INPUT_FIELD_ADD_INF_ID") ENABLE;
 
  ALTER TABLE "INPUT_FIELD_ADDR_INF" MODIFY ("INPUT_FIELD_ADD_INF_ID" NOT NULL ENABLE);
 
  ALTER TABLE "INPUT_FIELD_ADDR_INF" MODIFY ("INPUT_FIELD_TYPE_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table CANCEL_REQUESTS
--------------------------------------------------------

  ALTER TABLE "CANCEL_REQUESTS" ADD CONSTRAINT "CANCEL_REQUESTS_PK" PRIMARY KEY ("CANCEL_REQUEST_ID") ENABLE;
 
  ALTER TABLE "CANCEL_REQUESTS" MODIFY ("CANCEL_REQUEST_ID" NOT NULL ENABLE);
 
  ALTER TABLE "CANCEL_REQUESTS" MODIFY ("DATA_HEADER_ID" NOT NULL ENABLE);
 
  ALTER TABLE "CANCEL_REQUESTS" MODIFY ("SENT_REQUEST_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table FILES_WITH_ACK
--------------------------------------------------------

  ALTER TABLE "FILES_WITH_ACK" ADD CONSTRAINT "FILES_WITH_ACK_PK" PRIMARY KEY ("FILENAME_ID") ENABLE;
 
  ALTER TABLE "FILES_WITH_ACK" MODIFY ("FILENAME_ID" NOT NULL ENABLE);
 
  ALTER TABLE "FILES_WITH_ACK" MODIFY ("FILENAME" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table INPUT_FIELD_NUM_SERIE
--------------------------------------------------------

  ALTER TABLE "INPUT_FIELD_NUM_SERIE" ADD CONSTRAINT "INPUT_FIELD_TEL_DEV_PK" PRIMARY KEY ("INPUT_FIELD_NUM_SERIE_ID") ENABLE;
 
  ALTER TABLE "INPUT_FIELD_NUM_SERIE" MODIFY ("INPUT_FIELD_NUM_SERIE_ID" NOT NULL ENABLE);
 
  ALTER TABLE "INPUT_FIELD_NUM_SERIE" MODIFY ("INPUT_FIELD_TYPE_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table QUERY_TYPES
--------------------------------------------------------

  ALTER TABLE "QUERY_TYPES" ADD CONSTRAINT "QUERY_TYPES_PK" PRIMARY KEY ("QUERY_TYPE_ID") ENABLE;
 
  ALTER TABLE "QUERY_TYPES" MODIFY ("QUERY_TYPE_ID" NOT NULL ENABLE);
 
  ALTER TABLE "QUERY_TYPES" MODIFY ("QUERY_TYPE_VALUE" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table PRIORITIES
--------------------------------------------------------

  ALTER TABLE "PRIORITIES" ADD CONSTRAINT "PRIORITIES_PK" PRIMARY KEY ("PRIORITY_ID") ENABLE;
 
  ALTER TABLE "PRIORITIES" MODIFY ("PRIORITY_ID" NOT NULL ENABLE);
 
  ALTER TABLE "PRIORITIES" MODIFY ("PRIORITY_DESC" NOT NULL ENABLE);
 
  ALTER TABLE "PRIORITIES" MODIFY ("PRIORITY_CODE_XML" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table WARRANTS
--------------------------------------------------------

  ALTER TABLE "WARRANTS" ADD CONSTRAINT "NR_INTERNA_UNIQUE" UNIQUE ("NUM_REF_INTERNA") ENABLE;
 
  ALTER TABLE "WARRANTS" MODIFY ("WARRANT_PK_ID" NOT NULL ENABLE);
 
  ALTER TABLE "WARRANTS" MODIFY ("WARRANT_ID" NOT NULL ENABLE);
 
  ALTER TABLE "WARRANTS" MODIFY ("NUM_CONTAINED_REQUESTS" NOT NULL ENABLE);
 
  ALTER TABLE "WARRANTS" MODIFY ("NUM_REF_INTERNA" NOT NULL ENABLE);
 
  ALTER TABLE "WARRANTS" ADD CONSTRAINT "WARRANTS_PK" PRIMARY KEY ("WARRANT_PK_ID") ENABLE;
 
  ALTER TABLE "WARRANTS" ADD CONSTRAINT "WARRANT_ID_XML_UNIQUE" UNIQUE ("WARRANT_ID_XML") ENABLE;
--------------------------------------------------------
--  Constraints for Table COUNTRIES
--------------------------------------------------------

  ALTER TABLE "COUNTRIES" ADD CONSTRAINT "COUNTRIES_PK" PRIMARY KEY ("COUNTRY_ID") ENABLE;
 
  ALTER TABLE "COUNTRIES" MODIFY ("COUNTRY_CODE" NOT NULL ENABLE);
 
  ALTER TABLE "COUNTRIES" MODIFY ("COUNTRY_NAME" NOT NULL ENABLE);
 
  ALTER TABLE "COUNTRIES" MODIFY ("COUNTRY_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table AUDIT_REGISTER
--------------------------------------------------------

  ALTER TABLE "AUDIT_REGISTER" MODIFY ("AUDIT_ID" NOT NULL ENABLE);
 
  ALTER TABLE "AUDIT_REGISTER" MODIFY ("ACTION_ID" NOT NULL ENABLE);
 
  ALTER TABLE "AUDIT_REGISTER" MODIFY ("AUDIT_DATE_TIME" NOT NULL ENABLE);
 
  ALTER TABLE "AUDIT_REGISTER" ADD CONSTRAINT "TABLE1_PK" PRIMARY KEY ("AUDIT_ID") ENABLE;
--------------------------------------------------------
--  Constraints for Table ADDITIONAL_ATTACHMENTS
--------------------------------------------------------

  ALTER TABLE "ADDITIONAL_ATTACHMENTS" MODIFY ("ADDITIONAL_ATTACHMENT_ID" NOT NULL ENABLE);
 
  ALTER TABLE "ADDITIONAL_ATTACHMENTS" MODIFY ("ADDITIONAL_ATTACHMENT_CONTENT" NOT NULL ENABLE);
 
  ALTER TABLE "ADDITIONAL_ATTACHMENTS" MODIFY ("ADDITIONAL_ATTACHMENT_FILENAME" NOT NULL ENABLE);
 
  ALTER TABLE "ADDITIONAL_ATTACHMENTS" ADD PRIMARY KEY ("ADDITIONAL_ATTACHMENT_ID") ENABLE;
--------------------------------------------------------
--  Constraints for Table REQUEST_FIELD_TYPES
--------------------------------------------------------

  ALTER TABLE "REQUEST_FIELD_TYPES" ADD CONSTRAINT "REQUEST_FIELDS_PK" PRIMARY KEY ("REQ_FIELD_TYPE_ID") ENABLE;
 
  ALTER TABLE "REQUEST_FIELD_TYPES" MODIFY ("REQ_FIELD_TYPE_ID" NOT NULL ENABLE);
 
  ALTER TABLE "REQUEST_FIELD_TYPES" MODIFY ("REQ_FIELD_TYPE_VALUE" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table LEAS
--------------------------------------------------------

  ALTER TABLE "LEAS" ADD CONSTRAINT "LEAS_PK" PRIMARY KEY ("LEA_ID") ENABLE;
 
  ALTER TABLE "LEAS" MODIFY ("LEA_ID" NOT NULL ENABLE);
 
  ALTER TABLE "LEAS" MODIFY ("LEA_ALIAS" NOT NULL ENABLE);
 
  ALTER TABLE "LEAS" MODIFY ("LEA_PATH_DEFAULT" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table TOWNS
--------------------------------------------------------

  ALTER TABLE "TOWNS" MODIFY ("TOWN_ID" NOT NULL ENABLE);
 
  ALTER TABLE "TOWNS" MODIFY ("TOWN_NAME" NOT NULL ENABLE);
 
  ALTER TABLE "TOWNS" MODIFY ("HAS_COURT" NOT NULL ENABLE);
 
  ALTER TABLE "TOWNS" MODIFY ("TOWN_SHOW" NOT NULL ENABLE);
 
  ALTER TABLE "TOWNS" MODIFY ("PROVINCE_CODE" NOT NULL ENABLE);
 
  ALTER TABLE "TOWNS" MODIFY ("TOWN_CODE" NOT NULL ENABLE);
 
  ALTER TABLE "TOWNS" ADD CONSTRAINT "TOWNS_PK" PRIMARY KEY ("TOWN_ID") ENABLE;
 
  ALTER TABLE "TOWNS" ADD CONSTRAINT "TOWN_CODE_UNIQUE" UNIQUE ("TOWN_CODE_XML") ENABLE;
--------------------------------------------------------
--  Constraints for Table WARRANT_ATTACHMENTS
--------------------------------------------------------

  ALTER TABLE "WARRANT_ATTACHMENTS" MODIFY ("WARRANT_ATTACHMENT_ID" NOT NULL ENABLE);
 
  ALTER TABLE "WARRANT_ATTACHMENTS" MODIFY ("WARRANT_ATTACHMENT_CONTENT" NOT NULL ENABLE);
 
  ALTER TABLE "WARRANT_ATTACHMENTS" MODIFY ("WARRANT_FILENAME" NOT NULL ENABLE);
 
  ALTER TABLE "WARRANT_ATTACHMENTS" ADD CONSTRAINT "WARRANT_ATTACHMENTS_PK" PRIMARY KEY ("WARRANT_ATTACHMENT_ID") ENABLE;
--------------------------------------------------------
--  Constraints for Table INPUT_FIELD_TYPES
--------------------------------------------------------

  ALTER TABLE "INPUT_FIELD_TYPES" ADD CONSTRAINT "INPUT_FIELDS_PK" PRIMARY KEY ("IN_FIELD_TYPE_ID") ENABLE;
 
  ALTER TABLE "INPUT_FIELD_TYPES" MODIFY ("IN_FIELD_TYPE_ID" NOT NULL ENABLE);
 
  ALTER TABLE "INPUT_FIELD_TYPES" MODIFY ("IN_FIELD_TYPE_VALUE" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table DATA_HEADERS
--------------------------------------------------------

  ALTER TABLE "DATA_HEADERS" ADD CONSTRAINT "DATA_HEADERS_PK" PRIMARY KEY ("DATA_HEADER_ID") ENABLE;
 
  ALTER TABLE "DATA_HEADERS" MODIFY ("DATA_HEADER_ID" NOT NULL ENABLE);
 
  ALTER TABLE "DATA_HEADERS" MODIFY ("COUNTRY_ID" NOT NULL ENABLE);
 
  ALTER TABLE "DATA_HEADERS" MODIFY ("CSP_ID" NOT NULL ENABLE);
 
  ALTER TABLE "DATA_HEADERS" MODIFY ("TIMESTAMP" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table PROVINCES
--------------------------------------------------------

  ALTER TABLE "PROVINCES" ADD CONSTRAINT "PROVINCES_PK" PRIMARY KEY ("PROVINCE_ID") ENABLE;
 
  ALTER TABLE "PROVINCES" ADD CONSTRAINT "PROVINCE_CODE_UNIQUE" UNIQUE ("PROVINCE_CODE") ENABLE;
 
  ALTER TABLE "PROVINCES" MODIFY ("PROVINCE_ID" NOT NULL ENABLE);
 
  ALTER TABLE "PROVINCES" MODIFY ("PROVINCE_NAME" NOT NULL ENABLE);
 
  ALTER TABLE "PROVINCES" MODIFY ("COUNTRY_ID" NOT NULL ENABLE);
 
  ALTER TABLE "PROVINCES" MODIFY ("PROVINCE_CODE" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table GET_STATUS_REQUESTS
--------------------------------------------------------

  ALTER TABLE "GET_STATUS_REQUESTS" ADD CONSTRAINT "GET_STATUS_REQUESTS_PK" PRIMARY KEY ("GET_STATUS_REQUEST_ID") ENABLE;
 
  ALTER TABLE "GET_STATUS_REQUESTS" MODIFY ("GET_STATUS_REQUEST_ID" NOT NULL ENABLE);
 
  ALTER TABLE "GET_STATUS_REQUESTS" MODIFY ("RD_HEADER_ID" NOT NULL ENABLE);
 
  ALTER TABLE "GET_STATUS_REQUESTS" MODIFY ("DATA_HEADER_ID" NOT NULL ENABLE);
 
  ALTER TABLE "GET_STATUS_REQUESTS" MODIFY ("SENT_REQUEST_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table DB_VERSION
--------------------------------------------------------

  ALTER TABLE "DB_VERSION" MODIFY ("DB_VERSION" NOT NULL ENABLE);


--------------------------------------------------------
--  Ref Constraints for Table AUDIT_ACTIONS
--------------------------------------------------------

  ALTER TABLE "AUDIT_ACTIONS" ADD CONSTRAINT "AUDIT_ACTIONS_FK1" FOREIGN KEY ("MODULE_ID")
	  REFERENCES "AUDIT_MODULES" ("MODULE_ID") ENABLE;

--------------------------------------------------------
--  Ref Constraints for Table AUDIT_REGISTER
--------------------------------------------------------

  ALTER TABLE "AUDIT_REGISTER" ADD CONSTRAINT "AUDIT_REGISTER_FK3" FOREIGN KEY ("ACTION_ID")
	  REFERENCES "AUDIT_ACTIONS" ("ACTION_ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table CANCEL_REQUESTS
--------------------------------------------------------

  ALTER TABLE "CANCEL_REQUESTS" ADD CONSTRAINT "FK_DATA_HEADER_CANCEL" FOREIGN KEY ("DATA_HEADER_ID")
	  REFERENCES "DATA_HEADERS" ("DATA_HEADER_ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table CATALOGUE_REQUESTS
--------------------------------------------------------

  ALTER TABLE "CATALOGUE_REQUESTS" ADD CONSTRAINT "FK_CR_DATA_CATEGORY_ID" FOREIGN KEY ("DATA_CATEGORY_ID")
	  REFERENCES "DATA_CATEGORIES" ("DATA_CATEGORY_ID") ENABLE;
 
  ALTER TABLE "CATALOGUE_REQUESTS" ADD CONSTRAINT "FK_CR_INPUT_FIELD_ID" FOREIGN KEY ("IN_FIELD_TYPE_ID")
	  REFERENCES "INPUT_FIELD_TYPES" ("IN_FIELD_TYPE_ID") ENABLE;
 
  ALTER TABLE "CATALOGUE_REQUESTS" ADD CONSTRAINT "FK_CR_QUERY_TYPE_ID" FOREIGN KEY ("QUERY_TYPE_ID")
	  REFERENCES "QUERY_TYPES" ("QUERY_TYPE_ID") ENABLE;
 
  ALTER TABLE "CATALOGUE_REQUESTS" ADD CONSTRAINT "FK_CR_REQUEST_FIELD_ID" FOREIGN KEY ("REQ_FIELD_TYPE_ID")
	  REFERENCES "REQUEST_FIELD_TYPES" ("REQ_FIELD_TYPE_ID") ENABLE;
 
  ALTER TABLE "CATALOGUE_REQUESTS" ADD CONSTRAINT "FK_CR_SERVICE_ID" FOREIGN KEY ("SERVICE_ID")
	  REFERENCES "SERVICES" ("SERVICE_ID") ENABLE;
 
  ALTER TABLE "CATALOGUE_REQUESTS" ADD CONSTRAINT "FK_REQ_RSP_DATA_TYPE" FOREIGN KEY ("REQ_RSP_DATA_TYPE_ID")
	  REFERENCES "REQUEST_RESPONSE_DATA_TYPES" ("REQ_RSP_DATA_TYPE_ID") ENABLE;
 
  ALTER TABLE "CATALOGUE_REQUESTS" ADD CONSTRAINT "FK_SERVICE_BLOCK_ID" FOREIGN KEY ("SERVICE_BLOCK_ID", "SERVICE_ID")
	  REFERENCES "SERVICE_BLOCKS" ("SERVICE_BLOCK_ID", "SERVICE_ID") ENABLE;

--------------------------------------------------------
--  Ref Constraints for Table COURTS
--------------------------------------------------------

  ALTER TABLE "COURTS" ADD CONSTRAINT "FK_COURT_TYPE_ID" FOREIGN KEY ("COURT_TYPE_ID")
	  REFERENCES "COURT_TYPES" ("COURT_TYPE_ID") ENABLE;
 
  ALTER TABLE "COURTS" ADD CONSTRAINT "FK_PROVINCE_ID" FOREIGN KEY ("PROVINCE_ID")
	  REFERENCES "PROVINCES" ("PROVINCE_ID") ENABLE;
 
  ALTER TABLE "COURTS" ADD CONSTRAINT "FK_TOWN_ID" FOREIGN KEY ("TOWN_ID")
	  REFERENCES "TOWNS" ("TOWN_ID") ENABLE;

--------------------------------------------------------
--  Ref Constraints for Table CSP_IMPLEMENTS_CR
--------------------------------------------------------

  ALTER TABLE "CSP_IMPLEMENTS_CR" ADD CONSTRAINT "CSP_IMPL_CR_FK_CR" FOREIGN KEY ("CR_ID")
	  REFERENCES "CATALOGUE_REQUESTS" ("CR_ID") ENABLE;
 
  ALTER TABLE "CSP_IMPLEMENTS_CR" ADD CONSTRAINT "CSP_IMPL_CR_FK_CSP" FOREIGN KEY ("CSP_ID")
	  REFERENCES "CSPS" ("CSP_ID") ENABLE;


--------------------------------------------------------
--  Ref Constraints for Table DATA_HEADERS
--------------------------------------------------------

  ALTER TABLE "DATA_HEADERS" ADD CONSTRAINT "FK_COUNTRY_ID" FOREIGN KEY ("COUNTRY_ID")
	  REFERENCES "COUNTRIES" ("COUNTRY_ID") ENABLE;
 
  ALTER TABLE "DATA_HEADERS" ADD CONSTRAINT "FK_CSP_PK" FOREIGN KEY ("CSP_ID")
	  REFERENCES "CSPS" ("CSP_ID") ENABLE;



--------------------------------------------------------
--  Ref Constraints for Table GET_STATUS_REQUESTS
--------------------------------------------------------

  ALTER TABLE "GET_STATUS_REQUESTS" ADD CONSTRAINT "FK_DATA_HEADER_GET_STATUS" FOREIGN KEY ("DATA_HEADER_ID")
	  REFERENCES "DATA_HEADERS" ("DATA_HEADER_ID") ENABLE;
 
  ALTER TABLE "GET_STATUS_REQUESTS" ADD CONSTRAINT "FK_REQUEST_RESPONSE_GET_STATUS" FOREIGN KEY ("REQUEST_STATUS_ID")
	  REFERENCES "REQUEST_STATUS" ("REQUEST_STATUS_ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table INPUT_FIELD_ADDR_INF
--------------------------------------------------------

  ALTER TABLE "INPUT_FIELD_ADDR_INF" ADD CONSTRAINT "FK_FIELD_TYPE_ID" FOREIGN KEY ("INPUT_FIELD_TYPE_ID")
	  REFERENCES "INPUT_FIELD_TYPES" ("IN_FIELD_TYPE_ID") ENABLE;
 
  ALTER TABLE "INPUT_FIELD_ADDR_INF" ADD CONSTRAINT "FK_PROVINCE_CODE_INPUT_FIELD" FOREIGN KEY ("PROVINCE_CODE")
	  REFERENCES "PROVINCES" ("PROVINCE_CODE") ENABLE;
 
  ALTER TABLE "INPUT_FIELD_ADDR_INF" ADD CONSTRAINT "FK_TOWN_CODE_INPUT_FIELD" FOREIGN KEY ("TOWN_CODE")
	  REFERENCES "TOWNS" ("TOWN_CODE_XML") ENABLE;

--------------------------------------------------------
--  Ref Constraints for Table INPUT_FIELD_COORDINATES
--------------------------------------------------------

  ALTER TABLE "INPUT_FIELD_COORDINATES" ADD CONSTRAINT "FK_UTM_COORD_FIELD_TYPE" FOREIGN KEY ("INPUT_FIELD_TYPE_ID")
	  REFERENCES "INPUT_FIELD_TYPES" ("IN_FIELD_TYPE_ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table INPUT_FIELD_IP_PORT
--------------------------------------------------------

  ALTER TABLE "INPUT_FIELD_IP_PORT" ADD CONSTRAINT "FK_FIELD_TYPE_IPPORT" FOREIGN KEY ("INPUT_FIELD_TYPE_ID")
	  REFERENCES "INPUT_FIELD_TYPES" ("IN_FIELD_TYPE_ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table INPUT_FIELD_NAMES
--------------------------------------------------------

  ALTER TABLE "INPUT_FIELD_NAMES" ADD CONSTRAINT "FK_FIELD_NAME_TYPE_ID" FOREIGN KEY ("INPUT_FIELD_TYPE_ID")
	  REFERENCES "INPUT_FIELD_TYPES" ("IN_FIELD_TYPE_ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table INPUT_FIELD_NUM_SERIE
--------------------------------------------------------

  ALTER TABLE "INPUT_FIELD_NUM_SERIE" ADD CONSTRAINT "FK_FIELD_TYPE_NUM_SER" FOREIGN KEY ("INPUT_FIELD_TYPE_ID")
	  REFERENCES "INPUT_FIELD_TYPES" ("IN_FIELD_TYPE_ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table INPUT_FIELD_PAYMENTS
--------------------------------------------------------

  ALTER TABLE "INPUT_FIELD_PAYMENTS" ADD CONSTRAINT "INPUT_FIELD_PAYMENTS_R01" FOREIGN KEY ("INPUT_FIELD_TYPE_ID")
	  REFERENCES "INPUT_FIELD_TYPES" ("IN_FIELD_TYPE_ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table INPUT_FIELDS
--------------------------------------------------------

  ALTER TABLE "INPUT_FIELDS" ADD CONSTRAINT "FK_INPUT_FIELD_TYPE" FOREIGN KEY ("INPUT_FIELD_TYPE_ID")
	  REFERENCES "INPUT_FIELD_TYPES" ("IN_FIELD_TYPE_ID") ENABLE;




--------------------------------------------------------
--  Ref Constraints for Table PROVINCES
--------------------------------------------------------

  ALTER TABLE "PROVINCES" ADD FOREIGN KEY ("COUNTRY_ID")
	  REFERENCES "COUNTRIES" ("COUNTRY_ID") ENABLE;





--------------------------------------------------------
--  Ref Constraints for Table SENT_REQUESTS
--------------------------------------------------------

  ALTER TABLE "SENT_REQUESTS" ADD CONSTRAINT "FK_CR_ID" FOREIGN KEY ("CR_ID")
	  REFERENCES "CATALOGUE_REQUESTS" ("CR_ID") ENABLE;
 
  ALTER TABLE "SENT_REQUESTS" ADD CONSTRAINT "FK_PRIORITY_ID" FOREIGN KEY ("PRIORITY_ID")
	  REFERENCES "PRIORITIES" ("PRIORITY_ID") ENABLE;
 
  ALTER TABLE "SENT_REQUESTS" ADD FOREIGN KEY ("FLOW_STATE_ID")
	  REFERENCES "FLOW_STATES" ("FLOW_STATE_ID") ENABLE;
 
  ALTER TABLE "SENT_REQUESTS" ADD FOREIGN KEY ("DATA_HEADER_ID")
	  REFERENCES "DATA_HEADERS" ("DATA_HEADER_ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table SERVICE_BLOCKS
--------------------------------------------------------

  ALTER TABLE "SERVICE_BLOCKS" ADD CONSTRAINT "FK_SERVICE_BLOCKS_SERVICE_ID" FOREIGN KEY ("SERVICE_ID")
	  REFERENCES "SERVICES" ("SERVICE_ID") ENABLE;

--------------------------------------------------------
--  Ref Constraints for Table TOWNS
--------------------------------------------------------

  ALTER TABLE "TOWNS" ADD CONSTRAINT "FK_PROVINCE_CODE" FOREIGN KEY ("PROVINCE_CODE")
	  REFERENCES "PROVINCES" ("PROVINCE_CODE") ENABLE;



--------------------------------------------------------
--  DDL for Trigger ACCESS_LOG_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE TRIGGER "ACCESS_LOG_TRG_AI" 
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

  CREATE OR REPLACE TRIGGER "ADDITIONAL_ATTACHMENTS_TRG_AI" 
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
--  DDL for Trigger AUDIT_REGISTER_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE TRIGGER "AUDIT_REGISTER_TRG_AI" 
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
--  DDL for Trigger CANCEL_REQUESTS_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE TRIGGER "CANCEL_REQUESTS_TRG_AI" 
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

  CREATE OR REPLACE TRIGGER "CATALOGUE_REQUESTS_TRG_AI" 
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

  CREATE OR REPLACE TRIGGER "DATA_CATEGORIES_TRG_AI" 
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

  CREATE OR REPLACE TRIGGER "DATA_HEADERS_TRG_AI" 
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
--  DDL for Trigger FILES_WITH_ACK_TRIGGER
--------------------------------------------------------

  CREATE OR REPLACE TRIGGER "FILES_WITH_ACK_TRIGGER" 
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

  CREATE OR REPLACE TRIGGER "GET_STATUS_REQUESTS_TRG_AI" 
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
--  DDL for Trigger INPUT_FIELD_ADDR_INF_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE TRIGGER "INPUT_FIELD_ADDR_INF_TRG_AI" 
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

  CREATE OR REPLACE TRIGGER "INPUT_FIELD_AUTH_INF_TRG_AI" 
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

  CREATE OR REPLACE TRIGGER "INPUT_FIELD_COORDINATES_TRG_AI" 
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

  CREATE OR REPLACE TRIGGER "INPUT_FIELD_IP_PORT_TRG_AI" 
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

  CREATE OR REPLACE TRIGGER "INPUT_FIELD_NAMES_TRG_AI" 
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

  CREATE OR REPLACE TRIGGER "INPUT_FIELD_NUM_SERIE_TRG_AI" 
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

  CREATE OR REPLACE TRIGGER "INPUT_FIELD_PAYMENT_ID" 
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

  CREATE OR REPLACE TRIGGER "INPUT_FIELD_SIMPLE_TRG_AI" 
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

  CREATE OR REPLACE TRIGGER "INPUT_FIELDS_TRG_AI" 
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
--  DDL for Trigger LEA_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE TRIGGER "LEA_TRG_AI" 
  before insert on LEAS         
  for each row
begin   
  if (:NEW.LEA_ID is null or :NEW.LEA_ID = '0') then 
    :new.LEA_ID := LEA_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "LEA_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger QUERY_TYPES_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE TRIGGER "QUERY_TYPES_TRG_AI" 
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

  CREATE OR REPLACE TRIGGER "REQUEST_FIELDS_TRG_AI" 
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

  CREATE OR REPLACE TRIGGER "REQUEST_RESPONSE_DATA_TRG_AI" 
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

  CREATE OR REPLACE TRIGGER "REQUESTS_PK_TRG_AI" 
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

  CREATE OR REPLACE TRIGGER "REQUESTS_TRG_AI" 
  before insert on SENT_REQUESTS        
  for each row
begin   
  if (:NEW.SENT_REQUEST_ID is null or :NEW.SENT_REQUEST_ID = '0') then 
    :new.SENT_REQUEST_ID := SENT_REQUESTS_SEQ.nextval;
  end if; 
end; 
/
ALTER TRIGGER "REQUESTS_TRG_AI" DISABLE;
--------------------------------------------------------
--  DDL for Trigger SERVICE_BLOCKS_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE TRIGGER "SERVICE_BLOCKS_TRG_AI" 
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

  CREATE OR REPLACE TRIGGER "SERVICES_TRG_AUTOINCREMENT" 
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

  CREATE OR REPLACE TRIGGER "TOWNS_TRG_AI" 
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
--  DDL for Trigger USERS_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE TRIGGER "USERS_TRG_AI" 
  before insert on USERS     
  for each row
begin   
  if (:NEW.USER_ID is null or :NEW.USER_ID = '0') then 
    :new.USER_ID := USERS_SEQ.nextval;
  end if; 
end; 
/
ALTER TRIGGER "USERS_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger WARRANT_ATTACHMENTS_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE TRIGGER "WARRANT_ATTACHMENTS_TRG_AI" 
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

  CREATE OR REPLACE TRIGGER "WARRANTS_PK_TRG_AI" 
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

  CREATE OR REPLACE TRIGGER "WARRANTS_TRG_AI" 
  before insert ON WARRANTS   
  for each row
begin   
  if (:NEW.WARRANT_ID is null or :NEW.WARRANT_ID = '0') then 
    :new.WARRANT_ID := WARRANTS_SEQ.nextval;
  end if; 
end; 
/
ALTER TRIGGER "WARRANTS_TRG_AI" DISABLE;
