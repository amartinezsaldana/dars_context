--0003045: Modificar petición (ILC - Gaita) rechazada por la operadora
INSERT INTO AUDIT_ACTIONS (AU_ACTION_ID, MODULE_ID, AU_ACTION_DESC, AU_ACTION_SHOW, AU_ACTION_STRING, DB_TABLE) VALUES ('58', '4', 'Solicitud de modificacion de una peticion rechazada por la operadora', 'audit.ddbb.actions.LI.petition.modify.show', 'audit.ddbb.actions.LI.petition.modify.string', 'HI1_REQUESTS');
INSERT INTO AUDIT_ACTIONS (AU_ACTION_ID, MODULE_ID, AU_ACTION_DESC, AU_ACTION_SHOW, AU_ACTION_STRING, DB_TABLE) VALUES ('59', '4', 'Confirmar modificacion de una peticion rechazada por la operadora', 'audit.ddbb.actions.LI.petition.modify.confirm.show', 'audit.ddbb.actions.LI.petition.modify.confirm.string', 'HI1_REQUESTS');
INSERT INTO AUDIT_ACTIONS (AU_ACTION_ID, MODULE_ID, AU_ACTION_DESC, AU_ACTION_SHOW, AU_ACTION_STRING, DB_TABLE) VALUES ('60', '4', 'Rechazo de una modificacion de una peticion rechazada por la operadora', 'audit.ddbb.actions.LI.petition.modify.reject.show', 'audit.ddbb.actions.LI.petition.modify.reject.string', 'HI1_REQUESTS');

/*Actualizamos la version de la BBDD*/
UPDATE db_version SET db_version = '2.1.7', date_version = (SELECT TO_CHAR(SYSDATE,'DD/MM/YYYY') FROM dual);