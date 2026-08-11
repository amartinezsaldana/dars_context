create or replace PACKAGE PKG_LEC_FUNCTIONS AS 


PROCEDURE INSERT_LC003_REQUEST (
  PI_LC003_LEC_NUMBER   IN VARCHAR2,
   PI_LC003_LC002_ID        IN NUMBER,
    PI_LC003_START_DATE       IN TIMESTAMP,
    PI_LC003_END_DATE         IN TIMESTAMP,
    PI_LC003_HI_STATE_ID      IN NUMBER,
    PI_LC003_FLOW_STATE_ID    IN NUMBER,
    PI_LC003_LC009_ID       IN NUMBER,
    PI_LC003_AD_H_NODE_ID          IN NUMBER,
    PI_LC003_CREATE_USER           IN NUMBER, 
    PI_LC003_EDITING_USER        IN VARCHAR2,
    PI_LC003_IS_DELETED          IN NUMBER,
    PI_LC003_LC002_DATE      IN DATE,
    PI_LC003_PRIORITY_ID IN NUMBER,
	PI_LC003_CO001_ID IN NUMBER,
    PO_LC003_ID       OUT NUMBER
);
/************************************************************************************/
-- Metodo para obtener el siguiente request_number de lecrim para una operadora
-- @params pi_request_number_str VARCHAR2
-- return out_req_number VARCHAR2
/************************************************************************************/
    FUNCTION "GET_NEXT_LEC_REQ_NUMBER" (
    PI_REQUEST_NUMBER_STR IN VARCHAR2 ) RETURN VARCHAR2;


END PKG_LEC_FUNCTIONS;

/



/*******************BODY*************************/
create or replace PACKAGE BODY pkg_lec_functions AS 

/****************************************************************************/
/****************************************************************************/
  PROCEDURE INSERT_LC003_REQUEST (
   PI_LC003_LEC_NUMBER   IN VARCHAR2,
   PI_LC003_LC002_ID        IN NUMBER,
    PI_LC003_START_DATE       IN TIMESTAMP,
    PI_LC003_END_DATE         IN TIMESTAMP,
    PI_LC003_HI_STATE_ID      IN NUMBER,
    PI_LC003_FLOW_STATE_ID    IN NUMBER,
    PI_LC003_LC009_ID       IN NUMBER,
    PI_LC003_AD_H_NODE_ID          IN NUMBER,
    PI_LC003_CREATE_USER           IN NUMBER,
    PI_LC003_EDITING_USER        IN VARCHAR2,
    PI_LC003_IS_DELETED          IN NUMBER,
    PI_LC003_LC002_DATE      IN DATE,
    PI_LC003_PRIORITY_ID IN NUMBER,
	PI_LC003_CO001_ID IN NUMBER,
    PO_LC003_ID       OUT NUMBER
) IS

    lock_id               NUMBER := 900003;
    l_lock_status         NUMBER;
    last_csp_req_number   VARCHAR2(200);
    new_lec_request_num   VARCHAR2(200);
    timestampnow          TIMESTAMP;
    --Objeto auxiliar para almacenar la query del execute insert
    querytemplateinsert   CLOB;
    PRAGMA autonomous_transaction;
BEGIN
    --l_lock_status := dbms_lock.request(id => lock_id,lockmode => dbms_lock.x_mode,release_on_commit => true);

--Inicializamos las fechas

    timestampnow := current_timestamp; --Timestamp por defecto para fechas de particionado y creacion

-----------------
--Precargamos la query a ejecutar para el insert, usamos un clob, ya que es menos limitado en tamaño para almacenar cadenas a diferencia de los tpo VARCHAR2
   querytemplateinsert := ' INSERT INTO lc003_requests (
            lc003_lec_number,
            lc003_lc002_id,
            lc003_creation_date,
            lc003_start_date,
            lc003_end_date,
            lc003_hi_state_id,
            lc003_flow_state_id,
            lc003_lc009_id,
            lc003_ad_h_node_id,
            LC003_CREATE_USER,
            lc003_editing_user,
            lc003_is_deleted,
            lc003_lc002_date,
            LC003_PRIORITY_ID,
            LC003_CO001_ID
        ) VALUES (
            :PI_LC003_LEC_NUMBER,
            :PI_LC003_LC002_ID,
            :CREATION_DATE,            
            :PI_LC003_START_DATE,
            :PI_LC003_END_DATE,            
            :PI_LC003_HI_STATE_ID,
            :PI_LC003_FLOW_STATE_ID,
            :PI_LC003_LC009_ID,
            :PI_LC003_AD_H_NODE_ID,
            :PI_LC003_CREATE_USER,
            :PI_LC003_EDITING_USER,
            :PI_LC003_IS_DELETED,
            :PI_LC003_LC002_DATE,
            :PI_LC003_PRIORITY_ID,
            :PI_LC003_CO001_ID
        ) RETURNING lc003_id INTO :PO_LC003_ID'
;

--Comprobamos si existe algun registro con el requestNumber pasado como parámetro
--Seleccionamos el primer registro seleccionado, que será el que tenga el idNum del reqNumber más elevado y a partir del que tendremos que incrementar.
    SELECT DISTINCT
        lc003_lec_number
    INTO
        last_csp_req_number
    FROM
        (
            SELECT
                lc003_lec_number
            FROM
                lc003_requests
            WHERE
                lc003_lec_number LIKE PI_LC003_LEC_NUMBER
            ORDER BY
                lc003_lec_number DESC
        )
    WHERE
        ROWNUM = 1;

