/*****************************************************************************************************************************************/
INSERT INTO co004_module_csp_config (
    co004_co003_id,
    co004_csp_id,
    co004_hidden,
    co004_csp_host_id,
    co004_standard
)
    SELECT
        9,
        csp_id,
        0,
        0,
        csps.CSP_STANDARD
    FROM
        csps;
        --WHERE csps.CSP_STANDARD = 0;
        
            

      
/*****************************************************************************************************************************************/
        -- Script inserción tabla FC001_FILE_GENERATION

DECLARE
    ind NUMBER := 1;
BEGIN
    FOR CSP IN (SELECT CSP_ID FROM CSPS) LOOP
        FOR CATALOG_REQ IN (SELECT LC010_LC009_ID FROM LC010_CSPS_IMP_CR WHERE LC010_CSP_PK_ID = CSP.CSP_ID) LOOP
            FOR LEA IN (SELECT LEA_ID FROM LEAS) LOOP
                INSERT INTO FC001_FILE_GENERATION VALUES (ind, 9, CSP.CSP_ID, LEA.LEA_ID, CATALOG_REQ.LC010_LC009_ID);
                ind := ind + 1; 
            END LOOP;
        END LOOP;
    END LOOP;
END;
/


-- Inserción en la tabla FC004_FILE_GEN_MODES

INSERT INTO FC004_FILE_GEN_MODES (
    FC004_FC002_ID,
    FC004_FC001_ID,
    FC004_CSP_INFO_VALUE,
    FC004_FC005_ID
)
    SELECT
        1,
        FC001_ID,
        0,
        1
    FROM
        FC001_FILE_GENERATION;
		
		

/*****************************************************************************************************************************************/	
-- Inserción en la tabla FC003_DESTINATARIOS
		
CREATE SEQUENCE AUX_SEQ
  MINVALUE 1
  MAXVALUE 999999999999999999999999999
  START WITH 1
  INCREMENT BY 1
  CACHE 20;


INSERT INTO FC003_DESTINATARIOS (
    FC003_ID,
    FC003_CSP_ID,
    FC003_MC_ID,
    FC003_FC001_ID,
    FC003_INFO_PATH_ID,
    FC003_FC002_ID
)
    SELECT
        AUX_SEQ.NEXTVAL,
        FC001_CSP_ID,
        0,
        FC001_ID,
        67,
        1
    FROM
        FC001_FILE_GENERATION;
        
DROP SEQUENCE AUX_SEQ;



/*****************************************************************************************************************************************/
BEGIN
    FOR CSP IN (
        SELECT
            CSP_ID
        FROM
            csps
            WHERE CSP_ID != 1
    ) LOOP
        INSERT INTO lc010_csps_imp_cr (
            LC010_CSP_PK_ID, LC010_LC009_ID, LC010_IMPLEMENTS
        ) SELECT   CSP.csp_id, LC010_LC009_ID, LC010_IMPLEMENTS    FROM       lc010_csps_imp_cr
            WHERE
                lc010_csp_pk_id = 1;
    END LOOP CSP;
END;
/