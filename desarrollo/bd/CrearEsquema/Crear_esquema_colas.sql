-- Primero será necesario otorgar permisos al usuario con el que se va a crear las colas de mensajes
--GRANT EXECUTE ON DBMS_AQADM TO DWMS_USER;
GRANT EXECUTE ON DBMS_AQADM TO :user_name;
GRANT aq_administrator_role TO :user_name;
GRANT aq_user_role TO :user_name;



-- PROCESO DE CREACIÓN DE COLAS DE MENSAJES

BEGIN 

-- COLA DE FIRMA
DBMS_AQADM.CREATE_QUEUE_TABLE (
queue_table        => 'qt_sfi_sign',
multiple_consumers => TRUE, 
queue_payload_type => 'SYS.AQ$_JMS_OBJECT_MESSAGE');

DBMS_AQADM.CREATE_QUEUE (
queue_name  => 'qn_sfi_sign',
queue_table => 'qt_sfi_sign');

DBMS_AQADM.START_QUEUE ( 
queue_name => 'qn_sfi_sign');


-- COLA DE ENVÍO
DBMS_AQADM.CREATE_QUEUE_TABLE (
queue_table        => 'qt_sfi_send',
multiple_consumers => TRUE, 
queue_payload_type => 'SYS.AQ$_JMS_OBJECT_MESSAGE');

DBMS_AQADM.CREATE_QUEUE (
queue_name  => 'qn_sfi_send',
queue_table => 'qt_sfi_send');

DBMS_AQADM.START_QUEUE ( 
queue_name => 'qn_sfi_send');


-- COLA DE ERRORES
DBMS_AQADM.CREATE_QUEUE_TABLE (
queue_table        => 'qt_sfi_error',
multiple_consumers => TRUE, 
queue_payload_type => 'SYS.AQ$_JMS_OBJECT_MESSAGE');

DBMS_AQADM.CREATE_QUEUE (
queue_name  => 'qn_sfi_error',
queue_table => 'qt_sfi_error');

DBMS_AQADM.START_QUEUE ( 
queue_name => 'qn_sfi_error');

END;
/