/*Si el select devuelve algun registro*/

    IF
        last_csp_req_number IS NOT NULL
    THEN
        new_lec_request_num := pkg_lec_functions.get_next_lec_req_number(last_csp_req_number);
        dbms_output.put_line('lec_number ' || new_lec_request_num);

        --------------------------
        EXECUTE IMMEDIATE querytemplateinsert
        USING new_lec_request_num,
            PI_LC003_LC002_ID,
            timestampnow,            
            PI_LC003_START_DATE,
            PI_LC003_END_DATE,            
            PI_LC003_HI_STATE_ID,
            PI_LC003_FLOW_STATE_ID,
            PI_LC003_LC009_ID,
            PI_LC003_AD_H_NODE_ID,
            PI_LC003_CREATE_USER,
            PI_LC003_EDITING_USER,
            PI_LC003_IS_DELETED,
            PI_LC003_LC002_DATE,
            PI_LC003_PRIORITY_ID,
            PI_LC003_CO001_ID,
        OUT PO_LC003_ID;
        --------------------------

        COMMIT;
    END IF;

EXCEPTION
    WHEN no_data_found THEN
  /*Si el select no hemos encontrado ningun registro, pasaremos la cadena del like para montar el req_number nuevo.*/
        new_lec_request_num := pkg_lec_functions.get_next_lec_req_number(PI_LC003_LEC_NUMBER);
        dbms_output.put_line('lec_number ' || new_lec_request_num);

--DBMS_OUTPUT.PUT_LINE('Se ha producido un error '||new_lec_request_num);
        ------------------------------
        EXECUTE IMMEDIATE querytemplateinsert
        USING new_lec_request_num,
            PI_LC003_LC002_ID,
            timestampnow,            
            PI_LC003_START_DATE,
            PI_LC003_END_DATE,            
            PI_LC003_HI_STATE_ID,
            PI_LC003_FLOW_STATE_ID,
            PI_LC003_LC009_ID,
            PI_LC003_AD_H_NODE_ID,
            PI_LC003_CREATE_USER,
            PI_LC003_EDITING_USER,
            PI_LC003_IS_DELETED,
            PI_LC003_LC002_DATE,
            PI_LC003_PRIORITY_ID,
            PI_LC003_CO001_ID,
        OUT PO_LC003_ID;
        --------------------------------
    COMMIT;
    
    
    WHEN OTHERS THEN
    dbms_output.put_line('ERROR '|| sqlerrm);
  /*Liberamos el lock si nos devuelve un 0 ( Success)*/
        IF
            dbms_lock.release(id => lock_id) > 0
        THEN
            raise_application_error(-20000,'Cannot release lock');
        END IF;

        dbms_output.put_line('Se ha producido un error '  || sqlerrm);
        RAISE value_error;
        ROLLBACK;
END;




/************************************************************************************/
-- Metodo para obtener el siguiente request_number de lecrim para una operadora
-- @params pi_request_number_str VARCHAR2
-- return out_req_number VARCHAR2
/************************************************************************************/

    FUNCTION "GET_NEXT_LEC_REQ_NUMBER" (
        pi_request_number_str IN VARCHAR2
    ) RETURN VARCHAR2 IS
  /*Tipo cursor que usaremos como variable auxiliar para almacenar cada una de las partes que
  componen la cadena del requestNumber*/

        cursoraux        SYS_REFCURSOR;
        out_req_number   VARCHAR2(250);
        new_id_num       NUMBER;
        id_num_str       VARCHAR2(6);

  /*Definimos un array asociativo 'parte' con valores de tipo varchar y un index numerico, para almacenar
  cada uno de los String que componen el REQ_NUMBER*/
        TYPE req_number_parte IS
            TABLE OF VARCHAR2(250) INDEX BY PLS_INTEGER;
        tabla_aux        req_number_parte;
  --i PLS_INTEGER;
    BEGIN
  /*Con esta sentencia almacenamos en un cursor que procesaremos posteriormente cada una de las cadenas que componen el REQUEST_NUMBER pasado a la función.*/
        OPEN cursoraux FOR SELECT
            regexp_substr( (
                SELECT
                    pi_request_number_str
                FROM
                    dual
            ),'[^_]+',1,level)
                           FROM
            dual
        CONNECT BY
            level <= length(regexp_replace( (
                SELECT
                    pi_request_number_str
                FROM
                    dual
            ),'[^_]*') ) + 1;--

  /**/

        FETCH cursoraux BULK COLLECT INTO tabla_aux;
        CLOSE cursoraux;

----------------------------------
/*En PL/SQL a la hora de recorrer un array asociativo el valor de inicio es 1 en lugar de 0*/
/*Si el request_number pasado como parametro es */
        IF
            tabla_aux(4) = ( '%%' )
        THEN
  /*Formamos el nuevo request number reemplazando la cadena de busqueda auxilar por el idNum '000001'.*/
            out_req_number := replace(pi_request_number_str,'%%','000001');
--------------------------------
        ELSE 
  /*Incrementamos el valor del idNum*/
            new_id_num := tabla_aux(4) + 1;
  /*rellenamos con 0 a la izquierda hasta tener 6 digitos*/
            id_num_str := lpad(new_id_num,6,0);
            out_req_number := tabla_aux(1)
                              || '_'
                              || tabla_aux(2)
                              || '_'
                              || tabla_aux(3)
                              || '_'
                              || id_num_str
                              || '_'
                              || tabla_aux(5);

        END IF;

        return(out_req_number);
    END;


END pkg_lec_functions;