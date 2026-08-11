
---------------------------------------------------
--   DATA FOR TABLE LEAS
--   FILTER = none used
---------------------------------------------------
REM INSERTING into LEAS
Insert into LEAS (LEA_ID,LEA_DESC,LEA_SHOW,LEA_ALIAS,LEA_HI1_ID_PATH_DEFAULT,LEA_HI1_ID_PATH_INTEGRATION,LEA_HIA_ID_PATH_DEFAULT,LEA_HIA_ID_PATH_INTEGRATION) values (1,'Guardia Civil_1','Guardia Civil_1','DGGC1',5,null,5,null);
Insert into LEAS (LEA_ID,LEA_DESC,LEA_SHOW,LEA_ALIAS,LEA_HI1_ID_PATH_DEFAULT,LEA_HI1_ID_PATH_INTEGRATION,LEA_HIA_ID_PATH_DEFAULT,LEA_HIA_ID_PATH_INTEGRATION) values (2,'Guardia Civil_2','Guardia Civil_2','DGGC2',5,null,5,null);
Insert into LEAS (LEA_ID,LEA_DESC,LEA_SHOW,LEA_ALIAS,LEA_HI1_ID_PATH_DEFAULT,LEA_HI1_ID_PATH_INTEGRATION,LEA_HIA_ID_PATH_DEFAULT,LEA_HIA_ID_PATH_INTEGRATION) values (3,'Guardia Civil_3','Guardia Civil_3','DGGC3',5,null,5,null);
Insert into LEAS (LEA_ID,LEA_DESC,LEA_SHOW,LEA_ALIAS,LEA_HI1_ID_PATH_DEFAULT,LEA_HI1_ID_PATH_INTEGRATION,LEA_HIA_ID_PATH_DEFAULT,LEA_HIA_ID_PATH_INTEGRATION) values (4,'GC_Asuntos Internos 1','GC_Asuntos Internos 1','GCAI1',5,null,5,null);
Insert into LEAS (LEA_ID,LEA_DESC,LEA_SHOW,LEA_ALIAS,LEA_HI1_ID_PATH_DEFAULT,LEA_HI1_ID_PATH_INTEGRATION,LEA_HIA_ID_PATH_DEFAULT,LEA_HIA_ID_PATH_INTEGRATION) values (5,'GC_Asuntos Internos 2','GC_Asuntos Internos 2','GCAI2',5,null,5,null);
Insert into LEAS (LEA_ID,LEA_DESC,LEA_SHOW,LEA_ALIAS,LEA_HI1_ID_PATH_DEFAULT,LEA_HI1_ID_PATH_INTEGRATION,LEA_HIA_ID_PATH_DEFAULT,LEA_HIA_ID_PATH_INTEGRATION) values (6,'GC_Asuntos Internos 3','GC_Asuntos Internos 3','GCAI3',5,null,5,null);


---------------------------------------------------
--   END DATA FOR TABLE LEAS
---------------------------------------------------

---------------------------------------------------
--   DATA FOR TABLE SUPERGRUPOS
--   FILTER = none used
---------------------------------------------------
REM INSERTING into SUPERGRUPOS
Insert into SUPERGRUPOS (SUPERGRUPO_NOMBRE,SUPERGRUPO_DESC) values ('UOPJ',null);
Insert into SUPERGRUPOS (SUPERGRUPO_NOMBRE,SUPERGRUPO_DESC) values ('GIC',null);

---------------------------------------------------
--   END DATA FOR TABLE SUPERGRUPOS
---------------------------------------------------

---------------------------------------------------
--   DATA FOR TABLE GRUPOS
--   FILTER = none used
---------------------------------------------------
REM INSERTING into GRUPOS
Insert into GRUPOS (COD_GRUPO,SUPERGRUPO_ID,LEA_ID) values ('PATRIMONIO',1,null);
Insert into GRUPOS (COD_GRUPO,SUPERGRUPO_ID,LEA_ID) values ('EPJ ARGANDA',1,null);
Insert into GRUPOS (COD_GRUPO,SUPERGRUPO_ID,LEA_ID) values ('GRUPO_EJEMPLO_GCI',2,null);

---------------------------------------------------
--   END DATA FOR TABLE GRUPOS
---------------------------------------------------

---------------------------------------------------
--   DATA FOR TABLE USERS
--   FILTER = none used
---------------------------------------------------
REM INSERTING into USERS
Insert into USERS (USER_NAME,USER_PASS,UNIDAD,VALID_FROM,VALID_TO,ROLE_ID,COD_GRUPO,SUPERGRUPO_ID,EDITING_USER_ID) values ('admin','admin1!',null,null,null,1,'PATRIMONIO',1,null);

---------------------------------------------------
--   END DATA FOR TABLE GRUPOS
---------------------------------------------------
