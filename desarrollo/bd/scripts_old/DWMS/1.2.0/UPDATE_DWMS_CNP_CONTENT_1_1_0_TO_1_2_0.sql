/*Actualizamos los nuevos campos de la tabla LEAS de CNP*/
UPDATE LEAS SET MODULE_ID = 0, ROOT_ID = 0; 

/*Actualizamos el valor del LEA_ID de la tabla GRUPOS para darles un valor por defecto (Sin Asignacion).*/
/*Es importante ejecutar primero el script UPDATE_DWMS_FROM....*/
UPDATE GRUPOS SET LEA_ID = 99;