/* CAMBIOS PARA EL API */

/* Creamos la tabla INTEGRATION_SOURCE_SYSTEM */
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
--  DDL for Index INTEGRATION_MSG_SOURCE_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "INTEGRATION_MSG_SOURCE_PK" ON "INTEGRATION_SOURCE_SYSTEM" ("INTEGRATION_SOURCE_SYSTEM_ID") 
  ;
  
--------------------------------------------------------
--  Constraints for Table INTEGRATION_SOURCE_SYSTEM
--------------------------------------------------------

  ALTER TABLE "INTEGRATION_SOURCE_SYSTEM" ADD CONSTRAINT "INTEGRATION_MSG_SOURCE_PK" PRIMARY KEY ("INTEGRATION_SOURCE_SYSTEM_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "INTEGRATION_SOURCE_SYSTEM" MODIFY ("SOURCE_SYSTEM_SHOW" NOT NULL ENABLE);
  ALTER TABLE "INTEGRATION_SOURCE_SYSTEM" MODIFY ("INTEGRATION_SOURCE_SYSTEM_ID" NOT NULL ENABLE);
  
/* Insertamos los datos de la tabla INTEGRATION_SOURCE_SYSTEM */
REM INSERTING into INTEGRATION_SOURCE_SYSTEM
SET DEFINE OFF;
Insert into INTEGRATION_SOURCE_SYSTEM (INTEGRATION_SOURCE_SYSTEM_ID,SOURCE_SYSTEM_SHOW,SOURCE_SYSTEM_DESC,LEA_MC_SYSTEM_ID) values ('1','GAITA','GAITA',null);
Insert into INTEGRATION_SOURCE_SYSTEM (INTEGRATION_SOURCE_SYSTEM_ID,SOURCE_SYSTEM_SHOW,SOURCE_SYSTEM_DESC,LEA_MC_SYSTEM_ID) values ('2','WMS Central','WMS Central',3);
Insert into INTEGRATION_SOURCE_SYSTEM (INTEGRATION_SOURCE_SYSTEM_ID,SOURCE_SYSTEM_SHOW,SOURCE_SYSTEM_DESC,LEA_MC_SYSTEM_ID) values ('3','WMS MC VERINT','WMS MC VERINT',2);
Insert into INTEGRATION_SOURCE_SYSTEM (INTEGRATION_SOURCE_SYSTEM_ID,SOURCE_SYSTEM_SHOW,SOURCE_SYSTEM_DESC,LEA_MC_SYSTEM_ID) values ('4','WMS MC BAE','WMS MC BAE',1);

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

   /*Añadimos el constraint para el PK ID*/
   CREATE UNIQUE INDEX "HI1_CATALOGUE_REQUEST_ID_PK" ON "HI1_CATALOGUE_REQUESTS" ("HI1_CATALOGUE_REQUEST_ID");
   ALTER TABLE "HI1_CATALOGUE_REQUESTS" ADD CONSTRAINT "HI1_CATALOGUE_REQUEST_ID_PK" PRIMARY KEY ("HI1_CATALOGUE_REQUEST_ID")
   USING INDEX  ENABLE;
   
   /*Hacemos la insercion de los datos en la tabla HI1_CATALOGUE_REQUESTS*/
	Insert into HI1_CATALOGUE_REQUESTS (HI1_CATALOGUE_REQUEST_ID,CR_VALUE,CR_SHOW,HI1_FILE_TYPE_ID,INPUT_FIELD_TYPE_ID,INTERCEPTION_CRITERIA_ID) values ('1','Alta de Interceptación por Email y rango de fechas','Alta de Interceptación por Email y rango de fechas','1','1','524288');
	Insert into HI1_CATALOGUE_REQUESTS (HI1_CATALOGUE_REQUEST_ID,CR_VALUE,CR_SHOW,HI1_FILE_TYPE_ID,INPUT_FIELD_TYPE_ID,INTERCEPTION_CRITERIA_ID) values ('2','Alta de Interceptación por Internet y rango de fechas','Alta de Interceptación por Internet y rango de fechas','1','2','1048576');
	Insert into HI1_CATALOGUE_REQUESTS (HI1_CATALOGUE_REQUEST_ID,CR_VALUE,CR_SHOW,HI1_FILE_TYPE_ID,INPUT_FIELD_TYPE_ID,INTERCEPTION_CRITERIA_ID) values ('3','Alta de Interceptación Telefónica por teléfono fijo y rango de fechas','Alta de Interceptación Telefónica por teléfono fijo y rango de fechas','1','3','1');
	Insert into HI1_CATALOGUE_REQUESTS (HI1_CATALOGUE_REQUEST_ID,CR_VALUE,CR_SHOW,HI1_FILE_TYPE_ID,INPUT_FIELD_TYPE_ID,INTERCEPTION_CRITERIA_ID) values ('4','Alta de Interceptación Telefónica por IMSI y rango de fechas','Alta de Interceptación Telefónica por IMSI y rango de fechas','1','3','2');
	Insert into HI1_CATALOGUE_REQUESTS (HI1_CATALOGUE_REQUEST_ID,CR_VALUE,CR_SHOW,HI1_FILE_TYPE_ID,INPUT_FIELD_TYPE_ID,INTERCEPTION_CRITERIA_ID) values ('5','Alta de Interceptación Telefónica por IMEI y rango de fechas','Alta de Interceptación Telefónica por IMEI y rango de fechas','1','3','4');
	Insert into HI1_CATALOGUE_REQUESTS (HI1_CATALOGUE_REQUEST_ID,CR_VALUE,CR_SHOW,HI1_FILE_TYPE_ID,INPUT_FIELD_TYPE_ID,INTERCEPTION_CRITERIA_ID) values ('6','Alta de Interceptación Telefónica por teléfono móvil y rango de fechas','Alta de Interceptación Telefónica por teléfono móvil y rango de fechas','1','3','8');
	Insert into HI1_CATALOGUE_REQUESTS (HI1_CATALOGUE_REQUEST_ID,CR_VALUE,CR_SHOW,HI1_FILE_TYPE_ID,INPUT_FIELD_TYPE_ID,INTERCEPTION_CRITERIA_ID) values ('7','Prórroga de Interceptación por Email y rango de fechas','Prórroga de Interceptación por Email y rango de fechas','2','1','524288');
	Insert into HI1_CATALOGUE_REQUESTS (HI1_CATALOGUE_REQUEST_ID,CR_VALUE,CR_SHOW,HI1_FILE_TYPE_ID,INPUT_FIELD_TYPE_ID,INTERCEPTION_CRITERIA_ID) values ('8','Prórroga de Interceptación por Internet y rango de fechas','Prórroga de Interceptación por Internet y rango de fechas','2','2','1048576');
	Insert into HI1_CATALOGUE_REQUESTS (HI1_CATALOGUE_REQUEST_ID,CR_VALUE,CR_SHOW,HI1_FILE_TYPE_ID,INPUT_FIELD_TYPE_ID,INTERCEPTION_CRITERIA_ID) values ('9','Prórroga de Interceptación Telefónica por teléfono fijo y rango de fechas','Prórroga de Interceptación Telefónica por teléfono fijo y rango de fechas','2','3','1');
	Insert into HI1_CATALOGUE_REQUESTS (HI1_CATALOGUE_REQUEST_ID,CR_VALUE,CR_SHOW,HI1_FILE_TYPE_ID,INPUT_FIELD_TYPE_ID,INTERCEPTION_CRITERIA_ID) values ('10','Prórroga de Interceptación Telefónica por IMSI y rango de fechas','Prórroga de Interceptación Telefónica por IMSI y rango de fechas','2','3','2');
	Insert into HI1_CATALOGUE_REQUESTS (HI1_CATALOGUE_REQUEST_ID,CR_VALUE,CR_SHOW,HI1_FILE_TYPE_ID,INPUT_FIELD_TYPE_ID,INTERCEPTION_CRITERIA_ID) values ('11','Prórroga de Interceptación Telefónica por IMEI y rango de fechas','Prórroga de Interceptación Telefónica por IMEI y rango de fechas','2','3','4');
	Insert into HI1_CATALOGUE_REQUESTS (HI1_CATALOGUE_REQUEST_ID,CR_VALUE,CR_SHOW,HI1_FILE_TYPE_ID,INPUT_FIELD_TYPE_ID,INTERCEPTION_CRITERIA_ID) values ('12','Prórroga de Interceptación Telefónica por teléfono móvil y rango de fechas','Prórroga de Interceptación Telefónica por teléfono móvil y rango de fechas','2','3','8');
	Insert into HI1_CATALOGUE_REQUESTS (HI1_CATALOGUE_REQUEST_ID,CR_VALUE,CR_SHOW,HI1_FILE_TYPE_ID,INPUT_FIELD_TYPE_ID,INTERCEPTION_CRITERIA_ID) values ('13','Cese de Interceptación por Email y rango de fechas','Cese de Interceptación por Email y rango de fechas','2','3','524288');
	Insert into HI1_CATALOGUE_REQUESTS (HI1_CATALOGUE_REQUEST_ID,CR_VALUE,CR_SHOW,HI1_FILE_TYPE_ID,INPUT_FIELD_TYPE_ID,INTERCEPTION_CRITERIA_ID) values ('14','Cese de Interceptación por Internet y rango de fechas','Cese de Interceptación por Internet y rango de fechas','2','3','1048576');
	Insert into HI1_CATALOGUE_REQUESTS (HI1_CATALOGUE_REQUEST_ID,CR_VALUE,CR_SHOW,HI1_FILE_TYPE_ID,INPUT_FIELD_TYPE_ID,INTERCEPTION_CRITERIA_ID) values ('15','Cese de Interceptación Telefónica por teléfono fijo y rango de fechas','Cese de Interceptación Telefónica por teléfono fijo y rango de fechas','3','3','1');
	Insert into HI1_CATALOGUE_REQUESTS (HI1_CATALOGUE_REQUEST_ID,CR_VALUE,CR_SHOW,HI1_FILE_TYPE_ID,INPUT_FIELD_TYPE_ID,INTERCEPTION_CRITERIA_ID) values ('16','Cese de Interceptación Telefónica por IMSI y rango de fechas','Cese de Interceptación Telefónica por IMSI y rango de fechas','3','3','2');
	Insert into HI1_CATALOGUE_REQUESTS (HI1_CATALOGUE_REQUEST_ID,CR_VALUE,CR_SHOW,HI1_FILE_TYPE_ID,INPUT_FIELD_TYPE_ID,INTERCEPTION_CRITERIA_ID) values ('17','Cese de Interceptación Telefónica por IMEI y rango de fechas','Cese de Interceptación Telefónica por IMEI y rango de fechas','3','3','4');
	Insert into HI1_CATALOGUE_REQUESTS (HI1_CATALOGUE_REQUEST_ID,CR_VALUE,CR_SHOW,HI1_FILE_TYPE_ID,INPUT_FIELD_TYPE_ID,INTERCEPTION_CRITERIA_ID) values ('18','Cese de Interceptación Telefónica por teléfono móvil y rango de fechas','Cese de Interceptación Telefónica por teléfono móvil y rango de fechas','3','3','8');

--------------------------------------------------------
--  DDL for Table HI1_INPUT_FIELD_VALUES
--------------------------------------------------------

CREATE TABLE "HI1_INPUT_FIELD_VALUES" 
   (	"INPUT_FIELD_ID" NUMBER NOT NULL ENABLE, 
	"INPUT_FIELD_VALUE" VARCHAR2(255 CHAR), 
	"INTERCEPTION_CRITERIA_ID" NUMBER
	);

/*Añadimos CONSTRAINT*/
ALTER TABLE "HI1_INPUT_FIELD_VALUES" ADD CONSTRAINT "HI1_INPUT_FIELD_VALUES_PK" PRIMARY KEY ("INPUT_FIELD_ID")
USING INDEX  ENABLE;

/*Añadimos TRIGGER*/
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
--  DDL for Table HI1_INPUT_FIELD_TELEPHONY
--------------------------------------------------------

CREATE TABLE "HI1_INPUT_FIELD_TELEPHONY" 
   (	"HI1_INPUT_FIELD_TELEPHONY_ID" NUMBER, 
	"COUNTRY_ID" NUMBER, 
	"INPUT_FIELD_TELEPHONY_VALUE" VARCHAR(255 CHAR),
  "INTERCEPTION_CRITERIA_ID" NUMBER
	);

/*Añadimos el CONSTRAINT*/
ALTER TABLE "HI1_INPUT_FIELD_TELEPHONY" ADD CONSTRAINT "HI1_INPUT_FIELD_TELEPHONY_PK" PRIMARY KEY ("HI1_INPUT_FIELD_TELEPHONY_ID")
;
  
/*Añadimos TRIGGER*/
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
--  DDL for Table HI1_DELIVERY_AUDIO_TYPE
--------------------------------------------------------

  CREATE TABLE "HI1_DELIVERY_AUDIO_TYPE" 
   (	"HI1_DELIVERY_AUDIO_TYPE_ID" NUMBER, 
	"HI1_DELIVERY_AUDIO_TYPE_SHOW" VARCHAR2(255 CHAR), 
	"HI1_DELIVERY_AUDIO_TYPE_DESC" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Index HI1_DELIVERY_AUDIO_TYPE_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "HI1_DELIVERY_AUDIO_TYPE_PK" ON "HI1_DELIVERY_AUDIO_TYPE" ("HI1_DELIVERY_AUDIO_TYPE_ID") 
  ;
--------------------------------------------------------
--  Constraints for Table HI1_DELIVERY_AUDIO_TYPE
--------------------------------------------------------

  ALTER TABLE "HI1_DELIVERY_AUDIO_TYPE" ADD CONSTRAINT "HI1_DELIVERY_AUDIO_TYPE_PK" PRIMARY KEY ("HI1_DELIVERY_AUDIO_TYPE_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "HI1_DELIVERY_AUDIO_TYPE" MODIFY ("HI1_DELIVERY_AUDIO_TYPE_SHOW" NOT NULL ENABLE);
  ALTER TABLE "HI1_DELIVERY_AUDIO_TYPE" MODIFY ("HI1_DELIVERY_AUDIO_TYPE_ID" NOT NULL ENABLE);

/* Insertamos los datos para HI1_DELIVERY_AUDIO_TYPE */
REM INSERTING into HI1_DELIVERY_AUDIO_TYPE
SET DEFINE OFF;
Insert into HI1_DELIVERY_AUDIO_TYPE (HI1_DELIVERY_AUDIO_TYPE_ID,HI1_DELIVERY_AUDIO_TYPE_SHOW,HI1_DELIVERY_AUDIO_TYPE_DESC) values ('0','Mono','Mono');
Insert into HI1_DELIVERY_AUDIO_TYPE (HI1_DELIVERY_AUDIO_TYPE_ID,HI1_DELIVERY_AUDIO_TYPE_SHOW,HI1_DELIVERY_AUDIO_TYPE_DESC) values ('1','Stereo','Stereo');

--------------------------------------------------------
--  DDL for Table INTERC_CRITERIA_NETWORK_RELS
--------------------------------------------------------

CREATE TABLE "INTERC_CRITERIA_NETWORK_RELS" 
   (	"INTERC_CRIT_NET_RELS_ID" NUMBER, 
	"NETWORK_ID" NUMBER, 
	"INTERC_CRIT_ID" NUMBER
   ) ;

CREATE UNIQUE INDEX "INTERC_CRITERIA_NETWORK_RE_PK" ON "INTERC_CRITERIA_NETWORK_RELS" ("INTERC_CRIT_NET_RELS_ID") 
  ;
--------------------------------------------------------
--  Constraints for Table INTERC_CRITERIA_NETWORK_RELS
--------------------------------------------------------

  ALTER TABLE "INTERC_CRITERIA_NETWORK_RELS" ADD CONSTRAINT "INTERC_CRITERIA_NETWORK_RE_PK" PRIMARY KEY ("INTERC_CRIT_NET_RELS_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "INTERC_CRITERIA_NETWORK_RELS" MODIFY ("INTERC_CRIT_ID" NOT NULL ENABLE);
  ALTER TABLE "INTERC_CRITERIA_NETWORK_RELS" MODIFY ("NETWORK_ID" NOT NULL ENABLE);
  ALTER TABLE "INTERC_CRITERIA_NETWORK_RELS" MODIFY ("INTERC_CRIT_NET_RELS_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Ref Constraints for Table INTERC_CRITERIA_NETWORK_RELS
--------------------------------------------------------

  ALTER TABLE "INTERC_CRITERIA_NETWORK_RELS" ADD CONSTRAINT "INTERC_CRIT_NET_FK_IC" FOREIGN KEY ("INTERC_CRIT_ID")
	  REFERENCES "HI1_INTERCEPTION_CRITERIA" ("INTERCEPTION_CRITERIA_ID") ENABLE;
  ALTER TABLE "INTERC_CRITERIA_NETWORK_RELS" ADD CONSTRAINT "INTERC_CRIT_NET_FK_NET" FOREIGN KEY ("NETWORK_ID")
	  REFERENCES "HI1_NETWORK_TYPES" ("NETWORK_ID") ENABLE;

	  
Insert into INTERC_CRITERIA_NETWORK_RELS (INTERC_CRIT_NET_RELS_ID,NETWORK_ID,INTERC_CRIT_ID) values ('1','3','1');
Insert into INTERC_CRITERIA_NETWORK_RELS (INTERC_CRIT_NET_RELS_ID,NETWORK_ID,INTERC_CRIT_ID) values ('2','1','2');
Insert into INTERC_CRITERIA_NETWORK_RELS (INTERC_CRIT_NET_RELS_ID,NETWORK_ID,INTERC_CRIT_ID) values ('3','1','4');
Insert into INTERC_CRITERIA_NETWORK_RELS (INTERC_CRIT_NET_RELS_ID,NETWORK_ID,INTERC_CRIT_ID) values ('4','1','8');
Insert into INTERC_CRITERIA_NETWORK_RELS (INTERC_CRIT_NET_RELS_ID,NETWORK_ID,INTERC_CRIT_ID) values ('5','14','2');
Insert into INTERC_CRITERIA_NETWORK_RELS (INTERC_CRIT_NET_RELS_ID,NETWORK_ID,INTERC_CRIT_ID) values ('6','14','4');
Insert into INTERC_CRITERIA_NETWORK_RELS (INTERC_CRIT_NET_RELS_ID,NETWORK_ID,INTERC_CRIT_ID) values ('7','14','8');
Insert into INTERC_CRITERIA_NETWORK_RELS (INTERC_CRIT_NET_RELS_ID,NETWORK_ID,INTERC_CRIT_ID) values ('8','13','2');
Insert into INTERC_CRITERIA_NETWORK_RELS (INTERC_CRIT_NET_RELS_ID,NETWORK_ID,INTERC_CRIT_ID) values ('9','13','4');
Insert into INTERC_CRITERIA_NETWORK_RELS (INTERC_CRIT_NET_RELS_ID,NETWORK_ID,INTERC_CRIT_ID) values ('10','13','8');
Insert into INTERC_CRITERIA_NETWORK_RELS (INTERC_CRIT_NET_RELS_ID,NETWORK_ID,INTERC_CRIT_ID) values ('11','8','1');
Insert into INTERC_CRITERIA_NETWORK_RELS (INTERC_CRIT_NET_RELS_ID,NETWORK_ID,INTERC_CRIT_ID) values ('12','8','524288');
Insert into INTERC_CRITERIA_NETWORK_RELS (INTERC_CRIT_NET_RELS_ID,NETWORK_ID,INTERC_CRIT_ID) values ('13','8','1048576');


alter table HI1_INTERCEPTION_CRITERIA drop column NETWORK_ID;
alter table HI1_INTERCEPTION_CRITERIA add (
	INPUT_FIELD_TYPE_VALUE VARCHAR2(100 CHAR),
	INPUT_FIELD_TYPE_DESC VARCHAR2(255 CHAR),
	HI1_REQUEST_TYPE_ID NUMBER
);

update HI1_INTERCEPTION_CRITERIA set INPUT_FIELD_TYPE_VALUE = 'Fijo', INPUT_FIELD_TYPE_DESC = 'Tipo de número intervenido Fijo', HI1_REQUEST_TYPE_ID = 3 where INTERCEPTION_CRITERIA_ID = 1;
update HI1_INTERCEPTION_CRITERIA set INPUT_FIELD_TYPE_VALUE = 'IMSI', INPUT_FIELD_TYPE_DESC = 'Tipo de número intervenido IMSI', HI1_REQUEST_TYPE_ID = 3 where INTERCEPTION_CRITERIA_ID = 2;
update HI1_INTERCEPTION_CRITERIA set INPUT_FIELD_TYPE_VALUE = 'IMEI', INPUT_FIELD_TYPE_DESC = 'Tipo de número intervenido IMEI', HI1_REQUEST_TYPE_ID = 3 where INTERCEPTION_CRITERIA_ID = 4;
update HI1_INTERCEPTION_CRITERIA set INPUT_FIELD_TYPE_VALUE = 'Movil', INPUT_FIELD_TYPE_DESC = 'Tipo de número intervenido MOVIL', HI1_REQUEST_TYPE_ID = 3 where INTERCEPTION_CRITERIA_ID = 8;
update HI1_INTERCEPTION_CRITERIA set INPUT_FIELD_TYPE_VALUE = 'Email', INPUT_FIELD_TYPE_DESC = 'Email', HI1_REQUEST_TYPE_ID = 1 where INTERCEPTION_CRITERIA_ID = 524288;
update HI1_INTERCEPTION_CRITERIA set INPUT_FIELD_TYPE_VALUE = 'Internet', INPUT_FIELD_TYPE_DESC = 'IP', HI1_REQUEST_TYPE_ID = 2 where INTERCEPTION_CRITERIA_ID = 1048576;

/*ACTUALIZAMOS LA TABLA HI1_REQUESTS para la INTEGRACION DEL API WMS*/
/*Añadimos columnas*/
ALTER TABLE HI1_REQUESTS ADD CSP_STATUS_ID NUMBER;
ALTER TABLE HI1_REQUESTS ADD MC_STATUS_ID NUMBER;
ALTER TABLE HI1_REQUESTS ADD WMS_STATUS_ID NUMBER;
ALTER TABLE HI1_REQUESTS ADD REQUEST_ID VARCHAR(255 CHAR);
ALTER TABLE HI1_REQUESTS ADD DELIVERY_AUDIO_TYPE_ID NUMBER;
ALTER TABLE HI1_REQUESTS ADD CSP_MESSAGE VARCHAR(255 CHAR);
ALTER TABLE HI1_REQUESTS ADD SOURCE_SYSTEM_ID NUMBER;
ALTER TABLE HI1_REQUESTS ADD SYSTEM_USERS BLOB;
ALTER TABLE HI1_REQUESTS ADD CR_ID NUMBER;
ALTER TABLE HI1_REQUESTS ADD LEA_ID NUMBER;
ALTER TABLE HI1_REQUESTS ADD FLAG_CLOSER NUMBER;

--------------------------------------------------------
--  DDL for Sequence HI_INTEGRATION_STATES_SEQ
--------------------------------------------------------

   CREATE SEQUENCE  "HI_INTEGRATION_STATES_SEQ"  MINVALUE 1 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 CACHE 1000 NOORDER  NOCYCLE  NOPARTITION ;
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
--  DDL for Index INTEGRATION_REQUESTS_STATE_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "INTEGRATION_REQUESTS_STATE_PK" ON "HI_INTEGRATION_STATES" ("INTEGRATION_REQUESTS_STATE_ID") 
  ;
--------------------------------------------------------
--  Constraints for Table HI_INTEGRATION_STATES
--------------------------------------------------------

  ALTER TABLE "HI_INTEGRATION_STATES" ADD CONSTRAINT "INTEGRATION_REQUESTS_STATE_PK" PRIMARY KEY ("INTEGRATION_REQUESTS_STATE_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "HI_INTEGRATION_STATES" MODIFY ("REQUEST_STATE_RECEPTION_DATE" NOT NULL ENABLE);
  ALTER TABLE "HI_INTEGRATION_STATES" MODIFY ("INTEGRATION_REQUESTS_STATE_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  DDL for Trigger HI_INTEGR_STATES_ID_TRG_AI
--------------------------------------------------------

create or replace TRIGGER "INTEGR_REQ_STATE_ID_TRG_AI" 
  before insert on "HI_INTEGRATION_STATES"        
  for each row
begin   
  if (:NEW.INTEGRATION_REQUESTS_STATE_ID is null or :NEW.INTEGRATION_REQUESTS_STATE_ID = '0') then 
    :new.INTEGRATION_REQUESTS_STATE_ID := HI_INTEGRATION_STATES_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "INTEGR_REQ_STATE_ID_TRG_AI" ENABLE;

/*Modificacion de la tabla HI_STATES para poder albergar nuevas descripciones internas para HI1*/
/*Añadimos columnas*/
ALTER TABLE HI_STATES ADD HI1_STATE_SHOW VARCHAR(255 CHAR);

update HI_STATES set HI1_STATE_SHOW = 'Enviado al Administrador' where HI_STATE_ID = 1;
update HI_STATES set HI1_STATE_SHOW = 'Borrador' where HI_STATE_ID = 2;
update HI_STATES set HI1_STATE_SHOW = 'Editando' where HI_STATE_ID = 3;
update HI_STATES set HI1_STATE_SHOW = 'Visto por Administrador' where HI_STATE_ID = 4;
update HI_STATES set HI1_STATE_SHOW = 'Confirmado' where HI_STATE_ID = 5;
update HI_STATES set HI1_STATE_SHOW = 'Rechazado' where HI_STATE_ID = 6;
update HI_STATES set HI1_STATE_SHOW = 'Enviado' where HI_STATE_ID = 7;
update HI_STATES set HI1_STATE_SHOW = 'Cerrado' where HI_STATE_ID = 8;

/*BORRAMOS TABLAS QUE YA NO VAN A SERVIR*/
/*Borramos HI1_INPUT_FIELD_TYPES*/
drop table HI1_INPUT_FIELD_TYPES;
/*Borramos HI1_INPUT_FIELD_EMAIL*/
drop table HI1_INPUT_FIELD_EMAIL;
/*Borramos HI1_INPUT_FIELD_INTERNET*/
drop table HI1_INPUT_FIELD_INTERNET;
/*Borramos HI1_INPUT_FIELD_TI*/
drop table HI1_INPUT_FIELD_TI;

/* Actualizamos las rutas FTP para el API de integracion */
Insert into INFO_FTP (INFO_FTP_ID,URL_DATA,PORT_NUMBER,PROTOCOL,USER_FTP,PASS_FTP,FTP_DESCRIPTION) values ('3','172.23.3.25','21','ftp','dwms_ftp_out','dwms_ftp_out','CD API VERINT envio');
Insert into INFO_FTP (INFO_FTP_ID,URL_DATA,PORT_NUMBER,PROTOCOL,USER_FTP,PASS_FTP,FTP_DESCRIPTION) values ('4','172.23.3.25','21','ftp','dwms_ftp_out','dwms_ftp_out','CD HIB API VERINT envio');
Insert into INFO_FTP (INFO_FTP_ID,URL_DATA,PORT_NUMBER,PROTOCOL,USER_FTP,PASS_FTP,FTP_DESCRIPTION) values ('5','172.23.3.25','21','ftp','dwms_ftp_in','dwms_ftp_in','CD API VERINT recepcion');

Insert into INFO_FTP (INFO_FTP_ID,URL_DATA,PORT_NUMBER,PROTOCOL,USER_FTP,PASS_FTP,FTP_DESCRIPTION) values ('6','172.23.3.25','21','ftp','dwms_ftp_out','dwms_ftp_out','CD API BAE envio');
Insert into INFO_FTP (INFO_FTP_ID,URL_DATA,PORT_NUMBER,PROTOCOL,USER_FTP,PASS_FTP,FTP_DESCRIPTION) values ('7','172.23.3.25','21','ftp','dwms_ftp_out','dwms_ftp_out','CD HIB API BAE envio');
Insert into INFO_FTP (INFO_FTP_ID,URL_DATA,PORT_NUMBER,PROTOCOL,USER_FTP,PASS_FTP,FTP_DESCRIPTION) values ('8','172.23.3.25','21','ftp','dwms_ftp_in','dwms_ftp_in','CD API BAE recepcion');

Insert into INFO_FTP (INFO_FTP_ID,URL_DATA,PORT_NUMBER,PROTOCOL,USER_FTP,PASS_FTP,FTP_DESCRIPTION) values ('9','172.23.3.25','21','ftp','dwms_ftp_out','dwms_ftp_out','ILC API VERINT envio');
Insert into INFO_FTP (INFO_FTP_ID,URL_DATA,PORT_NUMBER,PROTOCOL,USER_FTP,PASS_FTP,FTP_DESCRIPTION) values ('10','172.23.3.25','21','ftp','dwms_ftp_in','dwms_ftp_in','ILC API VERINT recepcion');

Insert into INFO_FTP (INFO_FTP_ID,URL_DATA,PORT_NUMBER,PROTOCOL,USER_FTP,PASS_FTP,FTP_DESCRIPTION) values ('11','172.23.3.25','21','ftp','dwms_ftp_out','dwms_ftp_out','ILC API BAE envio');
Insert into INFO_FTP (INFO_FTP_ID,URL_DATA,PORT_NUMBER,PROTOCOL,USER_FTP,PASS_FTP,FTP_DESCRIPTION) values ('12','172.23.3.25','21','ftp','dwms_ftp_in','dwms_ftp_in','ILC API BAE recepcion');

Insert into INFO_FTP (INFO_FTP_ID,URL_DATA,PORT_NUMBER,PROTOCOL,USER_FTP,PASS_FTP,FTP_DESCRIPTION) values ('13','172.23.3.25','21','ftp','dwms_ftp_out','dwms_ftp_out','ILC API DARS envio');
Insert into INFO_FTP (INFO_FTP_ID,URL_DATA,PORT_NUMBER,PROTOCOL,USER_FTP,PASS_FTP,FTP_DESCRIPTION) values ('14','172.23.3.25','21','ftp','dwms_ftp_in','dwms_ftp_in','ILC API DARS recepcion');

/* Actualziar tabla PATH_TYPES */
Insert into PATH_TYPES (PATH_TYPE_ID,DESCRIPTION) values ('27','[API-Recepcion]Entrada');
Insert into PATH_TYPES (PATH_TYPE_ID,DESCRIPTION) values ('28','[API-Recepcion]Procesados');
Insert into PATH_TYPES (PATH_TYPE_ID,DESCRIPTION) values ('29','[API-Recepcion]Error');
Insert into PATH_TYPES (PATH_TYPE_ID,DESCRIPTION) values ('30','[API-Envio]EnviadosDMZVerint');
Insert into PATH_TYPES (PATH_TYPE_ID,DESCRIPTION) values ('31','[API-Envio]EnviadosDMZBae');
Insert into PATH_TYPES (PATH_TYPE_ID,DESCRIPTION) values ('32','[API-Envio]Enviados');
Insert into PATH_TYPES (PATH_TYPE_ID,DESCRIPTION) values ('33','[API-Envio]PteEnvio');
Insert into PATH_TYPES (PATH_TYPE_ID,DESCRIPTION) values ('34','[API-Recepcion]EntradaDMZVerint');
Insert into PATH_TYPES (PATH_TYPE_ID,DESCRIPTION) values ('35','[API-Recepcion]EntradaDMZBae');
Insert into PATH_TYPES (PATH_TYPE_ID,DESCRIPTION) values ('36','[API-Recepcion]DescargaDMZ');
Insert into PATH_TYPES (PATH_TYPE_ID,DESCRIPTION) values ('37','[API-OMV]RutaPteEnvio');
Insert into PATH_TYPES (PATH_TYPE_ID,DESCRIPTION) values ('38','[API-Envio]EnviadosDMZDars');
Insert into PATH_TYPES (PATH_TYPE_ID,DESCRIPTION) values ('39','[API-Recepcion]EntradaDMZDars');
Insert into PATH_TYPES (PATH_TYPE_ID,DESCRIPTION) values ('40','[API-Recepcion]ProcesadosError');
Insert into PATH_TYPES (PATH_TYPE_ID,DESCRIPTION) values ('41','[API-Hi1]SemaforosTareaPeriodica');
update PATH_TYPES set DESCRIPTION = '[API-Envio]EnviadosILC' where PATH_TYPE_ID = 12;
update PATH_TYPES set DESCRIPTION = '[API-Envio]PteEnviarILC' where PATH_TYPE_ID = 13;
update PATH_TYPES set DESCRIPTION = '[HI-Envio]AdjuntosDefecto' where PATH_TYPE_ID = 8;
update PATH_TYPES set DESCRIPTION = '[HI-Envio]MandamientosDefecto' where PATH_TYPE_ID = 9;
delete from PATH_TYPES where PATH_TYPE_ID = 10;
delete from PATH_TYPES where PATH_TYPE_ID = 11;

/* Actualizamos las rutas locales para el API de integracion */
update INFO_PATH set PATH_STRING = '/CSP/' where INFO_PATH_ID = 5;
--update INFO_PATH set PATH_STRING = 'C:/operadoras/CSP/DATE/' where INFO_PATH_ID = 5;
update INFO_PATH set PATH_STRING = 'Z:/DWMS/PRE/ficherosRdhiGenerados/Xml_Pte_Enviar/YEAR/MC/ID_WARRANT/HI1/REQUEST_NUMBER/' where INFO_PATH_ID = 12;
update INFO_PATH set PATH_STRING = 'Z:/DWMS/PRE/ficherosRdhiGenerados/XmlEnviados/YEAR/MC/ID_WARRANT/HI1/REQUEST_NUMBER/' where INFO_PATH_ID = 13;
update INFO_PATH set PATH_STRING = '/' where INFO_PATH_ID = 14;
--update INFO_PATH set PATH_STRING = 'C:/ficherosRdhiRecibidos/xmlEntradaDMZ/CSP/' where INFO_PATH_ID = 14;
Insert into INFO_PATH (INFO_PATH_ID,INFO_FTP_ID,PATH_STRING,PATH_TYPE_ID) values ('27',null,'Z:/DWMS/PRE/ficherosRdhiRecibidos/apiXmlEntrada/','27');
Insert into INFO_PATH (INFO_PATH_ID,INFO_FTP_ID,PATH_STRING,PATH_TYPE_ID) values ('28',null,'Z:/DWMS/PRE/ficherosRdhiRecibidos/xmlProcesados/YEAR/MC/ID_WARRANT/REQUEST_NUMBER/DATE/','28');
Insert into INFO_PATH (INFO_PATH_ID,INFO_FTP_ID,PATH_STRING,PATH_TYPE_ID) values ('29',null,'Z:/DWMS/PRE/ficherosRdhiRecibidos/apiError/','29');
Insert into INFO_PATH (INFO_PATH_ID,INFO_FTP_ID,PATH_STRING,PATH_TYPE_ID) values ('30','3','/MC/HIA/DATE/','30');
Insert into INFO_PATH (INFO_PATH_ID,INFO_FTP_ID,PATH_STRING,PATH_TYPE_ID) values ('31','4','/MC/HIB/DATE/','30');
Insert into INFO_PATH (INFO_PATH_ID,INFO_FTP_ID,PATH_STRING,PATH_TYPE_ID) values ('32','6','/MC/HIA/DATE/','31');
Insert into INFO_PATH (INFO_PATH_ID,INFO_FTP_ID,PATH_STRING,PATH_TYPE_ID) values ('33','7','/MC/HIB/DATE/','31');
Insert into INFO_PATH (INFO_PATH_ID,INFO_FTP_ID,PATH_STRING,PATH_TYPE_ID) values ('34','9','/MC/ILC/DATE/','30');
Insert into INFO_PATH (INFO_PATH_ID,INFO_FTP_ID,PATH_STRING,PATH_TYPE_ID) values ('35','11','/MC/ILC/DATE/','31');
Insert into INFO_PATH (INFO_PATH_ID,INFO_FTP_ID,PATH_STRING,PATH_TYPE_ID) values ('36',null,'Z:/DWMS/PRE/ficherosRdhiGenerados/XmlEnviados/YEAR/MC/ID_WARRANT/HIA/REQUEST_NUMBER/','32');
Insert into INFO_PATH (INFO_PATH_ID,INFO_FTP_ID,PATH_STRING,PATH_TYPE_ID) values ('37',null,'Z:/DWMS/PRE/ficherosRdhiGenerados/Xml_pte_Enviar/YEAR/MC/ID_WARRANT/HIA/REQUEST_NUMBER/','33');
Insert into INFO_PATH (INFO_PATH_ID,INFO_FTP_ID,PATH_STRING,PATH_TYPE_ID) values ('38','5','/VERINT/CD/','34');
Insert into INFO_PATH (INFO_PATH_ID,INFO_FTP_ID,PATH_STRING,PATH_TYPE_ID) values ('39','10','/VERINT/ILC/','34');
Insert into INFO_PATH (INFO_PATH_ID,INFO_FTP_ID,PATH_STRING,PATH_TYPE_ID) values ('40','8','/BAE/CD/','35');
Insert into INFO_PATH (INFO_PATH_ID,INFO_FTP_ID,PATH_STRING,PATH_TYPE_ID) values ('41','12','/BAE/ILC/','35');
Insert into INFO_PATH (INFO_PATH_ID,INFO_FTP_ID,PATH_STRING,PATH_TYPE_ID) values ('42',null,'Z:/DWMS/PRE/ficherosRdhiRecibidos/apiXmlDescargaDMZ/','36');
Insert into INFO_PATH (INFO_PATH_ID,INFO_FTP_ID,PATH_STRING,PATH_TYPE_ID) values ('43',null,'Z:/DWMS/PRE/ficherosRdhiGenerados/Xml_pte_Enviar/YEAR/CSP/ID_WARRANT/HI1/REQUEST_NUMBER/','37'); // Se utiliza CSP porque es donde se va a generar el pdf que se le "enviará" a la omv
Insert into INFO_PATH (INFO_PATH_ID,INFO_FTP_ID,PATH_STRING,PATH_TYPE_ID) values ('44','13','/MC/ILC/DATE/','38');
Insert into INFO_PATH (INFO_PATH_ID,INFO_FTP_ID,PATH_STRING,PATH_TYPE_ID) values ('45','14','/DARS/ILC/','39');
Insert into INFO_PATH (INFO_PATH_ID,INFO_FTP_ID,PATH_STRING,PATH_TYPE_ID) values ('46',null,'Z:/DWMS/PRE/ficherosRdhiRecibidos/xmlProcesados/Error/DATE/','40');
Insert into INFO_PATH (INFO_PATH_ID,INFO_FTP_ID,PATH_STRING,PATH_TYPE_ID) values ('47',null,'Z:/DWMS/PRE/CONFIG/Semaforos/Hi1TareaPeriodica/','41');

/* Modificamos la tabla leas añadiendo las columnas para HIB y API_OMV */
alter table LEAS add LEA_HIB_ID_PATH_INTEGRATION NUMBER;
alter table LEAS add LEA_HI1_OMV_ID_PATH_INT NUMBER;
alter table LEAS modify LEA_HI1_ID_PATH_DEFAULT NULL;
alter table LEAS modify LEA_HIA_ID_PATH_DEFAULT NULL;

alter table LEAS add LEA_MC_SYSTEM_ID NUMBER;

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
--  DDL for Table INT_DEST_SYSTEMS
--------------------------------------------------------

  CREATE TABLE "INT_DEST_SYSTEMS" 
   (	"INT_DEST_SYSTEM_ID" NUMBER, 
	"INT_MC_SYSTEM_PATH" VARCHAR2(255 CHAR), 
	"INT_DEST_SYSTEM_DESC" VARCHAR2(255 CHAR)
   ) ;
   
--------------------------------------------------------
--  DDL for Index RECEPTION_MC_SOURCES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "RECEPTION_MC_SOURCES_PK" ON "RECEPTION_MC_SOURCES" ("RECEPTION_MC_SOURCE_ID") 
  ;
--------------------------------------------------------
--  DDL for Index INT_DEST_SYSTEMS_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "INT_DEST_SYSTEMS_PK" ON "INT_DEST_SYSTEMS" ("INT_DEST_SYSTEM_ID") 
  ;
--------------------------------------------------------
--  Constraints for Table RECEPTION_MC_SOURCES
--------------------------------------------------------

  ALTER TABLE "RECEPTION_MC_SOURCES" ADD CONSTRAINT "RECEPTION_MC_SOURCES_PK" PRIMARY KEY ("RECEPTION_MC_SOURCE_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "RECEPTION_MC_SOURCES" MODIFY ("RECEPTION_MC_SOURCE_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table INT_DEST_SYSTEMS
--------------------------------------------------------

  ALTER TABLE "INT_DEST_SYSTEMS" ADD CONSTRAINT "INT_DEST_SYSTEMS_PK" PRIMARY KEY ("INT_DEST_SYSTEM_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "INT_DEST_SYSTEMS" MODIFY ("INT_DEST_SYSTEM_ID" NOT NULL ENABLE);
  
  /*Añadimos la columna de LEA_ID a la tabla WARRANTS*/
  ALTER TABLE WARRANTS add LEA_ID NUMBER;
  ALTER TABLE WARRANTS ADD IS_DELETED NUMBER;
  
  /*Ponemos el valor 0 a la columna IS_DELETED de todos los registros de WARRANTS*/
  UPDATE WARRANTS SET IS_DELETED = 0;
  
  /*Añadimos un nuevo registro a la tabla WARRANT_REQUEST_TYPES*/
  INSERT INTO WARRANT_REQUEST_TYPES VALUES ('99', 'No tiene', 'Mandamientos Judiciales que tienen todas sus peticiones borradas. Columna IS_DELETED a 0');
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
--  DDL for Table WMS_STATUS
--------------------------------------------------------

  CREATE TABLE "WMS_STATUS" 
   (	"WMS_STATUS_ID" NUMBER, 
	"WMS_STATUS_VALUE" VARCHAR2(255 CHAR), 
	"WMS_STATUS_SHOW" VARCHAR2(255 CHAR), 
	"WMS_STATUS_DESC" VARCHAR2(255 CHAR)
   ) ;
--------------------------------------------------------
--  DDL for Table CSP_STATUS
--------------------------------------------------------

  CREATE TABLE "CSP_STATUS" 
   (	"CSP_STATUS_ID" NUMBER, 
	"CSP_STATUS_VALUE" VARCHAR2(255 CHAR), 
	"CSP_STATUS_SHOW" VARCHAR2(255 CHAR), 
	"CSP_STATUS_DESC" VARCHAR2(255 CHAR)
   ) ;
REM INSERTING into MC_STATUS
SET DEFINE OFF;
Insert into MC_STATUS (MC_STATUS_ID,MC_STATUS_VALUE,MC_STATUS_SHOW,MC_STATUS_DESC) values ('1','0','Fallado','Fallado');
Insert into MC_STATUS (MC_STATUS_ID,MC_STATUS_VALUE,MC_STATUS_SHOW,MC_STATUS_DESC) values ('2','1','Correctamente definido','Correctamente definido');
REM INSERTING into WMS_STATUS
SET DEFINE OFF;
Insert into WMS_STATUS (WMS_STATUS_ID,WMS_STATUS_VALUE,WMS_STATUS_SHOW,WMS_STATUS_DESC) values ('1','0','Fallado','Fallado');
Insert into WMS_STATUS (WMS_STATUS_ID,WMS_STATUS_VALUE,WMS_STATUS_SHOW,WMS_STATUS_DESC) values ('2','1','Correctamente definido','Correctamente definido');
REM INSERTING into CSP_STATUS
SET DEFINE OFF;
Insert into CSP_STATUS (CSP_STATUS_ID,CSP_STATUS_VALUE,CSP_STATUS_SHOW,CSP_STATUS_DESC) values ('1','1','Sent','Sent');
Insert into CSP_STATUS (CSP_STATUS_ID,CSP_STATUS_VALUE,CSP_STATUS_SHOW,CSP_STATUS_DESC) values ('2','2','Ok','Ok');
Insert into CSP_STATUS (CSP_STATUS_ID,CSP_STATUS_VALUE,CSP_STATUS_SHOW,CSP_STATUS_DESC) values ('3','4','Rejected','Rejected');
Insert into CSP_STATUS (CSP_STATUS_ID,CSP_STATUS_VALUE,CSP_STATUS_SHOW,CSP_STATUS_DESC) values ('4','5','Closed','Closed');
Insert into CSP_STATUS (CSP_STATUS_ID,CSP_STATUS_VALUE,CSP_STATUS_SHOW,CSP_STATUS_DESC) values ('5','6','Failed','Failed');
Insert into CSP_STATUS (CSP_STATUS_ID,CSP_STATUS_VALUE,CSP_STATUS_SHOW,CSP_STATUS_DESC) values ('6','9','Received','Received');
--------------------------------------------------------
--  DDL for Index MC_STATES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "MC_STATES_PK" ON "MC_STATUS" ("MC_STATUS_ID") 
  ;
--------------------------------------------------------
--  DDL for Index WMS_STATE_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "WMS_STATE_PK" ON "WMS_STATUS" ("WMS_STATUS_ID") 
  ;
--------------------------------------------------------
--  DDL for Index CSP_STATES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "CSP_STATES_PK" ON "CSP_STATUS" ("CSP_STATUS_ID") 
  ;
--------------------------------------------------------
--  Constraints for Table MC_STATUS
--------------------------------------------------------

  ALTER TABLE "MC_STATUS" ADD CONSTRAINT "MC_STATES_PK" PRIMARY KEY ("MC_STATUS_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "MC_STATUS" MODIFY ("MC_STATUS_SHOW" NOT NULL ENABLE);
  ALTER TABLE "MC_STATUS" MODIFY ("MC_STATUS_VALUE" NOT NULL ENABLE);
  ALTER TABLE "MC_STATUS" MODIFY ("MC_STATUS_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table WMS_STATUS
--------------------------------------------------------

  ALTER TABLE "WMS_STATUS" ADD CONSTRAINT "WMS_STATE_PK" PRIMARY KEY ("WMS_STATUS_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "WMS_STATUS" MODIFY ("WMS_STATUS_SHOW" NOT NULL ENABLE);
  ALTER TABLE "WMS_STATUS" MODIFY ("WMS_STATUS_VALUE" NOT NULL ENABLE);
  ALTER TABLE "WMS_STATUS" MODIFY ("WMS_STATUS_ID" NOT NULL ENABLE);
--------------------------------------------------------
--  Constraints for Table CSP_STATUS
--------------------------------------------------------

  ALTER TABLE "CSP_STATUS" ADD CONSTRAINT "CSP_STATES_PK" PRIMARY KEY ("CSP_STATUS_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "CSP_STATUS" MODIFY ("CSP_STATUS_SHOW" NOT NULL ENABLE);
  ALTER TABLE "CSP_STATUS" MODIFY ("CSP_STATUS_VALUE" NOT NULL ENABLE);
  ALTER TABLE "CSP_STATUS" MODIFY ("CSP_STATUS_ID" NOT NULL ENABLE);

-----------------------------------------------------------

/*Cambios relacionados con el ticket 0002814: Cambio en configuración de JAZZTEL y SIMYO*/
--Actualizamos el registro en BBDD para que JAZZTEL se comporte como una operadora no virtual
UPDATE CSPS SET CSP_HOST_ALIAS = 'FTE', CSP_STANDARD = 1 WHERE CSP_ALIAS = 'JAZ';
--Actualizamos el registro en BBDD para que SIMYO se comporte como una operadora no virtual
UPDATE CSPS SET CSP_HOST_ALIAS = 'FTE', CSP_STANDARD = 1 WHERE CSP_ALIAS = 'SIM';

/*Se añaden nuevas acciones de usuarios para el modulo de incidencias a la BBDD*/
INSERT INTO USER_ACTIONS (USER_ACTION_ID,USER_ACTION_NAME,USER_ACTION_DESC,USER_ACTION_ACTIVE,USER_ACTION_ATTR_NAME) VALUES ('60', 'Ver menu creación incidencias', 'creación incidencias',1,'ADActionVerMenuCrearIncidenciaSGI');
INSERT INTO USER_ACTIONS (USER_ACTION_ID,USER_ACTION_NAME,USER_ACTION_DESC,USER_ACTION_ACTIVE,USER_ACTION_ATTR_NAME) VALUES ('61', 'Crear incidencia relacionada CD', 'creación incidencia CD' ,1,'ADActionCrearIncidenciaCDSGI');
INSERT INTO USER_ACTIONS (USER_ACTION_ID,USER_ACTION_NAME,USER_ACTION_DESC,USER_ACTION_ACTIVE,USER_ACTION_ATTR_NAME) VALUES ('62', 'Crear incidencia relacionada ILC', 'creación incidencia ILC' , 1, 'ADActionCrearIncidenciaILCSGI');
INSERT INTO USER_ACTIONS (USER_ACTION_ID,USER_ACTION_NAME,USER_ACTION_DESC,USER_ACTION_ACTIVE,USER_ACTION_ATTR_NAME) VALUES ('63', 'Editar incidencia', 'edición incidencias' , 1, 'ADActionEditIncidenciaSGI');
INSERT INTO USER_ACTIONS (USER_ACTION_ID,USER_ACTION_NAME,USER_ACTION_DESC,USER_ACTION_ACTIVE,USER_ACTION_ATTR_NAME) VALUES ('64', 'Rechazar incidencia', 'rechazo incidencias' , 1, 'ADActionRechazarIncidenciaSGI');
INSERT INTO USER_ACTIONS (USER_ACTION_ID,USER_ACTION_NAME,USER_ACTION_DESC,USER_ACTION_ACTIVE,USER_ACTION_ATTR_NAME) VALUES ('65', 'Tramitar/Confirmar incidencia','confirmar incidencias', 1, 'ADActionTramitarIncidenciaSGI');
INSERT INTO USER_ACTIONS (USER_ACTION_ID,USER_ACTION_NAME,USER_ACTION_DESC,USER_ACTION_ACTIVE,USER_ACTION_ATTR_NAME) VALUES ('66', 'Cerrar incidencia', 'cierre incidencias', 1, 'ADActionCerrarIncidenciaSGI');
INSERT INTO USER_ACTIONS (USER_ACTION_ID,USER_ACTION_NAME,USER_ACTION_DESC,USER_ACTION_ACTIVE,USER_ACTION_ATTR_NAME) VALUES ('67', 'Ver grid incidencias', 'visualización de incidencias', 1, 'ADActionVerTodasIncSGI');
INSERT INTO USER_ACTIONS (USER_ACTION_ID,USER_ACTION_NAME,USER_ACTION_DESC,USER_ACTION_ACTIVE,USER_ACTION_ATTR_NAME) VALUES ('68', 'Ver grid incidencias abiertas', 'visualización menú incidencias abiertas', 1, 'ADActionVerIncAbiertasSGI');
INSERT INTO USER_ACTIONS (USER_ACTION_ID,USER_ACTION_NAME,USER_ACTION_DESC,USER_ACTION_ACTIVE,USER_ACTION_ATTR_NAME) VALUES ('69', 'Ver grid incidencias en trámite', 'visualización menú incidencias en trámite', 1, 'ADActionVerIncTramiteSGI');
INSERT INTO USER_ACTIONS (USER_ACTION_ID,USER_ACTION_NAME,USER_ACTION_DESC,USER_ACTION_ACTIVE,USER_ACTION_ATTR_NAME) VALUES ('70', 'Ver grid incidencias rechazadas', 'visualización menú incidencias rechazadas', 1, 'ADActionVerIncRechazadasSGI');
INSERT INTO USER_ACTIONS (USER_ACTION_ID,USER_ACTION_NAME,USER_ACTION_DESC,USER_ACTION_ACTIVE,USER_ACTION_ATTR_NAME) VALUES ('71', 'Ver grid incidencias cerradas', 'visualización menú incidencias cerradas', 1, 'ADActionVerIncCerradasSGI');  
 
/**MODIFICACIONES SOLICITADAS POR CNP SOBRE LOS CSPS**/
/*Sacar CSP_ID QUITAR PETICIONES
EBAY=88
PAYPAL=142
BADOO=73
SKYPE=153
*/

/*Impedir peticiones de ebay,paypal,badoo y skype*/
UPDATE CSP_IMPLEMENTS_CR SET CR_IMPLEMENTED=0 WHERE CSP_ID IN (73,88,142,153);

/*SOLO ESTR
FACEBOOK=94
FACEBOOK-INSTA=95
APPLE=187
TWITTER=168
GOOGLE=96,97,98,99,100,101
MICROSOFT=136,423
*/

UPDATE CSP_IMPLEMENTS_CR SET CR_IMPLEMENTED=0 WHERE CSP_ID IN (94,95,96,97,98,99,100,101,136,168,187,423) AND CR_ID != 201;

/*modificar
RIM=59
FACEB-INST=95*/

UPDATE CSPS SET CSP_DESC='BLACKBERRY',CSP_SHOW='BLACKBERRY' WHERE CSP_ID=59;

UPDATE CSPS SET CSP_DESC='INSTAGRAM',CSP_SHOW='INSTAGRAM' WHERE CSP_ID=95;

/*NUEVO ESTADO NECESARIO*/
INSERT INTO HI_STATES VALUES(9 ,'Cerrado temporal', 'Solicitud cerrada temporalmente', 'Peticion Cerrada Temporalmente');

/*ACTUALIZAMOS LAS TABLAS DE HI1*/
ALTER TABLE HI1_REQUESTS ADD LIID VARCHAR2(255 CHAR);
ALTER TABLE HI1_REQUESTS DROP COLUMN HI1_REQUEST_NUMBER;
ALTER TABLE HI1_REQUESTS DROP COLUMN WARRANT_ATTACHMENT_ID;

/* ACTUALIZAMOS EL VALOR DE LA VERSION DE LA BBDD */
UPDATE db_version SET db_version = '2.1.0', date_version = (SELECT TO_CHAR(SYSDATE,'DD/MM/YYYY') FROM dual);