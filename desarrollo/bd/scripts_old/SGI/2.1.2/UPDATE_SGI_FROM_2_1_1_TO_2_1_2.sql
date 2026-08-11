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

UPDATE INC_TYPES set INC_TYPE_VISIBLE = 1 WHERE INC_TYPE_PK_ID = 1;

--------------------------------------------------------
--  DDL for Table DB_VERSION
--------------------------------------------------------

  CREATE TABLE "DB_VERSION" 
   (	"DB_VERSION" VARCHAR2(10), 
	"DATE_VERSION" DATE
   ) ;

----------------------------------------------------------------------------
--  MODIFICAMOS EL CAMPO DE EMAIL DE INCIDENCIAS PARA SOPORTAR EMAILS LARGOS
----------------------------------------------------------------------------
ALTER TABLE "INCIDENCES" MODIFY "EMAIL" VARCHAR2(255 CHAR);


REM INSERTING into DB_VERSION
SET DEFINE OFF;
Insert into DB_VERSION (DB_VERSION,DATE_VERSION) values ('2.1.2',(SELECT TO_CHAR(SYSDATE,'DD/MM/YYYY') FROM dual));