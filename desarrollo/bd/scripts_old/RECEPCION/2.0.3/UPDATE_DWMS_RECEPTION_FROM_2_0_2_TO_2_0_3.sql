/*Actualizamos el CSP_HIDDEN de las tablas de CSP*/
UPDATE CSPS SET CSP_HIDDEN=0;

/*Insertamos el CSP GENÉRICO*/
INSERT INTO CSPS (CSP_ID, CSP_DESC, CSP_SHOW, CSP_ALIAS, CSP_HOST_ALIAS, CSP_HIDDEN) VALUES ('999999', 'OTRAS', 'OTRAS', 'NEW', 'N/A', '0');

/*Borramos las entradas de la tabla CSPS que se supone que están duplicados*/
Delete from CSPS where CSP_ID = 114;
Delete from CSPS where CSP_ID = 31;
Delete from CSPS where CSP_ID = 52;

/*Actualizamos el registro de LYCAMOBILE a petición del cliente*/
Update CSPS set CSP_DESC = 'LYCAMOBILE', CSP_SHOW = 'LYCAMOBILE', CSP_ALIAS = 'LYC' where CSP_ID = 55;

/* ACTUALIZAMOS EL VALOR DE LA VERSION DE LA BBDD */
UPDATE db_version SET db_version = '2.0.3', date_version = (SELECT TO_CHAR(SYSDATE,'DD/MM/YYYY') FROM dual);