--------------------------------------------------------
--  DDL for Function GET_NEXT_HI1_REQUEST_ID
--------------------------------------------------------

create or replace FUNCTION "GET_NEXT_HI1_REQUEST_ID" (
    P_REQUEST_ID IN VARCHAR2 )
  RETURN VARCHAR2
IS
  /*Tipo cursor que usaremos como variable auxiliar para almacenar cada una de las partes que
  componen la cadena del requestNumber*/
  cursorAux SYS_REFCURSOR ;
  new_request_id VARCHAR2(250);
  old_id_num NUMBER;
  new_id_num NUMBER;
  id_num_str VARCHAR2(6);
  
  /*Definimos un array asociativo 'parte' con valores de tipo varchar y un index numerico, para almacenar
  cada uno de los String que componen el REQ_NUMBER*/
TYPE request_id_parte
IS
  TABLE OF VARCHAR2(250) INDEX BY PLS_INTEGER;
  tabla_aux request_id_parte;
  --i PLS_INTEGER;
  
  PRAGMA AUTONOMOUS_TRANSACTION;  
BEGIN
  /*Con esta sentencia almacenamos en un cursor que procesaremos posteriormente cada una de las cadenas que componen el REQUEST_NUMBER pasado a la función.*/
  OPEN cursorAux FOR
  
  SELECT REGEXP_SUBSTR ((SELECT P_REQUEST_ID FROM DUAL), '[^_]+', 1, LEVEL) FROM DUAL
    connect by level <= LENGTH(regexp_replace((SELECT P_REQUEST_ID FROM DUAL),'[^_]*'))+1;--
    
  /**/
  FETCH cursorAux BULK collect INTO tabla_aux;
  
CLOSE cursorAux;

----------------------------------
/*En PL/SQL a la hora de recorrer un array asociativo el valor de inicio es 1 en lugar de 0*/
/*Si el request_number pasado como parametro es */
IF tabla_aux(4) = ('L%%') THEN
  /*Formamos el nuevo request number reemplazando la cadena de busqueda auxilar por el idNum '000001'.*/
  new_request_id := replace (P_REQUEST_ID, '%%', '000001');
--------------------------------
ELSE 
  /*Cogemos el idNum de la cadena "LXXXXXX"*/
  old_id_num := CAST(SUBSTR(tabla_aux(4), 2) AS NUMBER);
  /*Incrementamos el valor del idNum*/
  new_id_num := old_id_num+1;
  /*rellenamos con 0 a la izquierda hasta tener 6 digitos*/
  id_num_str:= LPAD(new_id_num, 6, 0);
  new_request_id := tabla_aux(1)||'_'||tabla_aux(2)||'_'||tabla_aux(3)||'_'||'L'||id_num_str||'_'||tabla_aux(5);
END IF;

RETURN new_request_id;
END;

/
--------------------------------------------------------
--  DDL for Function GET_NEXT_HI1_LIID
--------------------------------------------------------

create or replace FUNCTION "GET_NEXT_HI1_LIID" (
    P_HI1_LIID_STR IN VARCHAR2 )
  RETURN VARCHAR2
IS
  /*Tipo cursor que usaremos como variable auxiliar para almacenar cada una de las partes que
  componen la cadena del requestNumber*/
  cursorAux SYS_REFCURSOR ;
  new_liid VARCHAR2(250);
  new_id_num NUMBER;
  id_num_str VARCHAR2(6);
  
  /*Definimos un array asociativo 'parte' con valores de tipo varchar y un index numerico, para almacenar
  cada uno de los String que componen el REQ_NUMBER*/
TYPE req_number_parte
IS
  TABLE OF VARCHAR2(250) INDEX BY PLS_INTEGER;
  tabla_aux req_number_parte;
  --i PLS_INTEGER;
  
  PRAGMA AUTONOMOUS_TRANSACTION;  
