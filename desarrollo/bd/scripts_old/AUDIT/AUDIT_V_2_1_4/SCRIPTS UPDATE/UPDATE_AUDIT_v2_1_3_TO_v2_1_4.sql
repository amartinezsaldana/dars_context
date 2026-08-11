 ALTER TABLE "AUDIT_USERS_MANAGEMENT" ADD PRIMARY KEY ("AU_USER_MANAGEMENT_ID")
  USING INDEX  ENABLE;

/*Actualizamos la version de la BBDD*/
UPDATE db_version SET db_version = '2.1.4', date_version = (SELECT TO_CHAR(SYSDATE,'DD/MM/YYYY') FROM dual);