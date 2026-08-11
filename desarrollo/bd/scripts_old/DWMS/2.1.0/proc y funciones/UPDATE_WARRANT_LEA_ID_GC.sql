create or replace FUNCTION UPDATE_WARRANT_LEA_ID_GC
   RETURN NUMBER
IS
BEGIN
   DECLARE
      LEAID   NUMBER DEFAULT NULL;
      start_time       DATE DEFAULT NULL;
      end_time         DATE DEFAULT NULL;
      time_diff        NUMBER DEFAULT NULL;
   BEGIN
        SELECT CAST (SYSTIMESTAMP AS DATE) INTO start_time FROM DUAL;

        FOR rec IN (SELECT * FROM WARRANTS)
        LOOP
          /*Cogeremos el LEA_ID del LEA de Conservacion de Datos*/
          SELECT LEA_ID INTO LEAID FROM LEAS WHERE LEAS.LEA_ALIAS = substr(rec.WARRANT_ID_XML,0,5) AND LEAS.MODULE_ID = 3;
          UPDATE WARRANTS SET WARRANTS.LEA_ID = LEAID WHERE WARRANT_ID_XML = rec.WARRANT_ID_XML;
       
        END LOOP;

      SELECT CAST (SYSTIMESTAMP AS DATE) INTO end_time FROM DUAL;

      time_diff := start_time - end_time;

      RETURN time_diff;
   END;
END UPDATE_WARRANT_LEA_ID_GC;