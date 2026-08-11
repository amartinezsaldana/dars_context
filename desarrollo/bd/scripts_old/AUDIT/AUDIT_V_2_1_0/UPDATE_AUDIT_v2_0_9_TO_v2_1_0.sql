/*AÑADIMOS UNA ACCION NUEVA A LA TABLA DE AUDITORIAS*/
INSERT INTO AUDIT_ACTIONS(AU_ACTION_ID, MODULE_ID, AU_ACTION_DESC, AU_ACTION_SHOW, AU_ACTION_STRING, DB_TABLE) values(54, 8, 'Añadir adjunto a una incidencia', 'audit.ddbb.actions.permissions.sgi.ticket.add.attach.show', 'audit.ddbb.actions.permissions.sgi.ticket.add.attach.string', 'INC_ATTACHMENTS');

/*MODIFICAMOS LAS ACCIONES DE LA AUDITORIA PARA QUE APUNTEN A LA TABLA CORRECTA*/
UPDATE AUDIT_ACTIONS SET DB_TABLE = 'INCIDENCES' WHERE AU_ACTION_ID IN (49,50,51,52,53);

UPDATE db_version SET db_version = '2.1.0', date_version = (SELECT TO_CHAR(SYSDATE,'DD/MM/YYYY') FROM dual);