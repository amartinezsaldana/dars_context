--------------------------------------------------------
-- Archivo creado  - miércoles-agosto-10-2016   
--------------------------------------------------------
REM INSERTING into LEAS
SET DEFINE OFF;
Insert into LEAS (LEA_ID,LEA_DESC,LEA_SHOW,LEA_ALIAS,LEA_HI1_ID_PATH_DEFAULT,LEA_HI1_ID_PATH_INTEGRATION,LEA_HIA_ID_PATH_DEFAULT,LEA_HIA_ID_PATH_INTEGRATION,MODULE_ID,ROOT_ID) values ('99','Sin Asignación','Sin Asignación','N/A','0',null,'0',null,'0',null);

Insert into LEAS (LEA_ID,LEA_DESC,LEA_SHOW,LEA_ALIAS,LEA_HI1_ID_PATH_DEFAULT,LEA_HI1_ID_PATH_INTEGRATION,LEA_HIA_ID_PATH_DEFAULT,LEA_HIA_ID_PATH_INTEGRATION,MODULE_ID,ROOT_ID) values ('1','Policia_Foral','Policia_Foral','PFN01','5',null,'5',null,null,null);

---------------------------------------------------
--   END DATA FOR TABLE LEAS
---------------------------------------------------

---------------------------------------------------
--   DATA FOR TABLE SUPERGRUPOS
--   FILTER = none used
---------------------------------------------------
REM INSERTING into SUPERGRUPOS
Insert into SUPERGRUPOS (SUPERGRUPO_NOMBRE,SUPERGRUPO_DESC) values ('SGRUPO1',null);

---------------------------------------------------
--   END DATA FOR TABLE SUPERGRUPOS
---------------------------------------------------

---------------------------------------------------
--   DATA FOR TABLE GRUPOS
--   FILTER = none used
---------------------------------------------------
REM INSERTING into GRUPOS
Insert into GRUPOS (COD_GRUPO,SUPERGRUPO_ID,LEA_ID) values ('GRUPO1',1,null);

---------------------------------------------------
--   END DATA FOR TABLE GRUPOS
---------------------------------------------------

---------------------------------------------------
--   DATA FOR TABLE USERS
--   FILTER = none used
---------------------------------------------------
REM INSERTING into USERS
Insert into USERS (USER_NAME,USER_PASS,UNIDAD,VALID_FROM,VALID_TO,ROLE_ID,COD_GRUPO,SUPERGRUPO_ID,EDITING_USER_ID) values ('admin','admin1!',null,null,null,1,'GRUPO1',1,null);

---------------------------------------------------
--   END DATA FOR TABLE GRUPOS
---------------------------------------------------