BEGIN
  /*Con esta sentencia almacenamos en un cursor que procesaremos posteriormente cada una de las cadenas que componen el REQUEST_NUMBER pasado a la función.*/
  OPEN cursorAux FOR
  
  SELECT REGEXP_SUBSTR ((SELECT P_HI1_LIID_STR FROM DUAL), '[^_]+', 1, LEVEL) FROM DUAL
    connect by level <= LENGTH(regexp_replace((SELECT P_HI1_LIID_STR FROM DUAL),'[^_]*'))+1;--
    
  /**/
  FETCH cursorAux BULK collect INTO tabla_aux;
  
CLOSE cursorAux;

----------------------------------
/*En PL/SQL a la hora de recorrer un array asociativo el valor de inicio es 1 en lugar de 0*/
/*Si el request_number pasado como parametro es */
IF tabla_aux(3) = ('%%') THEN
  /*Formamos el nuevo request number reemplazando la cadena de busqueda auxilar por el idNum '000001'.*/
  new_liid := replace (P_HI1_LIID_STR, '%%', '000001');
--------------------------------
ELSE 
  /*Incrementamos el valor del idNum*/
  new_id_num := tabla_aux(3)+1;
  /*rellenamos con 0 a la izquierda hasta tener 6 digitos*/
  id_num_str:= LPAD(new_id_num, 6, 0);
  new_liid := tabla_aux(1)||'_'||tabla_aux(2)||'_'|| id_num_str ||'_'|| tabla_aux(4);
END IF;

RETURN new_liid;
END;

/
--------------------------------------------------------
--  DDL for PROCEDURE INSERT_HI1_REQUESTS
--------------------------------------------------------

create or replace PROCEDURE "INSERT_HI1_REQUESTS" (P_HI1_REQUEST_ID IN NUMBER, P_START_DATE IN VARCHAR2, P_END_DATE IN VARCHAR2, P_USER_NAME IN VARCHAR2 ,P_CREATION_DATE IN VARCHAR2, 
P_PRIORITY_ID IN NUMBER, P_WARRANT_ID IN NUMBER, P_CSP_ID IN NUMBER, P_INPUT_FIELD_ID IN NUMBER, P_CONTACT_INFO IN VARCHAR2, P_HI_STATE_ID IN NUMBER, P_REJECTION_CAUSE IN VARCHAR2, 
P_COD_GRUPO IN VARCHAR2, P_DILIG_PREV_ID IN NUMBER, P_EDITING_USER_NAME IN VARCHAR2, P_MODIFICATION_DATE IN VARCHAR2, P_INTERCEPTION_MODE_ID IN NUMBER, P_HI1_FILE_TYPE_ID IN NUMBER, 
P_NETWORK_ID IN NUMBER, P_FILE_PATH IN VARCHAR2, P_FILE_NAME IN VARCHAR2, P_IS_DELETED IN NUMBER, P_COMMENTS_TO_ADMIN IN VARCHAR2, P_CSP_STATUS_ID IN NUMBER, P_MC_STATUS_ID IN NUMBER, 
P_WMS_STATUS_ID IN NUMBER, P_REQUEST_ID IN VARCHAR2, P_DELIVERY_AUDIO_TYPE_ID IN NUMBER, P_CSP_MESSAGE IN VARCHAR2, P_SOURCE_SYSTEM_ID IN NUMBER, P_SYSTEM_USERS IN BLOB, P_HI1_LIID_STR IN VARCHAR2,
P_CR_ID IN NUMBER, P_LEA_ID IN NUMBER, P_FLAG_CLOSER IN NUMBER, P_HNODE_ID IN NUMBER, P_HI1_ROOT_ID IN NUMBER, P_ROOT_MONITORING_STATE IN NUMBER, P_ROOT_RECEPTION_STATE IN NUMBER, P_CO001_PROCESS_ID IN NUMBER, P_HI1_REQUEST_PK_ID OUT INT )
IS
lock_id             number := 1001;
l_Lock_Status       number;
b_release_on_commit boolean := true;
--Para la comparacion de datos del LIID
compare_date VARCHAR2(200);
compare_last_date VARCHAR2(200);
--PAra la comparacion de datos del REQUEST_ID
compare_date_2 VARCHAR2(200);
compare_last_date_2 VARCHAR2(200);
compare_liid VARCHAR2(200);
compare_request_id VARCHAR2(200);
last_req_number VARCHAR2(200);
new_request_num VARCHAR2(200);
new_request_num_2 VARCHAR2(200);
last_request_id VARCHAR2(200);
new_request_id VARCHAR2(200);
new_request_id_2 VARCHAR2(200);
PRAGMA AUTONOMOUS_TRANSACTION;  
BEGIN
l_Lock_Status:= dbms_lock.request
     (id               =>lock_id
      ,lockmode         =>dbms_lock.x_mode
      ,release_on_commit=> TRUE);

