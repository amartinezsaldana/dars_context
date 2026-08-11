create or replace
PROCEDURE "GET_LATEST_PENDING_LE"( P_LE_PK_ID OUT NUMBER)
IS
lock_id             number := 1001;
l_Lock_Status       number;
l_Lock_Release       number;

b_release_on_commit boolean := true;
PRAGMA AUTONOMOUS_TRANSACTION;
last_legal_evidence NUMBER;

BEGIN
l_Lock_Status:= dbms_lock.request
     (id               =>lock_id
      ,lockmode         =>dbms_lock.x_mode
      ,release_on_commit=> TRUE);
      
SELECT LE_PK_ID INTO last_legal_evidence FROM( select * from dwms_legal_evidences WHERE LE_STATE_ID = '1' order by dwms_legal_evidences.le_date ) WHERE ROWNUM = 1;
 
/*Si el select devuelve algun registro*/
IF  last_legal_evidence IS NOT NULL THEN
     UPDATE dwms_legal_evidences SET LE_STATE_ID = '2' WHERE LE_PK_ID = last_legal_evidence
     RETURNING last_legal_evidence INTO P_LE_PK_ID;
     COMMIT;
END IF;
  
EXCEPTION 
WHEN NO_DATA_FOUND THEN
  /*Liberamos el lock , ignoraremos el valor de la variable ya que es el mismo identificador del lock que pasamos como parametro para que lo libere*/
  NULL;
  COMMIT;
WHEN OTHERS THEN
  IF dbms_lock.release(id => lock_id) > 0
    THEN
      raise_application_error(-20000, 'Cannot release lock');
  END IF;
  ROLLBACK;

END;