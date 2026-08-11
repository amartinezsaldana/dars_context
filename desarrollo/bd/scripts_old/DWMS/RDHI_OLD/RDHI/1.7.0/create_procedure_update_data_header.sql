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