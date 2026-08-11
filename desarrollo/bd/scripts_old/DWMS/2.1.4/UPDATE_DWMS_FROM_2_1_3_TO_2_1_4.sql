/*Modificamos la tabla de CSPS para añadir una nueva columna con la que controlar si un csps es operador virtual o no para el módulo de intervención de datos.*/
ALTER TABLE CSPS ADD CSP_STANDARD_HI1 NUMBER ;
UPDATE CSPS SET CSP_STANDARD_HI1 = 0;
UPDATE CSPS SET CSP_STANDARD_HI1 = 1 WHERE CSP_STANDARD = 1;

/*Añadimos la columna CSP_HOST_ALIAS_HI1 para la tabla de CSPS e inicializamos su valor.*/
ALTER TABLE CSPS ADD CSP_HOST_ALIAS_HI1 VARCHAR2(255 CHAR) ;
UPDATE CSPS SET CSP_HOST_ALIAS_HI1 = 'N/A';

/* ACTUALIZAMOS EL VALOR DE LA VERSION DE LA BBDD */
UPDATE db_version SET db_version = '2.1.4', date_version = (SELECT TO_CHAR(SYSDATE,'DD/MM/YYYY') FROM dual);
