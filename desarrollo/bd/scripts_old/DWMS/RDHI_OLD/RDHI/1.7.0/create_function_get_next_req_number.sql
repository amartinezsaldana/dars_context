CREATE OR REPLACE FUNCTION GET_NEXT_REQ_NUMBER(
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