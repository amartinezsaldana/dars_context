create or replace PROCEDURE "UPDATE_USER_GROUP_LIST" (p_user_name IN VARCHAR2, p_group_list IN BLOB) AS PRAGMA AUTONOMOUS_TRANSACTION;
  user_exists NUMBER;
BEGIN
	SELECT case when exists (select CACHE_USER_GROUPS_ID FROM CACHE_USER_GROUPS WHERE CACHE_USER_NAME = p_user_name) then 1 else 0 end into user_exists from dual;
	
	if user_exists = 1 then
      UPDATE CACHE_USER_GROUPS SET CACHE_USER_GROUPS = p_group_list WHERE CACHE_USER_NAME = p_user_name;   
    else
      INSERT INTO CACHE_USER_GROUPS (CACHE_USER_NAME, CACHE_USER_GROUPS) VALUES (p_user_name, p_group_list);
    end if;
    
    COMMIT;
	
	EXCEPTION 
		WHEN OTHERS THEN
			ROLLBACK;
END;
/