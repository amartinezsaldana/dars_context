--------------------------------------------------------
--  File created - jueves-febrero-18-2016   
--------------------------------------------------------
--------------------------------------------------------
--  DDL for Function GET_NEXT_REQ_NUMBER
--------------------------------------------------------

create or replace FUNCTION "GET_NEXT_REQ_NUMBER" (
    P_REQUEST_NUMBER_STR IN VARCHAR2 )
  RETURN VARCHAR2
IS
  /*Tipo cursor que usaremos como variable auxiliar para almacenar cada una de las partes que
  componen la cadena del requestNumber*/
  cursorAux SYS_REFCURSOR ;
  new_req_number VARCHAR2(250);
  new_id_num NUMBER;
  id_num_str VARCHAR2(6);
  
  /*Definimos un array asociativo 'parte' con valores de tipo varchar y un index numerico, para almacenar
  cada uno de los String que componen el REQ_NUMBAER*/
TYPE req_number_parte
IS
  TABLE OF VARCHAR2(250) INDEX BY PLS_INTEGER;
  tabla_aux req_number_parte;
  --i PLS_INTEGER;
  
BEGIN
  /*Con esta sentencia almacenamos en un cursor que procesaremos posteriormente cada una de las cadenas que componen el REQUEST_NUMBER pasado a la función.*/
  OPEN cursorAux FOR
  
  SELECT REGEXP_SUBSTR ((SELECT P_REQUEST_NUMBER_STR FROM DUAL), '[^_]+', 1, LEVEL) FROM DUAL
    connect by level <= LENGTH(regexp_replace((SELECT P_REQUEST_NUMBER_STR FROM DUAL),'[^_]*'))+1;--
    
  /**/
  FETCH cursorAux BULK collect INTO tabla_aux;
  
CLOSE cursorAux;

----------------------------------
/*En PL/SQL a la hora de recorrer un array asociativo el valor de inicio es 1 en lugar de 0*/
/*Si el request_number pasado como parametro es */
IF tabla_aux(4) = ('%%') THEN
  /*Formamos el nuevo request number reemplazando la cadena de busqueda auxilar por el idNum '000001'.*/
  new_req_number := replace (P_REQUEST_NUMBER_STR, '%%', '000001');
--------------------------------
ELSE 
  /*Incrementamos el valor del idNum*/
  new_id_num := tabla_aux(4)+1;
  /*rellenamos con 0 a la izquierda hasta tener 6 digitos*/
  id_num_str:= LPAD(new_id_num, 6, 0);
  new_req_number := tabla_aux(1)||'_'||tabla_aux(2)||'_'||tabla_aux(3)||'_'|| id_num_str ||'_'|| tabla_aux(5);
END IF;

RETURN new_req_number;
END;

/

--------------------------------------------------------
--  DDL for Procedure INSERT_DATA_HEADER
--------------------------------------------------------
set define off;

create or replace PROCEDURE "INSERT_DATA_HEADER" (P_COUNTRY_ID IN NUMBER, P_CSP_ID IN NUMBER, P_CREATION_TIMESTAMP IN VARCHAR2, P_WARRANT_ID IN NUMBER ,P_REQUEST_NUMBER_STR IN VARCHAR2, P_DATA_HEADER_ID OUT INT )
IS
lock_id             number := 1000;
l_Lock_Status       number;
b_release_on_commit boolean := true;
last_req_number VARCHAR2(200);
new_request_num VARCHAR2(200);
PRAGMA AUTONOMOUS_TRANSACTION;  
BEGIN
l_Lock_Status:= dbms_lock.request
     (id               =>lock_id
      ,lockmode         =>dbms_lock.x_mode
      ,release_on_commit=> TRUE);
      
--Comprobamos si existe algun registro con el requestNumber pasado como parámetro
--Seleccionamos el primer registro seleccionado, que será el que tenga el idNum del reqNumber más elevado y a partir del que tendremos que incrementar.
SELECT DISTINCT REQUEST_NUMBER INTO last_req_number FROM(SELECT REQUEST_NUMBER FROM DATA_HEADERS WHERE REQUEST_NUMBER LIKE P_REQUEST_NUMBER_STR ORDER BY REQUEST_NUMBER DESC) WHERE ROWNUM = 1;

