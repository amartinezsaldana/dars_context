
/* ACTUALIZAMOS EL VALOR DE LA VERSION DE LA BBDD */
UPDATE db_version SET db_version = '2.1.11', date_version = (SELECT TO_CHAR(SYSDATE,'DD/MM/YYYY') FROM dual);
