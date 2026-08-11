--0002902: REQ-0009 (HI1): Copiar Peticiones
INSERT INTO AUDIT_ACTIONS(AU_ACTION_ID, MODULE_ID, AU_ACTION_DESC, AU_ACTION_SHOW, AU_ACTION_STRING, DB_TABLE) values(57, 7, 'Copiar un mandamiento', 'audit.ddbb.actions.warrants.copy.show', 'audit.ddbb.actions.warrants.copy.string', 'WARRANTS');
INSERT INTO AUDIT_ACTIONS(AU_ACTION_ID, MODULE_ID, AU_ACTION_DESC, AU_ACTION_SHOW, AU_ACTION_STRING, DB_TABLE) values(56, 4, 'Copiar una petición de intervención de datos', 'audit.ddbb.actions.ILC.copy.show', 'audit.ddbb.actions.LI.copy.string', 'HI1_REQUESTS');
INSERT INTO AUDIT_ACTIONS(AU_ACTION_ID, MODULE_ID, AU_ACTION_DESC, AU_ACTION_SHOW, AU_ACTION_STRING, DB_TABLE) values(55, 3, 'Copiar una petición de conservación de datos', 'audit.ddbb.actions.CD.copy.show', 'audit.ddbb.actions.CD.copy.string', 'SENT_REQUESTS');

--Columnas para registrar las peticiones se las que se ha generado la copia
ALTER TABLE AUDIT_WARRANT ADD ORIGINAL_WARRAN_ID_XML VARCHAR(255 CHAR);
COMMENT ON COLUMN  AUDIT_WARRANT.ORIGINAL_WARRAN_ID_XML IS 'Identificador de la petición relacionada que se obtiene de la accion auditada: Por ejemplo copiar un Mandamiento X y obtener como resultado mandamiento Y.';
ALTER TABLE AUDIT_LI ADD ORIGINAL_LI_REQUEST_ID VARCHAR(255 CHAR);
COMMENT ON COLUMN  AUDIT_LI.ORIGINAL_LI_REQUEST_ID IS 'Identificador de la petición relacionada que se obtiene de la accion auditada: Por ejemplo copiar una peticion X y obtener una Y.';
ALTER TABLE AUDIT_DR ADD ORIGINAL_DR_REQUEST_ID VARCHAR(255 CHAR);
COMMENT ON COLUMN  AUDIT_DR.ORIGINAL_DR_REQUEST_ID IS 'Identificador de la petición relacionada que se obtiene de la accion auditada: Por ejemplo copiar una peticion X y obtener una Y.';

/*Actualizamos la version de la BBDD*/
UPDATE db_version SET db_version = '2.1.6', date_version = (SELECT TO_CHAR(SYSDATE,'DD/MM/YYYY') FROM dual);