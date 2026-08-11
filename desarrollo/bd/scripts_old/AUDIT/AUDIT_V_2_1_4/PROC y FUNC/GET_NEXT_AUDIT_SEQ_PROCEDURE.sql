create or replace PROCEDURE "GET_NEXT_AUDIT_SEQ" (AUDIT_TABLE IN VARCHAR2,  NEXT_AUDIT_ID OUT VARCHAR2)
IS
lock_id             number := 1000;
l_Lock_Status       number;
b_release_on_commit boolean := true;
PRAGMA AUTONOMOUS_TRANSACTION;
BEGIN

l_Lock_Status:= dbms_lock.request
     (id               =>lock_id
      ,lockmode         =>dbms_lock.x_mode
      ,release_on_commit=> TRUE);
      
/*Obtenemos el siguiente valor de la secuencia.*/
--Ejecutamos la secuencia.
EXECUTE immediate 'SELECT '|| AUDIT_TABLE ||'_SEQ.NEXTVAL from dual' INTO NEXT_AUDIT_ID;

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