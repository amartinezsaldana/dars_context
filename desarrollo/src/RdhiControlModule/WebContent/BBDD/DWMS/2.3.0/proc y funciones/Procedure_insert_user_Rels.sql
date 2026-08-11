create or replace PROCEDURE "INSERT_AD_USER_HIERARCHY_RELS" (P_ARRAYGROUPS IN t_groups_array, P_USERPKID IN NUMBER)
AS
--Variables para el lock
lock_id             number := 3690;
l_Lock_Status       number;
b_release_on_commit boolean := true;

groupTxt varchar2(500 CHAR);
queryCreateTmpTable varchar2(500 char);
queryInsertGroupsTmpTable varchar2(500 char);

PRAGMA AUTONOMOUS_TRANSACTION;
BEGIN
l_Lock_Status:= dbms_lock.request
     (id               =>lock_id
      ,lockmode         =>dbms_lock.x_mode
      ,release_on_commit=> TRUE);


/**CREACION DE LA TABLA TEMPORAL*/
queryCreateTmpTable := 'CREATE GLOBAL TEMPORARY TABLE TEMP_T_AD_USER_NODES (tmp_pk_id number primary key, ou_node_str varchar2(500 char))';
EXECUTE IMMEDIATE queryCreateTmpTable;
/*******^PASO 1*******/
/*ITERAMOS A TRAVES DE LA LISTA DE GRUPOS DEL USUARIO RECIBIDA COMO PARAMETRO DEL PROCEDIMIENTO, PARA INSERTARLO EN LA TABLA
TEMPORAL -> TEMP_T_AD_USER_NODES*/
FOR i_value in 1..P_ARRAYGROUPS.count LOOP
    groupTxt := to_char( P_ARRAYGROUPS(i_value) );
    dbms_output.put_line(groupTxt);
    queryInsertGroupsTmpTable := 'INSERT INTO TEMP_T_AD_USER_NODES (tmp_pk_id,ou_node_str) VALUES(:id , :value)'; 
    EXECUTE IMMEDIATE queryInsertGroupsTmpTable USING i_value, groupTxt;
END LOOP;

-----------------------
/*Insertamos los códigos de grupo no existentes. Utilizando la tabla temporal para hacer la comprobación correspondiente.*/
/***********************/
EXECUTE IMMEDIATE 'INSERT INTO AD_HIERARCHY_NODES(AD_H_NODE_STR, COD_H_NODE_STR)
SELECT TEMP_T_AD_USER_NODES.ou_node_str, REGEXP_SUBSTR(ou_node_str,''OU=(.*?),'',1,1, ''i'', 1) AS COD_H_NODE_STR
FROM TEMP_T_AD_USER_NODES
WHERE TEMP_T_AD_USER_NODES.ou_node_str NOT IN(SELECT AD_H_NODE_STR FROM AD_HIERARCHY_NODES)';
/***********************/

/*******^PASO 2*******/
EXECUTE IMMEDIATE 'DELETE FROM AD_USER_HIERARCHY_RELS 
 WHERE USER_ID = :user_id AND H_NODE_ID NOT IN (
 SELECT AD_H_NODE_PK_ID FROM AD_HIERARCHY_NODES JOIN TEMP_T_AD_USER_NODES 
 ON AD_HIERARCHY_NODES.AD_H_NODE_STR =  TEMP_T_AD_USER_NODES.ou_node_str)' USING P_USERPKID;

/*******^PASO 3*******/
EXECUTE IMMEDIATE 'INSERT INTO AD_USER_HIERARCHY_RELS (USER_ID, H_NODE_ID ) 
SELECT :insert_user_id , AD_H_NODE_PK_ID  FROM AD_HIERARCHY_NODES 
WHERE AD_H_NODE_STR IN(
SELECT ou_node_str FROM TEMP_T_AD_USER_NODES WHERE ou_node_str NOT IN 
(
SELECT AD_H_NODE_STR FROM AD_HIERARCHY_NODES JOIN AD_USER_HIERARCHY_RELS 
ON  AD_HIERARCHY_NODES.AD_H_NODE_PK_ID =  AD_USER_HIERARCHY_RELS.H_NODE_ID 
AND AD_USER_HIERARCHY_RELS.USER_ID = :check_user_id)  
)' USING P_USERPKID, P_USERPKID;


COMMIT;
/*Como ultimo paso eliminaremos la tabla temporal*/
EXECUTE IMMEDIATE 'DROP TABLE TEMP_T_AD_USER_NODES';


EXCEPTION 
--Control de las excepciones.
 WHEN OTHERS THEN 
 EXECUTE IMMEDIATE 'DROP TABLE TEMP_T_AD_USER_NODES';
 /*Liberamos el lock si nos devuelve un 0 ( Success)*/
  --dbms_output.put_line('Se ha producido un error');
   -- DBMS_OUTPUT.PUT_LINE('Se ha producido un error '||sqlerrm);
  /*IF dbms_lock.release(id => lock_id) > 0
    THEN
      raise_application_error(-20000, 'Cannot release lock');
  END IF;*/
  RAISE;
  ROLLBACK;

END;