-- Vamos a sustituir el LIID que teniamos antes por la nueva cadena de comparacion
select SUBSTR(P_HI1_LIID_STR, 14, 4) INTO compare_date from DUAL;
select REPLACE(P_HI1_LIID_STR, compare_date, '%%%%') INTO compare_liid from DUAL;

-- Vamos a sustituir el REQUEST_ID que teniamos antes por la nueva cadena de comparacion
select SUBSTR(P_REQUEST_ID, 17, 4) INTO compare_date_2 from DUAL;
select REPLACE(P_REQUEST_ID, compare_date_2, '%%%%') INTO compare_request_id from DUAL;

--Comprobamos si existe algun registro con el requestNumber pasado como parámetro
--Seleccionamos el primer registro seleccionado, que 
--será el que tenga el idNum del reqNumber más elevado y a partir del que tendremos que incrementar.
SELECT DISTINCT LIID INTO last_req_number FROM(SELECT LIID FROM HI1_REQUESTS WHERE LIID LIKE compare_liid ORDER BY LIID DESC) WHERE ROWNUM = 1;
SELECT DISTINCT REQUEST_ID INTO last_request_id FROM(SELECT REQUEST_ID FROM HI1_REQUESTS WHERE REQUEST_ID LIKE compare_request_id ORDER BY REQUEST_ID DESC) WHERE ROWNUM = 1;

/*Si el select devuelve algun registro*/
IF  last_req_number IS NOT NULL AND last_request_id IS NOT NULL THEN

  select GET_NEXT_HI1_LIID(last_req_number) INTO new_request_num from Dual;  
  select GET_NEXT_HI1_REQUEST_ID(last_request_id) INTO new_request_id from Dual;

  select SUBSTR(new_request_num, 18, 4) INTO compare_last_date from DUAL;
  SELECT REPLACE(new_request_num, compare_last_date, compare_date ) INTO new_request_num_2 from DUAL;

  select SUBSTR(new_request_id, 21, 4) INTO compare_last_date_2 from DUAL;
  SELECT REPLACE(new_request_id, compare_last_date_2, compare_date_2 ) INTO new_request_id_2 from DUAL;

  INSERT INTO HI1_REQUESTS (HI1_REQUEST_ID, START_DATE, END_DATE, USER_NAME, CREATION_DATE, PRIORITY_ID, WARRANT_ID, CSP_ID, INPUT_FIELD_ID, CONTACT_INFO, HI_STATE_ID, REJECTION_CAUSE, COD_GRUPO, DILIG_PREV_ID,
  EDITING_USER_NAME, MODIFICATION_DATE, INTERCEPTION_MODE_ID, HI1_FILE_TYPE_ID, NETWORK_ID, FILE_PATH, FILE_NAME, IS_DELETED, COMMENTS_TO_ADMIN, CSP_STATUS_ID, MC_STATUS_ID, WMS_STATUS_ID, REQUEST_ID, 
  DELIVERY_AUDIO_TYPE_ID, CSP_MESSAGE, SOURCE_SYSTEM_ID, SYSTEM_USERS, LIID, CR_ID, LEA_ID, FLAG_CLOSER, AD_H_NODE_ID, HI1_ROOT_ID, ROOT_MONITORING_STATE, ROOT_RECEPTION_STATE, CO001_PROCESS_ID) 
  VALUES ( P_HI1_REQUEST_ID, P_START_DATE, P_END_DATE, P_USER_NAME, P_CREATION_DATE, P_PRIORITY_ID, P_WARRANT_ID, P_CSP_ID, P_INPUT_FIELD_ID, P_CONTACT_INFO, P_HI_STATE_ID, P_REJECTION_CAUSE,
  P_COD_GRUPO, P_DILIG_PREV_ID, P_EDITING_USER_NAME, P_MODIFICATION_DATE, P_INTERCEPTION_MODE_ID, P_HI1_FILE_TYPE_ID, P_NETWORK_ID, P_FILE_PATH, P_FILE_NAME, P_IS_DELETED, P_COMMENTS_TO_ADMIN, 
  P_CSP_STATUS_ID, P_MC_STATUS_ID, P_WMS_STATUS_ID, new_request_id_2, P_DELIVERY_AUDIO_TYPE_ID, P_CSP_MESSAGE, P_SOURCE_SYSTEM_ID, P_SYSTEM_USERS, new_request_num_2, P_CR_ID, P_LEA_ID, P_FLAG_CLOSER, P_HNODE_ID, P_HI1_ROOT_ID,
  P_ROOT_MONITORING_STATE, P_ROOT_RECEPTION_STATE, P_CO001_PROCESS_ID)
  RETURNING HI1_REQUEST_PK_ID INTO P_HI1_REQUEST_PK_ID;
  /*Liberamos el lock si nos devuelve un 0 ( Success)*/

  COMMIT;

