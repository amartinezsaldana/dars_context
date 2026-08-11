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
AD_H_NODE_ID IN NUMBER,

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
  INSERT INTO INCIDENCES (REFERENCE_NUMBER, CREATION_DATE, INC_TYPE_ID, INC_FIEL_DATA_ID, CREATION_USER_CODE, CREATION_COD_GRUPO, STATE_ID, PHONE_NUMBER, EMAIL, short_desc, AD_H_NODE_ID) 
  VALUES ( new_ref_number, CREATION_DATE, INC_TYPE_ID, INC_FIEL_DATA_ID, CREATION_USER_CODE, CREATION_COD_GRUPO, STATE_ID, PHONE_NUMBER, EMAIL, short_desc,AD_H_NODE_ID)
  RETURNING INC_PK_ID INTO INC_PK_ID;
  /*Liberamos el lock si nos devuelve un 0 ( Success)*/
 
  COMMIT;
  
END IF;

EXCEPTION 
WHEN NO_DATA_FOUND THEN
  /*Si el select no hemos encontrado ningun registro, pasaremos la cadena del like para montar el req_number nuevo.*/
  select GET_NEXT_INC_REF_NUMBER(P_INC_REF_NUMBER_STR) INTO new_ref_number from Dual;
  
  INSERT INTO INCIDENCES (REFERENCE_NUMBER, CREATION_DATE, INC_TYPE_ID, INC_FIEL_DATA_ID, CREATION_USER_CODE, CREATION_COD_GRUPO, STATE_ID, PHONE_NUMBER, EMAIL, short_desc, AD_H_NODE_ID) 
  VALUES ( new_ref_number, CREATION_DATE, INC_TYPE_ID, INC_FIEL_DATA_ID, CREATION_USER_CODE, CREATION_COD_GRUPO, STATE_ID, PHONE_NUMBER, EMAIL, short_desc, AD_H_NODE_ID)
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