/*Si el select devuelve algun registro*/
IF  last_req_number IS NOT NULL THEN
  
  select GET_NEXT_REQ_NUMBER(last_req_number) INTO new_request_num from Dual;
  
  INSERT INTO DATA_HEADERS (COUNTRY_ID, REQUEST_NUMBER, CSP_ID, TIMESTAMP, WARRANT_ID) 
  VALUES ( P_COUNTRY_ID, new_request_num, P_CSP_ID, P_CREATION_TIMESTAMP, P_WARRANT_ID)
  RETURNING DATA_HEADER_ID INTO P_DATA_HEADER_ID;
  /*Liberamos el lock si nos devuelve un 0 ( Success)*/
 
  COMMIT;
  
END IF;

EXCEPTION 
WHEN NO_DATA_FOUND THEN
  /*Si el select no hemos encontrado ningun registro, pasaremos la cadena del like para montar el req_number nuevo.*/
  select GET_NEXT_REQ_NUMBER(P_REQUEST_NUMBER_STR) INTO new_request_num from Dual;
  
  INSERT INTO DATA_HEADERS (COUNTRY_ID, REQUEST_NUMBER, CSP_ID, TIMESTAMP, WARRANT_ID) 
  VALUES (P_COUNTRY_ID, new_request_num, P_CSP_ID, P_CREATION_TIMESTAMP, P_WARRANT_ID)
  RETURNING DATA_HEADER_ID INTO P_DATA_HEADER_ID;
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
--  DDL for Procedure UPDATE_DATA_HEADER
--------------------------------------------------------
set define off;

create or replace PROCEDURE "UPDATE_DATA_HEADER" (P_COUNTRY_ID IN NUMBER, P_CSP_ID IN NUMBER, P_CREATION_TIMESTAMP IN VARCHAR2, P_WARRANT_ID IN NUMBER ,P_REQUEST_NUMBER_STR IN VARCHAR2, P_DATA_HEADER IN NUMBER, P_UPDATED_R_NUMBER OUT VARCHAR2)
AS
PRAGMA AUTONOMOUS_TRANSACTION;
last_req_number VARCHAR2(200);
new_request_num VARCHAR2(200);

BEGIN

--Comprobamos si existe algun registro con el requestNumber pasado como parámetro
--Seleccionamos el primer registro seleccionado, que será el que tenga el idNum del reqNumber más elevado y a partir del que tendremos que incrementar.
SELECT DISTINCT REQUEST_NUMBER INTO last_req_number FROM(SELECT REQUEST_NUMBER FROM DATA_HEADERS WHERE REQUEST_NUMBER LIKE P_REQUEST_NUMBER_STR ORDER BY REQUEST_NUMBER DESC) WHERE ROWNUM = 1;

/*Si el registro recuperado es igual al pasado por parametro, no será necesario .*/
IF last_req_number = P_REQUEST_NUMBER_STR THEN
  
  UPDATE DATA_HEADERS SET WARRANT_ID = P_WARRANT_ID, CSP_ID = P_CSP_ID  WHERE DATA_HEADER_ID = P_DATA_HEADER
  RETURNING REQUEST_NUMBER INTO P_UPDATED_R_NUMBER;
  COMMIT;
  
/*Si el select devuelve algun registro*/
ELSIF  last_req_number IS NOT NULL THEN
  
  select GET_NEXT_REQ_NUMBER(last_req_number) INTO new_request_num from Dual;
  
  UPDATE DATA_HEADERS SET REQUEST_NUMBER = new_request_num, WARRANT_ID = P_WARRANT_ID, CSP_ID = P_CSP_ID WHERE DATA_HEADER_ID = P_DATA_HEADER
  RETURNING REQUEST_NUMBER INTO P_UPDATED_R_NUMBER;
  COMMIT;
  
END IF;

EXCEPTION 
WHEN NO_DATA_FOUND THEN
  /*Si el select no hemos encontrado ningun registro, pasaremos la cadena del like para montar el req_number nuevo.*/
  select GET_NEXT_REQ_NUMBER(P_REQUEST_NUMBER_STR) INTO new_request_num from Dual;
  
  UPDATE DATA_HEADERS SET REQUEST_NUMBER = new_request_num, WARRANT_ID = P_WARRANT_ID, CSP_ID = P_CSP_ID  WHERE DATA_HEADER_ID = P_DATA_HEADER
  RETURNING REQUEST_NUMBER INTO P_UPDATED_R_NUMBER;
  
  COMMIT; 
  
WHEN OTHERS THEN
  ROLLBACK;
  
END;

/

