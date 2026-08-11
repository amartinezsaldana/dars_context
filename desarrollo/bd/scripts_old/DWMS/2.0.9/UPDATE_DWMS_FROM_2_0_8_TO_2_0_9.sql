/*Cambios relacionados con el ticket 0002814: Cambio en configuración de JAZZTEL y SIMYO*/
--Actualizamos el registro en BBDD para que JAZZTEL se comporte como una operadora no OMV
UPDATE CSPS SET CSP_HOST_ALIAS = 'FTE', CSP_STANDARD = 1 WHERE CSP_ID = 10;
--Actualizamos el registro en BBDD para que SIMYO se comporte como una operadora no OMV
UPDATE CSPS SET CSP_HOST_ALIAS = 'FTE', CSP_STANDARD = 1 WHERE CSP_ID = 16;

/***Añadir acciones de Usuarios. Anadidas por Ines en el script de 2.0.6 to 2.0.7 ***/
Insert into USER_ACTIONS (USER_ACTION_ID,USER_ACTION_NAME,USER_ACTION_DESC,USER_ACTION_ACTIVE,USER_ACTION_ATTR_NAME) values ('58','Cambiar contraseña del propio usuario','Cambiar la propia contraseña del propio usuario que esta conectado','1','ADActionCambiarPropioPwdAdminUser');
Insert into USER_ACTIONS (USER_ACTION_ID,USER_ACTION_NAME,USER_ACTION_DESC,USER_ACTION_ACTIVE,USER_ACTION_ATTR_NAME) values ('59','Cambiar la contraseña de otro usuario','Cambiar la contraseña de otro usuario','1','ADActionCambiarPwdAdminUser');
Insert into USER_ACTIONS (USER_ACTION_ID,USER_ACTION_NAME,USER_ACTION_DESC,USER_ACTION_ACTIVE,USER_ACTION_ATTR_NAME) values ('72','Descargar adjuntos adicionales','Se han descargado los adjuntos adicionales','1','ADActionDescargarAdjuntosAdicionales');

/* ACTUALIZAMOS EL VALOR DE LA VERSION DE LA BBDD */
UPDATE db_version SET db_version = '2.0.9', date_version = (SELECT TO_CHAR(SYSDATE,'DD/MM/YYYY') FROM dual);