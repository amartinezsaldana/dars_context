/* ########### path type para la ruta en la que se guardarán los duplicados de los ficheros de respuesta ya recibidos */
INSERT INTO "PATH_TYPES" (PATH_TYPE_ID, DESCRIPTION) VALUES ('51', '[HIA-Reception]ProcesadosDuplicados');

/* ########### ruta en la que se guardarán los duplicados de los ficheros de respuesta ya recibidos */
INSERT INTO "INFO_PATH" (INFO_PATH_ID, PATH_STRING, PATH_TYPE_ID) VALUES ('51', 'C:/ficherosRdhiRecibidos/xmlProcesados/YEAR/CSP/ID_WARRANT/REQUEST_NUMBER/DATE/#TIMESTAMP#/', '51');

/* Actualización de la ruta de error añadiendo un subnivel con la fecha de procesamiento*/
UPDATE INFO_PATH SET PATH_STRING='C:/ficherosRdhiRecibidos/Xml_HIB_Error/#TIMESTAMP#/' WHERE INFO_PATH_ID=4;

/* ACTUALIZAMOS EL VALOR DE LA VERSION DE LA BBDD */
UPDATE db_version SET db_version = '2.1.10', date_version = (SELECT TO_CHAR(SYSDATE,'DD/MM/YYYY') FROM dual);