END IF;

EXCEPTION 
WHEN NO_DATA_FOUND THEN
  /*Si el select no hemos encontrado ningun registro, pasaremos la cadena del like para montar el req_number nuevo.*/
  select GET_NEXT_HI1_LIID(P_HI1_LIID_STR) INTO new_request_num from Dual;
  select GET_NEXT_HI1_REQUEST_ID(P_REQUEST_ID) INTO new_request_id from Dual;

  INSERT INTO HI1_REQUESTS (HI1_REQUEST_ID, START_DATE, END_DATE, USER_NAME, CREATION_DATE, PRIORITY_ID, WARRANT_ID, CSP_ID, INPUT_FIELD_ID, CONTACT_INFO, HI_STATE_ID, REJECTION_CAUSE, COD_GRUPO, DILIG_PREV_ID,
  EDITING_USER_NAME, MODIFICATION_DATE, INTERCEPTION_MODE_ID, HI1_FILE_TYPE_ID, NETWORK_ID, FILE_PATH, FILE_NAME, IS_DELETED, COMMENTS_TO_ADMIN, CSP_STATUS_ID, MC_STATUS_ID, WMS_STATUS_ID, REQUEST_ID, 
  DELIVERY_AUDIO_TYPE_ID, CSP_MESSAGE, SOURCE_SYSTEM_ID, SYSTEM_USERS, LIID, CR_ID, LEA_ID, FLAG_CLOSER, AD_H_NODE_ID, HI1_ROOT_ID, ROOT_MONITORING_STATE, ROOT_RECEPTION_STATE, CO001_PROCESS_ID) 
  VALUES ( P_HI1_REQUEST_ID, P_START_DATE, P_END_DATE, P_USER_NAME, P_CREATION_DATE, P_PRIORITY_ID, P_WARRANT_ID, P_CSP_ID, P_INPUT_FIELD_ID, P_CONTACT_INFO, P_HI_STATE_ID, P_REJECTION_CAUSE,
  P_COD_GRUPO, P_DILIG_PREV_ID, P_EDITING_USER_NAME, P_MODIFICATION_DATE, P_INTERCEPTION_MODE_ID, P_HI1_FILE_TYPE_ID, P_NETWORK_ID, P_FILE_PATH, P_FILE_NAME, P_IS_DELETED, P_COMMENTS_TO_ADMIN, 
  P_CSP_STATUS_ID, P_MC_STATUS_ID, P_WMS_STATUS_ID, new_request_id, P_DELIVERY_AUDIO_TYPE_ID, P_CSP_MESSAGE, P_SOURCE_SYSTEM_ID, P_SYSTEM_USERS, new_request_num, P_CR_ID, P_LEA_ID, P_FLAG_CLOSER, P_HNODE_ID, P_HI1_ROOT_ID,
  P_ROOT_MONITORING_STATE, P_ROOT_RECEPTION_STATE, P_CO001_PROCESS_ID)
  RETURNING HI1_REQUEST_PK_ID INTO P_HI1_REQUEST_PK_ID;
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
--------------------------------------------------------
--  DDL for PROCEDURE INSERT_HI1_REQUESTS_CYP
--------------------------------------------------------

