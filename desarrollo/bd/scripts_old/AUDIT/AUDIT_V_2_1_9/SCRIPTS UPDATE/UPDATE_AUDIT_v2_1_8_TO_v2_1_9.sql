--Accion para descargar evidencia legal
INSERT INTO "AUDIT_ACTIONS" (AU_ACTION_ID, MODULE_ID, AU_ACTION_DESC, AU_ACTION_SHOW, AU_ACTION_STRING, DB_TABLE) VALUES ('61', '6', 'Descarga de una evidencia legal ', 'audit.ddbb.actions.LE.download.string', 'audit.ddbb.actions.LE.download.string', 'DWMS_LEGAL_EVIDENCES');
/*Actualizamos la version de la BBDD*/
UPDATE db_version SET db_version = '2.1.9', date_version = (SELECT TO_CHAR(SYSDATE,'DD/MM/YYYY') FROM dual);