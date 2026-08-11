--------------------------------------------------------
--  DDL for Sequence RESPONSES_API_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "RESPONSES_API_SEQ"  MINVALUE 0 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 CACHE 1000 NOORDER  NOCYCLE  NOPARTITION ;
--------------------------------------------------------
--  DDL for Table RESPONSES_API
--------------------------------------------------------

  CREATE TABLE "RESPONSES_API" 
   (	"RESPONSES_API_ID" NUMBER, 
	"HI_REQUEST_PK_ID" NUMBER, 
	"RESPONSE_RECEPTION_DATE" VARCHAR2(255 CHAR), 
	"RESPONSE_FILENAME" VARCHAR2(255 CHAR), 
	"REQUEST_ID" VARCHAR2(255 CHAR), 
	"FILEPATH" VARCHAR2(255 CHAR), 
	"PROCESS_STATE_ID" NUMBER, 
	"MODULE_ID" NUMBER,
	"LEA_ID" NUMBER 
   ) ;
--------------------------------------------------------
--  DDL for Index RESPONSES_API_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RESPONSES_API_PK" ON "RESPONSES_API" ("RESPONSES_API_ID") 
  ;
--------------------------------------------------------
--  Constraints for Table RESPONSES_API
--------------------------------------------------------

  ALTER TABLE "RESPONSES_API" ADD CONSTRAINT "RESPONSES_API_PK" PRIMARY KEY ("RESPONSES_API_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "RESPONSES_API" MODIFY ("RESPONSES_API_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  DDL for Trigger RESPONSES_API_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE TRIGGER "RESPONSES_API_TRG_AI" 
  before insert ON RESPONSES_API     
  for each row
begin   
  if (:NEW.RESPONSES_API_ID is null or :NEW.RESPONSES_API_ID = '0') then 
    :new.RESPONSES_API_ID := RESPONSES_API_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "RESPONSES_API_TRG_AI" ENABLE;

--------------------------------------------------------
--  DDL for Table RESPONSE_API_PROCESS_STATE
--------------------------------------------------------

  CREATE TABLE "RESPONSE_API_PROCESS_STATE" 
   (	"RSP_API_PROCESS_STATE_ID" NUMBER, 
	"RSP_API_PROCESS_STATE_SHOW" VARCHAR2(255 CHAR), 
	"RSP_API_PROCESS_STATE_DESC" VARCHAR2(255 CHAR)
   ) ;
REM INSERTING into RESPONSE_API_PROCESS_STATE
SET DEFINE OFF;
Insert into RESPONSE_API_PROCESS_STATE (RSP_API_PROCESS_STATE_ID,RSP_API_PROCESS_STATE_SHOW,RSP_API_PROCESS_STATE_DESC) values ('1','XML_RECEIVED','Respuesta recibida');
Insert into RESPONSE_API_PROCESS_STATE (RSP_API_PROCESS_STATE_ID,RSP_API_PROCESS_STATE_SHOW,RSP_API_PROCESS_STATE_DESC) values ('2','XML_VALIDATED','XML Validado');
Insert into RESPONSE_API_PROCESS_STATE (RSP_API_PROCESS_STATE_ID,RSP_API_PROCESS_STATE_SHOW,RSP_API_PROCESS_STATE_DESC) values ('3','STATE_UPDATED','Estados de la petición actualizada');
Insert into RESPONSE_API_PROCESS_STATE (RSP_API_PROCESS_STATE_ID,RSP_API_PROCESS_STATE_SHOW,RSP_API_PROCESS_STATE_DESC) values ('4','XML_PROCESSED','XML Procesado');
Insert into RESPONSE_API_PROCESS_STATE (RSP_API_PROCESS_STATE_ID,RSP_API_PROCESS_STATE_SHOW,RSP_API_PROCESS_STATE_DESC) values ('5','ERROR','Error en el procesamiento de una respuesta');
Insert into RESPONSE_API_PROCESS_STATE (RSP_API_PROCESS_STATE_ID,RSP_API_PROCESS_STATE_SHOW,RSP_API_PROCESS_STATE_DESC) values ('6','TECH_ERROR','Error tecnico generado');
--------------------------------------------------------
--  DDL for Index RESPONSE_API_PROCESS_STATE_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RESPONSE_API_PROCESS_STATE_PK" ON "RESPONSE_API_PROCESS_STATE" ("RSP_API_PROCESS_STATE_ID") 
  ;
--------------------------------------------------------
--  Constraints for Table RESPONSE_API_PROCESS_STATE
--------------------------------------------------------

  ALTER TABLE "RESPONSE_API_PROCESS_STATE" ADD CONSTRAINT "RESPONSE_API_PROCESS_STATE_PK" PRIMARY KEY ("RSP_API_PROCESS_STATE_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "RESPONSE_API_PROCESS_STATE" MODIFY ("RSP_API_PROCESS_STATE_ID" NOT NULL ENABLE);

/* ACTUALIZAMOS EL VALOR DE LA VERSION DE LA BBDD */
UPDATE db_version SET db_version = '2.1.0', date_version = (SELECT TO_CHAR(SYSDATE,'DD/MM/YYYY') FROM dual);