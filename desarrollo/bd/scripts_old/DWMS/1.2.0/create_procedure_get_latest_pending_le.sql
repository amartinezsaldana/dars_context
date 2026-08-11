create or replace PROCEDURE "GET_LATEST_PENDING_LE"( P_LE_PK_ID OUT NUMBER)
AS
PRAGMA AUTONOMOUS_TRANSACTION;
last_legal_evidence NUMBER;

BEGIN
 SELECT LE_PK_ID INTO last_legal_evidence FROM( select * from dwms_legal_evidences WHERE LE_STATE_ID = '1' order by dwms_legal_evidences.le_date ) WHERE ROWNUM = 1;
 
/*Si el select devuelve algun registro*/
  IF  last_legal_evidence IS NOT NULL THEN
        UPDATE dwms_legal_evidences SET LE_STATE_ID = '2' WHERE LE_PK_ID = last_legal_evidence
        RETURNING last_legal_evidence INTO P_LE_PK_ID;
        COMMIT;
  END IF;
  
EXCEPTION 
WHEN NO_DATA_FOUND THEN
  NULL;
WHEN OTHERS THEN
  ROLLBACK;

END;