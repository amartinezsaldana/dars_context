--------------------------------------------------------
-- Archivo creado  - lunes-septiembre-18-2017   
--------------------------------------------------------
--------------------------------------------------------
--  DDL for Sequence AUDIT_DR_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "AUDIT_DR_SEQ"  MINVALUE 1 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 CACHE 1000 NOORDER  CYCLE  NOPARTITION ;
--------------------------------------------------------
--  DDL for Sequence AUDIT_LE_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "AUDIT_LE_SEQ"  MINVALUE 1 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 CACHE 1000 NOORDER  CYCLE  NOPARTITION ;
--------------------------------------------------------
--  DDL for Sequence AUDIT_LI_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "AUDIT_LI_SEQ"  MINVALUE 1 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 CACHE 1000 NOORDER  CYCLE  NOPARTITION ;
--------------------------------------------------------
--  DDL for Sequence AUDIT_PREALTA_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "AUDIT_PREALTA_SEQ"  MINVALUE 1 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 CACHE 1000 NOORDER  CYCLE  NOPARTITION ;
--------------------------------------------------------
--  DDL for Sequence AUDIT_SGI_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "AUDIT_SGI_SEQ"  MINVALUE 1 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 CACHE 1000 NOORDER  CYCLE  NOPARTITION ;
--------------------------------------------------------
--  DDL for Sequence AUDIT_SYSTEM_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "AUDIT_SYSTEM_SEQ"  MINVALUE 1 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 CACHE 1000 NOORDER  CYCLE  NOPARTITION ;
--------------------------------------------------------
--  DDL for Sequence AUDIT_USERS_MANAGEMENT_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "AUDIT_USERS_MANAGEMENT_SEQ"  MINVALUE 1 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 CACHE 1000 NOORDER  CYCLE  NOPARTITION ;
--------------------------------------------------------
--  DDL for Sequence AUDIT_USERS_PERMISSIONS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "AUDIT_USERS_PERMISSIONS_SEQ"  MINVALUE 1 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 CACHE 1000 NOORDER  CYCLE  NOPARTITION ;
--------------------------------------------------------
--  DDL for Sequence AUDIT_WARRANT_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "AUDIT_WARRANT_SEQ"  MINVALUE 1 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 CACHE 1000 NOORDER  CYCLE  NOPARTITION ;
--------------------------------------------------------
--  DDL for Table AUDIT_ACTIONS
--------------------------------------------------------

  CREATE TABLE "AUDIT_ACTIONS" 
   (	"AU_ACTION_ID" NUMBER, 
	"MODULE_ID" NUMBER, 
	"AU_ACTION_DESC" VARCHAR2(255 CHAR), 
	"AU_ACTION_SHOW" VARCHAR2(255 CHAR), 
	"AU_ACTION_STRING" VARCHAR2(255 CHAR), 
	"DB_TABLE" VARCHAR2(255 CHAR)
   ) ;

   COMMENT ON COLUMN "AUDIT_ACTIONS"."AU_ACTION_STRING" IS 'Texto que usaremos para formar la cadena que se mostrará al visualizar los datos de la auditoria.';
