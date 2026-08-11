update CSPS set CSP_HOST_ALIAS = 'TME' where CSP_ID = 48;

/* ACTUALIZAMOS EL VALOR DE LA VERSION DE LA BBDD */
UPDATE db_version SET db_version = '2.0.5', date_version = (SELECT TO_CHAR(SYSDATE,'DD/MM/YYYY') FROM dual);