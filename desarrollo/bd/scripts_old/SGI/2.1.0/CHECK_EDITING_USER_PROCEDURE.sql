-- Hay que dar permisos al usuario que cree la base de datos con el usuario sys para ejecutar funciones de DBMS_LOCK package
-- GRANT EXECUTE ON DBMS_LOCK TO USER_X;

create or replace PROCEDURE "CHECK_INC_EDITING_USER" (INC_PK_ID IN NUMBER, EDITING_USER_CODE IN VARCHAR2, CHECKED_EDIT_USER_NAME OUT VARCHAR2)
IS
lock_id             number := 123;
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
queryString := 'SELECT EDITING_USER_CODE FROM INCIDENCES WHERE INC_PK_ID = ' || INC_PK_ID;
--DBMS_OUTPUT.PUT_LINE(queryString);
EXECUTE immediate queryString INTO CHECKED_EDIT_USER_NAME;
  --Debug de la query generada
  --DBMS_OUTPUT.PUT_LINE(queryString);
  --DBMS_OUTPUT.PUT_LINE(CHECKED_EDIT_USER_NAME);
/*Comprobamos si el nombre del usuario recuperado se corresponde con el que intenta editar la incidencia.
en caso afirmativo devolveremos un editing user vacio, perimitiendo la edicion de la misma.*/
IF(CHECKED_EDIT_USER_NAME = EDITING_USER_CODE) THEN
  CHECKED_EDIT_USER_NAME :='';
END IF;
/*Si no tenemos editing user para el item seleccionado, será asignado al usuario que realizó la acción*/
IF (CHECKED_EDIT_USER_NAME IS NULL OR CHECKED_EDIT_USER_NAME ='' )THEN

  queryString := 'UPDATE INCIDENCES SET EDITING_USER_CODE = ''' || EDITING_USER_CODE ||''' WHERE INCIDENCES.INC_PK_ID = ' ||INC_PK_ID;
  --Debug de la query generada
 -- DBMS_OUTPUT.PUT_LINE(queryString);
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

/