create or replace PROCEDURE "INSERT_HI1_REQUESTS_CYP" (P_HI1_REQUEST_ID IN NUMBER, P_START_DATE IN VARCHAR2, P_END_DATE IN VARCHAR2, P_USER_NAME IN VARCHAR2 ,P_CREATION_DATE IN VARCHAR2, 
P_PRIORITY_ID IN NUMBER, P_WARRANT_ID IN NUMBER, P_CSP_ID IN NUMBER, P_INPUT_FIELD_ID IN NUMBER, P_CONTACT_INFO IN VARCHAR2, P_HI_STATE_ID IN NUMBER, P_REJECTION_CAUSE IN VARCHAR2, 
P_COD_GRUPO IN VARCHAR2, P_DILIG_PREV_ID IN NUMBER, P_EDITING_USER_NAME IN VARCHAR2, P_MODIFICATION_DATE IN VARCHAR2, P_INTERCEPTION_MODE_ID IN NUMBER, P_HI1_FILE_TYPE_ID IN NUMBER, 
P_NETWORK_ID IN NUMBER, P_FILE_PATH IN VARCHAR2, P_FILE_NAME IN VARCHAR2, P_IS_DELETED IN NUMBER, P_COMMENTS_TO_ADMIN IN VARCHAR2, P_CSP_STATUS_ID IN NUMBER, P_MC_STATUS_ID IN NUMBER, 
P_WMS_STATUS_ID IN NUMBER, P_REQUEST_ID IN VARCHAR2, P_DELIVERY_AUDIO_TYPE_ID IN NUMBER, P_CSP_MESSAGE IN VARCHAR2, P_SOURCE_SYSTEM_ID IN NUMBER, P_SYSTEM_USERS IN BLOB, 
P_HI1_LIID_STR IN VARCHAR2, P_CR_ID IN NUMBER, P_LEA_ID IN NUMBER, P_FLAG_CLOSER IN NUMBER,P_HNODE_ID IN NUMBER, P_HI1_ROOT_ID IN NUMBER, P_ROOT_MONITORING_STATE IN NUMBER, 
P_ROOT_RECEPTION_STATE IN NUMBER, P_CO001_PROCESS_ID IN NUMBER, P_HI1_REQUEST_PK_ID OUT INT )
IS
lock_id             number := 1001;
l_Lock_Status       number;
b_release_on_commit boolean := true;
compare_date VARCHAR2(200);
compare_request_id VARCHAR2(200);
last_request_id VARCHAR2(200);
new_request_id VARCHAR2(200);
new_request_id_2 VARCHAR2(200);
compare_last_date VARCHAR2(200);

PRAGMA AUTONOMOUS_TRANSACTION;  
BEGIN
l_Lock_Status:= dbms_lock.request
     (id               =>lock_id
      ,lockmode         =>dbms_lock.x_mode
      ,release_on_commit=> TRUE);


