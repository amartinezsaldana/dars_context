create or replace PACKAGE PKG_OFICIO_FUNCTIONS AS 

/* TODO enter package declarations (types, exceptions, methods etc) here */ 
PROCEDURE INSERT_LC002_OFICIO (
            PI_LC002_DOCUMENT_DATE IN TIMESTAMP,
            PI_LC002_CSP_ID IN NUMBER,
            PI_LC002_LC001_ID IN NUMBER,
            PI_LC002_COURT_ID IN NUMBER,
            PI_LC002_PROC_NUMBER IN VARCHAR2,
            PI_LC002_PROC_TYPE_PK_ID IN NUMBER,
            PI_LC002_EDITING_USER IN NUMBER,
            PI_LC002_IS_DELETED IN NUMBER,
            PI_LC002_AD_H_NODE_ID IN NUMBER,          
            PI_LC002_OFICIO_XML_ID varchar2,
            PI_LC002_LEA_ID IN NUMBER,            
            PO_lc002_id OUT NUMBER
);
   /************************************************************************************/
-- Metodo para obtener el siguiente OFICIO_ID_XML de LECRIM para una operadora
-- @params PI_OFICIO_XML_STR VARCHAR2
-- return out_OFICIO_XML_ID VARCHAR2
/************************************************************************************/
    FUNCTION "GET_NEXT_OFICIO_XML_ID" (
    PI_OFICIO_XML_STR IN VARCHAR2 ) RETURN VARCHAR2;

END PKG_OFICIO_FUNCTIONS;
/

create or replace PACKAGE BODY pkg_oficio_functions AS
    PROCEDURE insert_lc002_oficio (
        pi_lc002_document_date     IN TIMESTAMP,
        pi_lc002_csp_id            IN NUMBER,
        pi_lc002_lc001_id          IN NUMBER,
        pi_lc002_court_id          IN NUMBER,
        pi_lc002_proc_number       IN VARCHAR2,
        pi_lc002_proc_type_pk_id   IN NUMBER,
        pi_lc002_editing_user      IN NUMBER,
        pi_lc002_is_deleted        IN NUMBER,
        pi_lc002_ad_h_node_id      IN NUMBER,
        pi_lc002_oficio_xml_id     IN VARCHAR2,
        pi_lc002_lea_id            IN NUMBER,
        po_lc002_id                OUT NUMBER
    ) IS

        lock_id               NUMBER := 900002;
        l_lock_status         NUMBER;
        b_release_on_commit   BOOLEAN := true;
        last_oficio_xml       VARCHAR2(200);
        new_oficio_xml_id     VARCHAR2(200);
        timestampnow          TIMESTAMP;
    --Objeto auxiliar para almacenar la query del execute insert
        querytemplateinsert   CLOB;
        PRAGMA autonomous_transaction;
    BEGIN
        l_lock_status := dbms_lock.request(id => lock_id,lockmode => dbms_lock.x_mode,release_on_commit => true);
--Inicializamos las fechas
        timestampnow := current_timestamp; --Timestamp por defecto para fechas de particionado y creacion
-----------------

--Comprobamos si existe algun registro con el requestNumber pasado como parámetro
--Seleccionamos el primer registro seleccionado, que será el que tenga el idNum del reqNumber más elevado y a partir del que tendremos que incrementar.
        SELECT DISTINCT
            lc002_oficio_xml_id
        INTO
            last_oficio_xml
        FROM
            (
                SELECT
                    lc002_oficio_xml_id
                FROM
                    lc002_oficios
                WHERE
                    lc002_oficio_xml_id LIKE pi_lc002_oficio_xml_id
                ORDER BY
                    lc002_oficio_xml_id DESC
            )
        WHERE
            ROWNUM = 1;
