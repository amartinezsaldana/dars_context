

--  DDL for Table INFO_PATH
--------------------------------------------------------

  CREATE TABLE "SGI_INFO_PATH" 
   (	"SGI_INFO_PATH_ID" NUMBER, 
	"SGI_INFO_FTP_ID" NUMBER, 
	"SGI_PATH_STRING" VARCHAR2(255 CHAR), 
	"SGI_PATH_TYPE_ID" NUMBER
   ) ;
   
    CREATE UNIQUE INDEX "SGI_INFO_PATH_PK" ON "SGI_INFO_PATH" ("SGI_INFO_PATH_ID") 
  ;
  
  CREATE SEQUENCE  "SGI_INFO_PATH_SEQ"  MINVALUE 0 MAXVALUE 9999999999999999999999999999 INCREMENT BY 1 START WITH 1 NOCACHE  NOORDER  NOCYCLE  NOPARTITION ;
  
    ALTER TABLE "SGI_INFO_PATH" ADD CONSTRAINT "SGI_INFO_PATH_PK" PRIMARY KEY ("SGI_INFO_PATH_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "SGI_INFO_PATH" MODIFY ("SGI_INFO_PATH_ID" NOT NULL ENABLE);
  ALTER TABLE "SGI_INFO_PATH" MODIFY ("SGI_PATH_TYPE_ID" NOT NULL ENABLE);
  
  
  ALTER TABLE "SGI_INFO_PATH" ADD FOREIGN KEY ("SGI_PATH_TYPE_ID")
	  REFERENCES "SGI_PATH_TYPES" ("SGI_PATH_TYPE_ID") ENABLE;
    
     CREATE OR REPLACE EDITIONABLE TRIGGER "SGI_INFO_PATH_TRG_AI" 
  before insert on SGI_INFO_PATH         
  for each row
begin   
  if (:NEW.SGI_INFO_PATH_ID  is null or :NEW.SGI_INFO_PATH_ID  = '0') then 
    :new.SGI_INFO_PATH_ID  := SGI_INFO_PATH_SEQ.nextval;
  end if; 
end;
/
ALTER TRIGGER "SGI_INFO_PATH_TRG_AI" ENABLE;

----------------------------------------------------------------------------------------

--------------------------------------------------------
--  DDL for Table PATH_TYPES
--------------------------------------------------------

  CREATE TABLE "SGI_PATH_TYPES" 
   (	"SGI_PATH_TYPE_ID" NUMBER, 
	"DESCRIPTION" VARCHAR2(255 CHAR)
   ) ;
   
   --------------------------------------------------------
--  DDL for Index PATH_TYPES_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "SGI_PATH_TYPES_PK" ON "SGI_PATH_TYPES" ("SGI_PATH_TYPE_ID") 
  ;
  
  
  --------------------------------------------------------
--  Constraints for Table PATH_TYPES
--------------------------------------------------------

  ALTER TABLE "SGI_PATH_TYPES" ADD CONSTRAINT "SGI_PATH_TYPES_PK" PRIMARY KEY ("SGI_PATH_TYPE_ID")
  USING INDEX  ENABLE;
  ALTER TABLE "SGI_PATH_TYPES" MODIFY ("SGI_PATH_TYPE_ID" NOT NULL ENABLE);