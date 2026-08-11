/*Nuevo flow states para los casos de Rechazo Administrativo por parte de la Operadora*/
Insert into FLOW_STATES (FLOW_STATE_ID,FLOW_STATE_SHOW,FLOW_STATE_DESC) values (11,'Cerrado (Rechazado)','Se ha recibido un Rechazo Administrativo de la operadora');

-------------------------------------------------------------------------------------------
--  Nueva tabla para los telefonos fijos y moviles, para poder tener en cuenta los prefijos
-------------------------------------------------------------------------------------------
  CREATE TABLE "INPUT_FIELD_TELEPHONY" 
   (	"INPUT_FIELD_TELEPHONY_ID" NUMBER NOT NULL ENABLE, 
   		"INPUT_FIELD_TYPE_ID" NUMBER NOT NULL ENABLE,
		"COUNTRY_ID" NUMBER NOT NULL ENABLE, 
		"INPUT_FIELD_NUMBER" varchar2(255 CHAR) NOT NULL ENABLE
   ) ;
   
ALTER TABLE "INPUT_FIELD_TELEPHONY" ADD CONSTRAINT "INPUT_FIELD_TELEPHONY_PK" PRIMARY KEY ("INPUT_FIELD_TELEPHONY_ID")  USING INDEX  ENABLE;

  ALTER TABLE "INPUT_FIELD_TELEPHONY" ADD CONSTRAINT "FK_FIELD_TYPE_TELEPHONY" FOREIGN KEY ("INPUT_FIELD_TYPE_ID")
	  REFERENCES "INPUT_FIELD_TYPES" ("IN_FIELD_TYPE_ID") ENABLE;
--------------------------------------------------------
--  DDL for Sequence INPUT_FIELD_TELEPHONY
--------------------------------------------------------

   CREATE SEQUENCE  "INPUT_FIELD_TELEPHONY_SEQ"  MINVALUE 0 MAXVALUE 999999999999999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  NOCYCLE ;
	  
--------------------------------------------------------
--  DDL for Trigger INPUT_FIELD_TELEPHONY_PK_TRG_AI
--------------------------------------------------------

  CREATE OR REPLACE TRIGGER "INPUT_FIELD_TELEPHONY_PK_AI" 
  before insert on INPUT_FIELD_TELEPHONY     
  for each row
begin   
  if (:NEW.INPUT_FIELD_TELEPHONY_ID is null or :NEW.INPUT_FIELD_TELEPHONY_ID = '0') then 
    :new.INPUT_FIELD_TELEPHONY_ID := INPUT_FIELD_TELEPHONY_SEQ.nextval;
  end if; 
end; 
/
ALTER TRIGGER "INPUT_FIELD_TELEPHONY_PK_AI" ENABLE;

--------------------------------------------------------
--  Ref Constraints for Table INPUT_FIELD_TELEPHONY
--------------------------------------------------------
    ALTER TABLE "INPUT_FIELD_TELEPHONY" ADD CONSTRAINT "FK_INPUT_FIELD_TELEPHONY" FOREIGN KEY ("COUNTRY_ID")
	  REFERENCES "COUNTRIES" ("COUNTRY_ID") ENABLE;
	  
/*Nueva columna con el código de pais*/
 ALTER TABLE COUNTRIES ADD PHONE_CODE varchar2(255 CHAR);
 UPDATE COUNTRIES set PHONE_CODE = '34' where COUNTRY_ID = 1;
 UPDATE COUNTRIES set PHONE_CODE = ' ' where COUNTRY_ID = 999;
   
/* ACTUALIZAMOS EL VALOR DE LA VERSION DE LA BBDD */
UPDATE db_version SET db_version = '2.0.5', date_version = (SELECT TO_CHAR(SYSDATE,'DD/MM/YYYY') FROM dual);