-- Hay que dar permisos al usuario que cree la base de datos con el usuario sys para ejecutar funciones de DBMS_LOCK package
-- GRANT EXECUTE ON DBMS_LOCK TO USER_A;

declare
    lock_handle number;
begin
	-- Asigna un unico lock ID a sent_requests_lock 
    sys.dbms_lock.allocate_unique('sent_requests_lock', lock_handle, 31536000);
	
    execute immediate 'CREATE OR REPLACE PACKAGE RDHI_DESA.SENT_REQUESTS_PKG AS procedure reset_sent_requests_seq; END;'; 
    execute immediate 'CREATE OR REPLACE PACKAGE BODY RDHI_DESA.SENT_REQUESTS_PKG AS sent_requests_lock_handle number := ' || lock_handle || ';
    
	procedure reset_sent_requests_seq is
		lock_status integer;		
		ln_curr_val integer;
		ln_reset_increment integer;
		ln_reset_val integer;
	begin
		-- Bloquear la ejecucion para los demas
		lock_status := sys.dbms_lock.request(lockhandle => sent_requests_lock_handle, lockmode => dbms_lock.x_mode);

		-- determine the increment value required to reset the sequence
		-- from the next fetched value to 0
		select -1 - RDHI_DESA.SENT_REQUESTS_SEQ.nextval into ln_reset_increment from dual;
		
		-- fetch the next value (to make it the current value)
		select RDHI_DESA.SENT_REQUESTS_SEQ.nextval into ln_curr_val from dual;
		
		-- change the increment value of the sequence to
		execute immediate ''alter sequence RDHI_DESA.SENT_REQUESTS_SEQ increment by ''|| ln_reset_increment ||'' minvalue 1'';
		
		-- advance the sequence to set it to 0
		select RDHI_DESA.SENT_REQUESTS_SEQ.nextval into ln_reset_val from dual;
		
		-- set increment back to the default value
		execute immediate ''alter sequence RDHI_DESA.SENT_REQUESTS_SEQ increment by 1'' ;

		-- Liberamos el bloqueo
		lock_status := sys.dbms_lock.release(lockhandle => sent_requests_lock_handle);
	end;
  
END;';
    
    dbms_scheduler.create_job( job_name=> 'reset_sent_requests_seq',
		job_type=>'PLSQL_BLOCK',
		job_action=> 'begin SENT_REQUESTS_PKG.reset_sent_requests_seq; end;',
		start_date=> systimestamp,
		repeat_interval=>'FREQ=YEARLY; BYYEARDAY=1; BYHOUR=0; BYMINUTE=0; BYSECOND=0;',
		enabled=>true
	);
    commit;
end;
/