create or replace PROCEDURE "GET_EDITING_USER_FROM_ITEM" (QUERY_TABLE IN VARCHAR2, EDIT_USER_COLUMN IN VARCHAR2 , WHERE_COLUMN IN VARCHAR2, ITEM_IDENTIFIER IN VARCHAR2, ITEM_NEW_EDIT_USER IN VARCHAR2, RETURN_EDIT_USER_NAME OUT VARCHAR2)
IS
lock_id             number := 1000;
l_Lock_Status       number;
b_release_on_commit boolean := true;
--
queryString VARCHAR2(500);
--
PRAGMA AUTONOMOUS_TRANSACTION;
BEGIN

l_Lock_Status:= dbms_lock.request
     (id               =>lock_id
      ,lockmode         =>dbms_lock.x_mode
      ,release_on_commit=> TRUE);
      
/*Obtenemos el editing user name de la tabla correspondiente*/
queryString := 'SELECT ' || EDIT_USER_COLUMN ||' FROM '|| QUERY_TABLE || ' WHERE ' || WHERE_COLUMN ||' = ''' || ITEM_IDENTIFIER || '''';
EXECUTE immediate queryString INTO RETURN_EDIT_USER_NAME;
  --Debug de la query generada
  --DBMS_OUTPUT.PUT_LINE(queryString);
  --DBMS_OUTPUT.PUT_LINE(RETURN_EDIT_USER_NAME);
IF(RETURN_EDIT_USER_NAME = ITEM_NEW_EDIT_USER) THEN
  RETURN_EDIT_USER_NAME :='';
END IF;
/*Si no tenemos editing user para el item seleccionado, será asignado al usuario que realizó la acción*/
IF (RETURN_EDIT_USER_NAME IS NULL OR RETURN_EDIT_USER_NAME ='' )THEN
 
  queryString := 'UPDATE ' || QUERY_TABLE ||' SET '|| EDIT_USER_COLUMN || ' = ''' || ITEM_NEW_EDIT_USER ||''' WHERE ' || WHERE_COLUMN ||' = ''' || ITEM_IDENTIFIER || '''';
  --Debug de la query generada
  --DBMS_OUTPUT.PUT_LINE(queryString);
  EXECUTE immediate queryString;
END IF;

COMMIT;

EXCEPTION
WHEN NO_DATA_FOUND THEN 
 /*Liberamos el lock si nos devuelve un 0 ( Success)*/
 IF dbms_lock.release(id => lock_id) > 0
    THEN
      raise_application_error(-20000, 'Cannot release lock');
  END IF;  
  ROLLBACK;
  
  WHEN OTHERS THEN 
 /*Liberamos el lock si nos devuelve un 0 ( Success)*/
  IF dbms_lock.release(id => lock_id) > 0
    THEN
      raise_application_error(-20000, 'Cannot release lock');
  END IF;  
  ROLLBACK;
  
END;