-- Vamos a sustituir el REQUEST_ID que teniamos antes por la nueva cadena de comparacion
select SUBSTR(P_REQUEST_ID, 17, 4) INTO compare_date from DUAL;
select REPLACE(P_REQUEST_ID, compare_date, '%%%%') INTO compare_request_id from DUAL;

--Comprobamos si existe algun registro con el REQUEST_ID pasado como parámetro
--Seleccionamos el primer registro seleccionado, que será el que tenga el idNum del REQUEST_ID más elevado y a partir del que tendremos que incrementar.
SELECT DISTINCT REQUEST_ID INTO last_request_id FROM(SELECT REQUEST_ID FROM HI1_REQUESTS WHERE REQUEST_ID LIKE compare_request_id ORDER BY REQUEST_ID DESC) WHERE ROWNUM = 1;

/*Si el select devuelve algun registro*/
IF last_request_id IS NOT NULL THEN

  select GET_NEXT_HI1_REQUEST_ID(last_request_id) INTO new_request_id from Dual;

  select SUBSTR(new_request_id, 21, 4) INTO compare_last_date from DUAL;
  SELECT REPLACE(new_request_id, compare_last_date, compare_date ) INTO new_request_id_2 from DUAL;

  INSERT INTO HI1_REQUESTS (HI1_REQUEST_ID, START_DATE, END_DATE, USER_NAME, CREATION_DATE, PRIORITY_ID, WARRANT_ID, CSP_ID, INPUT_FIELD_ID, CONTACT_INFO, HI_STATE_ID, REJECTION_CAUSE, COD_GRUPO, DILIG_PREV_ID,
  EDITING_USER_NAME, MODIFICATION_DATE, INTERCEPTION_MODE_ID, HI1_FILE_TYPE_ID, NETWORK_ID, FILE_PATH, FILE_NAME, IS_DELETED, COMMENTS_TO_ADMIN, CSP_STATUS_ID, MC_STATUS_ID, WMS_STATUS_ID, REQUEST_ID, 
  DELIVERY_AUDIO_TYPE_ID, CSP_MESSAGE, SOURCE_SYSTEM_ID, SYSTEM_USERS, LIID, CR_ID, LEA_ID, FLAG_CLOSER, AD_H_NODE_ID, HI1_ROOT_ID, ROOT_MONITORING_STATE, ROOT_RECEPTION_STATE, CO001_PROCESS_ID) 
  VALUES ( P_HI1_REQUEST_ID, P_START_DATE, P_END_DATE, P_USER_NAME, P_CREATION_DATE, P_PRIORITY_ID, P_WARRANT_ID, P_CSP_ID, P_INPUT_FIELD_ID, P_CONTACT_INFO, P_HI_STATE_ID, P_REJECTION_CAUSE,
  P_COD_GRUPO, P_DILIG_PREV_ID, P_EDITING_USER_NAME, P_MODIFICATION_DATE, P_INTERCEPTION_MODE_ID, P_HI1_FILE_TYPE_ID, P_NETWORK_ID, P_FILE_PATH, P_FILE_NAME, P_IS_DELETED, P_COMMENTS_TO_ADMIN, 
  P_CSP_STATUS_ID, P_MC_STATUS_ID, P_WMS_STATUS_ID, new_request_id_2, P_DELIVERY_AUDIO_TYPE_ID, P_CSP_MESSAGE, P_SOURCE_SYSTEM_ID, P_SYSTEM_USERS, P_HI1_LIID_STR, P_CR_ID, P_LEA_ID, P_FLAG_CLOSER, P_HNODE_ID, P_HI1_ROOT_ID,
  P_ROOT_MONITORING_STATE, P_ROOT_RECEPTION_STATE, P_CO001_PROCESS_ID)
  RETURNING HI1_REQUEST_PK_ID INTO P_HI1_REQUEST_PK_ID;
  /*Liberamos el lock si nos devuelve un 0 ( Success)*/

  COMMIT;

END IF;

