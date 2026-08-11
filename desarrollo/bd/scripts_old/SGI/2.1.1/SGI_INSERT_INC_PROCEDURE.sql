-- Hay que dar permisos al usuario que cree la base de datos con el usuario sys para ejecutar funciones de DBMS_LOCK package
-- GRANT EXECUTE ON DBMS_LOCK TO USER_X;

/************************ FUNCION PARA OBTENER EL REF_NUMBER DE LA INCIDENCIA ****************************************/
create or replace FUNCTION "GET_NEXT_INC_REF_NUMBER" (
    P_REF_NUMBER_STR IN VARCHAR2 )
  RETURN VARCHAR2
IS
  /*Tipo cursor que usaremos como variable auxiliar para almacenar cada una de las partes que
  componen la cadena del REFERENCE_NUMBER DE LA INCIDENCIA*/
  cursorAux SYS_REFCURSOR ;
  new_inc_ref_number VARCHAR2(250);
  new_id_num NUMBER;
  id_num_str VARCHAR2(6);
  
  /*Definimos un array asociativo 'parte' con valores de tipo varchar y un index numerico, para almacenar
  cada uno de los String que componen el REQ_NUMBAER*/
TYPE ref_number_parte
IS
  TABLE OF VARCHAR2(250) INDEX BY PLS_INTEGER;
  tabla_aux ref_number_parte;
  --i PLS_INTEGER;
  
  PRAGMA AUTONOMOUS_TRANSACTION;  
BEGIN
  /*Con esta sentencia almacenamos en un cursor que procesaremos posteriormente cada una de las cadenas que componen el REQUEST_NUMBER pasado a la función.*/
  OPEN cursorAux FOR
  
  SELECT REGEXP_SUBSTR ((SELECT P_REF_NUMBER_STR FROM DUAL), '[^_]+', 1, LEVEL) FROM DUAL
    connect by level <= LENGTH(regexp_replace((SELECT P_REF_NUMBER_STR FROM DUAL),'[^_]*'))+1;--
    
  /**/
  FETCH cursorAux BULK collect INTO tabla_aux;
  
CLOSE cursorAux;

----------------------------------
/*En PL/SQL a la hora de recorrer un array asociativo el valor de inicio es 1 en lugar de 0*/
/*Si el request_number pasado como parametro es */
IF tabla_aux(2) = ('%%') THEN
  /*Formamos el nuevo request number reemplazando la cadena de busqueda auxilar por el idNum '000001'.*/
  new_inc_ref_number := replace (P_REF_NUMBER_STR, '%%', '000001');
--------------------------------
ELSE 
  /*Incrementamos el valor del idNum*/
  new_id_num := tabla_aux(2)+1;
  /*rellenamos con 0 a la izquierda hasta tener 6 digitos*/
  id_num_str:= LPAD(new_id_num, 6, 0);
  new_inc_ref_number := tabla_aux(1)||'_'|| id_num_str ||'_'||tabla_aux(3);
END IF;

RETURN new_inc_ref_number;
END;

/

/************************ PROCEDIMIENTO PARA INSERTAR UNA NUEVA INCIDENCIA *******************************************/
create or replace PROCEDURE "SGI_INSERT_INC_PROC" (
REFERENCE_NUMBER IN VARCHAR2, 
CREATION_DATE IN VARCHAR2, 
INC_TYPE_ID IN NUMBER, 
INC_FIEL_DATA_ID IN NUMBER, 
CREATION_USER_CODE IN VARCHAR2, 
CREATION_COD_GRUPO IN VARCHAR2, 
STATE_ID IN NUMBER, 
PHONE_NUMBER IN VARCHAR2,
EMAIL IN VARCHAR2,
short_desc IN VARCHAR2,
P_INC_REF_NUMBER_STR IN VARCHAR2, 

INC_PK_ID OUT NUMBER)

IS
--Definimos el numero del lock id en funcion del modulo, para el de incidencias = 8;
lock_id             number := 8000;
l_Lock_Status       number;
b_release_on_commit boolean := true;
--
last_ref_number VARCHAR2(200);
new_ref_number VARCHAR2(200);

PRAGMA AUTONOMOUS_TRANSACTION;  
BEGIN
l_Lock_Status:= dbms_lock.request
     (id               =>lock_id
      ,lockmode         =>dbms_lock.x_mode
      ,release_on_commit=> TRUE);
      
--Comprobamos si existe algun registro con el requestNumber pasado como parámetro
--Seleccionamos el primer registro seleccionado, que será el que tenga el idNum del reqNumber más elevado y a partir del que tendremos que incrementar.
SELECT DISTINCT REFERENCE_NUMBER INTO last_ref_number FROM(SELECT REFERENCE_NUMBER FROM INCIDENCES WHERE REFERENCE_NUMBER LIKE P_INC_REF_NUMBER_STR ORDER BY REFERENCE_NUMBER DESC) WHERE ROWNUM = 1;

/*Si el select devuelve algun registro*/
IF  last_ref_number IS NOT NULL THEN
  
  select GET_NEXT_INC_REF_NUMBER(last_ref_number) INTO new_ref_number from Dual;
  
  --TIMESTAMP,
  INSERT INTO INCIDENCES (REFERENCE_NUMBER, CREATION_DATE, INC_TYPE_ID, INC_FIEL_DATA_ID, CREATION_USER_CODE, CREATION_COD_GRUPO, STATE_ID, PHONE_NUMBER, EMAIL, short_desc) 
  VALUES ( new_ref_number, CREATION_DATE, INC_TYPE_ID, INC_FIEL_DATA_ID, CREATION_USER_CODE, CREATION_COD_GRUPO, STATE_ID, PHONE_NUMBER, EMAIL, short_desc)
  RETURNING INC_PK_ID INTO INC_PK_ID;
  /*Liberamos el lock si nos devuelve un 0 ( Success)*/
 
  COMMIT;
  
END IF;

EXCEPTION 
WHEN NO_DATA_FOUND THEN
  /*Si el select no hemos encontrado ningun registro, pasaremos la cadena del like para montar el req_number nuevo.*/
  select GET_NEXT_INC_REF_NUMBER(P_INC_REF_NUMBER_STR) INTO new_ref_number from Dual;
  
  INSERT INTO INCIDENCES (REFERENCE_NUMBER, CREATION_DATE, INC_TYPE_ID, INC_FIEL_DATA_ID, CREATION_USER_CODE, CREATION_COD_GRUPO, STATE_ID, PHONE_NUMBER, EMAIL, short_desc) 
  VALUES ( new_ref_number, CREATION_DATE, INC_TYPE_ID, INC_FIEL_DATA_ID, CREATION_USER_CODE, CREATION_COD_GRUPO, STATE_ID, PHONE_NUMBER, EMAIL, short_desc)
  RETURNING INC_PK_ID INTO INC_PK_ID;
  COMMIT; 
  
WHEN OTHERS THEN
  /*Liberamos el lock si nos devuelve un 0 ( Success)*/
  IF dbms_lock.release(id => lock_id) > 0
    THEN
      raise_application_error(-20000, 'Cannot release lock');
  END IF;
  ROLLBACK; 
END;

/