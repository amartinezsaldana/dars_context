/* Creamos los tipos de datos array que necesitamos */
create or replace type number_array as table of number;
/

create or replace type string_array as table of VARCHAR2(255);
/

/* Funcion que comprueba si la pareja accion/rol tienen una entrada en la tabla y actualzian el valor, sino lo insertan */
create or replace FUNCTION "INSERT_OR_UPDATE_ACTION_VALUE" (f_action_name IN VARCHAR2, f_action_value IN NUMBER, f_role_name IN VARCHAR2) 
  RETURN NUMBER 
IS
  action_exists NUMBER;
  BEGIN
    SELECT case when exists (select ACTION_ATTR_NAME FROM ROLE_ACTION_PERMISSIONS WHERE ROLE_NAME = f_role_name AND ACTION_ATTR_NAME = f_action_name) then 1 else 0 end into action_exists from dual;
    
    if action_exists = 1 then
      UPDATE ROLE_ACTION_PERMISSIONS SET VALUE = f_action_value WHERE ROLE_NAME = f_role_name AND ACTION_ATTR_NAME = f_action_name;   
    else
      INSERT INTO ROLE_ACTION_PERMISSIONS (ACTION_ATTR_NAME, VALUE, ROLE_NAME) VALUES (f_action_name, f_action_value, f_role_name);
    end if;
    
    RETURN action_exists;    
    
  END;
/

/* Procedimiento que actualiza si las acciones se pueden realizar para el rol recibido */
create or replace PROCEDURE "UPDATE_ROLE_ACTION_PERMISSIONS" (action_list string_array, value_list number_array, p_role_name IN VARCHAR2) AS PRAGMA AUTONOMOUS_TRANSACTION;
  val NUMBER;
BEGIN
	FOR i IN 1..action_list.count LOOP    
    	val:=INSERT_OR_UPDATE_ACTION_VALUE(action_list(i), value_list(i), p_role_name);
	END LOOP;	
	
	COMMIT;
	
	/* Hacemos rollback en caso de error */
	EXCEPTION 
		WHEN OTHERS THEN
			ROLLBACK;
END;
/