/*Si el select devuelve algun registro*/
        IF
            last_oficio_xml IS NOT NULL
        THEN
            new_oficio_xml_id := pkg_oficio_functions.get_next_oficio_xml_id(last_oficio_xml);
            dbms_output.put_line('xml_id: ' || new_oficio_xml_id);
        --------------------------           
              INSERT INTO LC002_OFICIOS (
             LC002_OFICIO_XML_ID,
            LC002_CREATION_DATE,
            LC002_DOCUMENT_DATE,
            LC002_CSP_ID,
            LC002_LC001_ID,
            LC002_COURT_ID,
            LC002_PROC_NUMBER,
            LC002_PROC_TYPE_PK_ID,
            LC002_EDITING_USER,
            LC002_IS_DELETED,
            LC002_PARTITION_DATE,
            LC002_AD_H_NODE_ID,
            LC002_LEA_ID
        ) VALUES (
             new_oficio_xml_id ,
                timestampnow ,
                pi_lc002_document_date ,
                pi_lc002_csp_id,
                pi_lc002_lc001_id,
                pi_lc002_court_id,
                pi_lc002_proc_number,
                pi_lc002_proc_type_pk_id,
                pi_lc002_editing_user,
                pi_lc002_is_deleted,
                timestampnow,
                pi_lc002_ad_h_node_id,
                pi_lc002_lea_id
        ) RETURNING lc002_id INTO po_lc002_id;

            COMMIT;
        END IF;

    EXCEPTION
        WHEN no_data_found THEN
  /*Si el select no hemos encontrado ningun registro, pasaremos la cadena del like para montar el req_number nuevo.*/
            new_oficio_xml_id := pkg_oficio_functions.get_next_oficio_xml_id(pi_lc002_oficio_xml_id);
            dbms_output.put_line('xml_id: ' || new_oficio_xml_id);

                   INSERT INTO LC002_OFICIOS (
             LC002_OFICIO_XML_ID,
            LC002_CREATION_DATE,
            LC002_DOCUMENT_DATE,
            LC002_CSP_ID,
            LC002_LC001_ID,
            LC002_COURT_ID,
            LC002_PROC_NUMBER,
            LC002_PROC_TYPE_PK_ID,
            LC002_EDITING_USER,
            LC002_IS_DELETED,
            LC002_PARTITION_DATE,
            LC002_AD_H_NODE_ID,
            LC002_LEA_ID
        ) VALUES (
             new_oficio_xml_id ,
                timestampnow ,
                pi_lc002_document_date ,
                pi_lc002_csp_id,
                pi_lc002_lc001_id,
                pi_lc002_court_id,
                pi_lc002_proc_number,
                pi_lc002_proc_type_pk_id,
                pi_lc002_editing_user,
                pi_lc002_is_deleted,
                timestampnow,
                pi_lc002_ad_h_node_id,
                pi_lc002_lea_id
        ) RETURNING lc002_id INTO po_lc002_id;
        --------------------------------

            COMMIT;
        WHEN OTHERS THEN
  /*Liberamos el lock si nos devuelve un 0 ( Success)*/
            IF
                dbms_lock.release(id => lock_id) > 0
            THEN
                raise_application_error(-20000,'Cannot release lock');
            END IF;

            dbms_output.put_line('Se ha producido un error '
            || sqlerrm);
            RAISE value_error;
            ROLLBACK;
    END;    
  --END INSERT_LC002_OFICIO;




/************************************************************************************/
-- Metodo para obtener el siguiente OFICIO_ID_XML de LECRIM para una operadora
-- @params PI_OFICIO_XML_STR VARCHAR2
-- return out_OFICIO_XML_ID VARCHAR2
/************************************************************************************/

    FUNCTION "GET_NEXT_OFICIO_XML_ID" (
        pi_oficio_xml_str IN VARCHAR2
    ) RETURN VARCHAR2 IS
  /*Tipo cursor que usaremos como variable auxiliar para almacenar cada una de las partes que
  componen la cadena del requestNumber*/

        cursoraux           SYS_REFCURSOR;
        out_oficio_xml_id   VARCHAR2(250);
        new_oficio_xml_id   NUMBER;
        ofi_xml_seq_num     VARCHAR2(7);

  /*Definimos un array asociativo 'parte' con valores de tipo varchar y un index numerico, para almacenar
  cada uno de los String que componen el XML_ID*/
        TYPE xml_split IS
            TABLE OF VARCHAR2(250) INDEX BY PLS_INTEGER;
        tabla_aux           xml_split;
  --i PLS_INTEGER;
    BEGIN
  /*Con esta sentencia almacenamos en un cursor que procesaremos posteriormente cada una de las cadenas que componen el REQUEST_NUMBER pasado a la función.*/
        OPEN cursoraux FOR SELECT
            regexp_substr( (
                SELECT
                    pi_oficio_xml_str
                FROM
                    dual
            ),'[^_]+',1,level)
                           FROM
            dual
        CONNECT BY
            level <= length(regexp_replace( (
                SELECT
                    pi_oficio_xml_str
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
            tabla_aux(3) = ( '%%' )
        THEN
  /*Formamos el nuevo request number reemplazando la cadena de busqueda auxilar por el idNum '000001'.*/
            out_oficio_xml_id := replace(pi_oficio_xml_str,'%%','0000001');
--------------------------------
        ELSE 
  /*Incrementamos el valor del idNum*/
            new_oficio_xml_id := tabla_aux(3) + 1;
  /*rellenamos con 0 a la izquierda hasta tener 6 digitos*/
            ofi_xml_seq_num := lpad(new_oficio_xml_id,7,0);
            out_oficio_xml_id := tabla_aux(1)
            || '_'
            || tabla_aux(2)
            || '_'
            || ofi_xml_seq_num;

        END IF;

        return(out_oficio_xml_id);
    END;

END pkg_oficio_functions;
/