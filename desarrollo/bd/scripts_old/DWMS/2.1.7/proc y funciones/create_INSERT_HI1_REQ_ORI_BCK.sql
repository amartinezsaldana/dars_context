create or replace PROCEDURE "INSERT_HI1_REQ_ORI_BCK" (P_HI1_REQUEST_ID IN NUMBER)
IS 
  lock_id number := 1003;
  l_Lock_Status       number;
  deadlock_detected EXCEPTION;
  nInsert number;
BEGIN
l_Lock_Status:= dbms_lock.request
     (id               =>lock_id
      ,lockmode         =>dbms_lock.x_mode
      ,release_on_commit=> TRUE);
    
   delete from HI1_REQUESTS_ORIGINAL_BCK where HI1_REQUEST_PK_ID=P_HI1_REQUEST_ID;
   Insert into HI1_REQUESTS_ORIGINAL_BCK select * from HI1_REQUESTS where HI1_REQUEST_PK_ID=P_HI1_REQUEST_ID;
   update HI1_REQUESTS_ORIGINAL_BCK set EDITING_USER_NAME='', HI_STATE_ID=(select HI_STATE_ID from HI_STATES_BCK where PK_ID=P_HI1_REQUEST_ID and MODULE_ID=4) where HI1_REQUEST_PK_ID=P_HI1_REQUEST_ID;
   select count(HI1_REQUEST_PK_ID) into nInsert from HI1_REQUESTS_ORIGINAL_BCK where HI1_REQUEST_PK_ID=P_HI1_REQUEST_ID;

  IF nInsert < 1 THEN
    raise NO_DATA_FOUND;
  END IF;
  
  COMMIT;
  
EXCEPTION 
WHEN NO_DATA_FOUND THEN
    raise_application_error(-20001, 'No data found');
			ROLLBACK;
      
WHEN OTHERS THEN
  /*Liberamos el lock si nos devuelve un 0 ( Success)*/
  IF dbms_lock.release(id => lock_id) > 0
    THEN
      raise_application_error(-20000, 'Cannot release lock');
  END IF;
  ROLLBACK; 
END;