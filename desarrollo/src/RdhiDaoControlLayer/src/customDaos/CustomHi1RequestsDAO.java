package customDaos;

import hibernateDaos.Hi1RequestsDAO;
import hibernateDaos.HiIntegrationStatesDAO;
import hibernateDaos.UserReqPermissionsDAO;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;
import java.util.Vector;

import org.apache.commons.beanutils.BeanUtils;

import utilities.ADUtiles;
import utilities.FiltroHI1;
import utilities.Utiles;
import utilities.constants.ApiConstants;
import utilities.constants.AuditConstants;
import utilities.constants.Constants;
import utilities.constants.Hi1Constants;
import adBeans.ADUsersBean;
import customBeans.CustomHi1RequestsBean;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class CustomHi1RequestsDAO extends Hi1RequestsDAO {
	
	private static final long serialVersionUID = 1L;
	public static final String TABLA = "HI1_REQUESTS";
	public static final String ALIAS = "hi1_requests";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}
	
	private int HI1_REQUEST_PK_ID;
	private int WARRANT_ATTACHMENT_ID;
	private String USER_NAME;
	private String CSP_MESSAGE;
	private String LIID;
	private String WARRANT_CREATION_DATE;
	private String WARRANT_DOCUMENT_DATE;
	private String ORIGINAL_WARRANT_DATE;
	private int INPUT_FIELD_ID;
	private String NUM_REF_INTERNA;
	private int CSP_ID;
	private String CSP_ALIAS;
	private String CSP_SHOW;
	private int CSP_STANDARD;
	private String COD_GRUPO;
	private String COMMENTS_TO_ADMIN;
	private int INTERCEPTION_MODE_ID;
	private int DELIVERY_AUDIO_TYPE_ID;
	private int HI1_PRIORITY_ID;
	private String HI1_PRIORITY_DESC;
	private int HI1_FILE_TYPE_ID;
	private String HI1_FILE_TYPE_DESC;
	private int NETWORK_ID;
	private String PROCEDURE_NUMBER;
	private String WARRANT_ID_XML;
	private int WARRANT_ID;
	private String REJECTION_CAUSE;
	private int HI_STATE_ID;
	private String HI_STATE_SHOW;
	private String CREATION_DATE;
	private String START_DATE;
	private String END_DATE;
	private String INPUT_FIELD_VALUE;
	private int INTERCEPTION_CRITERIA_ID;
	private int INPUT_FIELD_TYPE_ID;
	private String INPUT_FIELD_TYPE_VALUE;
	private String HI1_REQUEST_TYPE_NAME;
	private int HI1_REQUEST_TYPE_ID;
	private String START_HOUR;
	private String END_HOUR;
	private int CR_ID;
	private String CR_SHOW;
	private int CSP_STATUS_ID;
	private int WMS_STATUS_ID;
	private int MC_STATUS_ID;
	private String LEA_ALIAS;
	private int API_STATUS_ID;
	private String CSP_STATUS_SHOW;
	private String WMS_STATUS_SHOW;
	private String MC_STATUS_SHOW;
	private int HI1_ROOT_ID;
	private int ROOT_MONITORING_STATE;
	private int ROOT_RECEPTION_STATE;
	private int CO001_PROCESS_ID;
	
	public int getHI1_REQUEST_PK_ID(){
		return HI1_REQUEST_PK_ID;
	}
	
	public void setHI1_REQUEST_PK_ID(int hI1_REQUEST_PK_ID){
		HI1_REQUEST_PK_ID = hI1_REQUEST_PK_ID;
	}
	
	public int getWARRANT_ATTACHMENT_ID(){
		return WARRANT_ATTACHMENT_ID;
	}
	
	public void setWARRANT_ATTACHMENT_ID(int wARRANT_ATTACHMENT_ID){
		WARRANT_ATTACHMENT_ID = wARRANT_ATTACHMENT_ID;
	}
	
	public String getUSER_NAME(){
		return USER_NAME;
	}
	
	public void setUSER_NAME(String uSER_NAME){
		USER_NAME = uSER_NAME;
	}
	
	public String getLIID(){
		return LIID;
	}

	public void setLIID(String lIID){
		LIID = lIID;
	}
	
	public String getWARRANT_CREATION_DATE() {
		return Utiles.esNulo(WARRANT_CREATION_DATE);
	}

	public void setWARRANT_CREATION_DATE(String wARRANT_CREATION_DATE) {
		this.WARRANT_CREATION_DATE = wARRANT_CREATION_DATE;
	}

	public String getORIGINAL_WARRANT_DATE() {
		return Utiles.esNulo(ORIGINAL_WARRANT_DATE);
	}

	public void setORIGINAL_WARRANT_DATE(String oRIGINAL_WARRANT_DATE) {
		this.ORIGINAL_WARRANT_DATE = oRIGINAL_WARRANT_DATE;
	}
	
	public int getINPUT_FIELD_ID(){
		return INPUT_FIELD_ID;
	}

	public void setINPUT_FIELD_ID(int iNPUT_FIELD_ID){
		INPUT_FIELD_ID = iNPUT_FIELD_ID;
	}
	
	public String getNUM_REF_INTERNA(){
		return Utiles.esNulo(NUM_REF_INTERNA);
	}
	
	public void setNUM_REF_INTERNA(String nUM_REF_INTERNA){
		this.NUM_REF_INTERNA = nUM_REF_INTERNA;
	}
	
	public int getCSP_ID(){
		return CSP_ID;
	}
	
	public void setCSP_ID(int cSP_ID){
		CSP_ID = cSP_ID;
	}
	
	public String getCSP_ALIAS(){
		return CSP_ALIAS;
	}
	
	public void setCSP_ALIAS(String cSP_ALIAS){
		CSP_ALIAS = cSP_ALIAS;
	}
	
	public String getCSP_SHOW(){
		return CSP_SHOW;
	}
	
	public void setCSP_SHOW(String cSP_SHOW){
		CSP_SHOW = cSP_SHOW;
	}
	
	public int getCSP_STANDARD() {
		return CSP_STANDARD;
	}

	public void setCSP_STANDARD(int cSP_STANDARD) {
		CSP_STANDARD = cSP_STANDARD;
	}
	
	public String getCOD_GRUPO(){
		return COD_GRUPO;
	}
	
	public void setCOD_GRUPO(String cOD_GRUPO){
		COD_GRUPO = cOD_GRUPO;
	}
	
	public String getCOMMENTS_TO_ADMIN(){
		return COMMENTS_TO_ADMIN;
	}
	
	public void setCOMMENTS_TO_ADMIN(String cOMMENTS_TO_ADMIN){
		COMMENTS_TO_ADMIN = cOMMENTS_TO_ADMIN;
	}
	
	public int getINTERCEPTION_MODE_ID(){
		return INTERCEPTION_MODE_ID;
	}
	
	public void setINTERCEPTION_MODE_ID(int iNTERCEPTION_MODE_ID){
		INTERCEPTION_MODE_ID = iNTERCEPTION_MODE_ID;
	}
	
	public int getDELIVERY_AUDIO_TYPE_ID(){
		return DELIVERY_AUDIO_TYPE_ID;
	}
	
	public void setDELIVERY_AUDIO_TYPE_ID(int dELIVERY_AUDIO_TYPE_ID){
		DELIVERY_AUDIO_TYPE_ID = dELIVERY_AUDIO_TYPE_ID;
	}
	
	public int getHI1_PRIORITY_ID(){
		return HI1_PRIORITY_ID;
	}
	
	public void setHI1_PRIORITY_ID(int hI1_PRIORITY_ID){
		HI1_PRIORITY_ID = hI1_PRIORITY_ID;
	}
	
	public String getHI1_PRIORITY_DESC(){
		return HI1_PRIORITY_DESC;
	}
	
	public void setHI1_PRIORITY_DESC(String hI1_PRIORITY_DESC){
		HI1_PRIORITY_DESC = hI1_PRIORITY_DESC;
	}
	
	public int getHI1_FILE_TYPE_ID(){
		return HI1_FILE_TYPE_ID;
	}
	
	public void setHI1_FILE_TYPE_ID(int hI1_FILE_TYPE_ID){
		HI1_FILE_TYPE_ID = hI1_FILE_TYPE_ID;
	}
	
	public String getHI1_FILE_TYPE_DESC(){
		return HI1_FILE_TYPE_DESC;
	}
	
	public void setHI1_FILE_TYPE_DESC(String hI1_FILE_TYPE_DESC){
		HI1_FILE_TYPE_DESC = hI1_FILE_TYPE_DESC;
	}
	
	public int getNETWORK_ID(){
		return NETWORK_ID;
	}
	
	public void setNETWORK_ID(int nETWORK_ID){
		NETWORK_ID = nETWORK_ID;
	}
	
	public String getPROCEDURE_NUMBER(){
		return PROCEDURE_NUMBER;
	}
	
	public void setPROCEDURE_NUMBER(String pROCEDURE_NUMBER){
		PROCEDURE_NUMBER = pROCEDURE_NUMBER;
	}
	
	public String getWARRANT_ID_XML(){
		return WARRANT_ID_XML;
	}
	
	public void setWARRANT_ID_XML(String wARRANT_ID_XML){
		WARRANT_ID_XML = wARRANT_ID_XML;
	}
	
	public int getWARRANT_ID(){
		return WARRANT_ID;
	}
	
	public void setWARRANT_ID(int wARRANT_ID){
		WARRANT_ID = wARRANT_ID;
	}
	
	public String getREJECTION_CAUSE(){
		return REJECTION_CAUSE;
	}
	
	public void setREJECTION_CAUSE(String rEJECTION_CAUSE){
		REJECTION_CAUSE = rEJECTION_CAUSE;
	}
	
	public int getHI_STATE_ID() {
		return HI_STATE_ID;
	}

	public void setHI_STATE_ID(int HI_STATE_ID) {
		this.HI_STATE_ID = HI_STATE_ID;
	}
	
	public String getHI_STATE_SHOW(){
		return HI_STATE_SHOW;
	}
	
	public void setHI_STATE_SHOW(String hI_STATE_SHOW){
		HI_STATE_SHOW = hI_STATE_SHOW;
	}
	
	public String getCREATION_DATE() {
		return Utiles.esNulo(CREATION_DATE);
	}
	
	public void setCREATION_DATE(String CREATION_DATE) {
		this.CREATION_DATE = CREATION_DATE;
	}
	
	public String getSTART_DATE() {
		return Utiles.esNulo(START_DATE);
	}
	
	public void setSTART_DATE(String START_DATE) {
		this.START_DATE = START_DATE;
	}
	
	public String getEND_DATE() {
		return Utiles.esNulo(END_DATE);
	}
	
	public void setEND_DATE(String END_DATE) {
		this.END_DATE = END_DATE;
	}
	
	public String getINPUT_FIELD_VALUE(){
		return INPUT_FIELD_VALUE;
	}
	
	public void setINPUT_FIELD_VALUE(String iNPUT_FIELD_VALUE){
		INPUT_FIELD_VALUE = iNPUT_FIELD_VALUE;
	}
	
	public int getINTERCEPTION_CRITERIA_ID(){
		return INTERCEPTION_CRITERIA_ID;
	}
	
	public void setINTERCEPTION_CRITERIA_ID(int iNTERCEPTION_CRITERIA_ID){
		INTERCEPTION_CRITERIA_ID = iNTERCEPTION_CRITERIA_ID;
	}
	
	public int getINPUT_FIELD_TYPE_ID(){
		return INPUT_FIELD_TYPE_ID;
	}
	
	public void setINPUT_FIELD_TYPE_ID (int iNPUT_FIELD_TYPE_ID){
		INPUT_FIELD_TYPE_ID = iNPUT_FIELD_TYPE_ID;
	}
	
	public String getINPUT_FIELD_TYPE_VALUE(){
		return INPUT_FIELD_TYPE_VALUE;
	}
	
	public void setINPUT_FIELD_TYPE_VALUE(String iNPUT_FIELD_TYPE_VALUE){
		INPUT_FIELD_TYPE_VALUE = iNPUT_FIELD_TYPE_VALUE;
	}
	
	public String getHI1_REQUEST_TYPE_NAME(){
		return HI1_REQUEST_TYPE_NAME;
	}
	
	public void setHI1_REQUEST_TYPE_NAME(String hI1_REQUEST_TYPE_NAME){
		HI1_REQUEST_TYPE_NAME = hI1_REQUEST_TYPE_NAME;
	}
	
	public int getHI1_REQUEST_TYPE_ID(){
		return HI1_REQUEST_TYPE_ID;
	}
	
	public void setHI1_REQUEST_TYPE_ID(int hI1_REQUEST_TYPE_ID){
		HI1_REQUEST_TYPE_ID = hI1_REQUEST_TYPE_ID;
	}
	
	public String getSTART_HOUR() {
		return Utiles.esNulo(START_HOUR);
	}

	public void setSTART_HOUR(String START_HOUR) {
		this.START_HOUR = START_HOUR;
	}

	public String getEND_HOUR() {
		return Utiles.esNulo(END_HOUR);
	}

	public void setEND_HOUR(String END_HOUR) {
		this.END_HOUR = END_HOUR;
	}
	
	public int getCR_ID(){
		return CR_ID;
	}
	
	public void setCR_ID(int cR_ID){
		CR_ID = cR_ID;
	}
	
	public String getCR_SHOW(){
		return CR_SHOW;
	}
	
	public void setCR_SHOW(String cR_SHOW){
		CR_SHOW = cR_SHOW;
	}
	
	public String getCSP_MESSAGE(){
		return CSP_MESSAGE;
	}
	
	public void setCSP_MESSAGE(String cSP_MESSAGE){
		CSP_MESSAGE = cSP_MESSAGE;
	}

	public int getCSP_STATUS_ID(){
		return CSP_STATUS_ID;
	}
	
	public void setCSP_STATUS_ID(int cSP_STATUS_ID){
		CSP_STATUS_ID = cSP_STATUS_ID;
	}
	
	public int getWMS_STATUS_ID(){
		return WMS_STATUS_ID;
	}
	
	public void setWMS_STATUS_ID(int wMS_STATUS_ID){
		WMS_STATUS_ID = wMS_STATUS_ID;
	}
	
	public int getMC_STATUS_ID(){
		return MC_STATUS_ID;
	}
	
	public void setMC_STATUS_ID(int mC_STATUS_ID){
		MC_STATUS_ID = mC_STATUS_ID;
	}
	
	public String getLEA_ALIAS(){
		return LEA_ALIAS;
	}
	
	public void setLEA_ALIAS(String lEA_ALIAS){
		LEA_ALIAS = lEA_ALIAS;
	}
	
	public int getAPI_STATUS_ID() {
		return API_STATUS_ID;
	}
	
	public void setAPI_STATUS_ID(int aPI_STATUS) {
		API_STATUS_ID = aPI_STATUS;
	}
	
	public String getCSP_STATUS_SHOW() {
		return CSP_STATUS_SHOW;
	}
	
	public void setCSP_STATUS_SHOW(String cSP_STATUS_SHOW) {
		CSP_STATUS_SHOW = cSP_STATUS_SHOW;
	}	
	
	public String getWMS_STATUS_SHOW() {
		return WMS_STATUS_SHOW;
	}

	public void setWMS_STATUS_SHOW(String wMS_STATUS_SHOW) {
		WMS_STATUS_SHOW = wMS_STATUS_SHOW;
	}
	
	public String getMC_STATUS_SHOW() {
		return MC_STATUS_SHOW;
	}

	public void setMC_STATUS_SHOW(String mC_STATUS_SHOW) {
		MC_STATUS_SHOW = mC_STATUS_SHOW;
	}
	
	public String getWARRANT_DOCUMENT_DATE() {
		return WARRANT_DOCUMENT_DATE;
	}

	public void setWARRANT_DOCUMENT_DATE(String wARRANT_DOCUMENT_DATE) {
		WARRANT_DOCUMENT_DATE = wARRANT_DOCUMENT_DATE;
	}

	public int getHI1_ROOT_ID() {
		return HI1_ROOT_ID;
	}

	public void setHI1_ROOT_ID(int hI1_ROOT_ID) {
		HI1_ROOT_ID = hI1_ROOT_ID;
	}

	/**
	 * @return the rOOT_MONITORING_STATE
	 */
	public int getROOT_MONITORING_STATE() {
		return ROOT_MONITORING_STATE;
	}

	/**
	 * @param rOOT_MONITORING_STATE the rOOT_MONITORING_STATE to set
	 */
	public void setROOT_MONITORING_STATE(int rOOT_MONITORING_STATE) {
		ROOT_MONITORING_STATE = rOOT_MONITORING_STATE;
	}

	/**
	 * @return the rOOT_RECEPTION_STATE
	 */
	public int getROOT_RECEPTION_STATE() {
		return ROOT_RECEPTION_STATE;
	}

	/**
	 * @param rOOT_RECEPTION_STATE the rOOT_RECEPTION_STATE to set
	 */
	public void setROOT_RECEPTION_STATE(int rOOT_RECEPTION_STATE) {
		ROOT_RECEPTION_STATE = rOOT_RECEPTION_STATE;
	}

	/**
	 * @return the cO001_PROCESS_ID
	 */
	public int getCO001_PROCESS_ID() {
		return CO001_PROCESS_ID;
	}

	/**
	 * @param cO001_PROCESS_ID the cO001_PROCESS_ID to set
	 */
	public void setCO001_PROCESS_ID(int cO001_PROCESS_ID) {
		CO001_PROCESS_ID = cO001_PROCESS_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			
			//Hacer el LOAD del GRID
			
			HI1_REQUEST_PK_ID = r.getInt("HI1_REQUEST_PK_ID");
			WARRANT_ATTACHMENT_ID = r.getInt("WARRANT_ATTACHMENT_ID");
			USER_NAME = r.getString("USER_NAME");
			LIID = r.getString("LIID");
			WARRANT_CREATION_DATE = r.getString("WARRANT_CREATION_DATE");
			WARRANT_DOCUMENT_DATE = r.getString("WARRANT_DOCUMENT_DATE");
			ORIGINAL_WARRANT_DATE = r.getString("ORIGINAL_WARRANT_DATE");
			INPUT_FIELD_ID = r.getInt("INPUT_FIELD_ID");
			NUM_REF_INTERNA = r.getString("NUM_REF_INTERNA");
			CSP_ID = r.getInt("CSP_ID");
			CSP_ALIAS = r.getString("CSP_ALIAS");
			CSP_SHOW = r.getString("CSP_SHOW");
			CSP_STANDARD = r.getInt("CSP_STANDARD");
			COD_GRUPO = ADUtiles.getCodGrupo(r.getString("COD_GRUPO"));
			COMMENTS_TO_ADMIN = r.getString("COMMENTS_TO_ADMIN");
			INTERCEPTION_MODE_ID = r.getInt("INTERCEPTION_MODE_ID");
			DELIVERY_AUDIO_TYPE_ID = r.getInt("DELIVERY_AUDIO_TYPE_ID");
			HI1_PRIORITY_ID = r.getInt("HI1_PRIORITY_ID");
			HI1_PRIORITY_DESC = r.getString("HI1_PRIORITY_DESC");
			HI1_FILE_TYPE_ID = r.getInt("HI1_FILE_TYPE_ID");
			HI1_FILE_TYPE_DESC = r.getString("HI1_FILE_TYPE_DESC");
			NETWORK_ID = r.getInt("NETWORK_ID");
			PROCEDURE_NUMBER = r.getString("PROCEDURE_NUMBER");
			WARRANT_ID_XML = r.getString("WARRANT_ID_XML");
			WARRANT_ID = r.getInt("WARRANT_ID");
			REJECTION_CAUSE = r.getString("REJECTION_CAUSE");
			HI_STATE_ID = r.getInt("HI_STATE_ID");
			HI_STATE_SHOW = r.getString("HI_STATE_SHOW");
			CREATION_DATE = r.getString("CREATION_DATE");
			START_DATE = r.getString("START_DATE");
			END_DATE = r.getString("END_DATE");
			INPUT_FIELD_TYPE_ID = r.getInt("INPUT_FIELD_TYPE_ID");			
			INPUT_FIELD_TYPE_VALUE = r.getString("INPUT_FIELD_TYPE_VALUE");
			HI1_REQUEST_TYPE_NAME = r.getString("HI1_REQUEST_TYPE_NAME");
			HI1_REQUEST_TYPE_ID = r.getInt("HI1_REQUEST_TYPE_ID");
			START_HOUR = r.getString("START_DATE");
			END_HOUR = r.getString("END_DATE");
			CR_ID = r.getInt("CR_ID");
			CR_SHOW = r.getString("CR_SHOW");
			MC_STATUS_ID = r.getInt("MC_STATUS_ID");
			WMS_STATUS_ID = r.getInt("WMS_STATUS_ID");
			CSP_STATUS_ID = r.getInt("CSP_STATUS_ID");
			LEA_ALIAS = r.getString("LEA_ALIAS");
			MC_STATUS_SHOW = r.getString("MC_STATUS_SHOW");
			if (null == MC_STATUS_SHOW || MC_STATUS_SHOW.isEmpty()){
				MC_STATUS_SHOW = "No recibido";
			}
			CSP_STATUS_SHOW = r.getString("CSP_STATUS_SHOW");
			if (null == CSP_STATUS_SHOW || CSP_STATUS_SHOW.isEmpty()){
				CSP_STATUS_SHOW = "No recibido";
			}
			WMS_STATUS_SHOW = r.getString("WMS_STATUS_SHOW");
			if (null == WMS_STATUS_SHOW || WMS_STATUS_SHOW.isEmpty()){
				WMS_STATUS_SHOW = "No recibido";
			}
			
			CSP_MESSAGE = r.getString("CSP_MESSAGE");
			
			//Si el INT_CRIT_TELEPHONY_ID tiene valor de fijo o movil, entonces tendremos que coger los valores 
			//devueltos por la query de la tabla de TELEPHONY
			if (r.getInt(Hi1Constants.INT_CRIT_TELEPHONY_ID) == Hi1Constants.INT_CRITERIA_FIJO 
					|| r.getInt(Hi1Constants.INT_CRIT_TELEPHONY_ID) == Hi1Constants.INT_CRITERIA_MOVIL){
					INTERCEPTION_CRITERIA_ID = r.getInt(Hi1Constants.INT_CRIT_TELEPHONY_ID);
					INPUT_FIELD_VALUE = r.getString(Hi1Constants.IN_FIELD_TELEPHONY_VALUE);
			} else {	//Si no lo cogemos de la tabla generica
				if (r.getInt("INT_CRIT_ID") != 0){
					INTERCEPTION_CRITERIA_ID = r.getInt(Hi1Constants.INT_CRIT_ID);
					INPUT_FIELD_VALUE = r.getString(Hi1Constants.IN_FIELD_VALUE);
				}
			}
			
			//Si se modifica hay que modificar tambien la forma de crear el filtro en convertToString de la clase FiltroHI1
			if (MC_STATUS_ID == ApiConstants.MC_STATUS_OK && WMS_STATUS_ID == ApiConstants.WMS_STATUS_OK && 
					(CSP_STATUS_ID == ApiConstants.CSP_STATUS_OK || CSP_STATUS_ID == ApiConstants.CSP_STATUS_RECEIVED)){
				API_STATUS_ID = ApiConstants.API_REQUESTS_STATUS_GREEN;
			} 
			else if ((MC_STATUS_ID == ApiConstants.MC_STATUS_KO || MC_STATUS_ID == 0) 
					&& (WMS_STATUS_ID == ApiConstants.WMS_STATUS_KO || WMS_STATUS_ID == 0) 
					&& (CSP_STATUS_ID == ApiConstants.CSP_STATUS_REJECTED || CSP_STATUS_ID == ApiConstants.CSP_STATUS_FAILED || CSP_STATUS_ID == 0)){
				API_STATUS_ID = ApiConstants.API_REQUESTS_STATUS_RED;
			}
			else {
				API_STATUS_ID = ApiConstants.API_REQUESTS_STATUS_ORANGE;
			}

		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException(e.getMessage());
		}
		
		
	}
	
	/**
	 * Metodo que devuelve la query necesaria para obtener un objeto de esta
	 * clase a partir del HI1_REQUEST_PK_ID
	 * 
	 * @param hi1RequestPkId
	 * @return
	 */
	public String getSelectFromRequestPkId(int hi1RequestPkId) {
		select = "select * from " + TABLA + " where HI1_REQUEST_PK_ID = '" + hi1RequestPkId + "' AND HI1_REQUESTS.IS_DELETED = 0";
		return select;
	}
	
	
	/**
	 * Metodo que devuelve la query necesaria para obtener un objeto de esta
	 * clase a partir del HI1_REQUEST_PK_ID
	 * 
	 * @param hi1RequestPkId
	 * @return
	 */
	public String getSelectFromRequestPkIdForAudit(int hi1RequestPkId) {
		select = "select * from " + TABLA + " where HI1_REQUEST_PK_ID=" + hi1RequestPkId + " ";
		return select;
	}
	
	/**
	 * Metodo que devuelve la query necesaria para obtener un objeto de esta
	 * clase a partir del REQUEST_NUMBER
	 * 
	 * @param request_number
	 * @return
	 */
	public String getSelectAltaFromLiid(String liid) {
		select = "select * from " + TABLA + " where LIID='" + liid + "' AND HI1_FILE_TYPE_ID = '" + Hi1Constants.HI1_FILE_TYPE_REQUEST_CODE + "' AND HI1_REQUESTS.IS_DELETED = 0";
		return select;
	}
	
	/**
	 * Metodo que devuelve la query para recuperar aquellas peticiones que petenezcan a un mandamiento dado.
	 * @param warrantPkId
	 * @return
	 */
	public String getSelectFromWarrantPkId(int warrantPkId){
		select =" select * from " + TABLA + " where WARRANT_ID =" + warrantPkId +" AND HI1_REQUESTS.IS_DELETED = 0";	
		
		return select;
	}
	
	/**
	 * Query para obtener las peticiones que pertenecen a un mandamiento
	 */
	public String getSelectFromWarrantWithPermPkId(int warrantPkId){
		select =" select "+ TABLA+".* FROM "+TABLA+ 
				" INNER JOIN "+UserReqPermissionsDAO.TABLA+" "+UserReqPermissionsDAO.ALIAS+" ON "+UserReqPermissionsDAO.ALIAS+".HI_REQUEST_ID = "+ALIAS+".HI1_REQUEST_PK_ID"+
				" AND "+UserReqPermissionsDAO.ALIAS+".VISIBILITY = "+Constants.VISIBILITY_YES+" AND "+UserReqPermissionsDAO.ALIAS+".MODULE_REQ_ID = "+AuditConstants.HI1_MODULE +
				" WHERE " + ALIAS + ".WARRANT_ID ="+ warrantPkId + " AND " + ALIAS + ".IS_DELETED = 0";	
		
		return select;
	}
	
	/**
	 * Metodo que devuelve la query para recuperar aquellas peticiones que petenezcan a un mandamiento dado.
	 * Esto nos devolvera un array de peticiones (alta, prorroga(s), cese)
	 * @param warrantPkId
	 * @return
	 */
	public String getSelectFromLiid(String liid){
		select =" SELECT * from " + TABLA + " where LIID ='" + liid +"' AND HI1_REQUESTS.IS_DELETED = 0";	
		
		return select;
	}
	
	
	public String getSelectFromLiidEndDate(String liid, String todayDate){
		select =" SELECT * from " + TABLA + " where LIID ='" + liid +"' AND HI1_REQUESTS.IS_DELETED = 0 AND END_DATE < '" + todayDate + "' ";	
		
		return select;
	}
	
	/**
	 * Metodo que devuelve la query con los datos de una peticion que tenga un LIID o FINAL_LIID iguales al pasado por parametro
	 * 
	 * @param liid
	 * @return
	 */
	public String getSelectCheckFromLiidAndFinalLiid(String liid) {
		select =" SELECT * from " + TABLA + " where LIID ='" + liid +"' OR FINAL_LIID = '"+ liid+ "'";	
		
		return select;
	}
	
	
	/**
	 * Query para obtener todas las peticiones a mostrar en el grid de HI1
	 **/
	public String getSelectHi1RequestsForGrid(int inicio, int numRegistros, String sort, String dir, Vector<FiltroHI1> filtros, ADUsersBean hi1UserBean, String groupList) {
	
		select = "select " +
				"HI1_REQUESTS.HI1_REQUEST_PK_ID, HI1_REQUESTS.USER_NAME, HI1_REQUESTS.LIID, HI1_REQUESTS.NETWORK_ID, HI1_REQUESTS.INPUT_FIELD_ID,  " +
				"HI1_REQUESTS.WARRANT_ID, HI1_REQUESTS.REJECTION_CAUSE, HI1_REQUESTS.HI_STATE_ID, HI_STATES.HI_STATE_SHOW, HI1_REQUESTS.CREATION_DATE, " +
				"HI1_REQUESTS.START_DATE, HI1_REQUESTS.END_DATE, HI1_REQUESTS.CR_ID, HI1_REQUESTS.COD_GRUPO, HI1_REQUESTS.COMMENTS_TO_ADMIN, " +
				"HI1_REQUESTS.INTERCEPTION_MODE_ID, HI1_REQUESTS.DELIVERY_AUDIO_TYPE_ID, HI1_REQUESTS.CSP_MESSAGE, WARRANTS.WARRANT_CREATION_DATE, " +
				"WARRANTS.ORIGINAL_WARRANT_DATE, WARRANTS.WARRANT_ATTACHMENT_ID, WARRANTS.NUM_REF_INTERNA, WARRANTS.PROCEDURE_NUMBER, WARRANTS.WARRANT_DOCUMENT_DATE , "+ 
				"WARRANTS.WARRANT_ID_XML, CSPS.CSP_ID, CSPS.CSP_ALIAS, CSPS.CSP_SHOW, CSPS.CSP_STANDARD, HI1_PRIORITIES.HI1_PRIORITY_ID, " +
				"HI1_PRIORITIES.HI1_PRIORITY_DESC, HI1_REQUESTS.HI1_FILE_TYPE_ID, HI1_FILE_TYPES.HI1_FILE_TYPE_DESC, HI1_CATALOGUE_REQUESTS.CR_SHOW, " +
				"HI1_CATALOGUE_REQUESTS.INPUT_FIELD_TYPE_ID, HI1_INTERCEPTION_CRITERIA.INPUT_FIELD_TYPE_VALUE, HI1_REQUEST_TYPE.HI1_REQUEST_TYPE_NAME, " +
				"HI1_INTERCEPTION_CRITERIA.HI1_REQUEST_TYPE_ID, HI1_REQUESTS.CSP_STATUS_ID, HI1_REQUESTS.WMS_STATUS_ID, HI1_REQUESTS.MC_STATUS_ID, LEAS.LEA_ALIAS, " +
				"MC_STATUS.MC_STATUS_SHOW, CSP_STATUS.CSP_STATUS_SHOW, WMS_STATUS.WMS_STATUS_SHOW, " +
				"HI1_INPUT_FIELD_VALUES.INPUT_FIELD_VALUE AS IN_FIELD_VALUE, " +
				"HI1_INPUT_FIELD_TELEPHONY.INPUT_FIELD_TELEPHONY_VALUE AS IN_FIELD_TELEPHONY_VALUE, " +
				"HI1_INPUT_FIELD_VALUES.INTERCEPTION_CRITERIA_ID AS INT_CRIT_ID, " +
				"HI1_INPUT_FIELD_TELEPHONY.INTERCEPTION_CRITERIA_ID AS INT_CRIT_TELEPHONY_ID " +
				"from  HI1_REQUESTS " +
				"left outer join WARRANTS on HI1_REQUESTS.WARRANT_ID = WARRANTS.WARRANT_PK_ID " +
				"left outer join HI1_PRIORITIES on HI1_REQUESTS.PRIORITY_ID = HI1_PRIORITIES.HI1_PRIORITY_ID " +
				"left outer join CSPS on HI1_REQUESTS.CSP_ID = CSPS.CSP_ID " +
				"left outer join HI1_FILE_TYPES on HI1_REQUESTS.HI1_FILE_TYPE_ID = HI1_FILE_TYPES.HI1_FILE_TYPE_ID " +
				"left outer join HI_STATES on HI1_REQUESTS.HI_STATE_ID = HI_STATES.HI_STATE_ID " +
				"left outer join HI1_INPUT_FIELD_VALUES on HI1_REQUESTS.INPUT_FIELD_ID = HI1_INPUT_FIELD_VALUES.INPUT_FIELD_ID " +
				"left outer join HI1_INPUT_FIELD_TELEPHONY on HI1_REQUESTS.INPUT_FIELD_ID = HI1_INPUT_FIELD_TELEPHONY.HI1_INPUT_FIELD_TELEPHONY_ID " +
		        "left outer join HI1_CATALOGUE_REQUESTS on HI1_REQUESTS.CR_ID = HI1_CATALOGUE_REQUESTS.HI1_CATALOGUE_REQUEST_ID " +
				"left outer join HI1_INTERCEPTION_CRITERIA on HI1_CATALOGUE_REQUESTS.INTERCEPTION_CRITERIA_ID = HI1_INTERCEPTION_CRITERIA.INTERCEPTION_CRITERIA_ID " +
		        "left outer join HI1_REQUEST_TYPE on HI1_CATALOGUE_REQUESTS.INPUT_FIELD_TYPE_ID = HI1_REQUEST_TYPE.HI1_REQUEST_TYPE_ID " +
		        "left outer join LEAS on HI1_REQUESTS.LEA_ID = LEAS.LEA_ID " +
				"left outer join MC_STATUS on HI1_REQUESTS.MC_STATUS_ID = MC_STATUS.MC_STATUS_ID " +
				"left outer join CSP_STATUS on HI1_REQUESTS.CSP_STATUS_ID = CSP_STATUS.CSP_STATUS_ID " +
				"left outer join WMS_STATUS on HI1_REQUESTS.WMS_STATUS_ID = WMS_STATUS.WMS_STATUS_ID " +
		
				"LEFT JOIN USER_REQ_PERMISSIONS ON USER_REQ_PERMISSIONS.USER_NAME = '"+ hi1UserBean.getUSER_NAME()+ "' "+
		      	"AND HI1_REQUESTS.HI1_REQUEST_PK_ID = USER_REQ_PERMISSIONS.hi_request_id "+
			    "AND USER_REQ_PERMISSIONS.module_req_id = " + AuditConstants.HI1_MODULE+ " ";
		
		select += " WHERE ( " + CustomUserGroupDAO.userGroupsQueryBuilder(groupList,TABLA) + " AND HI1_REQUESTS.IS_DELETED = 0 ";
		
		select += ") ";
		
		if(filtros!=null && !filtros.isEmpty())
		{
			select+= getFiltroHI1(filtros);
		}
		
		//Eliminamos "select" para poder crear la consulta para paginar y ordenada por la columna recibida
		//Se a�ade select * from (select row_number() over (ORDER BY *) as seqnum, para poder ordenar las peticiones correctamente
		if(inicio >= 0 && numRegistros > 0 && !sort.isEmpty() && !dir.isEmpty())
		{
			select = select.replaceFirst("select", "select * from (select row_number() over (ORDER BY "+sort+" "+dir+") as seqnum,"); 
			
		}
		//terminamos el select para la paginacion
		if(filtros!=null && !filtros.isEmpty())
		{
			select+= getFiltroHI1InputField(filtros);
		}
		
		//select = select.replaceFirst("select", "select * from (select row_number() over (ORDER BY "+sort+" "+dir+") as seqnum,"); 
		select += " ) where seqnum > "+inicio+" AND seqnum <= "+numRegistros+"";
		
//		//terminamos el select para la paginacion
//		if(filtros!=null && !filtros.isEmpty())
//		{
//			select+= getFiltroHI1InputField(filtros);
//		}
		
		log.infoLog("getSelectHi1RequestsForGrid(): "+select);
		return select;
	}
	
	
	/**
	 * Metodo para obtener la query para contar el numero de peticiones, teniendo en cuenta los filtros que se quieren aplicar
	 * 
	 * @return
	 */
	public String getSelectCountHi1RequestsForGrid(Vector<FiltroHI1> filtros, ADUsersBean hi1UserBean, String groupList) {
		select = "select " +
				"HI1_REQUESTS.HI1_REQUEST_PK_ID, HI1_REQUESTS.USER_NAME, HI1_REQUESTS.LIID, HI1_REQUESTS.NETWORK_ID, HI1_REQUESTS.INPUT_FIELD_ID,  HI1_REQUESTS.WARRANT_ID, " +
				"HI1_REQUESTS.REJECTION_CAUSE, HI1_REQUESTS.HI_STATE_ID, HI_STATES.HI_STATE_SHOW, HI1_REQUESTS.CREATION_DATE, HI1_REQUESTS.START_DATE, " +
				"HI1_REQUESTS.END_DATE, HI1_REQUESTS.CR_ID, HI1_REQUESTS.COD_GRUPO, HI1_REQUESTS.COMMENTS_TO_ADMIN, HI1_REQUESTS.INTERCEPTION_MODE_ID, " +
				"HI1_REQUESTS.CSP_MESSAGE, WARRANTS.WARRANT_CREATION_DATE, WARRANTS.ORIGINAL_WARRANT_DATE, WARRANTS.WARRANT_ATTACHMENT_ID, WARRANTS.WARRANT_DOCUMENT_DATE , "+ 
				"WARRANTS.NUM_REF_INTERNA, WARRANTS.PROCEDURE_NUMBER, WARRANTS.WARRANT_ID_XML, CSPS.CSP_ID, CSPS.CSP_ALIAS, CSPS.CSP_SHOW, CSPS.CSP_STANDARD, " +
				"HI1_PRIORITIES.HI1_PRIORITY_ID, HI1_PRIORITIES.HI1_PRIORITY_DESC, HI1_REQUESTS.HI1_FILE_TYPE_ID, HI1_FILE_TYPES.HI1_FILE_TYPE_DESC, HI1_CATALOGUE_REQUESTS.CR_SHOW, " +
				"HI1_CATALOGUE_REQUESTS.INPUT_FIELD_TYPE_ID, HI1_INTERCEPTION_CRITERIA.INPUT_FIELD_TYPE_VALUE  , HI1_REQUEST_TYPE.HI1_REQUEST_TYPE_NAME, " +
				"HI1_INTERCEPTION_CRITERIA.HI1_REQUEST_TYPE_ID,  HI1_REQUESTS.CSP_STATUS_ID, HI1_REQUESTS.WMS_STATUS_ID, HI1_REQUESTS.MC_STATUS_ID, LEAS.LEA_ALIAS, " +
				"HI1_INPUT_FIELD_VALUES.INPUT_FIELD_VALUE AS IN_FIELD_VALUE, " +
				"HI1_INPUT_FIELD_TELEPHONY.INPUT_FIELD_TELEPHONY_VALUE AS IN_FIELD_TELEPHONY_VALUE, " +
				"HI1_INPUT_FIELD_VALUES.INTERCEPTION_CRITERIA_ID AS INT_CRIT_ID, " +
				"HI1_INPUT_FIELD_TELEPHONY.INTERCEPTION_CRITERIA_ID AS INT_CRIT_TELEPHONY_ID " +
				"from  HI1_REQUESTS " +
				"left outer join WARRANTS on HI1_REQUESTS.WARRANT_ID = WARRANTS.WARRANT_PK_ID " +
				"left outer join HI1_PRIORITIES on HI1_REQUESTS.PRIORITY_ID = HI1_PRIORITIES.HI1_PRIORITY_ID " +
				"left outer join CSPS on HI1_REQUESTS.CSP_ID = CSPS.CSP_ID " +
				"left outer join HI1_FILE_TYPES on HI1_REQUESTS.HI1_FILE_TYPE_ID = HI1_FILE_TYPES.HI1_FILE_TYPE_ID " +
				"left outer join HI_STATES on HI1_REQUESTS.HI_STATE_ID = HI_STATES.HI_STATE_ID " +
				"left outer join HI1_INPUT_FIELD_VALUES on HI1_REQUESTS.INPUT_FIELD_ID = HI1_INPUT_FIELD_VALUES.INPUT_FIELD_ID " +
				"left outer join HI1_INPUT_FIELD_TELEPHONY on HI1_REQUESTS.INPUT_FIELD_ID = HI1_INPUT_FIELD_TELEPHONY.HI1_INPUT_FIELD_TELEPHONY_ID " +
		        "left outer join HI1_CATALOGUE_REQUESTS on HI1_REQUESTS.CR_ID = HI1_CATALOGUE_REQUESTS.HI1_CATALOGUE_REQUEST_ID " +
				"left outer join HI1_INTERCEPTION_CRITERIA on HI1_CATALOGUE_REQUESTS.INTERCEPTION_CRITERIA_ID = HI1_INTERCEPTION_CRITERIA.INTERCEPTION_CRITERIA_ID " +
		        "left outer join HI1_REQUEST_TYPE on HI1_CATALOGUE_REQUESTS.INPUT_FIELD_TYPE_ID = HI1_REQUEST_TYPE.HI1_REQUEST_TYPE_ID " +
		        "left outer join LEAS on HI1_REQUESTS.LEA_ID = LEAS.LEA_ID " +
		        "left outer join MC_STATUS on HI1_REQUESTS.MC_STATUS_ID = MC_STATUS.MC_STATUS_ID " +
				"left outer join CSP_STATUS on HI1_REQUESTS.CSP_STATUS_ID = CSP_STATUS.CSP_STATUS_ID " +
				"left outer join WMS_STATUS on HI1_REQUESTS.WMS_STATUS_ID = WMS_STATUS.WMS_STATUS_ID " +
				
				"LEFT JOIN USER_REQ_PERMISSIONS ON USER_REQ_PERMISSIONS.USER_NAME = '"+ hi1UserBean.getUSER_NAME()+ "' "+
		      	"AND HI1_REQUESTS.HI1_REQUEST_PK_ID = USER_REQ_PERMISSIONS.hi_request_id "+
			    "AND USER_REQ_PERMISSIONS.module_req_id = " + AuditConstants.HI1_MODULE+ " ";					
		
		select += " WHERE ( " + CustomUserGroupDAO.userGroupsQueryBuilder(groupList,TABLA) + " AND HI1_REQUESTS.IS_DELETED = 0 ";
		
		if(filtros!=null && !filtros.isEmpty())
		{
			select+= getFiltroHI1(filtros);
		}
		select+= ")";
		
		//aNadimos los filtros para los inputFields
		if(filtros!=null && !filtros.isEmpty())
		{
			select = select.replaceFirst("select", "select * from (select ");
			//select+= ") where 1=1 ";
			select+= ")";
		}
		
		select = "SELECT COUNT(*) FROM (" + select + ")";
		//select+= ")";
		select+= " where 1=1 ";
		select+= getFiltroHI1InputField(filtros);

		
		log.infoLog("getSelectCountHi1RequestsForGrid(): "+select);
		return select;
	}
	
	/**
	 * Filtro de HI1_INPT_FIELD_VALUES
	 * @param filtros
	 * @return
	 */	
	private String getFiltroHI1InputField(Vector<FiltroHI1> filtros){
		//Se usa la variable para comprobar si es el primer filtro qeu se anade para los inputFields
		boolean isFristIFFilter = true;
 		String ret=new String();

 		for(int i=0; i<filtros.size(); i++){
 			FiltroHI1 filtro = (FiltroHI1)filtros.get(i);
 			String filterName = filtro.getNombre();
 			//Caso especial para filtrar desde el grid por input Field
 			//No se pone INPUT_FIELD_VALUE para poner un and en el primer caso
 			//INPUT_FIELD_VALUE siempre es el primer filtro que se aNade 
 			if (Hi1Constants.IN_FIELD_VALUE.equals(filterName) ||
					Hi1Constants.IN_FIELD_TELEPHONY_VALUE.equals(filterName)) {
 				if(isFristIFFilter){
 					ret+=" and ";
 					ret+=filtro.convertToString("oracle");
 					isFristIFFilter = false;
 				} else {
 				ret+=" or ";
 				ret+=filtro.convertToString("oracle");
 			}
 			
 		}
 		}

 		return ret;
 	}
	
	/**
	 * Metodo que pasa los datos a CustomHi1RequestsBean.
	 */	
	public CustomHi1RequestsBean toBean() throws RdhiDAOException {
		try {
			CustomHi1RequestsBean obj = new CustomHi1RequestsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException(
					"Error al obtener datos de CustomHi1RequestsBean");
		}
	}

	/**
	 * Metodo para obtener la query que actualizar� el valor diligPrevId de todas las peticiones HI1 que lo requieran
	 * 
	 * @param newDiligPrevId
	 * @param warrantId
	 * @return
	 */
	public String getQueryUpdateHi1RequestsDiligPrev(int newDiligPrevId, int warrantId){
			
			String query =" UPDATE "+ TABLA +" SET DILIG_PREV_ID = "+ newDiligPrevId +
						" WHERE HI1_REQUEST_ID IN (SELECT HI1_REQUESTS.HI1_REQUEST_ID "+
						" FROM "+ TABLA +" WHERE HI1_REQUESTS.WARRANT_ID ="+ warrantId +" )";
			log.infoLog("getQueryUpdateHi1RequestsDiligPrev(): "+query);
			return query;
		}
	
	/**
	 * Metodo que devuelve la query para saber si de un hi1RequestNumber se ha creado ya una peticion de CESE
	 */
	public String chekIfCeseExist(String liid){

		String query = "Select * from HI1_REQUESTS " +
				"where LIID = '" + liid + "' and HI1_FILE_TYPE_ID = '" + Hi1Constants.HI1_FILE_TYPE_CESSATION_CODE + "' and HI1_REQUESTS.IS_DELETED = 0";	

		log.infoLog("chekIfCeseExist(): " + query);
		return query;
	}
	
	/**
	 * Metodo que devuelve la query para saber si de un hi1RequestNumber se ha creado ya una peticion de CESE
	 */
	public String chekIfCeseConfirmedExist(String liid){
		
		String query = "Select * from HI1_REQUESTS " +
				"where LIID = '" + liid + "' " +
				" and HI1_FILE_TYPE_ID = '" + Hi1Constants.HI1_FILE_TYPE_CESSATION_CODE + "' " +
				" and (HI_STATE_ID = '" + Constants.CONFIRMED + "' or  HI_STATE_ID = '" + Constants.SENT_TO_CSP + "') " +
				" and HI1_REQUESTS.IS_DELETED = 0";	
				
		log.infoLog("chekIfCeseExist(): " + query);
		return query;
	}
	
	/**
	 * Metodo que sirve para verificar el ultimo Hi1_REQUEST_ID
	 */
	public String getSelectFromHi1RequestId() {
		
		String query = "Select * from HI1_REQUESTS where HI1_REQUEST_ID=(Select max(HI1_REQUEST_ID) from HI1_REQUESTS)";
		
		return query;
	}
	
		
	/**
	 * Metodo para borrar de forma logica un registro. De esta forma los datos permanecen en BBDD pero el usuario no los visualizara.
	 * 0002397: Borrado l�gico
	 * @param hi1_request_pk_id
	 * @return
	 */
	public String getUpdateAfterPetitionIsDeletedByPkId(int hi1_request_pk_id){
		
		String query = "UPDATE HI1_REQUESTS SET IS_DELETED = 1 WHERE HI1_REQUEST_PK_ID = " + hi1_request_pk_id;
		
		log.infoLog("getUpdateAfterPetitionIsDeletedByPkId(): "+query);
		return query;
	}
	
	/**
	 * Metodo para actualizar la ruta de la BBDD de la peticion pasada por par�metro
	 * @param request_Number
	 * @param filePath
	 * @param fileName
	 * @return
	 */
	public String getUpdatePathByRequestId(String filePath, String fileName, String requestId){
		
		String query = "UPDATE HI1_REQUESTS SET" +
				" FILE_PATH = '"+ filePath +"',"+
				" FILE_NAME = '"+ fileName +"'"+
			" WHERE REQUEST_ID = '" + requestId + "' " ;
		
		log.infoLog("getUpdatePathByRequestId(): "+query);
		return query;
	}
	
	
	public String getSelectHi1RequestsForWarrantModule(int inicio, int numRegistros, String sort, String dir, Vector<FiltroHI1> filtros, ADUsersBean hi1UserBean, String groupList) {
		
		select = "select " +
				"HI1_REQUESTS.HI1_REQUEST_PK_ID, HI1_REQUESTS.USER_NAME, HI1_REQUESTS.LIID, HI1_REQUESTS.NETWORK_ID, HI1_REQUESTS.INPUT_FIELD_ID,  " +
				"HI1_REQUESTS.WARRANT_ID, HI1_REQUESTS.REJECTION_CAUSE, HI1_REQUESTS.HI_STATE_ID, HI_STATES.HI_STATE_SHOW, HI1_REQUESTS.CREATION_DATE, " +
				"HI1_REQUESTS.START_DATE, HI1_REQUESTS.END_DATE, HI1_REQUESTS.CR_ID, HI1_REQUESTS.COD_GRUPO, HI1_REQUESTS.COMMENTS_TO_ADMIN, " +
				"HI1_REQUESTS.INTERCEPTION_MODE_ID, HI1_REQUESTS.DELIVERY_AUDIO_TYPE_ID, HI1_REQUESTS.CSP_MESSAGE, WARRANTS.WARRANT_CREATION_DATE, WARRANTS.WARRANT_DOCUMENT_DATE , "+
				"WARRANTS.ORIGINAL_WARRANT_DATE, WARRANTS.WARRANT_ATTACHMENT_ID, WARRANTS.NUM_REF_INTERNA, WARRANTS.PROCEDURE_NUMBER, " +
				"WARRANTS.WARRANT_ID_XML, CSPS.CSP_ID, CSPS.CSP_ALIAS, CSPS.CSP_SHOW, CSPS.CSP_STANDARD, HI1_PRIORITIES.HI1_PRIORITY_ID, " +
				"HI1_PRIORITIES.HI1_PRIORITY_DESC, HI1_REQUESTS.HI1_FILE_TYPE_ID, HI1_FILE_TYPES.HI1_FILE_TYPE_DESC, HI1_CATALOGUE_REQUESTS.CR_SHOW, LEAS.LEA_ALIAS, " +
				"HI1_CATALOGUE_REQUESTS.INPUT_FIELD_TYPE_ID, HI1_INTERCEPTION_CRITERIA.INPUT_FIELD_TYPE_VALUE, HI1_REQUEST_TYPE.HI1_REQUEST_TYPE_NAME, " +
				"HI1_INTERCEPTION_CRITERIA.HI1_REQUEST_TYPE_ID, HI1_REQUESTS.CSP_STATUS_ID, HI1_REQUESTS.WMS_STATUS_ID, HI1_REQUESTS.MC_STATUS_ID, " +
				"MC_STATUS.MC_STATUS_SHOW, CSP_STATUS.CSP_STATUS_SHOW, WMS_STATUS.WMS_STATUS_SHOW, " +
				"HI1_INPUT_FIELD_VALUES.INPUT_FIELD_VALUE AS IN_FIELD_VALUE, " +
				"HI1_INPUT_FIELD_TELEPHONY.INPUT_FIELD_TELEPHONY_VALUE AS IN_FIELD_TELEPHONY_VALUE, " +
				"HI1_INPUT_FIELD_VALUES.INTERCEPTION_CRITERIA_ID AS INT_CRIT_ID, " +
				"HI1_INPUT_FIELD_TELEPHONY.INTERCEPTION_CRITERIA_ID AS INT_CRIT_TELEPHONY_ID " +
				"from  HI1_REQUESTS " +
				"left outer join WARRANTS on HI1_REQUESTS.WARRANT_ID = WARRANTS.WARRANT_PK_ID " +
				"left outer join HI1_PRIORITIES on HI1_REQUESTS.PRIORITY_ID = HI1_PRIORITIES.HI1_PRIORITY_ID " +
				"left outer join CSPS on HI1_REQUESTS.CSP_ID = CSPS.CSP_ID " +
				"left outer join HI1_FILE_TYPES on HI1_REQUESTS.HI1_FILE_TYPE_ID = HI1_FILE_TYPES.HI1_FILE_TYPE_ID " +
				"left outer join HI_STATES on HI1_REQUESTS.HI_STATE_ID = HI_STATES.HI_STATE_ID " +
				"left outer join HI1_INPUT_FIELD_VALUES on HI1_REQUESTS.INPUT_FIELD_ID = HI1_INPUT_FIELD_VALUES.INPUT_FIELD_ID " +
				"left outer join HI1_INPUT_FIELD_TELEPHONY on HI1_REQUESTS.INPUT_FIELD_ID = HI1_INPUT_FIELD_TELEPHONY.HI1_INPUT_FIELD_TELEPHONY_ID " +
		        "left outer join HI1_CATALOGUE_REQUESTS on HI1_REQUESTS.CR_ID = HI1_CATALOGUE_REQUESTS.HI1_CATALOGUE_REQUEST_ID " +
				"left outer join HI1_INTERCEPTION_CRITERIA on HI1_CATALOGUE_REQUESTS.INTERCEPTION_CRITERIA_ID = HI1_INTERCEPTION_CRITERIA.INTERCEPTION_CRITERIA_ID " +
		        "left outer join HI1_REQUEST_TYPE on HI1_CATALOGUE_REQUESTS.INPUT_FIELD_TYPE_ID = HI1_REQUEST_TYPE.HI1_REQUEST_TYPE_ID " +
		        "left outer join LEAS on HI1_REQUESTS.LEA_ID = LEAS.LEA_ID " +
		        "left outer join MC_STATUS on HI1_REQUESTS.MC_STATUS_ID = MC_STATUS.MC_STATUS_ID " +
				"left outer join CSP_STATUS on HI1_REQUESTS.CSP_STATUS_ID = CSP_STATUS.CSP_STATUS_ID " +
				"left outer join WMS_STATUS on HI1_REQUESTS.WMS_STATUS_ID = WMS_STATUS.WMS_STATUS_ID " +
				//;
				
				"LEFT JOIN USER_REQ_PERMISSIONS ON USER_REQ_PERMISSIONS.USER_NAME = '"+ hi1UserBean.getUSER_NAME() + "' " + 
		      	"AND HI1_REQUESTS.HI1_REQUEST_PK_ID = USER_REQ_PERMISSIONS.hi_request_id " +
			    "AND USER_REQ_PERMISSIONS.module_req_id = " + AuditConstants.HI1_MODULE + " ";
			    //"AND HI1_REQUESTS.IS_DELETED = 0  ";
		
		select += " WHERE " + CustomUserGroupDAO.userGroupsQueryBuilder(groupList,TABLA) + " AND HI1_REQUESTS.IS_DELETED = 0 ";
		
		if(filtros!=null && !filtros.isEmpty())
		{
			select+= getFiltroHI1(filtros);
		}
		
		//Eliminamos "select" para poder crear la consulta para paginar y ordenada por la columna recibida
		//Se a�ade select * from (select row_number() over (ORDER BY *) as seqnum, para poder ordenar las peticiones correctamente
		if(inicio >= 0 && numRegistros > 0 && !sort.isEmpty() && !dir.isEmpty())
		{
			select = select.replaceFirst("select", "select * from (select row_number() over (ORDER BY "+sort+" "+dir+") as seqnum,"); 
			select += ") ) ";
		}
		
		//aNadimos los filtros para los inputFields
		if(filtros!=null && !filtros.isEmpty())
		{
			select = select.replaceFirst("select", "select * from (select ");
			select+=" where 1=1 ";
			select+= getFiltroHI1InputField(filtros);
		}
		
		//terminamos el select para la paginacion
		if(filtros!=null && !filtros.isEmpty())
		{
			//select = select.replaceFirst("select", "select * from (select row_number() over (ORDER BY "+sort+" "+dir+") as seqnum,"); 
			select += "and seqnum > "+inicio+" AND seqnum <= "+numRegistros;
		}
		else
		{
			select += "where seqnum > "+inicio+" AND seqnum <= "+numRegistros;
		}
		
		log.infoLog("getSelectHi1RequestsForWarrantModule(): "+select);
		return select;
	}
	
	public String getSelectCountHi1RequestsForWarrantModule(int inicio, int numRegistros, String sort, String dir, Vector<FiltroHI1> filtros, ADUsersBean hi1UserBean, String groupList) {
		
		select = "select " +
				"HI1_REQUESTS.HI1_REQUEST_PK_ID, HI1_REQUESTS.USER_NAME, HI1_REQUESTS.LIID, HI1_REQUESTS.NETWORK_ID, HI1_REQUESTS.INPUT_FIELD_ID,  " +
				"HI1_REQUESTS.WARRANT_ID, HI1_REQUESTS.REJECTION_CAUSE, HI1_REQUESTS.HI_STATE_ID, HI_STATES.HI_STATE_SHOW, HI1_REQUESTS.CREATION_DATE, " +
				"HI1_REQUESTS.START_DATE, HI1_REQUESTS.END_DATE, HI1_REQUESTS.CR_ID, HI1_REQUESTS.COD_GRUPO, HI1_REQUESTS.COMMENTS_TO_ADMIN, " +
				"HI1_REQUESTS.INTERCEPTION_MODE_ID, HI1_REQUESTS.DELIVERY_AUDIO_TYPE_ID, HI1_REQUESTS.CSP_MESSAGE, WARRANTS.WARRANT_CREATION_DATE, WARRANTS.WARRANT_DOCUMENT_DATE , "+ 
				"WARRANTS.ORIGINAL_WARRANT_DATE, WARRANTS.WARRANT_ATTACHMENT_ID, WARRANTS.NUM_REF_INTERNA, WARRANTS.PROCEDURE_NUMBER, " +
				"WARRANTS.WARRANT_ID_XML, CSPS.CSP_ID, CSPS.CSP_ALIAS, CSPS.CSP_SHOW, CSPS.CSP_STANDARD, HI1_PRIORITIES.HI1_PRIORITY_ID, " +
				"HI1_PRIORITIES.HI1_PRIORITY_DESC, HI1_REQUESTS.HI1_FILE_TYPE_ID, HI1_FILE_TYPES.HI1_FILE_TYPE_DESC, HI1_CATALOGUE_REQUESTS.CR_SHOW, LEAS.LEA_ALIAS, " +
				"HI1_CATALOGUE_REQUESTS.INPUT_FIELD_TYPE_ID, HI1_INTERCEPTION_CRITERIA.INPUT_FIELD_TYPE_VALUE, HI1_REQUEST_TYPE.HI1_REQUEST_TYPE_NAME, " +
				"HI1_INTERCEPTION_CRITERIA.HI1_REQUEST_TYPE_ID, HI1_REQUESTS.CSP_STATUS_ID, HI1_REQUESTS.WMS_STATUS_ID, HI1_REQUESTS.MC_STATUS_ID, " +
				"MC_STATUS.MC_STATUS_SHOW, CSP_STATUS.CSP_STATUS_SHOW, WMS_STATUS.WMS_STATUS_SHOW, " +
				"HI1_INPUT_FIELD_VALUES.INPUT_FIELD_VALUE AS IN_FIELD_VALUE, " +
				"HI1_INPUT_FIELD_TELEPHONY.INPUT_FIELD_TELEPHONY_VALUE AS IN_FIELD_TELEPHONY_VALUE, " +
				"HI1_INPUT_FIELD_VALUES.INTERCEPTION_CRITERIA_ID AS INT_CRIT_ID, " +
				"HI1_INPUT_FIELD_TELEPHONY.INTERCEPTION_CRITERIA_ID AS INT_CRIT_TELEPHONY_ID " +
				"from  HI1_REQUESTS " +
				"left outer join WARRANTS on HI1_REQUESTS.WARRANT_ID = WARRANTS.WARRANT_PK_ID " +
				"left outer join HI1_PRIORITIES on HI1_REQUESTS.PRIORITY_ID = HI1_PRIORITIES.HI1_PRIORITY_ID " +
				"left outer join CSPS on HI1_REQUESTS.CSP_ID = CSPS.CSP_ID " +
				"left outer join HI1_FILE_TYPES on HI1_REQUESTS.HI1_FILE_TYPE_ID = HI1_FILE_TYPES.HI1_FILE_TYPE_ID " +
				"left outer join HI_STATES on HI1_REQUESTS.HI_STATE_ID = HI_STATES.HI_STATE_ID " +
				"left outer join HI1_INPUT_FIELD_VALUES on HI1_REQUESTS.INPUT_FIELD_ID = HI1_INPUT_FIELD_VALUES.INPUT_FIELD_ID " +
				"left outer join HI1_INPUT_FIELD_TELEPHONY on HI1_REQUESTS.INPUT_FIELD_ID = HI1_INPUT_FIELD_TELEPHONY.HI1_INPUT_FIELD_TELEPHONY_ID " +
		        "left outer join HI1_CATALOGUE_REQUESTS on HI1_REQUESTS.CR_ID = HI1_CATALOGUE_REQUESTS.HI1_CATALOGUE_REQUEST_ID " +
				"left outer join HI1_INTERCEPTION_CRITERIA on HI1_CATALOGUE_REQUESTS.INTERCEPTION_CRITERIA_ID = HI1_INTERCEPTION_CRITERIA.INTERCEPTION_CRITERIA_ID " +
				"left outer join MC_STATUS on HI1_REQUESTS.MC_STATUS_ID = MC_STATUS.MC_STATUS_ID " +
				"left outer join CSP_STATUS on HI1_REQUESTS.CSP_STATUS_ID = CSP_STATUS.CSP_STATUS_ID " +
				"left outer join WMS_STATUS on HI1_REQUESTS.WMS_STATUS_ID = WMS_STATUS.WMS_STATUS_ID " +
		        "left outer join HI1_REQUEST_TYPE on HI1_CATALOGUE_REQUESTS.INPUT_FIELD_TYPE_ID = HI1_REQUEST_TYPE.HI1_REQUEST_TYPE_ID " +
		        "left outer join LEAS on HI1_REQUESTS.LEA_ID = LEAS.LEA_ID " +
		        //;
		
				"LEFT JOIN USER_REQ_PERMISSIONS ON USER_REQ_PERMISSIONS.USER_NAME = '"+ hi1UserBean.getUSER_NAME() + "' " + 
		      	"AND HI1_REQUESTS.HI1_REQUEST_PK_ID = USER_REQ_PERMISSIONS.hi_request_id " +
			    "AND USER_REQ_PERMISSIONS.module_req_id = " + AuditConstants.HI1_MODULE + " ";
		
	
		select += " WHERE " + CustomUserGroupDAO.userGroupsQueryBuilder(groupList,TABLA) + " AND HI1_REQUESTS.IS_DELETED = 0 ";			
		
		if(filtros!=null && !filtros.isEmpty())
		{
			select+= getFiltroHI1(filtros);
		}
		
		//Eliminamos "select" para poder crear la consulta para paginar y ordenada por la columna recibida
		//Se a�ade select * from (select row_number() over (ORDER BY *) as seqnum, para poder ordenar las peticiones correctamente
		if(inicio >= 0 && numRegistros > 0 && !sort.isEmpty() && !dir.isEmpty())
		{
			select = select.replaceFirst("select", "select * from (select row_number() over (ORDER BY "+sort+" "+dir+") as seqnum,"); 
			select += ") ) ";
		}
		
		//aNadimos los filtros para los inputFields
		if(filtros!=null && !filtros.isEmpty())
		{
			select = select.replaceFirst("select", "select * from (select ");
			select+=" where 1=1 ";
			select+= getFiltroHI1InputField(filtros);
		}
		
		log.infoLog("getSelectCountHi1RequestsForWarrantModule(): "+select);
		return select;
	}
	
	/**
	 * Metodo utilizado para borrar peticiones de Hi1 de una lista
	 * @param listaIds
	 * @return
	 * @throws Exception
	 */
	public String getDeleteQueryFromHi1Requests(int hi1ReqPkId) throws Exception{

		String query="DELETE FROM "+ TABLA +" WHERE HI1_REQUEST_PK_ID = "+hi1ReqPkId+"" ;

		return query;
	}
	
	/**
	 * Query para limpiar el EDITING_USER_ID de las peticiones que tenia el usuario que 
	 * sale de la aplicaci�n.
	 * @param userName
	 * @return
	 */
	public String updateEditUserOnExitQuery(String userName){
		
		String update ="UPDATE HI1_REQUESTS set EDITING_USER_NAME = '', HI_STATE_ID ="+Constants.SENT_TO_ADMIN+
				" WHERE EDITING_USER_NAME = '"+userName+"' AND HI_STATE_ID = "+Constants.EDITING;
				
		return update;
	}
	
	/**
	 * Comprobar si a�n quedan peticiones HI1 que cuelguen de un Mandamiento Judicial sin confirmar
	 */
	public String checkIfIsLastHi1RequestConfirmed(int warrantPkId) throws Exception {
		
		String select = " select * from  HI1_REQUESTS  " +
				"left join WARRANTS on HI1_REQUESTS.WARRANT_ID = WARRANTS.WARRANT_PK_ID  " +
				"where WARRANTS.WARRANT_PK_ID = '" + warrantPkId + "'   " +
				"and HI1_REQUESTS.IS_DELETED = 0  and (HI1_REQUESTS.HI_STATE_ID = "+Constants.REJECTED+" or HI1_REQUESTS.HI_STATE_ID < "+Constants.CONFIRMED+")";
		
		return select;
		
	}
	
	/**
	 * Metodo que nos devuelve las peticiones HI1 que est�bn rechazadas
	 * @param warrantPkId
	 * @return
	 */
	public String getHi1RequestRejected(int warrantPkId) {
		
		String select = " select * from  HI1_REQUESTS " +
				"left join WARRANTS on HI1_REQUESTS.WARRANT_ID = WARRANTS.WARRANT_PK_ID " +
				"where WARRANTS.WARRANT_PK_ID = '" + warrantPkId + "' " +
				"and HI1_REQUESTS.HI_STATE_ID = "+ Constants.REJECTED +" and HI1_REQUESTS.IS_DELETED = 0 ";
		
		return select;
	}
	
	/**
	 * Metodo que actualiza el HI_STATE_ID y el EDITING_USER_NAME. 
	 * @param warrantPkId
	 * @return
	 */
	public String updateHi1State(int hi1ReqPkId, int hi1StateId) {
		
		String update = "UPDATE HI1_REQUESTS SET HI_STATE_ID = '" + hi1StateId + "'  " +
				" where HI1_REQUEST_PK_ID = '" + hi1ReqPkId + "' ";
		
		return update;
	}
	
	/**
	 * Metodo que actualiza el HI_STATE_ID y el EDITING_USER_NAME. 
	 * @param warrantPkId
	 * @return
	 */
	public String updateHi1StateFromEdit(int hi1ReqPkId, int hi1StateId, String editingUserName) {
		
		String update = "UPDATE HI1_REQUESTS SET HI_STATE_ID = '" + hi1StateId + "', EDITING_USER_NAME = '" + editingUserName + "'  " +
				" where HI1_REQUEST_PK_ID = '" + hi1ReqPkId + "' ";
		
		return update;
	}
	
	/**Metodo para introducir el motivo de rechazo en BBDD
	 * */
	public String updateRejectedHi1Request(int hi1ReqPkId, String rejectCause) {

		String update = "update HI1_REQUESTS set REJECTION_CAUSE = '" + rejectCause + "', " +
				"HI_STATE_ID = '" + Constants.REJECTED + "' where HI1_REQUEST_PK_ID = '" + hi1ReqPkId + "'";
		
		return update;
	}
	
	/**
	 * Metodo que utiliza un procedimiento para la insercion de HI1 en BBDD pero solo para peticiones de ALTA
	 * @param rdhiId
	 * @param liid
	 * @param requestId
	 * @param blob
	 * @return
	 * @throws RdhiDAOException
	 * @throws SQLException
	 * @throws RdhiManagerException
	 */
	public int executeProcedureInsertHi1Requests(int rdhiId, String liid, String requestId, String blob) throws RdhiDAOException, SQLException, RdhiManagerException {
		
		int hi1RequestPkId = 0;
		Connection con = null;
		CallableStatement callableStatement = null;

		//Declaramos el procedimiento almacenado al que vamos a llamar y los par�metros correspondientes.
		//En caso de que HI1_ROOT_ID sea distinto a 0 debemos llamar al procedimiento para insertar las peticiones hijas
		String insertHi1RequestsCall = this.getHI1_ROOT_ID() == 0 ? Constants.PROC_INSERT_HI1_REQUESTS : Constants.PROC_INSERT_HI1_REQUESTS_CHILD ;
		
		try {
			if(con==null){
				con = getBDP().getConnection(rdhiId);
            }
			
			InputStream inputStream = new ByteArrayInputStream(blob.getBytes());
			
			callableStatement = con.prepareCall(insertHi1RequestsCall);
			//Definir todas las columnas correspondientes a la tabla HI1_REQUESTS
			callableStatement.setInt("P_HI1_REQUEST_ID", this.getHI1_REQUEST_ID());
			callableStatement.setString("P_START_DATE", this.getSTART_DATE());
			callableStatement.setString("P_END_DATE", this.getEND_DATE());
			callableStatement.setString("P_USER_NAME", this.getUSER_NAME());
			callableStatement.setString("P_CREATION_DATE", this.getCREATION_DATE());
			callableStatement.setInt("P_PRIORITY_ID", this.getPRIORITY_ID());
			callableStatement.setInt("P_WARRANT_ID", this.getWARRANT_ID());
			callableStatement.setInt("P_CSP_ID", this.getCSP_ID());
			callableStatement.setInt("P_INPUT_FIELD_ID", this.getINPUT_FIELD_ID());
			callableStatement.setString("P_CONTACT_INFO", this.getCONTACT_INFO());
			callableStatement.setInt("P_HI_STATE_ID", this.getHI_STATE_ID());
			callableStatement.setString("P_REJECTION_CAUSE", this.getREJECTION_CAUSE());
			callableStatement.setString("P_COD_GRUPO", this.getCOD_GRUPO());
			callableStatement.setInt("P_DILIG_PREV_ID", this.getDILIG_PREV_ID());
			callableStatement.setString("P_EDITING_USER_NAME", this.getEDITING_USER_NAME());
			callableStatement.setString("P_MODIFICATION_DATE", this.getMODIFICATION_DATE());
			callableStatement.setInt("P_INTERCEPTION_MODE_ID", this.getINTERCEPTION_MODE_ID());
			callableStatement.setInt("P_HI1_FILE_TYPE_ID", this.getHI1_FILE_TYPE_ID());
			callableStatement.setInt("P_NETWORK_ID", this.getNETWORK_ID());
			callableStatement.setString("P_FILE_PATH", this.getFILE_PATH());
			callableStatement.setString("P_FILE_NAME", this.getFILE_NAME());
			callableStatement.setInt("P_IS_DELETED", this.getIS_DELETED());
			callableStatement.setString("P_COMMENTS_TO_ADMIN", this.getCOMMENTS_TO_ADMIN());
			callableStatement.setInt("P_CSP_STATUS_ID", this.getCSP_STATUS_ID());
			callableStatement.setInt("P_MC_STATUS_ID", this.getMC_STATUS_ID());
			callableStatement.setInt("P_WMS_STATUS_ID", this.getWMS_STATUS_ID());
			callableStatement.setString("P_REQUEST_ID", requestId);
			callableStatement.setInt("P_DELIVERY_AUDIO_TYPE_ID", this.getDELIVERY_AUDIO_TYPE_ID());
			callableStatement.setString("P_CSP_MESSAGE", this.getCSP_MESSAGE());
			callableStatement.setInt("P_SOURCE_SYSTEM_ID", this.getSOURCE_SYSTEM_ID());
			callableStatement.setBlob("P_SYSTEM_USERS", inputStream, blob.getBytes().length);
			callableStatement.setString("P_HI1_LIID_STR", liid);
			callableStatement.setInt("P_CR_ID", this.getCR_ID());
			callableStatement.setInt("P_LEA_ID", this.getLEA_ID());
			callableStatement.setInt("P_FLAG_CLOSER", this.getFLAG_CLOSER());
			callableStatement.setInt("P_HNODE_ID", this.getAD_H_NODE_ID());
			// ###ILCMULTIPLEAPI###
			callableStatement.setInt("P_HI1_ROOT_ID", this.getHI1_ROOT_ID());
			callableStatement.setInt("P_ROOT_MONITORING_STATE", this.getROOT_MONITORING_STATE());
			callableStatement.setInt("P_ROOT_RECEPTION_STATE", this.getROOT_RECEPTION_STATE());
			callableStatement.setInt("P_CO001_PROCESS_ID", this.getCO001_PROCESS_ID());
			callableStatement.setString("P_NIV", this.getNIV());
			callableStatement.registerOutParameter("P_HI1_REQUEST_PK_ID", java.sql.Types.NUMERIC);
			
			//Ejcutamos el procedimiento almacenado
			callableStatement.execute();

			hi1RequestPkId = callableStatement.getInt("P_HI1_REQUEST_PK_ID");
			
			return hi1RequestPkId;

		} catch (SQLException sqlE) {

			logError.errorLog(this.getClass(), sqlE.getMessage(), sqlE);
			throw new RdhiManagerException(sqlE.getMessage());

		} finally {
			SQLException sqlException1 = null;
			SQLException sqlException2 = null;
			if (callableStatement != null) {
				try {
					callableStatement.close();
				} catch (SQLException e) {
					sqlException1 = e;
				}
			}

			if (con != null) {
				try {
					con.close();
				} catch (SQLException e) {
					sqlException2 = e;
				}
			}
			if(sqlException1 != null) {
				logError.errorLog(this.getClass(), sqlException1.getMessage(), sqlException1);
				throw sqlException1;
			}
			if(sqlException2 != null) {
				logError.errorLog(this.getClass(), sqlException2.getMessage(), sqlException2);
				throw sqlException2;
			}
		}
	}
	
	/**
	 * Ete Metodo se utiliza para llamar al procedimiento de BBDD de insercion de peticiones de HI1, SOLO para CESES Y PRORROGAS
	 * @param rdhiId
	 * @param liid
	 * @param requestId
	 * @param blob
	 * @return
	 * @throws RdhiDAOException
	 * @throws SQLException
	 * @throws RdhiManagerException
	 */
	public int executeProcedureInsertHi1RequestsCYP(int rdhiId, String requestId) throws RdhiDAOException, SQLException, RdhiManagerException {
		
		int hi1RequestPkId = 0;
		Connection con = null;
		CallableStatement callableStatement = null;

		//Declaramos el procedimiento almacenado al que vamos a llamar y los par�metros correspondientes.
		String insertHi1RequestsCYPCall = Constants.PROC_INSERT_HI1_REQUESTS_CYP;

		try {
			if(con==null){
				con = getBDP().getConnection(rdhiId);
            }
			
			callableStatement = con.prepareCall(insertHi1RequestsCYPCall);
			//Definir todas las columnas correspondientes a la tabla HI1_REQUESTS
			callableStatement.setInt("P_HI1_REQUEST_ID", this.getHI1_REQUEST_ID());
			callableStatement.setString("P_START_DATE", this.getSTART_DATE());
			callableStatement.setString("P_END_DATE", this.getEND_DATE());
			callableStatement.setString("P_USER_NAME", this.getUSER_NAME());
			callableStatement.setString("P_CREATION_DATE", this.getCREATION_DATE());
			callableStatement.setInt("P_PRIORITY_ID", this.getPRIORITY_ID());
			callableStatement.setInt("P_WARRANT_ID", this.getWARRANT_ID());
			callableStatement.setInt("P_CSP_ID", this.getCSP_ID());
			callableStatement.setInt("P_INPUT_FIELD_ID", this.getINPUT_FIELD_ID());
			callableStatement.setString("P_CONTACT_INFO", this.getCONTACT_INFO());
			callableStatement.setInt("P_HI_STATE_ID", this.getHI_STATE_ID());
			callableStatement.setString("P_REJECTION_CAUSE", this.getREJECTION_CAUSE());
			callableStatement.setString("P_COD_GRUPO", this.getCOD_GRUPO());
			callableStatement.setInt("P_DILIG_PREV_ID", this.getDILIG_PREV_ID());
			callableStatement.setString("P_EDITING_USER_NAME", this.getEDITING_USER_NAME());
			callableStatement.setString("P_MODIFICATION_DATE", this.getMODIFICATION_DATE());
			callableStatement.setInt("P_INTERCEPTION_MODE_ID", this.getINTERCEPTION_MODE_ID());
			callableStatement.setInt("P_HI1_FILE_TYPE_ID", this.getHI1_FILE_TYPE_ID());
			callableStatement.setInt("P_NETWORK_ID", this.getNETWORK_ID());
			callableStatement.setString("P_FILE_PATH", this.getFILE_PATH());
			callableStatement.setString("P_FILE_NAME", this.getFILE_NAME());
			callableStatement.setInt("P_IS_DELETED", this.getIS_DELETED());
			callableStatement.setString("P_COMMENTS_TO_ADMIN", this.getCOMMENTS_TO_ADMIN());
			callableStatement.setInt("P_CSP_STATUS_ID", this.getCSP_STATUS_ID());
			callableStatement.setInt("P_MC_STATUS_ID", this.getMC_STATUS_ID());
			callableStatement.setInt("P_WMS_STATUS_ID", this.getWMS_STATUS_ID());
			callableStatement.setString("P_REQUEST_ID", requestId);
			callableStatement.setInt("P_DELIVERY_AUDIO_TYPE_ID", this.getDELIVERY_AUDIO_TYPE_ID());
			callableStatement.setString("P_CSP_MESSAGE", this.getCSP_MESSAGE());
			callableStatement.setInt("P_SOURCE_SYSTEM_ID", this.getSOURCE_SYSTEM_ID());
			callableStatement.setBlob("P_SYSTEM_USERS", this.getSYSTEM_USERS());
			callableStatement.setString("P_HI1_LIID_STR", this.getLIID());
			callableStatement.setInt("P_CR_ID", this.getCR_ID());
			callableStatement.setInt("P_LEA_ID", this.getLEA_ID());
			callableStatement.setInt("P_FLAG_CLOSER", this.getFLAG_CLOSER());
			callableStatement.setInt("P_HNODE_ID", this.getAD_H_NODE_ID());
			// ###ILCMULTIPLEAPI###
			callableStatement.setInt("P_HI1_ROOT_ID", this.getHI1_ROOT_ID());
			callableStatement.setInt("P_ROOT_MONITORING_STATE", this.getROOT_MONITORING_STATE());
			callableStatement.setInt("P_ROOT_RECEPTION_STATE", this.getROOT_RECEPTION_STATE());
			callableStatement.setInt("P_CO001_PROCESS_ID", this.getCO001_PROCESS_ID());
			callableStatement.setInt("P_LI_LIID_FORMAT_ID", this.getLI_LIID_FORMAT_ID());
			callableStatement.setString("P_FINAL_LIID", this.getFINAL_LIID());
			callableStatement.setString("P_NIV", this.getNIV());
			callableStatement.registerOutParameter("P_HI1_REQUEST_PK_ID", java.sql.Types.NUMERIC);
			
			//Ejcutamos el procedimiento almacenado
			callableStatement.execute();

			hi1RequestPkId = callableStatement.getInt("P_HI1_REQUEST_PK_ID");
			
			return hi1RequestPkId;

		} catch (SQLException sqlE) {

			logError.errorLog(this.getClass(), sqlE.getMessage(), sqlE);
			throw new RdhiManagerException(sqlE.getMessage());

		} finally {
			SQLException sqlException1 = null;
			SQLException sqlException2 = null;
			if (callableStatement != null) {
				try {
					callableStatement.close();
				} catch (SQLException e) {
					sqlException1 = e;
				}
			}

			if (con != null) {
				try {
					con.close();
				} catch (SQLException e) {
					sqlException2 = e;
				}
			}
			if(sqlException1 != null) {
				logError.errorLog(this.getClass(), sqlException1.getMessage(), sqlException1);
				throw sqlException1;
			}
			if(sqlException2 != null) {
				logError.errorLog(this.getClass(), sqlException2.getMessage(), sqlException2);
				throw sqlException2;
			}
		}
	}

		
		
	/**
	 * Metodo que devuelve la query necesaria para obtener un objeto de esta
	 * clase a partir del HI1_REQUEST_PK_ID
	 * 
	 * @param hi1RequestPkId
	 * @return
	 */
	public String getSelectFromApiRequestId(String requestId) {
		select = "select * from " + TABLA + " where REQUEST_ID='" + requestId + "' AND HI1_REQUESTS.IS_DELETED = 0";
		return select;
	}
	
	
	/**
	 * Metodo que actualiza el REQUEST_ID. 
	 * @param warrantPkId
	 * @return
	 */
	public String updateRequestStatesFromApi(HiIntegrationStatesDAO hiIntDAO) {
		update = "";
		
		if (hiIntDAO.getCSP_STATUS_ID() != 0){
			update = "UPDATE HI1_REQUESTS SET CSP_STATUS_ID = '" + hiIntDAO.getCSP_STATUS_ID() + "' ";
		}
		
		if (hiIntDAO.getMC_STATUS_ID() != 0){
			if (!update.isEmpty()){
				update += ", MC_STATUS_ID = '" + hiIntDAO.getMC_STATUS_ID() + "' ";
			}
			else{
				update = "UPDATE HI1_REQUESTS SET MC_STATUS_ID = '" + hiIntDAO.getMC_STATUS_ID() + "' ";
			}
		}
		
		if (hiIntDAO.getWMS_STATUS_ID() != 0){
			if (!update.isEmpty()){
				update += ", WMS_STATUS_ID = '" + hiIntDAO.getWMS_STATUS_ID() + "' ";
			}
			else{
				update = "UPDATE HI1_REQUESTS SET WMS_STATUS_ID = '" + hiIntDAO.getWMS_STATUS_ID() + "' ";
			}
		}
		
		if (!update.isEmpty()){
			update += "where HI1_REQUEST_PK_ID = '" + this.getHI1_REQUEST_PK_ID() + "' ";
		}
//		update = "UPDATE HI1_REQUESTS SET CSP_STATUS = '" + this.getCSP_STATUS() + "', " +
//				"MC_STATUS = '" + this.getMC_STATUS() + "', " +
//				"WMS_STATUS = '" + this.getWMS_STATUS() + "' " +
//				"where HI1_REQUEST_PK_ID = '" + this.getHI1_REQUEST_PK_ID() + "' ";
		
		return update;
	}
	
	
	/**
	 * Metodo que actualiza el ROOT_RECEPTION_STATE
	 * @param rootReceptionState
	 * @param requestPkId
	 * @return
	 */
	public String updateRootReceptionStateFromRequestPkId(int rootReceptionState, int requestPkId) {
		update = "";
		
		update = "UPDATE " + TABLA + " SET ROOT_RECEPTION_STATE = " + rootReceptionState + " WHERE HI1_REQUEST_PK_ID = " + requestPkId;
		
		return update;
	}
	
	/**
	 * Metodo que utiliza un procedimiento para la insercion de HI1 en BBDD pero solo para peticiones de ALTA
	 * @param rdhiId
	 * @param liid
	 * @param requestId
	 * @param blob
	 * @return
	 * @throws RdhiDAOException
	 * @throws SQLExceptiond
	 * @throws RdhiManagerException
	 */
	public int executeProcedureUpdateHi1Requests() throws RdhiDAOException, SQLException, RdhiManagerException {
		
		int hi1RequestPkId = 0;
		Connection con = null;
		CallableStatement callableStatement = null;
		int rdhiId = 0;

		//Declaramos el procedimiento almacenado al que vamos a llamar y los par�metros correspondientes.
		String updateHi1RequestsCall = Constants.PROC_UPDATE_HI1_REQUESTS;

		try {
			if(con==null){
				con = getBDP().getConnection(rdhiId);
            }
			
			callableStatement = con.prepareCall(updateHi1RequestsCall);
			//Definir todas las columnas correspondientes a la tabla HI1_REQUESTS
			callableStatement.setInt("P_HI1_REQUEST_PK_ID", this.getHI1_REQUEST_PK_ID());
			callableStatement.setInt("P_HI1_REQUEST_ID", this.getHI1_REQUEST_ID());
			callableStatement.setString("P_START_DATE", this.getSTART_DATE());
			callableStatement.setString("P_END_DATE", this.getEND_DATE());
			callableStatement.setString("P_USER_NAME", this.getUSER_NAME());
			callableStatement.setString("P_CREATION_DATE", this.getCREATION_DATE());
			callableStatement.setInt("P_PRIORITY_ID", this.getPRIORITY_ID());
			callableStatement.setInt("P_WARRANT_ID", this.getWARRANT_ID());
			callableStatement.setInt("P_CSP_ID", this.getCSP_ID());
			callableStatement.setInt("P_INPUT_FIELD_ID", this.getINPUT_FIELD_ID());
			callableStatement.setString("P_CONTACT_INFO", this.getCONTACT_INFO());
			callableStatement.setInt("P_HI_STATE_ID", this.getHI_STATE_ID());
			callableStatement.setString("P_REJECTION_CAUSE", this.getREJECTION_CAUSE());
			callableStatement.setString("P_COD_GRUPO", this.getCOD_GRUPO());
			callableStatement.setInt("P_DILIG_PREV_ID", this.getDILIG_PREV_ID());
			callableStatement.setString("P_EDITING_USER_NAME", this.getEDITING_USER_NAME());
			callableStatement.setString("P_MODIFICATION_DATE", this.getMODIFICATION_DATE());
			callableStatement.setInt("P_INTERCEPTION_MODE_ID", this.getINTERCEPTION_MODE_ID());
			callableStatement.setInt("P_HI1_FILE_TYPE_ID", this.getHI1_FILE_TYPE_ID());
			callableStatement.setInt("P_NETWORK_ID", this.getNETWORK_ID());
			callableStatement.setString("P_FILE_PATH", this.getFILE_PATH());
			callableStatement.setString("P_FILE_NAME", this.getFILE_NAME());
			callableStatement.setInt("P_IS_DELETED", this.getIS_DELETED());
			callableStatement.setString("P_COMMENTS_TO_ADMIN", this.getCOMMENTS_TO_ADMIN());
			callableStatement.setInt("P_CSP_STATUS_ID", this.getCSP_STATUS_ID());
			callableStatement.setInt("P_MC_STATUS_ID", this.getMC_STATUS_ID());
			callableStatement.setInt("P_WMS_STATUS_ID", this.getWMS_STATUS_ID());
			callableStatement.setString("P_REQUEST_ID", this.getREQUEST_ID());
			callableStatement.setInt("P_DELIVERY_AUDIO_TYPE_ID", this.getDELIVERY_AUDIO_TYPE_ID());
			callableStatement.setString("P_CSP_MESSAGE", this.getCSP_MESSAGE());
			callableStatement.setInt("P_SOURCE_SYSTEM_ID", this.getSOURCE_SYSTEM_ID());
			callableStatement.setBlob("P_SYSTEM_USERS", this.getSYSTEM_USERS());
			callableStatement.setString("P_HI1_LIID_STR", this.getLIID());
			callableStatement.setInt("P_CR_ID", this.getCR_ID());
			callableStatement.setInt("P_LEA_ID", this.getLEA_ID());
			callableStatement.setInt("P_FLAG_CLOSER", this.getFLAG_CLOSER());
			callableStatement.setInt("P_HNODE_ID", this.getAD_H_NODE_ID());
			// ###ILCMULTIPLEAPI###
			callableStatement.setInt("P_HI1_ROOT_ID", this.getHI1_ROOT_ID());
			callableStatement.setInt("P_ROOT_MONITORING_STATE", this.getROOT_MONITORING_STATE());
			callableStatement.setInt("P_ROOT_RECEPTION_STATE", this.getROOT_RECEPTION_STATE());
			callableStatement.setInt("P_CO001_PROCESS_ID", this.getCO001_PROCESS_ID());
			callableStatement.setInt("P_LI_LIID_FORMAT_ID", this.getLI_LIID_FORMAT_ID());
			callableStatement.setString("P_FINAL_LIID", this.getFINAL_LIID());
			callableStatement.setString("P_NIV", this.getNIV());
			
			//Ejcutamos el procedimiento almacenado
			callableStatement.execute();
			
			hi1RequestPkId = this.getHI1_REQUEST_PK_ID();
			
			return hi1RequestPkId;

		} catch (SQLException sqlE) {

			logError.errorLog(this.getClass(), sqlE.getMessage(), sqlE);
			throw new RdhiManagerException(sqlE.getMessage());

		} finally {
			SQLException sqlException1 = null;
			SQLException sqlException2 = null;
			if (callableStatement != null) {
				try {
					callableStatement.close();
				} catch (SQLException e) {
					sqlException1 = e;
				}
			}

			if (con != null) {
				try {
					con.close();
				} catch (SQLException e) {
					sqlException2 = e;
				}
			}
			if(sqlException1 != null) {
				logError.errorLog(this.getClass(), sqlException1.getMessage(), sqlException1);
				throw sqlException1;
			}
			if(sqlException2 != null) {
				logError.errorLog(this.getClass(), sqlException2.getMessage(), sqlException2);
				throw sqlException2;
			}
		}
	}
	
	/**
	 * Metodo que devuelve la query para recuperar el registro de un LIID que tiene la fecha final m�s alta
	 * @param hi1Liid
	 * @return
	 */
	public String getLastFinalDateQuery(String hi1Liid){
		String query = "SELECT * FROM ( SELECT * FROM HI1_REQUESTS WHERE "+
				"LIID = '"+hi1Liid+"' AND HI1_FILE_TYPE_ID IN("+Hi1Constants.HI1_FILE_TYPE_REQUEST_CODE+","+Hi1Constants.HI1_FILE_TYPE_EXTENSION_CODE+") ORDER BY END_DATE DESC) WHERE IS_DELETED=0 AND ROWNUM = 1 ";
		return query;
	}
	
	/**
	 * 
	 * @param Liid
	 * @param creationDate
	 * @return
	 */
	public String getQueryLastRequestFromLiid(String liid, String creationDate){		
		String query =" SELECT * FROM HI1_REQUESTS WHERE LIID = '"+liid+"' AND CREATION_DATE > '"+creationDate+"' and IS_DELETED = 0 ";
		return query;
	}
	
	/**
	 * Metodo que devuelve las altas de un warrant
	 * @param warrantId
	 * @return
	 */
	public String getQueryCountAltasFromWarrantId(int warrantId){
		String query ="SELECT * FROM "+ TABLA +" WHERE WARRANT_ID =" + warrantId + " and HI1_FILE_TYPE_ID=1 and HI_STATE_ID not in("+Constants.DRAFT+","+Constants.EDITING+","+Constants.REJECTED+","+Constants.CLOSED+","+Constants.CLOSED_EXPIRATION+") ";
		return query;
	}
	
	/**
	 * Metodo para borrar registros mediante el warrantPkId.
	 * 0002397: Borrado l�gico
	 * @param hi1_request_pk_id
	 * @return
	 */
	public String getDeleteByWarrantPkId(int warrantPkId){
		
		String query = "DELETE HI1_REQUESTS WHERE WARRANT_ID = " + warrantPkId;
		
		log.infoLog("getUpdateAfterPetitionIsDeletedByPkId(): "+query);
		return query;
	}
	
	/**
	 * Metodo para hacer rollback de registros de api.
	 * 
	 * @param hi1_request_pk_id
	 * @return
	 */
	public String getDeleteRootIdByWarrantPkId(int warrantPkId){
		
		String query = "DELETE HI1_REQUESTS WHERE WARRANT_ID = " + warrantPkId + " OR WARRANT_ID IN ( select WARRANT_PK_ID from WARRANTS where WARRANT_ROOT_ID = " + warrantPkId + " and WARRANT_PK_ID != 0 ) ";
		
		log.infoLog("getUpdateAfterPetitionIsDeletedByPkId(): "+query);
		return query;
	}
	
	/**
	 * Metodo para conseguir los liid de peticiones por warrantPkId.
	 * 0002397: Borrado l�gico
	 * @param hi1_request_pk_id
	 * @return
	 */
	public String getSelectByWarrantPkId(int warrantPkId){
		
		String query = "SELECT * FROM HI1_REQUESTS WHERE WARRANT_ID = " + warrantPkId;
		
		log.infoLog("getUpdateAfterPetitionIsDeletedByPkId(): "+query);
		return query;
	}
	/**
	 * Metodo para desbloquear la hi1 request
	 * @param userName
	 * @return
	 */
	public String getUpdateReleaseEditingUserQuery(String userName){
		
		String query = "UPDATE HI1_REQUESTS SET EDITING_USER_NAME = '' WHERE HI1_REQUEST_PK_ID = '"+this.getHI1_REQUEST_PK_ID()+"' AND EDITING_USER_NAME = '"+userName+"'";
		return query;		
	}
	
	
	/**
	 * Metodo que devuelve la query para recuperar las peticiones listas para confirmar de un mandamiento
	 * 
	 * @param warrantPkId
	 * @return
	 */
	public String getHi1RequestsToConfirmFromWarrantPkId(int warrantPkId) {
		String query = " SELECT * FROM  "+TABLA+
				" WHERE WARRANT_ID = "+warrantPkId+" AND HI_STATE_ID IN (3, 4)" +
				" AND IS_DELETED = 0";
		return query;
	}
	
	
	/**
	 * Metodo que devuelve la query para actualizar el campo FINAL_LIID a partir del PKID de una peticion
	 * 
	 * @param hi1ReqPkId
	 * @param finalLiid
	 * @return
	 */
	public String getUpdateFinalLiidByPkid(int hi1ReqPkId, String finalLiid) {
		String query = "UPDATE "+TABLA+" SET FINAL_LIID = '"+finalLiid+"' WHERE HI1_REQUEST_PK_ID = "+hi1ReqPkId+" AND IS_DELETED = 0";
		return query;
	}
	
	
	/**
	 * Metodo que devuelve la query para actualizar el campo LI_LIID_FORMAT_ID a partir del PKID de una peticion
	 * 
	 * @param hi1ReqPkId
	 * @param liidFormat
	 * @return
	 */
	public String getUpdateLiidFormatByPkId(int hi1ReqPkId, int liidFormat) {
		String query = "UPDATE "+TABLA+" SET LI_LIID_FORMAT_ID = '"+liidFormat+"' WHERE HI1_REQUEST_PK_ID = "+hi1ReqPkId+" AND IS_DELETED = 0";
		return query;
	}
	
	
	/**
	 * Metodod que devuelve la query para actualizar el CO001_PROCESS_ID de una peticion a partir de su pkId
	 * 
	 * @param hi1ReqPkId
	 * @param co001ProcessId
	 * @return
	 */
	public String getUpdateCo001ProcessIdByPkId(int hi1ReqPkId, int co001ProcessId) {
		String query = "UPDATE "+TABLA+" SET CO001_PROCESS_ID = "+co001ProcessId+" WHERE HI1_REQUEST_PK_ID = "+hi1ReqPkId+" AND IS_DELETED = 0";
		return query;
	}
	
	/**
	 * Metodo que utiliza un procedimiento para la insercion de HI1 en BBDD pero solo para peticiones de ALTA
	 * @param rdhiId
	 * @param liid
	 * @param requestId
	 * @param blob
	 * @return
	 * @throws RdhiDAOException
	 * @throws SQLExceptiond
	 * @throws RdhiManagerException
	 */
	public int executeProcedureHi1RequestsToSend() throws RdhiDAOException, SQLException, RdhiManagerException {
		
		int hi1RequestPkId = 0;
		Connection con = null;
		CallableStatement callableStatement = null;
		int rdhiId = 0;

		//Declaramos el procedimiento almacenado al que vamos a llamar y los par�metros correspondientes.
		String updateHi1RequestsCall = Constants.PROC_RETURN_HI1_PK_ID_TO_SEND;

		try {
			if(con==null){
				con = getBDP().getConnection(rdhiId);
            }
			
			callableStatement = con.prepareCall(updateHi1RequestsCall);
			//Definir todas las columnas correspondientes a la tabla HI1_REQUESTS
			callableStatement.setInt("p1", 0);
			callableStatement.registerOutParameter("P_HI1_REQUEST_PK_ID", java.sql.Types.NUMERIC);
			//Ejcutamos el procedimiento almacenado
			callableStatement.execute();
			
			hi1RequestPkId = callableStatement.getInt("P_HI1_REQUEST_PK_ID");
			
			return hi1RequestPkId;
			

		} catch (SQLException sqlE) {

			logError.errorLog(this.getClass(), sqlE.getMessage(), sqlE);
			throw new RdhiManagerException(sqlE.getMessage());

		} finally {
			SQLException sqlException1 = null;
			SQLException sqlException2 = null;
			if (callableStatement != null) {
				try {
					callableStatement.close();
				} catch (SQLException e) {
					sqlException1 = e;
				}
			}

			if (con != null) {
				try {
					con.close();
				} catch (SQLException e) {
					sqlException2 = e;
				}
			}
			if(sqlException1 != null) {
				logError.errorLog(this.getClass(), sqlException1.getMessage(), sqlException1);
				throw sqlException1;
			}
			if(sqlException2 != null) {
				logError.errorLog(this.getClass(), sqlException2.getMessage(), sqlException2);
				throw sqlException2;
			}
		}
	}
	
	/**
	 * Query para hacer un update del csp_status_id de una peticion por su pkid
	 * ticket 4908
	 * @param cspStatus
	 * @param hi1ReqPkId
	 * @return
	 */
	public String updateCspStatusId(int cspStatus, int hi1ReqPkId) {
		
		String upd = "update HI1_REQUESTS set CSP_STATUS_ID = '" + cspStatus + "' where HI1_REQUEST_PK_ID = '" + hi1ReqPkId + "'";
		
		return upd;
	}
	
}