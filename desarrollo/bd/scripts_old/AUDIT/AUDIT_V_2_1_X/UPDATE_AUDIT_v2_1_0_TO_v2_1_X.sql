ALTER TABLE AUDIT_DR ADD RELATED_DR_REQUEST VARCHAR2(255 CHAR);
COMMENT ON COLUMN  AUDIT_DR.RELATED_DR_REQUEST IS 'Identificador de la petición relacionada que se obtiene de la accion auditada: Por ejemplo copiar una peticion X y obtener una Y.';

ALTER TABLE AUDIT_LI ADD RELATED_LI_REQUEST VARCHAR2(255 CHAR);
COMMENT ON COLUMN  AUDIT_LI.RELATED_LI_REQUEST IS 'Identificador de la petición relacionada que se obtiene de la accion auditada: Por ejemplo copiar una peticion X y obtener una Y.';

ALTER TABLE AUDIT_WARRANT ADD RELATED_WARRANT_ID_XML VARCHAR2(255 CHAR);
COMMENT ON COLUMN  AUDIT_WARRANT.RELATED_WARRANT_ID_XML IS 'Identificador de la petición relacionada que se obtiene de la accion auditada: Por ejemplo copiar un Mandamiento X y obtener como resultado mandamiento Y.';

/*AÑADIMOS ACCIONES PARA  LA FUNCIONALIDAD DE COPIA*/
INSERT INTO AUDIT_ACTIONS(AU_ACTION_ID, MODULE_ID, AU_ACTION_DESC, AU_ACTION_SHOW, AU_ACTION_STRING, DB_TABLE) values(55, 3, 'Copiar una petición de conservación de datos...', 'audit.ddbb.actions.CD.copy.show', 'audit.ddbb.actions.CD.copy.string', 'SENT_REQUESTS');
INSERT INTO AUDIT_ACTIONS(AU_ACTION_ID, MODULE_ID, AU_ACTION_DESC, AU_ACTION_SHOW, AU_ACTION_STRING, DB_TABLE) values(56, 4, 'Copiar una petición de intervención de datos...', 'audit.ddbb.actions.ILC.copy.show', 'audit.ddbb.actions.LI.copy.string', 'HI1_REQUESTS');
INSERT INTO AUDIT_ACTIONS(AU_ACTION_ID, MODULE_ID, AU_ACTION_DESC, AU_ACTION_SHOW, AU_ACTION_STRING, DB_TABLE) values(57, 7, 'Copiar un mandamiento...', 'audit.ddbb.actions.warrants.copy.show', 'audit.ddbb.actions.warrants.copy.string', 'WARRANTS');

UPDATE db_version SET db_version = '2.1.X', date_version = (SELECT TO_CHAR(SYSDATE,'DD/MM/YYYY') FROM dual);