create or replace PROCEDURE "INSERT_RSP_WARRANT" (P_WARRANT_ID_XML IN VARCHAR2,P_CREATION_DATE IN VARCHAR2, P_WARRANT_ATTACH_ID IN NUMBER ,P_PROCEDURE_TYPE_ID IN NUMBER,P_PROCEDURE_NUMBER IN VARCHAR2, P_WARRANT_ID OUT INT )
IS
lock_id             number := 7890;
l_Lock_Status       number;
b_release_on_commit boolean := true;
/*last_warrant_id_xml VARCHAR2(200);
new_warrant_id_xml VARCHAR2(200);*/
PRAGMA AUTONOMOUS_TRANSACTION;  
BEGIN
l_Lock_Status:= dbms_lock.request
     (id               =>lock_id
      ,lockmode         =>dbms_lock.x_mode
      ,release_on_commit=> TRUE);
  
  INSERT INTO WARRANTS (WARRANT_ID_XML, WARRANT_CREATION_DATE, WARRANT_ATTACHMENT_ID, PROCEDURE_TYPE_ID, PROCEDURE_NUMBER) 
  VALUES (P_WARRANT_ID_XML, P_CREATION_DATE, P_WARRANT_ATTACH_ID, P_PROCEDURE_TYPE_ID, P_PROCEDURE_NUMBER)
  RETURNING WARRANT_PK_ID INTO P_WARRANT_ID; 
  COMMIT;

EXCEPTION 
WHEN OTHERS THEN
  /*Liberamos el lock si nos devuelve un 0 ( Success)*/
  ROLLBACK;
  IF dbms_lock.release(id => lock_id) > 0
    THEN
      raise_application_error(-20000, 'Cannot release lock');
  END IF; 
END;