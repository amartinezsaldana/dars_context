package customDaos;

import hibernateDaos.SentRequestsDAO;
import hibernateDaos.UserReqPermissionsDAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;

import org.apache.commons.beanutils.BeanUtils;

import utilities.ADUtiles;
import utilities.FiltroRDHI;
import utilities.Utiles;
import utilities.constants.AuditConstants;
import utilities.constants.Constants;
import utilities.constants.InputFieldsConstants;
import adBeans.ADUsersBean;
import customBeans.CustomSentRequestsBean;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class CustomSentRequestsDAO extends SentRequestsDAO {
	public static final String TABLA = "SENT_REQUESTS";
	public static final String ALIAS = "sent_requests";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private String REQUEST_NUMBER;
	private String CSP_ALIAS;
	private String CSP_SHOW;
	private int CSP_ID;
	private int CSP_STANDARD;
	private String CSP_HOST_ALIAS;
	private String INPUT_FIELD_VALUE;
	//Valor de la descripción del tipo de input field
	private String IN_FIELD_TYPE_VALUE;
	private String IN_FIELD_TYPE_SHOW;
	private String FLOW_STATE_SHOW;
	private String WARRANT_ID_XML;
	private String WARRANT_CREATION_DATE;
	private String WARRANT_DOCUMENT_DATE;
	private int WARRANT_PK_ID;
	private String PROCEDURE_NUMBER;
	private String NUM_REF_INTERNA;
	private String REQUEST_STATUS_ID; //Se añade el ID para obtenerlo en la columna del grid correspondiente
	private String REQUEST_STATUS_NAME;
	private String REQUEST_STATUS_SHOW;
	private String QTIP;
	private int IN_FIELD_TYPE_ID;
	private int REQ_RSP_DATA_TYPE_ID;
	private String HI_STATE_SHOW;
	private String PRIORITY_DESC;
	private String START_HOUR;
	private String END_HOUR;
	private String USER_NAME;
	private String ORIGINAL_WARRANT_DATE;
	private int IS_DELETED;
	private String CATALOGUE_REQUEST_SHOW;
	private String CR_PREALTA;
	private String READABLE_COD_GRUPO;
	private int CO001_PROCESS_ID;
	
	public CustomSentRequestsDAO() {
	}

	public CustomSentRequestsDAO(int SENT_REQUEST_PK_ID, String REQUEST_NUMBER, int SENT_REQUEST_ID, int CR_ID,
			int INPUT_FIELD_ID, String START_DATE, String END_DATE,
			String USER_NAME, String CREATION_DATE, String MODIFICATION_DATE,
			int RDHI_STATE, int FLOW_STATE_ID, int DATA_HEADER_ID,
			int PRIORITY_ID, int ADDITIONAL_ATTACHMENT_ID,
			String BEFORE_REQUEST_ID, String DELIVERY_POINT_HIA,
			String DELIVERY_POINT_HIB, String RD_HEADER_ID, String COMMENTS, String COD_GRUPO, int DILIG_PREV_ID,
			String REJECTION_CAUSE, String EDITING_USER_NAME, int WARRANT_ATTACHMENT_ID, String COMMENTS_TO_ADMIN,
			String FILEPATH, String FILENAME,  int IS_DELETED,String CATALOGUE_REQUEST_SHOW,String CR_PREALTA, int AD_H_NODE_ID, int CO001_PROCESS_ID, String NIV) {
		super(SENT_REQUEST_PK_ID, SENT_REQUEST_ID, CR_ID, INPUT_FIELD_ID, START_DATE, END_DATE,
				USER_NAME, CREATION_DATE, MODIFICATION_DATE, RDHI_STATE,
				FLOW_STATE_ID, DATA_HEADER_ID, PRIORITY_ID,
				ADDITIONAL_ATTACHMENT_ID, BEFORE_REQUEST_ID,
				DELIVERY_POINT_HIA, DELIVERY_POINT_HIB, RD_HEADER_ID, COMMENTS, REQUEST_NUMBER, COD_GRUPO, DILIG_PREV_ID,
				REJECTION_CAUSE, EDITING_USER_NAME, WARRANT_ATTACHMENT_ID, COMMENTS_TO_ADMIN,
				FILEPATH,FILENAME, IS_DELETED, AD_H_NODE_ID, CO001_PROCESS_ID, NIV);
	}

	public String getREADABLE_COD_GRUPO() {
		return READABLE_COD_GRUPO;
	}

	public void setREADABLE_COD_GRUPO(String rEADABLE_COD_GRUPO) {
		READABLE_COD_GRUPO = rEADABLE_COD_GRUPO;
	}

	public CustomSentRequestsDAO(int SENT_REQUEST_PK_ID, String REQUEST_NUMBER, int SENT_REQUEST_ID, int CR_ID,
			int INPUT_FIELD_ID, String START_DATE, String END_DATE,
			String CREATION_DATE, int DATA_HEADER_ID, int PRIORITY_ID,
			String RD_HEADER_ID, int WARRANT_ATTACHMENT_ID,  int IS_DELETED, int AD_H_NODE_ID, int CO001_PROCESS_ID, String NIV) {
		super(SENT_REQUEST_PK_ID, SENT_REQUEST_ID, CR_ID, INPUT_FIELD_ID,
				CREATION_DATE, DATA_HEADER_ID, PRIORITY_ID, RD_HEADER_ID, REQUEST_NUMBER, WARRANT_ATTACHMENT_ID, IS_DELETED, AD_H_NODE_ID, CO001_PROCESS_ID, NIV);
	}

	public String getREQUEST_NUMBER() {
		return REQUEST_NUMBER;
	}

	public void setREQUEST_NUMBER(String rEQUEST_NUMBER) {
		REQUEST_NUMBER = rEQUEST_NUMBER;
	}

	public String getCSP_ALIAS() {
		return CSP_ALIAS;
	}

	public void setCSP_ALIAS(String cSP_ALIAS) {
		CSP_ALIAS = cSP_ALIAS;
	}

	public String getCSP_SHOW() {
		return CSP_SHOW;
	}

	public void setCSP_SHOW(String cSP_SHOW) {
		CSP_SHOW = cSP_SHOW;
	}
	
	public int getCSP_ID() {
		return CSP_ID;
	}

	public void setCSP_ID(int cSP_ID) {
		CSP_ID = cSP_ID;
	}

	public String getINPUT_FIELD_VALUE() {
		return INPUT_FIELD_VALUE;
	}

	public void setINPUT_FIELD_VALUE(String iNPUT_FIELD_VALUE) {
		INPUT_FIELD_VALUE = iNPUT_FIELD_VALUE;
	}

	public String getIN_FIELD_TYPE_VALUE() {
		return IN_FIELD_TYPE_VALUE;
	}

	public void setIN_FIELD_TYPE_VALUE(String iN_FIELD_TYPE_VALUE) {
		IN_FIELD_TYPE_VALUE = iN_FIELD_TYPE_VALUE;
	}
	
	public String getIN_FIELD_TYPE_SHOW() {
		return IN_FIELD_TYPE_SHOW;
	}

	public void setIN_FIELD_TYPE_SHOW(String iN_FIELD_TYPE_SHOW) {
		IN_FIELD_TYPE_SHOW = iN_FIELD_TYPE_SHOW;
	}

	public String getFLOW_STATE_SHOW() {
		return FLOW_STATE_SHOW;
	}

	public void setFLOW_STATE_SHOW(String fLOW_STATE_SHOW) {
		FLOW_STATE_SHOW = fLOW_STATE_SHOW;
	}

	public String getWARRANT_ID_XML() {
		return WARRANT_ID_XML;
	}

	public void setWARRANT_ID_XML(String wARRANT_ID_XML) {
		WARRANT_ID_XML = wARRANT_ID_XML;
	}

	public String getWARRANT_CREATION_DATE() {
		return WARRANT_CREATION_DATE;
	}

	public void setWARRANT_CREATION_DATE(String wARRANT_CREATION_DATE) {
		WARRANT_CREATION_DATE = wARRANT_CREATION_DATE;
	}
	
	public String getPROCEDURE_NUMBER() {
		return PROCEDURE_NUMBER;
	}

	public void setPROCEDURE_NUMBER(String pROCEDURE_NUMBER) {
		PROCEDURE_NUMBER = pROCEDURE_NUMBER;
	}

	public String getNUM_REF_INTERNA() {
		return NUM_REF_INTERNA;
	}

	public void setNUM_REF_INTERNA(String nUM_REF_INTERNA) {
		NUM_REF_INTERNA = nUM_REF_INTERNA;
	}

	public String getREQUEST_STATUS_NAME() {
		return REQUEST_STATUS_NAME;
	}

	public void setREQUEST_STATUS_NAME(String rEQUEST_STATUS_NAME) {
		REQUEST_STATUS_NAME = rEQUEST_STATUS_NAME;
	}

	public String getREQUEST_STATUS_ID() {
		return REQUEST_STATUS_ID;
	}

	public void setREQUEST_STATUS_ID(String rEQUEST_STATUS_ID) {
		REQUEST_STATUS_ID = rEQUEST_STATUS_ID;
	}

	public String getQTIP() {
		return QTIP;
	}

	public void setQTIP(String qTIP) {
		QTIP = qTIP;
	}
	
	public int getIN_FIELD_TYPE_ID() {
		return IN_FIELD_TYPE_ID;
	}

	public void setIN_FIELD_TYPE_ID(int iN_FIELD_TYPE_ID) {
		IN_FIELD_TYPE_ID = iN_FIELD_TYPE_ID;
	}
	
	public int getREQ_RSP_DATA_TYPE_ID() {
		return REQ_RSP_DATA_TYPE_ID;
	}

	public void setREQ_RSP_DATA_TYPE_ID(int rEQ_RSP_DATA_TYPE_ID) {
		REQ_RSP_DATA_TYPE_ID = rEQ_RSP_DATA_TYPE_ID;
	}
	
	public String getHI_STATE_SHOW() {
		return HI_STATE_SHOW;
	}

	public void setHI_STATE_SHOW(String hI_STATE_SHOW) {
		HI_STATE_SHOW = hI_STATE_SHOW;
	}
	
	public String getPRIORITY_DESC() {
		return PRIORITY_DESC;
	}

	public void setPRIORITY_DESC(String pRIORITY_DESC) {
		PRIORITY_DESC = pRIORITY_DESC;
	}
	
	public String getSTART_HOUR(){
		return START_HOUR;
	}
	
	public void setSTART_HOUR(String sTART_HOUR){
		START_HOUR = sTART_HOUR;
	}
	
	public String getEND_HOUR(){
		return END_HOUR;
	}
	
	public void setEND_HOUR(String eND_HOUR){
		END_HOUR = eND_HOUR;
	}
	
	public String getUSER_NAME() {
		return USER_NAME;
	}

	public void setUSER_NAME(String uSER_NAME) {
		USER_NAME = uSER_NAME;
	}
	
	public int getIS_DELETED() {
		return IS_DELETED;
	}

	public void setIS_DELETED(int iS_DELETED) {
		IS_DELETED = iS_DELETED;
	}
	
	public int getCSP_STANDARD() {
		return CSP_STANDARD;
	}

	public void setCSP_STANDARD(int cSP_STANDARD) {
		CSP_STANDARD = cSP_STANDARD;
	}

	public String getCSP_HOST_ALIAS() {
		return CSP_HOST_ALIAS;
	}

	public void setCSP_HOST_ALIAS(String cSP_HOST_ALIAS) {
		CSP_HOST_ALIAS = cSP_HOST_ALIAS;
	}
	
	public String getORIGINAL_WARRANT_DATE() {
		return ORIGINAL_WARRANT_DATE;
	}

	public void setORIGINAL_WARRANT_DATE(String oRIGINAL_WARRANT_DATE) {
		ORIGINAL_WARRANT_DATE = oRIGINAL_WARRANT_DATE;
	}
	
	public void setWARRANT_PK_ID(int wARRANT_PK_ID) {
		WARRANT_PK_ID = wARRANT_PK_ID;
	}
	
	public int getWARRANT_PK_ID() {
		return WARRANT_PK_ID;
	}
	
	public String getCATALOGUE_REQUEST_SHOW() {
		return CATALOGUE_REQUEST_SHOW;
	}

	public void setCATALOGUE_REQUEST_SHOW(String cATALOGUE_REQUEST_SHOW) {
		CATALOGUE_REQUEST_SHOW = cATALOGUE_REQUEST_SHOW;
	}

	public String getCR_PREALTA() {
		return CR_PREALTA;
	}

	public void setCR_PREALTA(String cR_PREALTA) {
		CR_PREALTA = cR_PREALTA;
	}

	public String getWARRANT_DOCUMENT_DATE() {
		return WARRANT_DOCUMENT_DATE;
	}

	public void setWARRANT_DOCUMENT_DATE(String wARRANT_DOCUMENT_DATE) {
		WARRANT_DOCUMENT_DATE = wARRANT_DOCUMENT_DATE;
	}
	
	public int getCO001_PROCESS_ID() {
		return CO001_PROCESS_ID;
	}

	public void setCO001_PROCESS_ID(int cO001_PROCESS_ID) {
		CO001_PROCESS_ID = cO001_PROCESS_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			super.load(r);
			REQUEST_NUMBER = r.getString("REQUEST_NUMBER");
			CSP_ALIAS = r.getString("CSP_ALIAS");
			CSP_SHOW = r.getString("CSP_SHOW");
			CSP_ID = r.getInt("CSP_ID");
			CSP_STANDARD = r.getInt("CSP_STANDARD");
			CSP_HOST_ALIAS = r.getString("CSP_HOST_ALIAS");
			IN_FIELD_TYPE_ID = r.getInt("IN_FIELD_TYPE_ID");
			REQ_RSP_DATA_TYPE_ID = r.getInt("REQ_RSP_DATA_TYPE_ID");
			HI_STATE_SHOW = r.getString("HI_STATE_SHOW");
			IN_FIELD_TYPE_VALUE = r.getString("IN_FIELD_TYPE_VALUE");
			IN_FIELD_TYPE_SHOW = r.getString("IN_FIELD_TYPE_SHOW");
			WARRANT_DOCUMENT_DATE = r.getString("WARRANT_DOCUMENT_DATE");
			WARRANT_CREATION_DATE = r.getString("WARRANT_CREATION_DATE");
			PRIORITY_DESC = r.getString("PRIORITY_DESC");
			CATALOGUE_REQUEST_SHOW = r.getString("CATALOGUE_REQUEST_SHOW");
			CR_PREALTA = r.getString("CR_PREALTA");
			//Asignamos a los campos de horas el mismo valor que sus respectivas fechas, para luego formatearlos en el dataModely obtener solo el valor de las horas.
			START_HOUR = r.getString("START_DATE");
			END_HOUR = r.getString("END_DATE");
			IS_DELETED = r.getInt("IS_DELETED");
			WARRANT_PK_ID = r.getInt("WARRANT_PK_ID");
			READABLE_COD_GRUPO = ADUtiles.getCodGrupo(r.getString("COD_GRUPO"));
			//Almacenamos en INPUT_FIELD_VALUE los datos obtenidos de la peticion compleja 
			if (r.getInt("IN_FIELD_TYPE_ID") == InputFieldsConstants.INPUT_FIELD_TYPE_IP_PORT)
			{
				String ip = r.getString(InputFieldsConstants.RDHI_ALIAS_FIELD_IPV4);
				if (ip != null && !ip.isEmpty() && ip.indexOf(":") > 0)
				{
					INPUT_FIELD_VALUE = ip;
					QTIP = "IP: "+ip;
		
				}
				else
				{
					ip = r.getString(InputFieldsConstants.RDHI_ALIAS_FIELD_IPV6);
					if (ip != null && !ip.isEmpty() && ip.indexOf(":") > 0)
					{
						INPUT_FIELD_VALUE = ip;
						QTIP = "IP: "+ip;
					}
					else
					{
						ip = r.getString(InputFieldsConstants.RDHI_ALIAS_FIELD_IPTEXT);
						if (ip != null && !ip.isEmpty() && ip.indexOf(":") > 0)
						{
							INPUT_FIELD_VALUE = ip;
							QTIP = "IP: "+ip;
						}
					}
				}
			}
			else if (r.getInt("IN_FIELD_TYPE_ID") == InputFieldsConstants.INPUT_FIELD_TYPE_TELEPHONY || r.getInt("IN_FIELD_TYPE_ID") == InputFieldsConstants.INPUT_FIELD_TYPE_MSISDN)
			{
				INPUT_FIELD_VALUE = r.getString(InputFieldsConstants.RHDI_ALIAS_FIELD_TELEPHONY);
				QTIP = "Numero: "+INPUT_FIELD_VALUE;
			}
			else if (r.getInt("IN_FIELD_TYPE_ID") == InputFieldsConstants.INPUT_FIELD_TYPE_NAME)
			{
				INPUT_FIELD_VALUE = r.getString(InputFieldsConstants.RDHI_ALIAS_FIELD_NAME);
				QTIP = "Nombre: "+INPUT_FIELD_VALUE;
			}
			else if (r.getInt("IN_FIELD_TYPE_ID") == InputFieldsConstants.INPUT_FIELD_TYPE_FACT_ADDRESS || r.getInt("IN_FIELD_TYPE_ID") == InputFieldsConstants.INPUT_FIELD_TYPE_INST_ADDRESS)
			{
				INPUT_FIELD_VALUE = r.getString(InputFieldsConstants.RDHI_ALIAS_FIELD_ADDRESS);
				QTIP = "Direccion: "+INPUT_FIELD_VALUE;
			}
			else if (r.getInt("IN_FIELD_TYPE_ID") == InputFieldsConstants.INPUT_FIELD_TYPE_SERIAL_NUMBER)
			{
				INPUT_FIELD_VALUE = r.getString(InputFieldsConstants.RDHI_ALIAS_FIELD_DEVICETYPE);
				QTIP = "Numero de serie: "+INPUT_FIELD_VALUE;
			}
			else if (r.getInt("IN_FIELD_TYPE_ID") == InputFieldsConstants.INPUT_FIELD_TYPE_COORDINATES)
			{
				INPUT_FIELD_VALUE = r.getString(InputFieldsConstants.RDHI_ALIAS_FIELD_COORDINATES);
				String tokens[] = INPUT_FIELD_VALUE.split("/");
				String longitude = null,latitude = null,azimuth = "-",mapDatum = "-";
				//Validacion realizada para prevenir un caso extremo: El borrado de INPUT_FIELD_COORDINATES y no de las demas tablas.
				if(tokens.length > 1){
					longitude = INPUT_FIELD_VALUE.substring(0,11);
					latitude  = INPUT_FIELD_VALUE.substring(12,22);
					//Validacion realizada para discernir si vienen el Azimuth y el MapDatum.
					if(tokens.length == 3){
						mapDatum  = tokens[1];
						azimuth   = tokens[2];
					//Si no vienen los dos campos de forma simultanea.
					}else if(tokens.length == 2){
						//Como el Azimuth tiene que tener una longitud de tres caracteres como max, sabremos que es el Azimuth el campo introducido
						//Ya que el MapDatum tiene una longitud minima de 5 ( WGS84).
						if(tokens[1].length() <= 3){
							azimuth = tokens[1];
						}else{
							mapDatum  = tokens[1];
						}
					}
					QTIP = "<b>Longitud</b>: "+longitude +"<br/><b>Latitud</b>: "+ latitude + "<br/><b>MapDatum</b>: "+mapDatum + "<br/><b>Azimuth</b>: "+azimuth;
				}
			}
			else if (r.getInt("IN_FIELD_TYPE_ID") == InputFieldsConstants.INPUT_FIELD_TYPE_DNI || r.getInt("IN_FIELD_TYPE_ID") == InputFieldsConstants.INPUT_FIELD_TYPE_CIF || r.getInt("IN_FIELD_TYPE_ID") == InputFieldsConstants.INPUT_FIELD_TYPE_PASSPORT || r.getInt("IN_FIELD_TYPE_ID") == InputFieldsConstants.INPUT_FIELD_TYPE_NIE){
				INPUT_FIELD_VALUE = r.getString(InputFieldsConstants.RDHI_ALIAS_FIELD_AUTH);
				QTIP = "Numero autenticacion: "+INPUT_FIELD_VALUE;
			}
			else
			{
				INPUT_FIELD_VALUE = r.getString(InputFieldsConstants.RDHI_ALIAS_FIELD_GENERIC);
				QTIP = INPUT_FIELD_VALUE;
			}
			
			//Peticiones de pago, se separan para poder definir el QTIP.
			if (r.getInt("IN_FIELD_TYPE_ID") == InputFieldsConstants.INPUT_FIELD_TYPE_CREDIT_CARD || r.getInt("IN_FIELD_TYPE_ID") == InputFieldsConstants.INPUT_FIELD_TYPE_BANK_ACCOUNT)
			{
				INPUT_FIELD_VALUE = r.getString(InputFieldsConstants.RDHI_ALIAS_FIELD_PAYMENTS);
				//Formateado de los InputField tipo Payments.
				String[] tokens = INPUT_FIELD_VALUE.split("-");
				
				QTIP = "<b>Cuenta bancaria</b> : "+tokens[0]+"<br/><b>Importe</b> : "+tokens[1]+"\u20AC<br/>\n<b>Fecha</b> : "+Utiles.formatGeneralizedTimeRDHItoString(tokens[2])+"<br/>";
			}
			FLOW_STATE_SHOW = r.getString("FLOW_STATE_SHOW");
			WARRANT_ID_XML = r.getString("WARRANT_ID_XML");
			PROCEDURE_NUMBER = r.getString("PROCEDURE_NUMBER");
			NUM_REF_INTERNA = r.getString("NUM_REF_INTERNA");
			REQUEST_STATUS_NAME = r.getString("REQUEST_STATUS_NAME");
			REQUEST_STATUS_ID = r.getString("REQUEST_STATUS_ID");
			REQUEST_STATUS_SHOW = r.getString("REQUEST_STATUS_SHOW");
			this.setPRIORITY_ID(r.getInt("PRIORITY_ID"));
			ORIGINAL_WARRANT_DATE = r.getString("ORIGINAL_WARRANT_DATE");
			USER_NAME = r.getString("USER_NAME");
			
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException(e.getMessage());
		}
	}

	/**
	 * Método que devuelve la query necesaria para obtener un objeto de esta
	 * clase a partir del DATA_HEADER_ID
	 * 
	 * @param dataHeaderId
	 * @return
	 */
	public String getSelectFromDataHeaderId(int dataHeaderId) {
		select = "select * from " + TABLA + " where DATA_HEADER_ID='" + dataHeaderId + "'  AND SENT_REQUESTS.IS_DELETED = 0";
		return select;
	}
	
	/**
	 * Método que devuelve la query necesaria para obtener un objeto de esta
	 * clase a partir del SENT_REQUEST_PK_ID
	 * 
	 * @param sentRequestPkId
	 * @return
	 */
	public String getSelectFromSentRequestPkId(int sentRequestPkId) {
		select = "select * from " + TABLA + " where SENT_REQUEST_PK_ID='" + sentRequestPkId + "'  AND SENT_REQUESTS.IS_DELETED = 0";
		return select;
	}
	
	/**
	 * Método que devuelve la query necesaria para obtener un objeto de esta
	 * clase a partir del REQUEST_NUMBER
	 * 
	 * @param request_number
	 * @return
	 */
	public String getSelectFromRequestNumber(String requestNumber) {
		select = "select * from " + TABLA + " where REQUEST_NUMBER='" + requestNumber + "'  AND SENT_REQUESTS.IS_DELETED = 0";
		return select;
	}
	
	/**
	 * Método que devuelve la query para recuperar aquellas peticiones que petenezcan a un mandamiento dado.
	 * @param warrantPkId
	 * @return
	 */
	public String getSelectFromWarrantPkId(int warrantPkId){
		select =" select "+ TABLA+".* FROM "+TABLA+" INNER JOIN DATA_HEADERS ON DATA_HEADERS.DATA_HEADER_ID="+
				TABLA+".DATA_HEADER_ID WHERE DATA_HEADERS.WARRANT_ID ="+ warrantPkId + "  AND SENT_REQUESTS.IS_DELETED = 0";	
		
		return select;
	}
	
	public String getSelectFromWarrantWithPermPkId(int warrantPkId){
		select =" select "+ TABLA+".* FROM "+TABLA+" INNER JOIN DATA_HEADERS ON DATA_HEADERS.DATA_HEADER_ID="+
				TABLA+".DATA_HEADER_ID AND DATA_HEADERS.WARRANT_ID ="+ warrantPkId + "  AND SENT_REQUESTS.IS_DELETED = 0"+
				" INNER JOIN "+UserReqPermissionsDAO.TABLA+" "+UserReqPermissionsDAO.ALIAS+" ON "+UserReqPermissionsDAO.ALIAS+".HI_REQUEST_ID = "+SentRequestsDAO.ALIAS+".SENT_REQUEST_PK_ID"+
				" AND "+UserReqPermissionsDAO.ALIAS+".VISIBILITY = "+Constants.VISIBILITY_YES+" AND "+UserReqPermissionsDAO.ALIAS+".MODULE_REQ_ID = "+AuditConstants.HIA_MODULE;	
		
		return select;
	}
	
	/**
	 * Método para obtener la query para contar el numero de peticiones, teniendo en cuenta los filtros que se quieren aplicar
	 * 
	 * @return
	 */
	public String getSelectCountSentRequestsForGrid(Vector<FiltroRDHI> filtros,  ADUsersBean user, String groupList) {
		select = "select REQUEST_STATUS.*, WARRANTS.WARRANT_PK_ID, WARRANTS.WARRANT_ID_XML, WARRANTS.PROCEDURE_NUMBER, WARRANTS.NUM_REF_INTERNA, SENT_REQUESTS.*, CSPS.CSP_ALIAS, CSPS.CSP_SHOW, INPUT_FIELDS.INPUT_FIELD_VALUE " +
				", (CASE WHEN INPUT_FIELD_ADDR_INF.STREET_NAME IS NOT NULL THEN INPUT_FIELD_ADDR_INF.STREET_NAME  || ', '  || TOWNS.TOWN_NAME END ) AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_ADDRESS
				+", (CASE WHEN INPUT_FIELD_COORDINATES.LONGITUDE IS NOT NULL THEN (INPUT_FIELD_COORDINATES.LONGITUDE  || '-' || INPUT_FIELD_COORDINATES.LATITUDE || '/'  || INPUT_FIELD_COORDINATES.MAP_DATUM  || '/'  || INPUT_FIELD_COORDINATES.AZIMUTH) END ) AS "+InputFieldsConstants.RDHI_ALIAS_FIELD_COORDINATES
				+", (CASE WHEN INPUT_FIELD_NUM_SERIE.DEVICE_ID_TYPE IS NOT NULL THEN   (INPUT_FIELD_NUM_SERIE.DEVICE_ID_TYPE || ':' || INPUT_FIELD_NUM_SERIE.TELEPHONY_DEVICE_ID) END ) AS "	+InputFieldsConstants.RDHI_ALIAS_FIELD_DEVICETYPE
				+", (CASE WHEN INPUT_FIELD_IP_PORT.IP_V4_BINARY_ADD IS NOT NULL THEN   (INPUT_FIELD_IP_PORT.IP_V4_BINARY_ADD || ':' || INPUT_FIELD_IP_PORT.PORT_NUMBER) END ) AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_IPV4
				+", (CASE WHEN INPUT_FIELD_IP_PORT.IP_V6_BINARY_ADD IS NOT NULL THEN  (INPUT_FIELD_IP_PORT.IP_V6_BINARY_ADD  || ':' || INPUT_FIELD_IP_PORT.PORT_NUMBER) END ) AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_IPV6
				+", (CASE WHEN INPUT_FIELD_IP_PORT.IP_TEXT_ADD IS NOT NULL THEN (INPUT_FIELD_IP_PORT.IP_TEXT_ADD   || ':' || INPUT_FIELD_IP_PORT.PORT_NUMBER) END )  AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_IPTEXT
				+", (CASE WHEN INPUT_FIELD_NAMES.FIRSTNAME IS NOT NULL THEN (INPUT_FIELD_NAMES.FIRSTNAME  || ' '|| INPUT_FIELD_NAMES.SURNAME) END ) AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_NAME
				+", (CASE WHEN INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_TYPE IS NOT NULL THEN (INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_TYPE || '-'|| INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_DOCUMENT) END ) AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_AUTH
				+", (CASE WHEN INPUT_FIELD_TELEPHONY.INPUT_FIELD_NUMBER IS NOT NULL THEN (INPUT_FIELD_TELEPHONY.INPUT_FIELD_NUMBER)   END ) AS " + InputFieldsConstants.RHDI_ALIAS_FIELD_TELEPHONY
				+", (CASE WHEN INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_METHOD_NUM IS NOT NULL THEN  (INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_METHOD_NUM  || '-'|| INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_AMOUNT || '-' || INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_DATE) END )  AS "+InputFieldsConstants.RDHI_ALIAS_FIELD_PAYMENTS
				+", FLOW_STATES.FLOW_STATE_SHOW, CATALOGUE_REQUESTS.IN_FIELD_TYPE_ID from "+ TABLA 
				
				+ " LEFT OUTER JOIN DATA_HEADERS ON "+ TABLA +".DATA_HEADER_ID = DATA_HEADERS.DATA_HEADER_ID"
				+ " LEFT OUTER JOIN CSPS ON DATA_HEADERS.CSP_ID = CSPS.CSP_ID"
				+ " LEFT OUTER JOIN WARRANTS ON DATA_HEADERS.WARRANT_ID = WARRANTS.WARRANT_PK_ID"
				+ " LEFT OUTER JOIN INPUT_FIELDS ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELDS.INPUT_FIELD_ID"
				+ " LEFT OUTER JOIN INPUT_FIELD_ADDR_INF ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELD_ADDR_INF.INPUT_FIELD_ADD_INF_ID"
				+ " LEFT OUTER JOIN TOWNS ON INPUT_FIELD_ADDR_INF.TOWN_CODE = TOWNS.TOWN_CODE_XML"
				+ " LEFT OUTER JOIN INPUT_FIELD_COORDINATES ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELD_COORDINATES.INPUT_FIELD_COORD_ID"
				+ " LEFT OUTER JOIN INPUT_FIELD_NUM_SERIE ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELD_NUM_SERIE.INPUT_FIELD_NUM_SERIE_ID"
				+ " LEFT OUTER JOIN INPUT_FIELD_IP_PORT ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELD_IP_PORT.INPUT_FIELD_IP_PORT_ID"
				+ " LEFT OUTER JOIN INPUT_FIELD_NAMES ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELD_NAMES.INPUT_FIELD_NAME_ID"				
				+ " LEFT OUTER JOIN INPUT_FIELD_AUTH_INF ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_ID"
				+ " LEFT OUTER JOIN INPUT_FIELD_PAYMENTS ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_ID"
				+ " LEFT OUTER JOIN INPUT_FIELD_TELEPHONY ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELD_TELEPHONY.INPUT_FIELD_TELEPHONY_ID"
				+ " LEFT OUTER JOIN CATALOGUE_REQUESTS ON "+ TABLA +".CR_ID = CATALOGUE_REQUESTS.CR_ID"
				+ " LEFT OUTER JOIN FLOW_STATES ON "+ TABLA +".FLOW_STATE_ID = FLOW_STATES.FLOW_STATE_ID"
				+ " LEFT OUTER JOIN (SELECT SENT_REQUEST_ID, MAX(GET_STATUS_REQUEST_ID) GET_STATUS_REQUEST_ID FROM GET_STATUS_REQUESTS GROUP BY SENT_REQUEST_ID) GSR ON SENT_REQUESTS.SENT_REQUEST_PK_ID = GSR.SENT_REQUEST_ID"
				+ " LEFT OUTER JOIN (SELECT GET_STATUS_REQUEST_ID, REQUEST_STATUS_ID FROM GET_STATUS_REQUESTS) GSR2 ON GSR.GET_STATUS_REQUEST_ID = GSR2.GET_STATUS_REQUEST_ID"
				+ " LEFT OUTER JOIN REQUEST_STATUS ON GSR2.REQUEST_STATUS_ID = REQUEST_STATUS.REQUEST_STATUS_ID"
				
				+" LEFT JOIN USER_REQ_PERMISSIONS ON USER_REQ_PERMISSIONS.USER_NAME = '"+ user.getUSER_NAME() + "'" 
		      	+" AND SENT_REQUESTS.sent_request_pk_id = USER_REQ_PERMISSIONS.hi_request_id "
			    +" AND USER_REQ_PERMISSIONS.module_req_id = "+AuditConstants.HIA_MODULE;
//			    +" AND SENT_REQUESTS.IS_DELETED = 0";
		

		//Anadimos la lista de grupos que puede ver el usuario
		select += " WHERE (( " + CustomUserGroupDAO.userGroupsQueryBuilder(groupList,TABLA) + " ) AND";
		
		select += " (USER_REQ_PERMISSIONS.USER_NAME IS NULL OR USER_REQ_PERMISSIONS.USER_NAME = '"+user.getUSER_NAME()+"') "
		        +" AND (USER_REQ_PERMISSIONS.VISIBILITY IS NULL OR USER_REQ_PERMISSIONS.VISIBILITY ="+Constants.VISIBILITY_YES+") "
		        +" OR (USER_REQ_PERMISSIONS.USER_NAME ='"+user.getUSER_NAME()+"' AND USER_REQ_PERMISSIONS.VISIBILITY ="+Constants.VISIBILITY_YES+") ) ";
		//
		select += " AND SENT_REQUESTS.IS_DELETED = 0";
		//
		if(filtros!=null && !filtros.isEmpty())
		{
			select+= getFiltro(filtros);
		}
		
		if(filtros!=null && !filtros.isEmpty())
		{
			select = select.replaceFirst("select", "select * from (select ");
			select+=") where 1=1 ";
			select+= getFiltroInputField(filtros);
		}
		
		select = "SELECT COUNT(*) FROM (" + select + ")";
		
		log.infoLog("getSelectCountSentRequestsForGrid(): "+select);
		return select;
	}

	/**
	 * Método para obtener la query para cargar los datos de las peticiones para mostrarlas en el grid
	 * 
	 * @return
	 */
	public String getSelectSentRequestsForGrid(int inicio, int numRegistros, String sort, String dir, Vector<FiltroRDHI> filtros, ADUsersBean user, String groupList) {
		/*
		 * LEFT OUTER JOIN (SELECT SENT_REQUEST_ID, MAX(GET_STATUS_REQUEST_ID) GET_STATUS_REQUEST_ID FROM GET_STATUS_REQUESTS GROUP BY SENT_REQUEST_ID) GSR 
		 * ON SENT_REQUESTS.SENT_REQUEST_ID = GSR.SENT_REQUEST_ID
		 * 		Se hace join de la tabla SENT_REQUESTS con la fila de la tabla GET_STATUS_REQUESTS con el GET_STATUS_REQUEST_ID más alto (obtenemos GET_STATUS_REQUEST_ID de la ultima solicitud de estado realizada por cada SENT_REQUEST_ID)
		 * 
		 * LEFT OUTER JOIN (SELECT GET_STATUS_REQUEST_ID, REQUEST_STATUS_ID FROM GET_STATUS_REQUESTS) GSR2 
		 * ON GSR.GET_STATUS_REQUEST_ID = GSR2.GET_STATUS_REQUEST_ID
		 * 		Se hace join para obtener REQUEST_STATUS_ID correspondiente a la solicitud de estado obtenida antes (GSR.GET_STATUS_REQUEST_ID)
		 * 
		 * LEFT OUTER JOIN * para obtener la informacion que se quiere mostrar en el grid
		 */
		/**********************************************************************************************/
		select = "select REQUEST_STATUS.*, WARRANTS.WARRANT_PK_ID, WARRANTS.WARRANT_ID_XML, WARRANTS.PROCEDURE_NUMBER, WARRANTS.ORIGINAL_WARRANT_DATE, WARRANTS.NUM_REF_INTERNA, WARRANTS.WARRANT_CREATION_DATE, WARRANTS.WARRANT_DOCUMENT_DATE , SENT_REQUESTS.*, CSPS.CSP_ALIAS, CSPS.CSP_SHOW, CSPS.CSP_ID, CSPS.CSP_STANDARD, CSPS.CSP_HOST_ALIAS, " +
				"INPUT_FIELDS.INPUT_FIELD_VALUE, INPUT_FIELD_TYPES.IN_FIELD_TYPE_VALUE, INPUT_FIELD_TYPES.IN_FIELD_TYPE_SHOW ,CATALOGUE_REQUESTS.REQ_RSP_DATA_TYPE_ID,CATALOGUE_REQUESTS.CR_PREALTA, CATALOGUE_REQUESTS.CATALOGUE_REQUEST_SHOW, HI_STATES.HI_STATE_SHOW, PRIORITIES.PRIORITY_DESC " +
				", (CASE WHEN INPUT_FIELD_ADDR_INF.STREET_NAME IS NOT NULL THEN INPUT_FIELD_ADDR_INF.STREET_NAME  || ', '  || TOWNS.TOWN_NAME END ) AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_ADDRESS
				+", (CASE WHEN INPUT_FIELD_COORDINATES.LONGITUDE IS NOT NULL THEN (INPUT_FIELD_COORDINATES.LONGITUDE  || '-' || INPUT_FIELD_COORDINATES.LATITUDE || '/' || INPUT_FIELD_COORDINATES.MAP_DATUM || '/' || INPUT_FIELD_COORDINATES.AZIMUTH) END ) AS "+InputFieldsConstants.RDHI_ALIAS_FIELD_COORDINATES
				+", (CASE WHEN INPUT_FIELD_NUM_SERIE.DEVICE_ID_TYPE IS NOT NULL THEN   (INPUT_FIELD_NUM_SERIE.DEVICE_ID_TYPE || ':' || INPUT_FIELD_NUM_SERIE.TELEPHONY_DEVICE_ID) END ) AS "	+InputFieldsConstants.RDHI_ALIAS_FIELD_DEVICETYPE
				+", (CASE WHEN INPUT_FIELD_IP_PORT.IP_V4_BINARY_ADD IS NOT NULL THEN   (INPUT_FIELD_IP_PORT.IP_V4_BINARY_ADD || ':' || INPUT_FIELD_IP_PORT.PORT_NUMBER) END ) AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_IPV4
				+", (CASE WHEN INPUT_FIELD_IP_PORT.IP_V6_BINARY_ADD IS NOT NULL THEN  (INPUT_FIELD_IP_PORT.IP_V6_BINARY_ADD  || ':' || INPUT_FIELD_IP_PORT.PORT_NUMBER) END ) AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_IPV6
				+", (CASE WHEN INPUT_FIELD_IP_PORT.IP_TEXT_ADD IS NOT NULL THEN (INPUT_FIELD_IP_PORT.IP_TEXT_ADD   || ':' || INPUT_FIELD_IP_PORT.PORT_NUMBER) END )  AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_IPTEXT
				+", (CASE WHEN INPUT_FIELD_NAMES.FIRSTNAME IS NOT NULL THEN (INPUT_FIELD_NAMES.FIRSTNAME  || ' '|| INPUT_FIELD_NAMES.SURNAME) END ) AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_NAME
				+", (CASE WHEN INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_TYPE IS NOT NULL THEN (INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_TYPE || '-'|| INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_DOCUMENT) END ) AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_AUTH
				+", (CASE WHEN INPUT_FIELD_TELEPHONY.INPUT_FIELD_NUMBER IS NOT NULL THEN (INPUT_FIELD_TELEPHONY.INPUT_FIELD_NUMBER)   END ) AS " + InputFieldsConstants.RHDI_ALIAS_FIELD_TELEPHONY
				+", (CASE WHEN INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_METHOD_NUM IS NOT NULL THEN  (INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_METHOD_NUM  || '-'|| INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_AMOUNT || '-' || INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_DATE) END )  AS "+InputFieldsConstants.RDHI_ALIAS_FIELD_PAYMENTS
				
				
				+", FLOW_STATES.FLOW_STATE_SHOW, CATALOGUE_REQUESTS.IN_FIELD_TYPE_ID from "+ TABLA
				
				+ " LEFT OUTER JOIN DATA_HEADERS ON "+ TABLA +".DATA_HEADER_ID = DATA_HEADERS.DATA_HEADER_ID"
				+ " LEFT OUTER JOIN CSPS ON DATA_HEADERS.CSP_ID = CSPS.CSP_ID"
				+ " LEFT OUTER JOIN WARRANTS ON DATA_HEADERS.WARRANT_ID = WARRANTS.WARRANT_PK_ID"
				+ " LEFT OUTER JOIN INPUT_FIELDS ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELDS.INPUT_FIELD_ID"
				+ " LEFT OUTER JOIN INPUT_FIELD_ADDR_INF ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELD_ADDR_INF.INPUT_FIELD_ADD_INF_ID"
				+ " LEFT OUTER JOIN TOWNS ON INPUT_FIELD_ADDR_INF.TOWN_CODE = TOWNS.TOWN_CODE_XML"
				+ " LEFT OUTER JOIN INPUT_FIELD_COORDINATES ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELD_COORDINATES.INPUT_FIELD_COORD_ID"
				+ " LEFT OUTER JOIN INPUT_FIELD_NUM_SERIE ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELD_NUM_SERIE.INPUT_FIELD_NUM_SERIE_ID"
				+ " LEFT OUTER JOIN INPUT_FIELD_IP_PORT ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELD_IP_PORT.INPUT_FIELD_IP_PORT_ID"
				+ " LEFT OUTER JOIN INPUT_FIELD_NAMES ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELD_NAMES.INPUT_FIELD_NAME_ID"				
				+ " LEFT OUTER JOIN INPUT_FIELD_AUTH_INF ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_ID"
				+ " LEFT OUTER JOIN INPUT_FIELD_PAYMENTS ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_ID"
				+ " LEFT OUTER JOIN INPUT_FIELD_TELEPHONY ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELD_TELEPHONY.INPUT_FIELD_TELEPHONY_ID"
				+ " LEFT OUTER JOIN CATALOGUE_REQUESTS ON "+ TABLA +".CR_ID = CATALOGUE_REQUESTS.CR_ID"
				+ " INNER JOIN INPUT_FIELD_TYPES ON INPUT_FIELD_TYPES.IN_FIELD_TYPE_ID = CATALOGUE_REQUESTS.IN_FIELD_TYPE_ID"
				+ " LEFT OUTER JOIN FLOW_STATES ON "+ TABLA +".FLOW_STATE_ID = FLOW_STATES.FLOW_STATE_ID"
				+ " LEFT OUTER JOIN (SELECT SENT_REQUEST_ID, MAX(GET_STATUS_REQUEST_ID) GET_STATUS_REQUEST_ID FROM GET_STATUS_REQUESTS GROUP BY SENT_REQUEST_ID) GSR ON SENT_REQUESTS.SENT_REQUEST_PK_ID = GSR.SENT_REQUEST_ID"
				+ " LEFT OUTER JOIN (SELECT GET_STATUS_REQUEST_ID, REQUEST_STATUS_ID FROM GET_STATUS_REQUESTS) GSR2 ON GSR.GET_STATUS_REQUEST_ID = GSR2.GET_STATUS_REQUEST_ID"
				+ " LEFT OUTER JOIN REQUEST_STATUS ON GSR2.REQUEST_STATUS_ID = REQUEST_STATUS.REQUEST_STATUS_ID"
				+ " LEFT OUTER JOIN HI_STATES ON HI_STATES.HI_STATE_ID = SENT_REQUESTS.RDHI_STATE"
				+ " LEFT OUTER JOIN PRIORITIES ON PRIORITIES.PRIORITY_ID = SENT_REQUESTS.PRIORITY_ID" 
//				+ " LEFT OUTER JOIN USERS ON USERS.USER_NAME = SENT_REQUESTS.USER_NAME"
				
				+" LEFT JOIN USER_REQ_PERMISSIONS ON USER_REQ_PERMISSIONS.USER_NAME = '"+ user.getUSER_NAME() + "'" 
		      	+" AND SENT_REQUESTS.sent_request_pk_id = USER_REQ_PERMISSIONS.hi_request_id "
			    +" AND USER_REQ_PERMISSIONS.module_req_id = "+AuditConstants.HIA_MODULE;
//			    +" AND SENT_REQUESTS.IS_DELETED = 0";
				
		//Anadimos la lista de grupos que puede ver el usuario
		select += " WHERE (( " + CustomUserGroupDAO.userGroupsQueryBuilder(groupList,TABLA) + " ) AND";
		
		select+= " (USER_REQ_PERMISSIONS.USER_NAME IS NULL OR USER_REQ_PERMISSIONS.USER_NAME = '"+user.getUSER_NAME()+"') "
		        +" AND (USER_REQ_PERMISSIONS.VISIBILITY IS NULL OR USER_REQ_PERMISSIONS.VISIBILITY ="+Constants.VISIBILITY_YES+") "
		        +" OR (USER_REQ_PERMISSIONS.USER_NAME ='"+user.getUSER_NAME()+"' AND USER_REQ_PERMISSIONS.VISIBILITY ="+Constants.VISIBILITY_YES+") )";

		//
		select += " AND SENT_REQUESTS.IS_DELETED = 0";
		//
		if(filtros!=null && !filtros.isEmpty())
		{
			select+= getFiltro(filtros);
		}
		
		//Eliminamos "select" para poder crear la consulta para paginar y ordenada por la columna recibida
		//Se añade select * from (select row_number() over (ORDER BY *) as seqnum, para poder ordenar las peticiones correctamente
		if(inicio >= 0 && numRegistros > 0 && !sort.isEmpty() && !dir.isEmpty())
		{
			select = select.replaceFirst("select", "select * from (select row_number() over (ORDER BY "+sort+" "+dir+") as seqnum,"); 
			select += ") ";
		}
		
		//aNadimos los filtros para los inputFields
		if(filtros!=null && !filtros.isEmpty())
		{
			select = select.replaceFirst("select", "select * from (select ");
			select+=" where 1=1 ";
			select+= getFiltroInputField(filtros);
			select+= ")";
		}
		
//		//terminamos el select para la paginacion
//		if(filtros!=null && !filtros.isEmpty())
//		{
//			//select = select.replaceFirst("select", "select * from (select row_number() over (ORDER BY "+sort+" "+dir+") as seqnum,"); 
//			select += "and seqnum > "+inicio+" AND seqnum <= "+numRegistros+")";
//		}
//		else
//		{
//			select += "where seqnum > "+inicio+" AND seqnum <= "+numRegistros;
//		}
		select += "where seqnum > "+inicio+" AND seqnum <= "+numRegistros;
		
		log.infoLog("getSelectSentRequestsForGrid(): "+select);
		return select;
	}
	
	/**
 	 * Método utilizado para generar el filtro de la consulta dado el Vector con todos los filtros..
 	 * @return
 	 */

 	private String getFiltroInputField(Vector filtros){

 		String ret=new String();
 		for(int i=0; i<filtros.size(); i++){
 			FiltroRDHI filtro = (FiltroRDHI)filtros.get(i);
 			String filterName = filtro.getNombre();
 			//Caso especial para filtrar desde el grid por input Field
 			//No se pone INPUT_FIELD_VALUE para poner un and en el primer caso
 			//INPUT_FIELD_VALUE siempre es el primer filtro que se aNade 
			if (InputFieldsConstants.RDHI_ALIAS_FIELD_ADDRESS.equals(filterName)
					|| InputFieldsConstants.RDHI_ALIAS_FIELD_COORDINATES.equals(filterName)
					|| InputFieldsConstants.RDHI_ALIAS_FIELD_DEVICETYPE.equals(filterName)
					|| InputFieldsConstants.RDHI_ALIAS_FIELD_IPV4.equals(filterName)
					|| InputFieldsConstants.RDHI_ALIAS_FIELD_IPV6.equals(filterName)
					|| InputFieldsConstants.RDHI_ALIAS_FIELD_IPTEXT.equals(filterName)
					|| InputFieldsConstants.RDHI_ALIAS_FIELD_NAME.equals(filterName)
					|| InputFieldsConstants.RDHI_ALIAS_FIELD_PAYMENTS.equals(filterName)
					|| InputFieldsConstants.RDHI_ALIAS_FIELD_AUTH.equals(filterName)
					|| InputFieldsConstants.RHDI_ALIAS_FIELD_TELEPHONY.equals(filterName)) 			{
 				ret+=" or ";
 				ret+=filtro.convertToString("oracle");
 			}
 			else if (InputFieldsConstants.RDHI_ALIAS_FIELD_GENERIC.equals(filterName))
 			{
 				//Para los casos en los que se filtre por varios campos en el grid y uno de ellos sea el inputField
 				ret+=" and ";
 				ret+=filtro.convertToString("oracle");
 			}
 		}

 		return ret;


 	}
	
	public CustomSentRequestsBean toBean() throws RdhiDAOException {
		try {
			CustomSentRequestsBean obj = new CustomSentRequestsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException(
					"Error al obtener datos de CustomSentRequestsBean");
		}
	}

	public String getREQUEST_STATUS_SHOW() {
		return REQUEST_STATUS_SHOW;
	}

	public void setREQUEST_STATUS_SHOW(String rEQUEST_STATUS_SHOW) {
		REQUEST_STATUS_SHOW = rEQUEST_STATUS_SHOW;
	}
	
	public String getSentRequestsCountByInputFieldIdFilter(int inputFieldId){		
		
		String filter =  " where INPUT_FIELD_ID='" + inputFieldId + "'";
		log.infoLog("getSentRequestsCountByInputFieldIdFilter(): "+filter);
		return filter;
	}
	
	public String getSentRequestsCountByAttachmentIdFilter(int attachmentId){
		String filter = " where ADDITIONAL_ATTACHMENT_ID='" + attachmentId + "'";
		log.infoLog("getSentRequestsCountByAttachmentIdFilter(): "+filter);
		return filter;
	}
	
	public String getQueryUpdateRequestsDiligPrev(int newDiligPrevId, int warrantId){
		
		String query =" UPDATE "+ TABLA +" SET DILIG_PREV_ID = "+ newDiligPrevId +
					" WHERE SENT_REQUEST_PK_ID IN (SELECT SENT_REQUESTS.SENT_REQUEST_PK_ID "+
					" FROM "+ TABLA +" JOIN DATA_HEADERS ON "+ TABLA +".REQUEST_NUMBER = DATA_HEADERS.REQUEST_NUMBER "+
					" WHERE DATA_HEADERS.WARRANT_ID ="+ warrantId +" AND SENT_REQUESTS.IS_DELETED = 0)";
		log.infoLog("getQueryUpdateRequestsDiligPrev(): "+query);
		return query;
	}
	
	public String getUpdateRDHIStateSendRequests(int warrantId){
		
		String query = "UPDATE SENT_REQUESTS SET RDHI_STATE = "+ Constants.SENT_TO_CSP + " WHERE RDHI_STATE = " +
		Constants.CONFIRMED + " AND REQUEST_NUMBER IN (SELECT SENT_REQUESTS.REQUEST_NUMBER FROM SENT_REQUESTS "+
		" JOIN DATA_HEADERS ON SENT_REQUESTS.REQUEST_NUMBER = DATA_HEADERS.REQUEST_NUMBER WHERE DATA_HEADERS.WARRANT_ID "+
		" = " + warrantId+ " AND SENT_REQUESTS.IS_DELETED = 0)";
		
		log.infoLog("getUpdateRDHIStateSendRequests(): "+query);
		return query;
	}
	
	public String getUpdatePathByRequestNumber(String request_Number,String filePath, String fileName){
		
		String query = "UPDATE SENT_REQUESTS SET" +
				" FILEPATH = '"+ filePath +"',"+
				" FILENAME = '"+ fileName +"'"+
			" WHERE REQUEST_NUMBER = '"+request_Number+"'";
		
		log.infoLog("getUpdateAfterSendSendRequests(): "+query);
		return query;
	}
	
	public String getUpdateAfterSendSendRequests(String request_Number,String filePath){
		
		String query = "UPDATE SENT_REQUESTS SET" +
				" RDHI_STATE = "+ Constants.SENT_TO_CSP +","+
				" FLOW_STATE_ID = "+ Constants.SENT_STATE +","+
				" FILEPATH = '"+ filePath +"'," +
				" CO001_PROCESS_ID = " + Constants.CO001_SENT + 
			" WHERE REQUEST_NUMBER = '"+request_Number+"'";
		
		log.infoLog("getUpdateAfterSendSendRequests(): "+query);
		return query;
	}
	/**
	 * Método para borrar de forma logica un registro. De esta forma los datos permanecen en BBDD pero el usuario no los visualizara.
	 * 0002397: Borrado lógico
	 * @param request_Number
	 * @return
	 */
	public String getUpdateAfterPetitionIsDeleted(String request_Number){
		
		String query = "UPDATE SENT_REQUESTS SET IS_DELETED = 1 WHERE REQUEST_NUMBER = '"+request_Number+"'";
		
		log.infoLog("getUpdateAfterPetitionIsDeleted(): "+query);
		return query;
	}
	
	/**
	 * Método que devuelve la query para actualizar la columna ORIGINAL_WARRANT_DATE de la tabla SENT_REQUESTS
	 * @param originalWarrantDate
	 * @param warrantPkId
	 * @param cspId
	 * @return
	 */
	public String getMarkOriginalWarrantHiA(String originalWarrantDate, int warrantPkId, int cspId){

		String query = "UPDATE (SELECT ORIGINAL_WARRANT_DATE FROM SENT_REQUESTS" +
				" INNER JOIN DATA_HEADERS ON SENT_REQUESTS.DATA_HEADER_ID = DATA_HEADERS.DATA_HEADER_ID" +				
				" WHERE DATA_HEADERS.WARRANT_ID = "+warrantPkId+" AND DATA_HEADERS.CSP_ID ="+ cspId +
				") SET ORIGINAL_WARRANT_DATE ='"+originalWarrantDate+"'";

		log.infoLog("getMarkOriginalWarrantHiA(): "+query);
		return query;
	}
	
	/**
	 * Método que devuelve la query para comprobar si hay peticiones HIA con el original del mandamiento recibido.
	 * @param warrantPkId
	 * @param cspId
	 * @return
	 */
	public String getOriginalWarrantDateHiA(int warrantPkId, int cspId){

		String query = "SELECT SENT_REQUESTS.* FROM SENT_REQUESTS INNER JOIN DATA_HEADERS"+
				" ON SENT_REQUESTS.DATA_HEADER_ID = DATA_HEADERS.DATA_HEADER_ID"+
				" WHERE DATA_HEADERS.WARRANT_ID = "+warrantPkId+" AND DATA_HEADERS.CSP_ID ="+cspId+" AND ROWNUM = 1  AND SENT_REQUESTS.IS_DELETED = 0";

		log.infoLog("getOriginalWarrantDateHiA(): "+query);
		return query;
	}
	
	/**
	 * Método que devuelve la query para comprobar si hay peticiones HIA con el original del mandamiento recibido.
	 * @param warrantPkId
	 * @param cspId
	 * @return
	 */
	public String getCountBeforeRequestIdsByRequestNumber(String request_Number){

		String query = "SELECT * FROM SENT_REQUESTS WHERE SENT_REQUESTS.before_request_id = '" + request_Number + "' and SENT_REQUESTS.IS_DELETED = 0";

		log.infoLog("getOriginalWarrantDateHiA(): "+query);
		return query;
	}
	
	public String getSelectSentRequestsForWarrantModule (int inicio, int numRegistros, String sort, String dir, Vector<FiltroRDHI> filtros, ADUsersBean user, String groupList) {
		
		/**********************************************************************************************/
		select = "select REQUEST_STATUS.*, WARRANTS.WARRANT_PK_ID, WARRANTS.WARRANT_ID_XML, WARRANTS.PROCEDURE_NUMBER, WARRANTS.ORIGINAL_WARRANT_DATE, WARRANTS.NUM_REF_INTERNA, WARRANTS.WARRANT_CREATION_DATE, WARRANTS.WARRANT_DOCUMENT_DATE , SENT_REQUESTS.*, CSPS.CSP_ALIAS, CSPS.CSP_SHOW, CSPS.CSP_ID, CSPS.CSP_STANDARD,  CSPS.CSP_HOST_ALIAS, " +
				"INPUT_FIELDS.INPUT_FIELD_VALUE, INPUT_FIELD_TYPES.IN_FIELD_TYPE_VALUE, INPUT_FIELD_TYPES.IN_FIELD_TYPE_SHOW ,CATALOGUE_REQUESTS.CR_PREALTA, CATALOGUE_REQUESTS.CATALOGUE_REQUEST_SHOW,CATALOGUE_REQUESTS.REQ_RSP_DATA_TYPE_ID, HI_STATES.HI_STATE_SHOW, PRIORITIES.PRIORITY_DESC " +
				", (CASE WHEN INPUT_FIELD_ADDR_INF.STREET_NAME IS NOT NULL THEN INPUT_FIELD_ADDR_INF.STREET_NAME  || ', '  || TOWNS.TOWN_NAME END ) AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_ADDRESS
				+", (CASE WHEN INPUT_FIELD_COORDINATES.LONGITUDE IS NOT NULL THEN (INPUT_FIELD_COORDINATES.LONGITUDE  || '-' || INPUT_FIELD_COORDINATES.LATITUDE || '/'  || INPUT_FIELD_COORDINATES.MAP_DATUM  || '/'  || INPUT_FIELD_COORDINATES.AZIMUTH) END ) AS "+InputFieldsConstants.RDHI_ALIAS_FIELD_COORDINATES
				+", (CASE WHEN INPUT_FIELD_NUM_SERIE.DEVICE_ID_TYPE IS NOT NULL THEN   (INPUT_FIELD_NUM_SERIE.DEVICE_ID_TYPE || ':' || INPUT_FIELD_NUM_SERIE.TELEPHONY_DEVICE_ID) END ) AS "	+InputFieldsConstants.RDHI_ALIAS_FIELD_DEVICETYPE
				+", (CASE WHEN INPUT_FIELD_IP_PORT.IP_V4_BINARY_ADD IS NOT NULL THEN   (INPUT_FIELD_IP_PORT.IP_V4_BINARY_ADD || ':' || INPUT_FIELD_IP_PORT.PORT_NUMBER) END ) AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_IPV4
				+", (CASE WHEN INPUT_FIELD_IP_PORT.IP_V6_BINARY_ADD IS NOT NULL THEN  (INPUT_FIELD_IP_PORT.IP_V6_BINARY_ADD  || ':' || INPUT_FIELD_IP_PORT.PORT_NUMBER) END ) AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_IPV6
				+", (CASE WHEN INPUT_FIELD_IP_PORT.IP_TEXT_ADD IS NOT NULL THEN (INPUT_FIELD_IP_PORT.IP_TEXT_ADD   || ':' || INPUT_FIELD_IP_PORT.PORT_NUMBER) END )  AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_IPTEXT
				+", (CASE WHEN INPUT_FIELD_NAMES.FIRSTNAME IS NOT NULL THEN (INPUT_FIELD_NAMES.FIRSTNAME  || ' '|| INPUT_FIELD_NAMES.SURNAME) END ) AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_NAME
				+", (CASE WHEN INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_TYPE IS NOT NULL THEN (INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_TYPE || '-'|| INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_DOCUMENT) END ) AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_AUTH
				+", (CASE WHEN INPUT_FIELD_TELEPHONY.INPUT_FIELD_NUMBER IS NOT NULL THEN (INPUT_FIELD_TELEPHONY.INPUT_FIELD_NUMBER)   END ) AS " + InputFieldsConstants.RHDI_ALIAS_FIELD_TELEPHONY
				+", (CASE WHEN INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_METHOD_NUM IS NOT NULL THEN  (INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_METHOD_NUM  || '-'|| INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_AMOUNT || '-' || INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_DATE) END )  AS "+InputFieldsConstants.RDHI_ALIAS_FIELD_PAYMENTS
				+", FLOW_STATES.FLOW_STATE_SHOW, CATALOGUE_REQUESTS.IN_FIELD_TYPE_ID from "+ TABLA
				
				+ " LEFT OUTER JOIN DATA_HEADERS ON "+ TABLA +".DATA_HEADER_ID = DATA_HEADERS.DATA_HEADER_ID"
				+ " LEFT OUTER JOIN CSPS ON DATA_HEADERS.CSP_ID = CSPS.CSP_ID"
				+ " LEFT OUTER JOIN WARRANTS ON DATA_HEADERS.WARRANT_ID = WARRANTS.WARRANT_PK_ID"
				+ " LEFT OUTER JOIN INPUT_FIELDS ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELDS.INPUT_FIELD_ID"
				+ " LEFT OUTER JOIN INPUT_FIELD_ADDR_INF ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELD_ADDR_INF.INPUT_FIELD_ADD_INF_ID"
				+ " LEFT OUTER JOIN TOWNS ON INPUT_FIELD_ADDR_INF.TOWN_CODE = TOWNS.TOWN_CODE_XML"
				+ " LEFT OUTER JOIN INPUT_FIELD_COORDINATES ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELD_COORDINATES.INPUT_FIELD_COORD_ID"
				+ " LEFT OUTER JOIN INPUT_FIELD_NUM_SERIE ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELD_NUM_SERIE.INPUT_FIELD_NUM_SERIE_ID"
				+ " LEFT OUTER JOIN INPUT_FIELD_IP_PORT ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELD_IP_PORT.INPUT_FIELD_IP_PORT_ID"
				+ " LEFT OUTER JOIN INPUT_FIELD_NAMES ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELD_NAMES.INPUT_FIELD_NAME_ID"				
				+ " LEFT OUTER JOIN INPUT_FIELD_AUTH_INF ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_ID"
				+ " LEFT OUTER JOIN INPUT_FIELD_PAYMENTS ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_ID"
				+ " LEFT OUTER JOIN INPUT_FIELD_TELEPHONY ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELD_TELEPHONY.INPUT_FIELD_TELEPHONY_ID"
				+ " LEFT OUTER JOIN CATALOGUE_REQUESTS ON "+ TABLA +".CR_ID = CATALOGUE_REQUESTS.CR_ID"
				+ " INNER JOIN INPUT_FIELD_TYPES ON INPUT_FIELD_TYPES.IN_FIELD_TYPE_ID = CATALOGUE_REQUESTS.IN_FIELD_TYPE_ID"
				+ " LEFT OUTER JOIN FLOW_STATES ON "+ TABLA +".FLOW_STATE_ID = FLOW_STATES.FLOW_STATE_ID"
				+ " LEFT OUTER JOIN (SELECT SENT_REQUEST_ID, MAX(GET_STATUS_REQUEST_ID) GET_STATUS_REQUEST_ID FROM GET_STATUS_REQUESTS GROUP BY SENT_REQUEST_ID) GSR ON SENT_REQUESTS.SENT_REQUEST_PK_ID = GSR.SENT_REQUEST_ID"
				+ " LEFT OUTER JOIN (SELECT GET_STATUS_REQUEST_ID, REQUEST_STATUS_ID FROM GET_STATUS_REQUESTS) GSR2 ON GSR.GET_STATUS_REQUEST_ID = GSR2.GET_STATUS_REQUEST_ID"
				+ " LEFT OUTER JOIN REQUEST_STATUS ON GSR2.REQUEST_STATUS_ID = REQUEST_STATUS.REQUEST_STATUS_ID"
				+ " LEFT OUTER JOIN HI_STATES ON HI_STATES.HI_STATE_ID = SENT_REQUESTS.RDHI_STATE"
				+ " LEFT OUTER JOIN PRIORITIES ON PRIORITIES.PRIORITY_ID = SENT_REQUESTS.PRIORITY_ID" 
//				+ " LEFT OUTER JOIN USERS ON USERS.USER_NAME = SENT_REQUESTS.USER_NAME"
				
				+" LEFT JOIN USER_REQ_PERMISSIONS ON USER_REQ_PERMISSIONS.USER_NAME = '"+ user.getUSER_NAME() + "'" 
		      	+" AND SENT_REQUESTS.sent_request_pk_id = USER_REQ_PERMISSIONS.hi_request_id "
			    +" AND USER_REQ_PERMISSIONS.module_req_id = "+AuditConstants.HIA_MODULE;
//			    +" AND SENT_REQUESTS.IS_DELETED = 0  ";
				
		
		//Anadimos la lista de grupos que puede ver el usuario
		select += " WHERE (( " + CustomUserGroupDAO.userGroupsQueryBuilder(groupList,TABLA) + " ) AND";
		//TODO TAREA 70 Excel de MM.
				
		select+= " (USER_REQ_PERMISSIONS.USER_NAME IS NULL OR USER_REQ_PERMISSIONS.USER_NAME = '"+user.getUSER_NAME()+"') "
		        +" AND (USER_REQ_PERMISSIONS.VISIBILITY IS NULL OR USER_REQ_PERMISSIONS.VISIBILITY ="+Constants.VISIBILITY_YES+") "
		        +" OR (USER_REQ_PERMISSIONS.USER_NAME ='"+user.getUSER_NAME()+"' AND USER_REQ_PERMISSIONS.VISIBILITY ="+Constants.VISIBILITY_YES+") ";
				 
		select += " ) AND SENT_REQUESTS.IS_DELETED = 0 ";
		if(filtros!=null && !filtros.isEmpty())
		{
			select+= getFiltro(filtros);
		}
		
		//Eliminamos "select" para poder crear la consulta para paginar y ordenada por la columna recibida
		//Se añade select * from (select row_number() over (ORDER BY *) as seqnum, para poder ordenar las peticiones correctamente
		if(inicio >= 0 && numRegistros > 0 && !sort.isEmpty() && !dir.isEmpty())
		{
			select = select.replaceFirst("select", "select * from (select row_number() over (ORDER BY "+sort+" "+dir+") as seqnum,"); 
			select += ") ";
		}
		
		//aNadimos los filtros para los inputFields
		if(filtros!=null && !filtros.isEmpty())
		{
			select = select.replaceFirst("select", "select * from (select ");
			select+=" where 1=1 ";
			select+= getFiltroInputField(filtros);
		}
		
		//terminamos el select para la paginacion
		if(filtros!=null && !filtros.isEmpty())
		{
			//select = select.replaceFirst("select", "select * from (select row_number() over (ORDER BY "+sort+" "+dir+") as seqnum,"); 
			select += "and seqnum > "+inicio+" AND seqnum <= "+numRegistros+")";
		}
		else
		{
			select += "where seqnum > "+inicio+" AND seqnum <= "+numRegistros;
		}
		
		log.infoLog("getSelectSentRequestsForWarrantModule(): "+select);
		return select;
		
	}
	
