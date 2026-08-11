create or replace PROCEDURE INSERT_DATA_HEADER(P_COUNTRY_ID IN NUMBER, P_CSP_ID IN NUMBER, P_CREATION_TIMESTAMP IN VARCHAR2, P_WARRANT_ID IN NUMBER ,P_REQUEST_NUMBER_STR IN VARCHAR2, P_DATA_HEADER_ID OUT INT )
AS
PRAGMA AUTONOMOUS_TRANSACTION;
last_req_number VARCHAR2(200);
new_request_num VARCHAR2(200);
  
BEGIN
--Comprobamos si existe algun registro con el requestNumber pasado como parámetro
--Seleccionamos el primer registro seleccionado, que será el que tenga el idNum del reqNumber más elevado y a partir del que tendremos que incrementar.
SELECT REQUEST_NUMBER INTO last_req_number FROM(SELECT REQUEST_NUMBER FROM DATA_HEADERS WHERE REQUEST_NUMBER LIKE P_REQUEST_NUMBER_STR ORDER BY REQUEST_NUMBER DESC) WHERE ROWNUM = 1;

/*Si el select devuelve algun registro*/
IF  last_req_number IS NOT NULL THEN
  
  select GET_NEXT_REQ_NUMBER(last_req_number) INTO new_request_num from Dual;
  
  INSERT INTO DATA_HEADERS (COUNTRY_ID, REQUEST_NUMBER, CSP_ID, TIMESTAMP, WARRANT_ID) 
  VALUES ( P_COUNTRY_ID, new_request_num, P_CSP_ID, P_CREATION_TIMESTAMP, P_WARRANT_ID)
  RETURNING DATA_HEADER_ID INTO P_DATA_HEADER_ID;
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
  ROLLBACK;
  
END;