EXCEPTION 
WHEN NO_DATA_FOUND THEN
  /*Si el select no hemos encontrado ningun registro, pasaremos la cadena del like para montar el REQUEST_ID nuevo.*/
  select GET_NEXT_HI1_REQUEST_ID(P_REQUEST_ID) INTO new_request_id from Dual;

  INSERT INTO HI1_REQUESTS (HI1_REQUEST_ID, START_DATE, END_DATE, USER_NAME, CREATION_DATE, PRIORITY_ID, WARRANT_ID, CSP_ID, INPUT_FIELD_ID, CONTACT_INFO, HI_STATE_ID, REJECTION_CAUSE, COD_GRUPO, DILIG_PREV_ID,
  EDITING_USER_NAME, MODIFICATION_DATE, INTERCEPTION_MODE_ID, HI1_FILE_TYPE_ID, NETWORK_ID, FILE_PATH, FILE_NAME, IS_DELETED, COMMENTS_TO_ADMIN, CSP_STATUS_ID, MC_STATUS_ID, WMS_STATUS_ID, REQUEST_ID, 
  DELIVERY_AUDIO_TYPE_ID, CSP_MESSAGE, SOURCE_SYSTEM_ID, SYSTEM_USERS, LIID, CR_ID, LEA_ID, FLAG_CLOSER, AD_H_NODE_ID, HI1_ROOT_ID, ROOT_MONITORING_STATE, ROOT_RECEPTION_STATE, CO001_PROCESS_ID) 
  VALUES ( P_HI1_REQUEST_ID, P_START_DATE, P_END_DATE, P_USER_NAME, P_CREATION_DATE, P_PRIORITY_ID, P_WARRANT_ID, P_CSP_ID, P_INPUT_FIELD_ID, P_CONTACT_INFO, P_HI_STATE_ID, P_REJECTION_CAUSE,
  P_COD_GRUPO, P_DILIG_PREV_ID, P_EDITING_USER_NAME, P_MODIFICATION_DATE, P_INTERCEPTION_MODE_ID, P_HI1_FILE_TYPE_ID, P_NETWORK_ID, P_FILE_PATH, P_FILE_NAME, P_IS_DELETED, P_COMMENTS_TO_ADMIN, 
  P_CSP_STATUS_ID, P_MC_STATUS_ID, P_WMS_STATUS_ID, new_request_id, P_DELIVERY_AUDIO_TYPE_ID, P_CSP_MESSAGE, P_SOURCE_SYSTEM_ID, P_SYSTEM_USERS, P_HI1_LIID_STR, P_CR_ID, P_LEA_ID, P_FLAG_CLOSER, P_HNODE_ID, P_HI1_ROOT_ID,
  P_ROOT_MONITORING_STATE, P_ROOT_RECEPTION_STATE, P_CO001_PROCESS_ID)
  RETURNING HI1_REQUEST_PK_ID INTO P_HI1_REQUEST_PK_ID;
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
--------------------------------------------------------
--  DDL for PROCEDURE UPDATE_HI1_REQUESTS
--------------------------------------------------------