public String getSelectCountSentRequestsForWarrantModule (int inicio, int numRegistros, String sort, String dir, Vector<FiltroRDHI> filtros, ADUsersBean user, String groupList) {
		/**********************************************************************************************/
		select = "select REQUEST_STATUS.*, WARRANTS.WARRANT_PK_ID, WARRANTS.WARRANT_ID_XML, WARRANTS.ORIGINAL_WARRANT_DATE, WARRANTS.PROCEDURE_NUMBER, WARRANTS.NUM_REF_INTERNA, WARRANTS.WARRANT_CREATION_DATE, WARRANTS.WARRANT_DOCUMENT_DATE , SENT_REQUESTS.*, CSPS.CSP_ALIAS, CSPS.CSP_SHOW, CSPS.CSP_ID, CSPS.CSP_STANDARD, CSPS.CSP_HOST_ALIAS, " +
			"INPUT_FIELDS.INPUT_FIELD_VALUE, INPUT_FIELD_TYPES.IN_FIELD_TYPE_VALUE, INPUT_FIELD_TYPES.IN_FIELD_TYPE_SHOW ,CATALOGUE_REQUESTS.REQ_RSP_DATA_TYPE_ID, HI_STATES.HI_STATE_SHOW, PRIORITIES.PRIORITY_DESC " +
			", (CASE WHEN INPUT_FIELD_ADDR_INF.STREET_NAME IS NOT NULL THEN INPUT_FIELD_ADDR_INF.STREET_NAME  || ', '  || TOWNS.TOWN_NAME END ) AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_ADDRESS
			+", (CASE WHEN INPUT_FIELD_COORDINATES.LONGITUDE IS NOT NULL THEN (INPUT_FIELD_COORDINATES.LONGITUDE  || '-' || INPUT_FIELD_COORDINATES.LATITUDE || '/'  || INPUT_FIELD_COORDINATES.MAP_DATUM  || '/'  || INPUT_FIELD_COORDINATES.AZIMUTH) END ) AS "+InputFieldsConstants.RDHI_ALIAS_FIELD_COORDINATES
			+", (CASE WHEN INPUT_FIELD_NUM_SERIE.DEVICE_ID_TYPE IS NOT NULL THEN   (INPUT_FIELD_NUM_SERIE.DEVICE_ID_TYPE || ':' || INPUT_FIELD_NUM_SERIE.TELEPHONY_DEVICE_ID) END ) AS "	+InputFieldsConstants.RDHI_ALIAS_FIELD_DEVICETYPE
			+", (CASE WHEN INPUT_FIELD_IP_PORT.IP_V4_BINARY_ADD IS NOT NULL THEN   (INPUT_FIELD_IP_PORT.IP_V4_BINARY_ADD || ':' || INPUT_FIELD_IP_PORT.PORT_NUMBER) END ) AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_IPV4
			+", (CASE WHEN INPUT_FIELD_IP_PORT.IP_V6_BINARY_ADD IS NOT NULL THEN  (INPUT_FIELD_IP_PORT.IP_V6_BINARY_ADD  || ':' || INPUT_FIELD_IP_PORT.PORT_NUMBER) END ) AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_IPV6
			+", (CASE WHEN INPUT_FIELD_IP_PORT.IP_TEXT_ADD IS NOT NULL THEN (INPUT_FIELD_IP_PORT.IP_TEXT_ADD   || ':' || INPUT_FIELD_IP_PORT.PORT_NUMBER) END )  AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_IPTEXT
			+", (CASE WHEN INPUT_FIELD_NAMES.FIRSTNAME IS NOT NULL THEN (INPUT_FIELD_NAMES.FIRSTNAME  || ' '|| INPUT_FIELD_NAMES.SURNAME) END ) AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_NAME
			+", (CASE WHEN INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_TYPE IS NOT NULL THEN (INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_TYPE || '-'|| INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_DOCUMENT) END ) AS " +InputFieldsConstants.RDHI_ALIAS_FIELD_AUTH
			+", (CASE WHEN INPUT_FIELD_TELEPHONY.INPUT_FIELD_NUMBER IS NOT NULL THEN (INPUT_FIELD_TELEPHONY.INPUT_FIELD_NUMBER)   END ) AS " + InputFieldsConstants.RHDI_ALIAS_FIELD_TELEPHONY
			+", (CASE WHEN INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_METHOD_NUM IS NOT NULL THEN  (INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_METHOD_NUM  || '-'|| INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_AMOUNT || '-' || INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_DATE) END )  AS "+InputFieldsConstants.RDHI_ALIAS_FIELD_PAYMENTS
			+", FLOW_STATES.FLOW_STATE_SHOW, CATALOGUE_REQUESTS.IN_FIELD_TYPE_ID from "+ TABLA
			
			+ " LEFT OUTER JOIN DATA_HEADERS ON "+ TABLA +".DATA_HEADER_ID = DATA_HEADERS.DATA_HEADER_ID"
			+ " LEFT OUTER JOIN CSPS ON DATA_HEADERS.CSP_ID = CSPS.CSP_ID"
			+ " LEFT OUTER JOIN WARRANTS ON DATA_HEADERS.WARRANT_ID = WARRANTS.WARRANT_PK_ID"
			+ " LEFT OUTER JOIN INPUT_FIELDS ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELDS.INPUT_FIELD_ID"
			+ " LEFT OUTER JOIN INPUT_FIELD_ADDR_INF ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELD_ADDR_INF.INPUT_FIELD_ADD_INF_ID"
			+ " LEFT OUTER JOIN TOWNS ON INPUT_FIELD_ADDR_INF.TOWN_CODE = TOWNS.TOWN_CODE_XML"
			+ " LEFT OUTER JOIN INPUT_FIELD_COORDINATES ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELD_COORDINATES.INPUT_FIELD_COORD_ID"
			+ " LEFT OUTER JOIN INPUT_FIELD_NUM_SERIE ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELD_NUM_SERIE.INPUT_FIELD_NUM_SERIE_ID"
			+ " LEFT OUTER JOIN INPUT_FIELD_IP_PORT ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELD_IP_PORT.INPUT_FIELD_IP_PORT_ID"
			+ " LEFT OUTER JOIN INPUT_FIELD_NAMES ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELD_NAMES.INPUT_FIELD_NAME_ID"				
			+ " LEFT OUTER JOIN INPUT_FIELD_AUTH_INF ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELD_AUTH_INF.INPUT_FIELD_AUTH_INF_ID"
			+ " LEFT OUTER JOIN INPUT_FIELD_PAYMENTS ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELD_PAYMENTS.INPUT_FIELD_PAYMENT_ID"
			+ " LEFT OUTER JOIN INPUT_FIELD_TELEPHONY ON "+ TABLA +".INPUT_FIELD_ID = INPUT_FIELD_TELEPHONY.INPUT_FIELD_TELEPHONY_ID"
			+ " LEFT OUTER JOIN CATALOGUE_REQUESTS ON "+ TABLA +".CR_ID = CATALOGUE_REQUESTS.CR_ID"
			+ " INNER JOIN INPUT_FIELD_TYPES ON INPUT_FIELD_TYPES.IN_FIELD_TYPE_ID = CATALOGUE_REQUESTS.IN_FIELD_TYPE_ID"
			+ " LEFT OUTER JOIN FLOW_STATES ON "+ TABLA +".FLOW_STATE_ID = FLOW_STATES.FLOW_STATE_ID"
			+ " LEFT OUTER JOIN (SELECT SENT_REQUEST_ID, MAX(GET_STATUS_REQUEST_ID) GET_STATUS_REQUEST_ID FROM GET_STATUS_REQUESTS GROUP BY SENT_REQUEST_ID) GSR ON SENT_REQUESTS.SENT_REQUEST_PK_ID = GSR.SENT_REQUEST_ID"
			+ " LEFT OUTER JOIN (SELECT GET_STATUS_REQUEST_ID, REQUEST_STATUS_ID FROM GET_STATUS_REQUESTS) GSR2 ON GSR.GET_STATUS_REQUEST_ID = GSR2.GET_STATUS_REQUEST_ID"
			+ " LEFT OUTER JOIN REQUEST_STATUS ON GSR2.REQUEST_STATUS_ID = REQUEST_STATUS.REQUEST_STATUS_ID"
			+ " LEFT OUTER JOIN HI_STATES ON HI_STATES.HI_STATE_ID = SENT_REQUESTS.RDHI_STATE"
			+ " LEFT OUTER JOIN PRIORITIES ON PRIORITIES.PRIORITY_ID = SENT_REQUESTS.PRIORITY_ID" 
//			+ " LEFT OUTER JOIN USERS ON USERS.USER_NAME = SENT_REQUESTS.USER_NAME"
			
			+" LEFT JOIN USER_REQ_PERMISSIONS ON USER_REQ_PERMISSIONS.USER_NAME = '"+ user.getUSER_NAME() + "'" 
	      	+" AND SENT_REQUESTS.sent_request_pk_id = USER_REQ_PERMISSIONS.hi_request_id "
		    +" AND USER_REQ_PERMISSIONS.module_req_id = "+AuditConstants.HIA_MODULE;
//		    +" AND SENT_REQUESTS.IS_DELETED = 0  ";
				
		
		//Anadimos la lista de grupos que puede ver el usuario
		select += " WHERE (( " + CustomUserGroupDAO.userGroupsQueryBuilder(groupList,TABLA) + " ) AND";
		//TODO TAREA 70 Excel de MM.
				/*
		select+= " (USER_REQ_PERMISSIONS.USER_NAME IS NULL OR USER_REQ_PERMISSIONS.USER_NAME = '"+user.getUSER_NAME()+"') "
		        +" AND (USER_REQ_PERMISSIONS.VISIBILITY IS NULL OR USER_REQ_PERMISSIONS.VISIBILITY ="+Constants.VISIBILITY_YES+") "
		        +" OR (USER_REQ_PERMISSIONS.USER_NAME ='"+user.getUSER_NAME()+"' AND USER_REQ_PERMISSIONS.VISIBILITY ="+Constants.VISIBILITY_YES+") ";*/
		
		select +=" SENT_REQUESTS.IS_DELETED = 0 )";
		if(filtros!=null && !filtros.isEmpty())
		{
			select+= getFiltro(filtros);
		}
		
		if(filtros!=null && !filtros.isEmpty())
		{
			select = select.replaceFirst("select", "select * from (select ");
			select+=") where 1=1 ";
			select+= getFiltroInputField(filtros);
		}
		
		select = "SELECT COUNT(*) FROM (" + select + ")";
		
		log.infoLog("getSelectCountSentRequestsForWarrantModule(): "+select);
		return select;
		
	}
	
	/**
	 * Método que verifica si es la última peticion del Mandamiento Judicial
	 * @param warrantPkId
	 * @return
	 */
	public String checkIfIsLastPetitionConfirmed(int warrantPkId){
		
		select = "  select SENT_REQUESTS.* from SENT_REQUESTS " +
				" left join DATA_HEADERS on SENT_REQUESTS.DATA_HEADER_ID = DATA_HEADERS.DATA_HEADER_ID " +
				" left join WARRANTS on DATA_HEADERS.WARRANT_ID = WARRANTS.WARRANT_PK_ID where WARRANTS.WARRANT_PK_ID = '" + warrantPkId + "' " +
				"and (SENT_REQUESTS.RDHI_STATE = " + Constants.REJECTED + " or SENT_REQUESTS.RDHI_STATE < " + Constants.CONFIRMED + ")" +
						"and SENT_REQUESTS.IS_DELETED = 0";
		
		
		return select;
	}
	
	public String updateEditUserOnExitQuery(String userName){
		
		String update ="UPDATE SENT_REQUESTS set EDITING_USER_NAME = '' " +
				", RDHI_STATE = "+Constants.SENT_TO_ADMIN+" WHERE EDITING_USER_NAME = '"+userName+"' AND RDHI_STATE = "+Constants.EDITING ;
				
		return update;
	}
	/**
	 * Query para actualizar el codigo de grupo de las peticiones relativas a un mandamiento.
	 * @param codGrupo
	 * @param warrantId
	 * @return
	 */
	//public String getQueryUpdateRequestsCodGrupo(String codGrupo, int warrantId){
	public String getQueryUpdateRequestsCodGrupo(String codGrupo, int warrantId, int ADHNodeId){
		
		String query =" UPDATE "+ TABLA +" SET COD_GRUPO = '"+ codGrupo + "' , AD_H_NODE_ID = "+ADHNodeId+
					" WHERE SENT_REQUEST_PK_ID IN (SELECT SENT_REQUESTS.SENT_REQUEST_PK_ID "+
					" FROM "+ TABLA +" JOIN DATA_HEADERS ON "+ TABLA +".REQUEST_NUMBER = DATA_HEADERS.REQUEST_NUMBER "+
					" WHERE DATA_HEADERS.WARRANT_ID ="+ warrantId +" AND SENT_REQUESTS.IS_DELETED = 0)";
		log.infoLog("getQueryUpdateRequestsCodGrupo(): "+query);
		return query;
	}
	
	/**
	 * Método que verifica cuantas peticiones 
	 * @param userName
	 * @return
	 */
	public String getRejectRequests(int warrantId){
		
		String select =" select * from  " +
				"SENT_REQUESTS " +
				"left join DATA_HEADERS on SENT_REQUESTS.DATA_HEADER_ID = DATA_HEADERS.DATA_HEADER_ID " +
				"left join WARRANTS on DATA_HEADERS.WARRANT_ID = WARRANTS.WARRANT_PK_ID " +
				"where WARRANTS.WARRANT_PK_ID = '" + warrantId + "' and SENT_REQUESTS.RDHI_STATE = '" + Constants.REJECTED + "' and SENT_REQUESTS.IS_DELETED = 0";
				
		return select;
	}
	
	/**
	 * Método que verifica cuantas peticiones HIA tiene el Mandamiento Judicial
	 * @param warrantPkId
	 * @return
	 */
	public String getSentRequestsFromWarrantPkId(int warrantPkId) {
		
		String select = " select * from  SENT_REQUESTS " +
				"left join DATA_HEADERS on SENT_REQUESTS.DATA_HEADER_ID = DATA_HEADERS.DATA_HEADER_ID " +
				"left join WARRANTS on DATA_HEADERS.WARRANT_ID = WARRANTS.WARRANT_PK_ID " +
				"where WARRANTS.WARRANT_PK_ID = '" + warrantPkId + "' and SENT_REQUESTS.IS_DELETED = 0 ";
		
		return select;
	}
	/**
	 * Método para desbloquear la hi1 request
	 * @param userName
	 * @return
	 */
	public String getUpdateReleaseEditingUserQuery(String userName){
		
		select = "UPDATE SENT_REQUESTS SET EDITING_USER_NAME = '' WHERE SENT_REQUEST_PK_ID = '"+this.getSENT_REQUEST_PK_ID()+"' AND EDITING_USER_NAME = '"+userName+"'";
		return select;		
	}
	
	public String getUpdateProcessIdFromReqNumberQuery(int processId, String reqNumber){
		String query = "UPDATE SENT_REQUESTS SET CO001_PROCESS_ID=" + processId + " where REQUEST_NUMBER='" + reqNumber + "'";
		return query;	
	}
	
	public String getUpdateProcessIdFromReqPkIdQuery(int processId, int reqPkId){
		String query = "UPDATE SENT_REQUESTS SET CO001_PROCESS_ID=" + processId + " where SENT_REQUEST_PK_ID=" + reqPkId + " ";
		return query;	
	}
	
	
	/**
	 * Metodo que devuelve la query para actualizar el campo CO001_PROCESS_ID de las peticiones de HIA
	 * @param warrantPkId
	 * @param rdhiStateId
	 * @param previousProcessId
	 * @param newProcessId
	 * @return
	 */
	public String getUpdateSentRequestsCO001ProcessIdFromWarrantPkId(int warrantPkId, int rdhiStateId, int previousProcessId, int newProcessId) {
		
		String query = "UPDATE "+TABLA+" SET CO001_PROCESS_ID = "+newProcessId+" WHERE REQUEST_NUMBER IN "+ 
						"(SELECT REQUEST_NUMBER FROM DATA_HEADERS WHERE WARRANT_ID = "+warrantPkId+") "+ 
						" AND RDHI_STATE = "+rdhiStateId+" AND CO001_PROCESS_ID = "+previousProcessId;
		return query;
	}
	
	
	/**
	 * Metodo que devuelve la query para obtener los datos de las peticiones asociadas a un mandamiento
	 * 
	 * @param warrantPkId
	 * @param rdhiState
	 * @param processId
	 * @return
	 */
	public String getRequestsByStateFromWarrantPkId(int warrantPkId, int rdhiState, int processId) {
		String query = "SELECT * FROM "+TABLA+
						" LEFT JOIN DATA_HEADERS ON SENT_REQUESTS.DATA_HEADER_ID = DATA_HEADERS.DATA_HEADER_ID" +
						" LEFT JOIN WARRANTS ON DATA_HEADERS.WARRANT_ID = WARRANTS.WARRANT_PK_ID" +
						" WHERE WARRANTS.WARRANT_PK_ID = "+warrantPkId+" AND "+TABLA+".RDHI_STATE = "+rdhiState+ 
						" AND "+TABLA+".CO001_PROCESS_ID = "+processId+" AND SENT_REQUESTS.IS_DELETED = 0 ";
		
		return query;
	}
	
	
	/**
	 * Metodo que devuelve la query para obtener las peticiones de un mandamiento que pueden ser confirmadas
	 * 
	 * @param warrantPkId
	 * @return
	 */
	public String getSentRequestsToConfirmFromWarrantPkId(int warrantPkId) {
		
		String query = " SELECT * FROM  "+TABLA+
				" LEFT JOIN DATA_HEADERS ON "+TABLA+".DATA_HEADER_ID = DATA_HEADERS.DATA_HEADER_ID" +
				" LEFT JOIN WARRANTS ON DATA_HEADERS.WARRANT_ID = WARRANTS.WARRANT_PK_ID" +
				" WHERE WARRANTS.WARRANT_PK_ID = "+warrantPkId+" AND "+TABLA+".RDHI_STATE IN (3, 4)" +
				" AND "+TABLA+".IS_DELETED = 0";
		
		return query;
	}
	
	
	/**
	 * Metodo que devuelve la query para hacer un rollback completo a una peticion
	 * 
	 * @param requestPkIdList
	 * @return
	 */
	public String getRollbackRequestFromPkId(int requestPkId) {
		String query = "UPDATE "+TABLA+" SET RDHI_STATE = 3, FILEPATH = '', CO001_PROCESS_ID = 0  WHERE SENT_REQUEST_PK_ID = "+requestPkId;
		return query;
	}
	
	
	/**
	 * Método que se encarga de ejecutar el procedimiento almacenado definido en BBDD que devolverá el  SENT_REQUEST_PK_ID
	 * de una petición pendiente de firmar y la actualizará a procesando.
	 * 
	 * @return
	 * @throws SQLException
	 * @throws RdhiManagerException 
	 */	 
	public int executeProcedureReturnHiaPkIdToSignature() throws RdhiDAOException, SQLException,RdhiManagerException {
		
		Connection con = null;
		CallableStatement callableStatement = null;
		int sentReqPkId = 0;
		int rdhiId = 0;
		//Declaramos el procedimiento almacenado al que vamos a llamar y los parámetros correspondientes.
		String updateDataheaderCall = Constants.PROC_RETURN_HIA_PK_ID_TO_SIGNATURE;

		try {
			if(con==null){
				con = getBDP().getConnection(rdhiId);
            }
			
			callableStatement = con.prepareCall(updateDataheaderCall);

			callableStatement.setInt("p1", 0);
			
			callableStatement.registerOutParameter("P_SENT_REQUEST_PK_ID", java.sql.Types.NUMERIC);
			//Ejcutamos el procedimiento almacenado
			callableStatement.execute();

			sentReqPkId = callableStatement.getInt("P_SENT_REQUEST_PK_ID");
			return sentReqPkId;

		} catch (SQLException sqlE) {

			logError.errorLog(this.getClass(), sqlE.getMessage(), sqlE);
			throw new RdhiManagerException(sqlE.getMessage());

		} finally {
			SQLException ex1 = null;
			SQLException ex2 = null;
			if (callableStatement != null) {
				try {
					callableStatement.close();
				} catch (SQLException e) {
					ex1 = e;
				}
			}

			if (con != null) {
				try {
					con.close();
				} catch (SQLException e) {
					ex2 = e;
				}
			}
			if(ex1 != null) {
				logError.errorLog(this.getClass(), ex1.getMessage(), ex1);
				throw ex1;
			}
			if(ex2 != null) {
				logError.errorLog(this.getClass(), ex2.getMessage(), ex2);
				throw ex2;
			}
		}
	}
	
	/**
	 * Método que se encarga de ejecutar el procedimiento almacenado definido en BBDD que devolverá el  SENT_REQUEST_PK_ID
	 * de una petición pendiente de enviar en un mandamiento y la actualizará a procesando.
	 * 
	 * @return
	 * @throws SQLException
	 * @throws RdhiManagerException 
	 */	 
	public int executeProcedureReturnHiaPkIdToSend(int warrantPkId) throws RdhiDAOException, SQLException,RdhiManagerException {
		
		Connection con = null;
		CallableStatement callableStatement = null;
		int sentReqPkId = 0;
		int rdhiId = 0;
		//Declaramos el procedimiento almacenado al que vamos a llamar y los parámetros correspondientes.
		String updateDataheaderCall = Constants.PROC_RETURN_HIA_PK_ID_TO_SEND;

		try {
			if(con==null){
				con = getBDP().getConnection(rdhiId);
            }
			
			callableStatement = con.prepareCall(updateDataheaderCall);

			callableStatement.setInt("P_WARRANT_PK_ID", warrantPkId);
			
			callableStatement.registerOutParameter("P_SENT_REQUEST_PK_ID", java.sql.Types.NUMERIC);
			//Ejcutamos el procedimiento almacenado
			callableStatement.execute();

			sentReqPkId = callableStatement.getInt("P_SENT_REQUEST_PK_ID");
			return sentReqPkId;

		} catch (SQLException sqlE) {

			logError.errorLog(this.getClass(), sqlE.getMessage(), sqlE);
			throw new RdhiManagerException(sqlE.getMessage());

		} finally {
			SQLException ex1 = null;
			SQLException ex2 = null;
			if (callableStatement != null) {
				try {
					callableStatement.close();
				} catch (SQLException e) {
					ex1 = e;
				}
			}

			if (con != null) {
				try {
					con.close();
				} catch (SQLException e) {
					ex2 = e;
				}
			}
			if(ex1 != null) {
				logError.errorLog(this.getClass(), ex1.getMessage(), ex1);
				throw ex1;
			}
			if(ex2 != null) {
				logError.errorLog(this.getClass(), ex2.getMessage(), ex2);
				throw ex2;
			}
		}
	}
	
	
	/**
	 * Query para actualizar el adjunto del mandamiento de las peticiones.
	 * @return
	 */
	public String updateRequestWarrantAttQuery(int warrantPkId, int warrantAttchId) {
		return " UPDATE ( " +
				" SELECT sReq.WARRANT_ATTACHMENT_ID " +
				" FROM SENT_REQUESTS sReq " +
				" join DATA_HEADERS dh on sReq.DATA_HEADER_ID = dh.data_header_id " + 
				" and dh.WARRANT_ID = "+warrantPkId+" ) " +
				" SET WARRANT_ATTACHMENT_ID = "+warrantAttchId+" " ;
	}
	
}