--------------------------------------------------------
--  DDL for Table AUDIT_DR
--------------------------------------------------------

  CREATE TABLE "AUDIT_DR" 
   (	"AU_DR_ID" VARCHAR2(35 CHAR), 
	"AU_DR_DATE" VARCHAR2(255 CHAR), 
	"AUDIT_ACTION_ID" NUMBER, 
	"USER_NAME" VARCHAR2(255 CHAR), 
	"DR_REQUEST_ID" VARCHAR2(255 CHAR), 
	"COD_GRUPO" VARCHAR2(255 CHAR),
	"ORIGINAL_DR_REQUEST_ID" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table AUDIT_LE
--------------------------------------------------------

  CREATE TABLE "AUDIT_LE" 
   (	"AU_LE_ID" VARCHAR2(35 CHAR), 
	"AU_LE_DATE" VARCHAR2(255 CHAR), 
	"AUDIT_ACTION_ID" NUMBER, 
	"USER_NAME" VARCHAR2(255 CHAR), 
	"LE_REFERENCE_NUMBER" VARCHAR2(255 CHAR), 
	"COD_GRUPO" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table AUDIT_LI
--------------------------------------------------------

  CREATE TABLE "AUDIT_LI" 
   (	"AU_LI_ID" VARCHAR2(35 CHAR), 
	"AU_LI_DATE" VARCHAR2(255 CHAR), 
	"AUDIT_ACTION_ID" NUMBER, 
	"USER_NAME" VARCHAR2(255 CHAR), 
	"LI_REQUEST_ID" VARCHAR2(255 CHAR), 
	"COD_GRUPO" VARCHAR2(255 CHAR),
	"ORIGINAL_LI_REQUEST_ID" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table AUDIT_PREALTA
--------------------------------------------------------

  CREATE TABLE "AUDIT_PREALTA" 
   (	"AU_PREALTA_ID" VARCHAR2(35 CHAR), 
	"AU_PREALTA_DATE" VARCHAR2(255 CHAR), 
	"AUDIT_ACTION_ID" NUMBER, 
	"USER_NAME" VARCHAR2(255 CHAR), 
	"PREALTA_ID" VARCHAR2(255 CHAR), 
	"COD_GRUPO" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table AUDIT_SGI
--------------------------------------------------------

  CREATE TABLE "AUDIT_SGI" 
   (	"AU_SGI_ID" VARCHAR2(35 CHAR), 
	"AU_SGI_DATE" VARCHAR2(255 CHAR), 
	"AUDIT_ACION_ID" NUMBER, 
	"USER_NAME" VARCHAR2(255 CHAR), 
	"SGI_REFERENCE_NUMBER" VARCHAR2(255 CHAR), 
	"COD_GRUPO" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table AUDIT_SYSTEM
--------------------------------------------------------

  CREATE TABLE "AUDIT_SYSTEM" 
   (	"AU_SYSTEM_ID" VARCHAR2(35 CHAR), 
	"AU_SYSTEM_DATE" VARCHAR2(255 CHAR), 
	"AUDIT_ACTION_ID" NUMBER, 
	"USER_NAME" VARCHAR2(255 CHAR), 
	"COD_GRUPO" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table AUDIT_USERS_MANAGEMENT
--------------------------------------------------------

  CREATE TABLE "AUDIT_USERS_MANAGEMENT" 
   (	"AU_USER_MANAGEMENT_ID" VARCHAR2(255 CHAR), 
	"AU_USER_MANAGEMENT_DATE" VARCHAR2(255 CHAR), 
	"AUDIT_ACTION_ID" NUMBER, 
	"USERNAME" VARCHAR2(255 CHAR), 
	"ACTION_GIVEN_USER_NAME" VARCHAR2(255 CHAR), 
	"DESCRIPTION" VARCHAR2(255 CHAR), 
	"COD_GRUPO" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table AUDIT_USERS_PERMISSIONS
--------------------------------------------------------

  CREATE TABLE "AUDIT_USERS_PERMISSIONS" 
   (	"AU_USER_PERMISSION_ID" VARCHAR2(35 CHAR), 
	"AU_USER_PERMISSION_DATE" VARCHAR2(255 CHAR), 
	"AUDIT_ACTION_ID" NUMBER, 
	"USER_NAME" VARCHAR2(255 CHAR), 
	"USER_GIVEN_PERMISSIONS_NAME" VARCHAR2(255 CHAR), 
	"ENTITY_PERMISSIONS_NAME" VARCHAR2(255 CHAR), 
	"COD_GRUPO" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table AUDIT_WARRANT
--------------------------------------------------------

  CREATE TABLE "AUDIT_WARRANT" 
   (	"AU_WARRANT_ID" VARCHAR2(35 CHAR), 
	"AU_WARRANT_DATE" VARCHAR2(255 CHAR), 
	"AUDIT_ACTION_ID" NUMBER, 
	"USER_NAME" VARCHAR2(255 CHAR), 
	"WARRANT_ID_XML" VARCHAR2(255 CHAR), 
	"COD_GRUPO" VARCHAR2(255 CHAR),
	"ORIGINAL_WARRAN_ID_XML" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table DB_VERSION
--------------------------------------------------------

  CREATE TABLE "DB_VERSION" 
   (	"DB_VERSION" VARCHAR2(10), 
	"DATE_VERSION" DATE
   ) ;
--------------------------------------------------------
--  Constraints for Table AUDIT_ACTIONS
--------------------------------------------------------

  ALTER TABLE "AUDIT_ACTIONS" ADD PRIMARY KEY ("AU_ACTION_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "AUDIT_ACTIONS" MODIFY ("DB_TABLE" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_ACTIONS" MODIFY ("AU_ACTION_STRING" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_ACTIONS" MODIFY ("AU_ACTION_SHOW" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_ACTIONS" MODIFY ("AU_ACTION_DESC" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_ACTIONS" MODIFY ("MODULE_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table AUDIT_DR
--------------------------------------------------------

  ALTER TABLE "AUDIT_DR" ADD PRIMARY KEY ("AU_DR_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "AUDIT_DR" MODIFY ("COD_GRUPO" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_DR" MODIFY ("DR_REQUEST_ID" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_DR" MODIFY ("USER_NAME" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_DR" MODIFY ("AUDIT_ACTION_ID" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_DR" MODIFY ("AU_DR_DATE" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table AUDIT_LE
--------------------------------------------------------

  ALTER TABLE "AUDIT_LE" ADD PRIMARY KEY ("AU_LE_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "AUDIT_LE" MODIFY ("COD_GRUPO" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_LE" MODIFY ("LE_REFERENCE_NUMBER" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_LE" MODIFY ("USER_NAME" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_LE" MODIFY ("AUDIT_ACTION_ID" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_LE" MODIFY ("AU_LE_DATE" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table AUDIT_LI
--------------------------------------------------------

  ALTER TABLE "AUDIT_LI" ADD PRIMARY KEY ("AU_LI_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "AUDIT_LI" MODIFY ("COD_GRUPO" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_LI" MODIFY ("LI_REQUEST_ID" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_LI" MODIFY ("USER_NAME" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_LI" MODIFY ("AUDIT_ACTION_ID" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_LI" MODIFY ("AU_LI_DATE" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table AUDIT_PREALTA
--------------------------------------------------------

  ALTER TABLE "AUDIT_PREALTA" ADD PRIMARY KEY ("AU_PREALTA_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "AUDIT_PREALTA" MODIFY ("COD_GRUPO" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_PREALTA" MODIFY ("PREALTA_ID" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_PREALTA" MODIFY ("USER_NAME" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_PREALTA" MODIFY ("AUDIT_ACTION_ID" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_PREALTA" MODIFY ("AU_PREALTA_DATE" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table AUDIT_SGI
--------------------------------------------------------

  ALTER TABLE "AUDIT_SGI" ADD PRIMARY KEY ("AU_SGI_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "AUDIT_SGI" MODIFY ("COD_GRUPO" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_SGI" MODIFY ("SGI_REFERENCE_NUMBER" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_SGI" MODIFY ("USER_NAME" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_SGI" MODIFY ("AUDIT_ACION_ID" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_SGI" MODIFY ("AU_SGI_DATE" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table AUDIT_SYSTEM
--------------------------------------------------------

  ALTER TABLE "AUDIT_SYSTEM" ADD PRIMARY KEY ("AU_SYSTEM_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "AUDIT_SYSTEM" MODIFY ("COD_GRUPO" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_SYSTEM" MODIFY ("USER_NAME" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_SYSTEM" MODIFY ("AUDIT_ACTION_ID" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_SYSTEM" MODIFY ("AU_SYSTEM_DATE" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table AUDIT_USERS_MANAGEMENT
--------------------------------------------------------

  ALTER TABLE "AUDIT_USERS_MANAGEMENT" ADD PRIMARY KEY ("AU_USER_MANAGEMENT_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "AUDIT_USERS_MANAGEMENT" MODIFY ("AUDIT_ACTION_ID" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_USERS_MANAGEMENT" MODIFY ("AU_USER_MANAGEMENT_DATE" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table AUDIT_USERS_PERMISSIONS
--------------------------------------------------------

  ALTER TABLE "AUDIT_USERS_PERMISSIONS" ADD PRIMARY KEY ("AU_USER_PERMISSION_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "AUDIT_USERS_PERMISSIONS" MODIFY ("COD_GRUPO" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_USERS_PERMISSIONS" MODIFY ("ENTITY_PERMISSIONS_NAME" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_USERS_PERMISSIONS" MODIFY ("USER_GIVEN_PERMISSIONS_NAME" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_USERS_PERMISSIONS" MODIFY ("USER_NAME" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_USERS_PERMISSIONS" MODIFY ("AUDIT_ACTION_ID" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_USERS_PERMISSIONS" MODIFY ("AU_USER_PERMISSION_DATE" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table AUDIT_WARRANT
--------------------------------------------------------

  ALTER TABLE "AUDIT_WARRANT" MODIFY ("WARRANT_ID_XML" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_WARRANT" MODIFY ("USER_NAME" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_WARRANT" MODIFY ("AUDIT_ACTION_ID" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_WARRANT" MODIFY ("AU_WARRANT_DATE" NOT NULL ENABLE);
  ALTER TABLE "AUDIT_WARRANT" ADD PRIMARY KEY ("AU_WARRANT_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "AUDIT_WARRANT" MODIFY ("COD_GRUPO" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table DB_VERSION
--------------------------------------------------------

  ALTER TABLE "DB_VERSION" MODIFY ("DB_VERSION" NOT NULL ENABLE);
