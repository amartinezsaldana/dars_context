/* INICIO TICKET 0002777: Almacenamiento de las firmas de las respuestas OMV*/

INSERT INTO PATH_TYPES VALUES (49,'[HIA-Recepcion]Firmas');
INSERT INTO INFO_PATH VALUES(49,null,'C:/ficherosRdhiRecibidos/xmlProcesados/YEAR/CSP/ID_WARRANT/REQUEST_NUMBER/DATE/','49');

/* FIN TICKET 0002777: Almacenamiento de las firmas de las respuestas OMV*/

/*SE AÑADE UNA NUEVA RUTA POR DEFECTO PARA LOS FICHEROS DE LAS OMV DE HI1*/
INSERT INTO INFO_FTP (INFO_FTP_ID,URL_DATA,PORT_NUMBER,PROTOCOL,USER_FTP,PASS_FTP,FTP_DESCRIPTION) VALUES (15,	'172.23.3.25',	21,	'ftp',	'sigma_hi1_out',	'sigma_hi1_out',	'ILC OMV envio');
INSERT INTO PATH_TYPES (PATH_TYPE_ID,DESCRIPTION) values(50	,'[HI1-OMV]Hi1OmvEnviadosDmz');
INSERT INTO INFO_PATH (INFO_PATH_ID,INFO_FTP_ID,PATH_STRING,PATH_TYPE_ID) VALUES (50,	15,	'/CSP/ILC/OUT/',	50);
UPDATE LEAS SET LEA_HI1_OMV_ID_PATH_INT = 50 WHERE MODULE_ID NOT IN (3, 999);

--TICKET 0002871: Error al generar un cese de una petición hi1 --
TRUNCATE TABLE HI1_CATALOGUE_REQUESTS;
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
Insert into HI1_CATALOGUE_REQUESTS (HI1_CATALOGUE_REQUEST_ID,CR_VALUE,CR_SHOW,HI1_FILE_TYPE_ID,INPUT_FIELD_TYPE_ID,INTERCEPTION_CRITERIA_ID) values ('13','Cese de Interceptación por Email y rango de fechas','Cese de Interceptación por Email y rango de fechas','3','1','524288');
Insert into HI1_CATALOGUE_REQUESTS (HI1_CATALOGUE_REQUEST_ID,CR_VALUE,CR_SHOW,HI1_FILE_TYPE_ID,INPUT_FIELD_TYPE_ID,INTERCEPTION_CRITERIA_ID) values ('14','Cese de Interceptación por Internet y rango de fechas','Cese de Interceptación por Internet y rango de fechas','3','2','1048576');
Insert into HI1_CATALOGUE_REQUESTS (HI1_CATALOGUE_REQUEST_ID,CR_VALUE,CR_SHOW,HI1_FILE_TYPE_ID,INPUT_FIELD_TYPE_ID,INTERCEPTION_CRITERIA_ID) values ('15','Cese de Interceptación Telefónica por teléfono fijo y rango de fechas','Cese de Interceptación Telefónica por teléfono fijo y rango de fechas','3','3','1');
Insert into HI1_CATALOGUE_REQUESTS (HI1_CATALOGUE_REQUEST_ID,CR_VALUE,CR_SHOW,HI1_FILE_TYPE_ID,INPUT_FIELD_TYPE_ID,INTERCEPTION_CRITERIA_ID) values ('16','Cese de Interceptación Telefónica por IMSI y rango de fechas','Cese de Interceptación Telefónica por IMSI y rango de fechas','3','3','2');
Insert into HI1_CATALOGUE_REQUESTS (HI1_CATALOGUE_REQUEST_ID,CR_VALUE,CR_SHOW,HI1_FILE_TYPE_ID,INPUT_FIELD_TYPE_ID,INTERCEPTION_CRITERIA_ID) values ('17','Cese de Interceptación Telefónica por IMEI y rango de fechas','Cese de Interceptación Telefónica por IMEI y rango de fechas','3','3','4');
Insert into HI1_CATALOGUE_REQUESTS (HI1_CATALOGUE_REQUEST_ID,CR_VALUE,CR_SHOW,HI1_FILE_TYPE_ID,INPUT_FIELD_TYPE_ID,INTERCEPTION_CRITERIA_ID) values ('18','Cese de Interceptación Telefónica por teléfono móvil y rango de fechas','Cese de Interceptación Telefónica por teléfono móvil y rango de fechas','3','3','8');

--Correción para habilitar el trigger del HI1_TELEPHONY_TRG_AI (Debido a problemas al tirar los scripts de la version 2.0.9 a la 2.1.0 en CNP el 28/03/2017)
ALTER TRIGGER "HI1_TELEPHONY_TRG_AI" ENABLE;

INSERT INTO USER_ACTIONS (USER_ACTION_ID,USER_ACTION_NAME,USER_ACTION_DESC,USER_ACTION_ACTIVE,USER_ACTION_ATTR_NAME) VALUES ('72', 'Comprobar peticiones duplicadas', 'Uso de la funcionalidad para comprobar si hay peticiones de conservación de datos existentes en el sistema', 1, 'ADActionCheckReqExists');
INSERT INTO USER_ACTIONS (USER_ACTION_ID,USER_ACTION_NAME,USER_ACTION_DESC,USER_ACTION_ACTIVE,USER_ACTION_ATTR_NAME) VALUES ('73', 'Comprobar peticiones duplicadas en HI1', 'Uso de la funcionalidad para comprobar si hay peticiones de interceptación de datos existentes en el sistema', 1, 'ADActionCheckReqExistsHi1');

/* ACTUALIZAMOS EL VALOR DE LA VERSION DE LA BBDD */
UPDATE db_version SET db_version = '2.1.1', date_version = (SELECT TO_CHAR(SYSDATE,'DD/MM/YYYY') FROM dual);