create or replace PROCEDURE UPDATE_HI1_REQUESTS(
      P_HI1_REQUEST_PK_ID IN NUMBER,
      P_HI1_REQUEST_ID IN NUMBER, P_START_DATE IN VARCHAR2, P_END_DATE IN VARCHAR2, P_USER_NAME IN VARCHAR2 ,P_CREATION_DATE IN VARCHAR2, 
      P_PRIORITY_ID IN NUMBER, P_WARRANT_ID IN NUMBER, P_CSP_ID IN NUMBER, P_INPUT_FIELD_ID IN NUMBER, P_CONTACT_INFO IN VARCHAR2, P_HI_STATE_ID IN NUMBER, P_REJECTION_CAUSE IN VARCHAR2, 
      P_COD_GRUPO IN VARCHAR2, P_DILIG_PREV_ID IN NUMBER, P_EDITING_USER_NAME IN VARCHAR2, P_MODIFICATION_DATE IN VARCHAR2, P_INTERCEPTION_MODE_ID IN NUMBER, P_HI1_FILE_TYPE_ID IN NUMBER, 
      P_NETWORK_ID IN NUMBER, P_FILE_PATH IN VARCHAR2, P_FILE_NAME IN VARCHAR2, P_IS_DELETED IN NUMBER, P_COMMENTS_TO_ADMIN IN VARCHAR2, P_CSP_STATUS_ID IN NUMBER, P_MC_STATUS_ID IN NUMBER, 
      P_WMS_STATUS_ID IN NUMBER, P_REQUEST_ID IN VARCHAR2, P_DELIVERY_AUDIO_TYPE_ID IN NUMBER, P_CSP_MESSAGE IN VARCHAR2, P_SOURCE_SYSTEM_ID IN NUMBER, P_SYSTEM_USERS IN BLOB, P_HI1_LIID_STR IN VARCHAR2, 
      P_CR_ID IN NUMBER, P_LEA_ID IN NUMBER, P_FLAG_CLOSER IN NUMBER, P_HNODE_ID IN NUMBER, P_HI1_ROOT_ID IN NUMBER, P_ROOT_MONITORING_STATE IN NUMBER, P_ROOT_RECEPTION_STATE IN NUMBER, P_CO001_PROCESS_ID IN NUMBER)
IS
BEGIN

  UPDATE HI1_REQUESTS SET HI1_REQUEST_ID = P_HI1_REQUEST_ID, START_DATE =  P_START_DATE, END_DATE = P_END_DATE, USER_NAME = P_USER_NAME, CREATION_DATE = P_CREATION_DATE, 
        PRIORITY_ID = P_PRIORITY_ID, WARRANT_ID = P_WARRANT_ID, CSP_ID = P_CSP_ID, INPUT_FIELD_ID = P_INPUT_FIELD_ID, CONTACT_INFO = P_CONTACT_INFO, HI_STATE_ID = P_HI_STATE_ID, 
        REJECTION_CAUSE = P_REJECTION_CAUSE, COD_GRUPO = P_COD_GRUPO, DILIG_PREV_ID = P_DILIG_PREV_ID, EDITING_USER_NAME = P_EDITING_USER_NAME, MODIFICATION_DATE = P_MODIFICATION_DATE,
        INTERCEPTION_MODE_ID = P_INTERCEPTION_MODE_ID, HI1_FILE_TYPE_ID = P_HI1_FILE_TYPE_ID, NETWORK_ID = P_NETWORK_ID, FILE_PATH = P_FILE_PATH, FILE_NAME = P_FILE_NAME, IS_DELETED = P_IS_DELETED, 
        COMMENTS_TO_ADMIN = P_COMMENTS_TO_ADMIN, CSP_STATUS_ID = P_CSP_STATUS_ID, MC_STATUS_ID = P_MC_STATUS_ID, WMS_STATUS_ID = P_WMS_STATUS_ID, REQUEST_ID = P_REQUEST_ID, 
        DELIVERY_AUDIO_TYPE_ID = P_DELIVERY_AUDIO_TYPE_ID, CSP_MESSAGE = P_CSP_MESSAGE, SOURCE_SYSTEM_ID = P_SOURCE_SYSTEM_ID, SYSTEM_USERS = P_SYSTEM_USERS, LIID = P_HI1_LIID_STR,
        CR_ID = P_CR_ID, LEA_ID = P_LEA_ID, FLAG_CLOSER = P_FLAG_CLOSER, AD_H_NODE_ID = P_HNODE_ID, HI1_ROOT_ID = P_HI1_ROOT_ID , ROOT_MONITORING_STATE = P_ROOT_MONITORING_STATE ,
        ROOT_RECEPTION_STATE = P_ROOT_RECEPTION_STATE , CO001_PROCESS_ID = P_CO001_PROCESS_ID
  where HI1_REQUEST_PK_ID = P_HI1_REQUEST_PK_ID;

  COMMIT;

END;
/