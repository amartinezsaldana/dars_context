--------------------------------------------------------
-- Archivo creado  - jueves-marzo-02-2017   
--------------------------------------------------------
--------------------------------------------------------
--  DDL for Sequence INC_ATTACHMENTS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "INC_ATTACHMENTS_SEQ"  MINVALUE 1 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  CYCLE  NOPARTITION ;
--------------------------------------------------------
--  DDL for Sequence INC_COMMENTS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "INC_COMMENTS_SEQ"  MINVALUE 1 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  CYCLE  NOPARTITION ;
--------------------------------------------------------
--  DDL for Sequence INC_FIELD_DATA_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "INC_FIELD_DATA_SEQ"  MINVALUE 1 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  CYCLE  NOPARTITION ;
--------------------------------------------------------
--  DDL for Sequence INCIDENCES_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "INCIDENCES_SEQ"  MINVALUE 1 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  CYCLE  NOPARTITION ;
--------------------------------------------------------
--  DDL for Sequence LEA_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "LEA_SEQ"  MINVALUE 1 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  NOCYCLE  NOPARTITION ;
--------------------------------------------------------
--  DDL for Sequence SGI_INFO_PATH_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "SGI_INFO_PATH_SEQ"  MINVALUE 1 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  NOCYCLE  NOPARTITION ;
--------------------------------------------------------
--  DDL for Sequence TOWNS_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "TOWNS_SEQ"  MINVALUE 1 MAXVALUE 999999999999999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  NOCYCLE  NOPARTITION ;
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
--  DDL for Table INC_ATTACHMENTS
--------------------------------------------------------

  CREATE TABLE "INC_ATTACHMENTS" 
   (	"ATTACH_PK_ID" NUMBER, 
	"ATTACH_PATH" VARCHAR2(255 CHAR), 
	"ATTACH_FILE_NAME" VARCHAR2(255 CHAR), 
	"INC_ID" NUMBER, 
	"ATTACH_TYPE_ID" NUMBER, 
	"ATTACH_USER_CODE" VARCHAR2(255 CHAR), 
	"ATTACH_COD_GRUPO" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table INC_ATTACHMENT_TYPES
--------------------------------------------------------

  CREATE TABLE "INC_ATTACHMENT_TYPES" 
   (	"ATTACH_TYPE_PK_ID" NUMBER, 
	"ATTACH_TYPE_DESC" VARCHAR2(255 CHAR), 
	"ATTACH_TYPE_SHOW" VARCHAR2(255)
   ) ;
--------------------------------------------------------
--  DDL for Table INC_COMMENTS
--------------------------------------------------------

  CREATE TABLE "INC_COMMENTS" 
   (	"COMMENTS_PK_ID" NUMBER, 
	"COMMENT_DATA" VARCHAR2(500 CHAR), 
	"COMMENT_DATE" VARCHAR2(255 CHAR), 
	"INC_ID" NUMBER, 
	"COM_TYPE_ID" NUMBER, 
	"COM_USER_CODE" VARCHAR2(255 CHAR), 
	"COM_COD_GRUPO" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table INC_COMMENT_TYPES
--------------------------------------------------------

  CREATE TABLE "INC_COMMENT_TYPES" 
   (	"COM_TYPE_PK_ID" NUMBER, 
	"COM_TYPE_DESC" VARCHAR2(255 CHAR), 
	"COM_TYPE_SHOW" VARCHAR2(255)
   ) ;
--------------------------------------------------------
--  DDL for Table INC_FIELD_DATA_CD
--------------------------------------------------------

  CREATE TABLE "INC_FIELD_DATA_CD" 
   (	"CD_IN_FIELD_DATA_PK_ID" NUMBER, 
	"CD_REQUEST_NUMBER" VARCHAR2(150 CHAR), 
	"CD_REQUEST_ID" NUMBER, 
	"CSP_ID" NUMBER, 
	"LEA_ID" NUMBER, 
	"PROCEDURE_TYPE_ID" NUMBER, 
	"PROCEDURE_NUMBER" VARCHAR2(16 CHAR), 
	"COURT_ID" NUMBER
   ) ;
   
--------------------------------------------------------
--  DDL for Table INC_FIELD_DATA_HI1
--------------------------------------------------------

  CREATE TABLE "INC_FIELD_DATA_HI1" 
   (	"HI1_IN_FIELD_DATA_PK_ID" NUMBER, 
	"HI1_REQUEST_NUMBER" VARCHAR2(150 CHAR), 
	"HI1_REQUEST_ID" NUMBER, 
	"CSP_ID" NUMBER, 
	"LEA_ID" NUMBER, 
	"PROCEDURE_TYPE_ID" NUMBER, 
	"PROCEDURE_NUMBER" VARCHAR2(16 CHAR), 
	"COURT_ID" NUMBER
   ) ;
--------------------------------------------------------
--  DDL for Table INCIDENCES
--------------------------------------------------------

  CREATE TABLE "INCIDENCES" 
   (	"INC_PK_ID" NUMBER, 
	"REFERENCE_NUMBER" VARCHAR2(16 CHAR), 
	"CREATION_DATE" VARCHAR2(255 CHAR), 
	"LAST_UPDATED_DATE" VARCHAR2(255 CHAR), 
	"CLOSE_DATE" VARCHAR2(255 CHAR), 
	"WORKING_DATE" VARCHAR2(255 CHAR), 
	"INC_TYPE_ID" NUMBER, 
	"INC_FIEL_DATA_ID" NUMBER, 
	"CREATION_USER_CODE" VARCHAR2(255 CHAR), 
	"EDITING_USER_CODE" VARCHAR2(255 CHAR), 
	"CREATION_COD_GRUPO" VARCHAR2(255 CHAR), 
	"STATE_ID" NUMBER, 
	"PHONE_NUMBER" VARCHAR2(15 CHAR), 
	"EMAIL" VARCHAR2(255 CHAR), 
	"WORKING_USER_CODE" VARCHAR2(255 CHAR), 
	"CLOSE_USER_CODE" VARCHAR2(255 CHAR), 
	"WORKING_COD_GRUPO" VARCHAR2(255 CHAR), 
	"CLOSE_COD_GRUPO" VARCHAR2(255 CHAR), 
	"SHORT_DESC" VARCHAR2(100 CHAR), 
	"REJECT_DATE" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table INC_STATES
--------------------------------------------------------

  CREATE TABLE "INC_STATES" 
   (	"STATE_PK_ID" NUMBER, 
	"STATE_DESC" VARCHAR2(255 CHAR), 
	"STATE_SHOW" VARCHAR2(255)
   ) ;
--------------------------------------------------------
--  DDL for Table INC_TYPES
--------------------------------------------------------

  CREATE TABLE "INC_TYPES" 
   (	"INC_TYPE_PK_ID" NUMBER, 
	"INC_TYPE_DESC" VARCHAR2(255 CHAR), 
	"INC_TYPE_SHOW" VARCHAR2(100 CHAR), 
	"INC_TYPE_ALIAS" VARCHAR2(255 CHAR), 
	"INC_TYPE_VISIBLE" NUMBER DEFAULT 0
   ) ;
--------------------------------------------------------
--  DDL for Table LEAS
--------------------------------------------------------

  CREATE TABLE "LEAS" 
   (	"LEA_ID" NUMBER, 
	"LEA_DESC" VARCHAR2(255 CHAR), 
	"LEA_SHOW" VARCHAR2(255 CHAR), 
	"LEA_ALIAS" VARCHAR2(255 CHAR), 
	"MODULE_ID" NUMBER, 
	"ROOT_ID" NUMBER
   ) ;

   COMMENT ON COLUMN "LEAS"."ROOT_ID" IS 'Columna para identificar el supergrupo u organización de la que forma parte un LEA.';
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
--  DDL for Table SGI_INFO_PATH
--------------------------------------------------------

  CREATE TABLE "SGI_INFO_PATH" 
   (	"SGI_INFO_PATH_ID" NUMBER, 
	"SGI_INFO_FTP_ID" NUMBER, 
	"SGI_PATH_STRING" VARCHAR2(255 CHAR), 
	"SGI_PATH_TYPE_ID" NUMBER
   ) ;
--------------------------------------------------------
--  DDL for Table SGI_PATH_TYPES
--------------------------------------------------------

  CREATE TABLE "SGI_PATH_TYPES" 
   (	"SGI_PATH_TYPE_ID" NUMBER, 
	"DESCRIPTION" VARCHAR2(255 CHAR)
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
--  DDL for Table DB_VERSION
--------------------------------------------------------

  CREATE TABLE "DB_VERSION" 
   (	"DB_VERSION" VARCHAR2(10), 
	"DATE_VERSION" DATE
   ) ;
--------------------------------------------------------
--  DDL for Index CSP_ALIAS_UNIQUE
--------------------------------------------------------

  CREATE UNIQUE INDEX "CSP_ALIAS_UNIQUE" ON "CSPS" ("CSP_ALIAS") 
  ;
--------------------------------------------------------
--  DDL for Index SGI_INFO_PATH_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "SGI_INFO_PATH_PK" ON "SGI_INFO_PATH" ("SGI_INFO_PATH_ID") 
  ;
--------------------------------------------------------
--  DDL for Index SGI_PATH_TYPES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "SGI_PATH_TYPES_PK" ON "SGI_PATH_TYPES" ("SGI_PATH_TYPE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index CSPS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "CSPS_PK" ON "CSPS" ("CSP_ID") 
  ;
--------------------------------------------------------
--  DDL for Index COUNTRIES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "COUNTRIES_PK" ON "COUNTRIES" ("COUNTRY_ID") 
  ;
--------------------------------------------------------
--  DDL for Index COURTS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "COURTS_PK" ON "COURTS" ("COURT_ID") 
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
--  DDL for Index TOWNS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "TOWNS_PK" ON "TOWNS" ("TOWN_ID") 
  ;
--------------------------------------------------------
--  DDL for Index PROVINCE_CODE_UNIQUE
--------------------------------------------------------

  CREATE UNIQUE INDEX "PROVINCE_CODE_UNIQUE" ON "PROVINCES" ("PROVINCE_CODE") 
  ;
--------------------------------------------------------
--  DDL for Index LEAS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "LEAS_PK" ON "LEAS" ("LEA_ID") 
  ;
--------------------------------------------------------
--  DDL for Index TOWN_CODE_UNIQUE
--------------------------------------------------------

  CREATE UNIQUE INDEX "TOWN_CODE_UNIQUE" ON "TOWNS" ("TOWN_CODE_XML") 
  ;
--------------------------------------------------------
--  DDL for Index PROCEDURE_TYPES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "PROCEDURE_TYPES_PK" ON "PROCEDURE_TYPES" ("PROCEDURE_TYPE_ID") 
  ;
--------------------------------------------------------
--  Constraints for Table INC_TYPES
--------------------------------------------------------

  ALTER TABLE "INC_TYPES" MODIFY ("INC_TYPE_VISIBLE" NOT NULL ENABLE);
  ALTER TABLE "INC_TYPES" ADD PRIMARY KEY ("INC_TYPE_PK_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "INC_TYPES" MODIFY ("INC_TYPE_SHOW" NOT NULL ENABLE);
  ALTER TABLE "INC_TYPES" MODIFY ("INC_TYPE_DESC" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table INC_STATES
--------------------------------------------------------

  ALTER TABLE "INC_STATES" MODIFY ("STATE_SHOW" NOT NULL ENABLE);
  ALTER TABLE "INC_STATES" ADD PRIMARY KEY ("STATE_PK_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "INC_STATES" MODIFY ("STATE_DESC" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table PROVINCES
--------------------------------------------------------

  ALTER TABLE "PROVINCES" ADD CONSTRAINT "PROVINCES_PK" PRIMARY KEY ("PROVINCE_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "PROVINCES" ADD CONSTRAINT "PROVINCE_CODE_UNIQUE" UNIQUE ("PROVINCE_CODE")
  USING INDEX  ENABLE;
  ALTER TABLE "PROVINCES" MODIFY ("PROVINCE_ID" NOT NULL ENABLE);
  ALTER TABLE "PROVINCES" MODIFY ("PROVINCE_NAME" NOT NULL ENABLE);
  ALTER TABLE "PROVINCES" MODIFY ("COUNTRY_ID" NOT NULL ENABLE);
  ALTER TABLE "PROVINCES" MODIFY ("PROVINCE_CODE" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table TOWNS
--------------------------------------------------------

  ALTER TABLE "TOWNS" MODIFY ("TOWN_ID" NOT NULL ENABLE);
  ALTER TABLE "TOWNS" MODIFY ("TOWN_NAME" NOT NULL ENABLE);
  ALTER TABLE "TOWNS" MODIFY ("HAS_COURT" NOT NULL ENABLE);
  ALTER TABLE "TOWNS" MODIFY ("TOWN_SHOW" NOT NULL ENABLE);
  ALTER TABLE "TOWNS" MODIFY ("PROVINCE_CODE" NOT NULL ENABLE);
  ALTER TABLE "TOWNS" MODIFY ("TOWN_CODE" NOT NULL ENABLE);
  ALTER TABLE "TOWNS" ADD CONSTRAINT "TOWNS_PK" PRIMARY KEY ("TOWN_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "TOWNS" ADD CONSTRAINT "TOWN_CODE_UNIQUE" UNIQUE ("TOWN_CODE_XML")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table INC_FIELD_DATA_CD
--------------------------------------------------------

  ALTER TABLE "INC_FIELD_DATA_CD" ADD PRIMARY KEY ("CD_IN_FIELD_DATA_PK_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "INC_FIELD_DATA_CD" MODIFY ("COURT_ID" NOT NULL ENABLE);
  ALTER TABLE "INC_FIELD_DATA_CD" MODIFY ("PROCEDURE_NUMBER" NOT NULL ENABLE);
  ALTER TABLE "INC_FIELD_DATA_CD" MODIFY ("PROCEDURE_TYPE_ID" NOT NULL ENABLE);
  ALTER TABLE "INC_FIELD_DATA_CD" MODIFY ("LEA_ID" NOT NULL ENABLE);
  ALTER TABLE "INC_FIELD_DATA_CD" MODIFY ("CSP_ID" NOT NULL ENABLE);
  ALTER TABLE "INC_FIELD_DATA_CD" MODIFY ("CD_REQUEST_ID" NOT NULL ENABLE);
  ALTER TABLE "INC_FIELD_DATA_CD" MODIFY ("CD_REQUEST_NUMBER" NOT NULL ENABLE);
  
--------------------------------------------------------
--  Constraints for Table INC_FIELD_DATA_HI1
--------------------------------------------------------

 ALTER TABLE "INC_FIELD_DATA_HI1" ADD PRIMARY KEY ("HI1_IN_FIELD_DATA_PK_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "INC_FIELD_DATA_HI1" MODIFY ("COURT_ID" NOT NULL ENABLE);
  ALTER TABLE "INC_FIELD_DATA_HI1" MODIFY ("PROCEDURE_NUMBER" NOT NULL ENABLE);
  ALTER TABLE "INC_FIELD_DATA_HI1" MODIFY ("PROCEDURE_TYPE_ID" NOT NULL ENABLE);
  ALTER TABLE "INC_FIELD_DATA_HI1" MODIFY ("LEA_ID" NOT NULL ENABLE);
  ALTER TABLE "INC_FIELD_DATA_HI1" MODIFY ("CSP_ID" NOT NULL ENABLE);
  ALTER TABLE "INC_FIELD_DATA_HI1" MODIFY ("HI1_REQUEST_ID" NOT NULL ENABLE);
  ALTER TABLE "INC_FIELD_DATA_HI1" MODIFY ("HI1_REQUEST_NUMBER" NOT NULL ENABLE);  
  
--------------------------------------------------------
--  Constraints for Table CSPS
--------------------------------------------------------

  ALTER TABLE "CSPS" ADD CONSTRAINT "CSPS_PK" PRIMARY KEY ("CSP_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "CSPS" ADD CONSTRAINT "CSP_ALIAS_UNIQUE" UNIQUE ("CSP_ALIAS")
  USING INDEX  ENABLE;
  ALTER TABLE "CSPS" MODIFY ("CSP_ID" NOT NULL ENABLE);
  ALTER TABLE "CSPS" MODIFY ("CSP_DESC" NOT NULL ENABLE);
  ALTER TABLE "CSPS" MODIFY ("CSP_HIDDEN" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table INC_ATTACHMENTS
--------------------------------------------------------

  ALTER TABLE "INC_ATTACHMENTS" MODIFY ("ATTACH_COD_GRUPO" NOT NULL ENABLE);
  ALTER TABLE "INC_ATTACHMENTS" MODIFY ("ATTACH_USER_CODE" NOT NULL ENABLE);
  ALTER TABLE "INC_ATTACHMENTS" ADD PRIMARY KEY ("ATTACH_PK_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "INC_ATTACHMENTS" MODIFY ("ATTACH_TYPE_ID" NOT NULL ENABLE);
  ALTER TABLE "INC_ATTACHMENTS" MODIFY ("INC_ID" NOT NULL ENABLE);
  ALTER TABLE "INC_ATTACHMENTS" MODIFY ("ATTACH_FILE_NAME" NOT NULL ENABLE);
  ALTER TABLE "INC_ATTACHMENTS" MODIFY ("ATTACH_PATH" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table SGI_INFO_PATH
--------------------------------------------------------

  ALTER TABLE "SGI_INFO_PATH" MODIFY ("SGI_PATH_TYPE_ID" NOT NULL ENABLE);
  ALTER TABLE "SGI_INFO_PATH" MODIFY ("SGI_INFO_PATH_ID" NOT NULL ENABLE);
  ALTER TABLE "SGI_INFO_PATH" ADD CONSTRAINT "SGI_INFO_PATH_PK" PRIMARY KEY ("SGI_INFO_PATH_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table PROCEDURE_TYPES
--------------------------------------------------------

  ALTER TABLE "PROCEDURE_TYPES" ADD CONSTRAINT "PROCEDURE_TYPES_PK" PRIMARY KEY ("PROCEDURE_TYPE_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "PROCEDURE_TYPES" MODIFY ("PROCEDURE_TYPE_ID" NOT NULL ENABLE);
  ALTER TABLE "PROCEDURE_TYPES" MODIFY ("PROCEDURE_TYPE_DESC" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table COUNTRIES
--------------------------------------------------------

  ALTER TABLE "COUNTRIES" ADD CONSTRAINT "COUNTRIES_PK" PRIMARY KEY ("COUNTRY_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "COUNTRIES" MODIFY ("COUNTRY_CODE" NOT NULL ENABLE);
  ALTER TABLE "COUNTRIES" MODIFY ("COUNTRY_NAME" NOT NULL ENABLE);
  ALTER TABLE "COUNTRIES" MODIFY ("COUNTRY_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table LEAS
--------------------------------------------------------

  ALTER TABLE "LEAS" ADD CONSTRAINT "LEAS_PK" PRIMARY KEY ("LEA_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "LEAS" MODIFY ("LEA_ID" NOT NULL ENABLE);
  ALTER TABLE "LEAS" MODIFY ("LEA_ALIAS" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table INC_ATTACHMENT_TYPES
--------------------------------------------------------

  ALTER TABLE "INC_ATTACHMENT_TYPES" ADD PRIMARY KEY ("ATTACH_TYPE_PK_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table INC_COMMENTS
--------------------------------------------------------

  ALTER TABLE "INC_COMMENTS" MODIFY ("COM_COD_GRUPO" NOT NULL ENABLE);
  ALTER TABLE "INC_COMMENTS" MODIFY ("COM_USER_CODE" NOT NULL ENABLE);
  ALTER TABLE "INC_COMMENTS" ADD PRIMARY KEY ("COMMENTS_PK_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "INC_COMMENTS" MODIFY ("COM_TYPE_ID" NOT NULL ENABLE);
  ALTER TABLE "INC_COMMENTS" MODIFY ("INC_ID" NOT NULL ENABLE);
  ALTER TABLE "INC_COMMENTS" MODIFY ("COMMENT_DATE" NOT NULL ENABLE);
  ALTER TABLE "INC_COMMENTS" MODIFY ("COMMENT_DATA" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table COURT_TYPES
--------------------------------------------------------

  ALTER TABLE "COURT_TYPES" ADD CONSTRAINT "COURT_TYPES_PK" PRIMARY KEY ("COURT_TYPE_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "COURT_TYPES" MODIFY ("COURT_TYPE_ID" NOT NULL ENABLE);
  ALTER TABLE "COURT_TYPES" MODIFY ("COURT_TYPE_NAME" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table COURTS
--------------------------------------------------------

  ALTER TABLE "COURTS" ADD CONSTRAINT "COURTS_PK" PRIMARY KEY ("COURT_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "COURTS" MODIFY ("COURT_ID" NOT NULL ENABLE);
  ALTER TABLE "COURTS" MODIFY ("COURT_DESC" NOT NULL ENABLE);
  ALTER TABLE "COURTS" MODIFY ("COURT_TYPE_ID" NOT NULL ENABLE);
  ALTER TABLE "COURTS" MODIFY ("TOWN_ID" NOT NULL ENABLE);
  ALTER TABLE "COURTS" MODIFY ("PROVINCE_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table SGI_PATH_TYPES
--------------------------------------------------------

  ALTER TABLE "SGI_PATH_TYPES" MODIFY ("SGI_PATH_TYPE_ID" NOT NULL ENABLE);
  ALTER TABLE "SGI_PATH_TYPES" ADD CONSTRAINT "SGI_PATH_TYPES_PK" PRIMARY KEY ("SGI_PATH_TYPE_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table INC_COMMENT_TYPES
--------------------------------------------------------

  ALTER TABLE "INC_COMMENT_TYPES" ADD PRIMARY KEY ("COM_TYPE_PK_ID")
  USING INDEX  ENABLE;
--------------------------------------------------------
--  Constraints for Table INCIDENCES
--------------------------------------------------------

  ALTER TABLE "INCIDENCES" MODIFY ("SHORT_DESC" NOT NULL ENABLE);
  ALTER TABLE "INCIDENCES" ADD PRIMARY KEY ("INC_PK_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "INCIDENCES" MODIFY ("EMAIL" NOT NULL ENABLE);
  ALTER TABLE "INCIDENCES" MODIFY ("PHONE_NUMBER" NOT NULL ENABLE);
  ALTER TABLE "INCIDENCES" MODIFY ("STATE_ID" NOT NULL ENABLE);
  ALTER TABLE "INCIDENCES" MODIFY ("CREATION_COD_GRUPO" NOT NULL ENABLE);
  ALTER TABLE "INCIDENCES" MODIFY ("CREATION_USER_CODE" NOT NULL ENABLE);
  ALTER TABLE "INCIDENCES" MODIFY ("INC_FIEL_DATA_ID" NOT NULL ENABLE);
  ALTER TABLE "INCIDENCES" MODIFY ("INC_TYPE_ID" NOT NULL ENABLE);
  ALTER TABLE "INCIDENCES" MODIFY ("CREATION_DATE" NOT NULL ENABLE);
  ALTER TABLE "INCIDENCES" MODIFY ("REFERENCE_NUMBER" NOT NULL ENABLE);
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
--  Ref Constraints for Table INC_ATTACHMENTS
--------------------------------------------------------

  ALTER TABLE "INC_ATTACHMENTS" ADD CONSTRAINT "INC_ATTACH_TYPES_FK" FOREIGN KEY ("ATTACH_TYPE_ID")
	  REFERENCES "INC_ATTACHMENT_TYPES" ("ATTACH_TYPE_PK_ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table INC_COMMENTS
--------------------------------------------------------

  ALTER TABLE "INC_COMMENTS" ADD CONSTRAINT "INC_COM_TYPES_FK" FOREIGN KEY ("COM_TYPE_ID")
	  REFERENCES "INC_COMMENT_TYPES" ("COM_TYPE_PK_ID") ENABLE;
  ALTER TABLE "INC_COMMENTS" ADD CONSTRAINT "INC_ID_AT_COMMENT_FK" FOREIGN KEY ("INC_ID")
	  REFERENCES "INCIDENCES" ("INC_PK_ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table INCIDENCES
--------------------------------------------------------

  ALTER TABLE "INCIDENCES" ADD CONSTRAINT "INC_STATE_INCIDENCES_FK" FOREIGN KEY ("STATE_ID")
	  REFERENCES "INC_STATES" ("STATE_PK_ID") ENABLE;
  ALTER TABLE "INCIDENCES" ADD CONSTRAINT "INC_TYPE_INCIDENCES_FK" FOREIGN KEY ("INC_TYPE_ID")
	  REFERENCES "INC_TYPES" ("INC_TYPE_PK_ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table PROVINCES
--------------------------------------------------------

  ALTER TABLE "PROVINCES" ADD FOREIGN KEY ("COUNTRY_ID")
	  REFERENCES "COUNTRIES" ("COUNTRY_ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table SGI_INFO_PATH
--------------------------------------------------------

  ALTER TABLE "SGI_INFO_PATH" ADD FOREIGN KEY ("SGI_PATH_TYPE_ID")
	  REFERENCES "SGI_PATH_TYPES" ("SGI_PATH_TYPE_ID") ENABLE;
--------------------------------------------------------
--  Ref Constraints for Table TOWNS
--------------------------------------------------------

  ALTER TABLE "TOWNS" ADD CONSTRAINT "FK_PROVINCE_CODE" FOREIGN KEY ("PROVINCE_CODE")
	  REFERENCES "PROVINCES" ("PROVINCE_CODE") ENABLE;
--------------------------------------------------------
--  DDL for Trigger INC_ATTACHMENTS_PK_ID_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "INC_ATTACHMENTS_PK_ID_TRG_AI" 
  before insert on INC_ATTACHMENTS        
  for each row
begin   
  if (:NEW.ATTACH_PK_ID is null or :NEW.ATTACH_PK_ID = '0') then 
    :new.ATTACH_PK_ID := INC_ATTACHMENTS_SEQ.nextval;
  end if; 
end; 
/
ALTER TRIGGER "INC_ATTACHMENTS_PK_ID_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger INC_COMMENTS_PK_ID_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "INC_COMMENTS_PK_ID_TRG_AI" 
  before insert on INC_COMMENTS        
  for each row
begin   
  if (:NEW.COMMENTS_PK_ID is null or :NEW.COMMENTS_PK_ID = '0') then 
    :new.COMMENTS_PK_ID := INC_COMMENTS_SEQ.nextval;
  end if; 
end; 
/
ALTER TRIGGER "INC_COMMENTS_PK_ID_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger INC_FIELD_DATA_CD_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "INC_FIELD_DATA_CD_TRG_AI" 
  before insert on INC_FIELD_DATA_CD        
  for each row
begin   
  if (:NEW.CD_IN_FIELD_DATA_PK_ID is null or :NEW.CD_IN_FIELD_DATA_PK_ID = '0') then 
    :new.CD_IN_FIELD_DATA_PK_ID := INC_FIELD_DATA_SEQ.nextval;
  end if; 
end; 
/
ALTER TRIGGER "INC_FIELD_DATA_CD_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger INCIDENCES_PK_ID_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "INCIDENCES_PK_ID_TRG_AI" 
  before insert on INCIDENCES        
  for each row
begin   
  if (:NEW.INC_PK_ID is null or :NEW.INC_PK_ID = '0') then 
    :new.INC_PK_ID := INCIDENCES_SEQ.nextval;
  end if; 
end; 
/
ALTER TRIGGER "INCIDENCES_PK_ID_TRG_AI" ENABLE;
--------------------------------------------------------
--  DDL for Trigger SGI_INFO_PATH_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "SGI_INFO_PATH_TRG_AI" 
  before insert on SGI_INFO_PATH         
  for each row
begin   
  if (:NEW.SGI_INFO_PATH_ID  is null or :NEW.SGI_INFO_PATH_ID  = '0') then 
    :new.SGI_INFO_PATH_ID  := SGI_INFO_PATH_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "SGI_INFO_PATH_TRG_AI" ENABLE;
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
--  DDL for Trigger INC_FIELD_DATA_HI1_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "INC_FIELD_DATA_HI1_TRG_AI" 
  before insert on INC_FIELD_DATA_HI1        
  for each row
begin   
  if (:NEW.HI1_IN_FIELD_DATA_PK_ID is null or :NEW.HI1_IN_FIELD_DATA_PK_ID = '0') then 
    :new.HI1_IN_FIELD_DATA_PK_ID := INC_FIELD_DATA_SEQ.nextval;
  end if; 
end; 
/
ALTER TRIGGER "INC_FIELD_DATA_HI1_TRG_AI" ENABLE;

