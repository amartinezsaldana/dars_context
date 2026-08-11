create or replace PROCEDURE "RETURN_HI1_PK_ID_TO_SEND" (p1 IN NUMBER, P_HI1_REQUEST_PK_ID OUT INT)
IS 
lock_id             number := 9999;
l_Lock_Status       number;
PRAGMA AUTONOMOUS_TRANSACTION;
BEGIN
      
      l_Lock_Status:= dbms_lock.request
     (id               =>lock_id
      ,lockmode         =>dbms_lock.x_mode
      ,release_on_commit=> TRUE);
      
SELECT HI1_REQUEST_PK_ID INTO P_HI1_REQUEST_PK_ID FROM HI1_REQUESTS WHERE CO001_PROCESS_ID = 4 order by CREATION_DATE asc fetch FIRST ROW ONLY;

--SELECT HI1_REQUEST_PK_ID INTO P_HI1_REQUEST_PK_ID FROM HI1_REQUESTS WHERE HI1_REQUEST_PK_ID = P_HI1_REQUEST_PK_ID for update;

UPDATE HI1_REQUESTS SET CO001_PROCESS_ID = 1 WHERE HI1_REQUEST_PK_ID = P_HI1_REQUEST_PK_ID;


COMMIT;
EXCEPTION
  WHEN NO_DATA_FOUND THEN
    P_HI1_REQUEST_PK_ID := 0;
    rollback;
  WHEN OTHERS THEN 
    P_HI1_REQUEST_PK_ID := 0;
    rollback;
END;
/
/************************/
create or replace PROCEDURE "RETURN_HIA_PK_ID_TO_SEND" (P_WARRANT_PK_ID IN NUMBER, P_SENT_REQUEST_PK_ID OUT INT)
IS 
lock_id             number := 1001;
l_Lock_Status       number;
PRAGMA AUTONOMOUS_TRANSACTION;
BEGIN
      
      l_Lock_Status:= dbms_lock.request
     (id               =>lock_id
      ,lockmode         =>dbms_lock.x_mode
      ,release_on_commit=> TRUE);
      
SELECT SENT_REQUEST_PK_ID INTO P_SENT_REQUEST_PK_ID FROM SENT_REQUESTS JOIN data_headers ON sent_requests.request_number = data_headers.request_number
WHERE CO001_PROCESS_ID = 4 AND data_headers.WARRANT_ID = P_WARRANT_PK_ID order by CREATION_DATE asc fetch FIRST ROW ONLY;

UPDATE SENT_REQUESTS SET CO001_PROCESS_ID = 1 WHERE SENT_REQUEST_PK_ID = P_SENT_REQUEST_PK_ID;


COMMIT;
EXCEPTION
  WHEN NO_DATA_FOUND THEN
    P_SENT_REQUEST_PK_ID := 0;
    rollback;
  WHEN OTHERS THEN 
    P_SENT_REQUEST_PK_ID := 0;
    rollback;
END;
/
/****************************/
create or replace PROCEDURE "RETURN_HIA_PK_ID_TO_SIGNATURE" (p1 IN NUMBER, P_SENT_REQUEST_PK_ID OUT INT)
IS 
lock_id             number := 1001;
l_Lock_Status       number;
PRAGMA AUTONOMOUS_TRANSACTION;
BEGIN
      
      l_Lock_Status:= dbms_lock.request
     (id               =>lock_id
      ,lockmode         =>dbms_lock.x_mode
      ,release_on_commit=> TRUE);
      
SELECT SENT_REQUEST_PK_ID INTO P_SENT_REQUEST_PK_ID FROM SENT_REQUESTS WHERE CO001_PROCESS_ID = 2 order by CREATION_DATE asc fetch FIRST ROW ONLY;

UPDATE SENT_REQUESTS SET CO001_PROCESS_ID = 1 WHERE SENT_REQUEST_PK_ID = P_SENT_REQUEST_PK_ID;


COMMIT;
EXCEPTION
  WHEN NO_DATA_FOUND THEN
    P_SENT_REQUEST_PK_ID := 0;
    rollback;
  WHEN OTHERS THEN 
    P_SENT_REQUEST_PK_ID := 0;
    rollback;
END;