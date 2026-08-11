package customDaos;

import hibernateDaos.Hi1RequestsDAO;

import java.sql.Blob;
import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import customBeans.CustomHi1RequestDataBean;
import exceptions.RdhiDAOException;

public class CustomHi1RequestDataDAO extends Hi1RequestsDAO {
	
	public static final String TABLA = "HI1_REQUESTS";
	public static final String ALIAS = "hi1_requests";
	
	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}
	
	private int WARRANT_PK_ID;
	private String CSP_ALIAS;
	private int COURT_ID;
	private int PROCEDURE_TYPE_ID;
	private String WARRANT_ID_XML;
	private String WARRANT_FILENAME;
	private String NUM_REF_INTERNA;
	private int WARRANT_EDITING_ID_TO_FILTER;
	private int WARRANT_ATTACHMENT_ID;
	private int COUNTRY_ID;
	private String COD_GRUPO;
	
	public CustomHi1RequestDataDAO(){	
	}
	
	public CustomHi1RequestDataDAO(int HI1_REQUEST_PK_ID, int HI1_REQUEST_ID,
			String START_DATE, String END_DATE, String USER_NAME, String CREATION_DATE, 
			int PRIORITY_ID, int WARRANT_ID, int CSP_ID, int INPUT_FIELD_ID, String CONTACT_INFO,
			int HI_STATE_ID, String REJECTION_CAUSE, String COD_GRUPO, int DILIG_PREV_ID, 
			String EDDITING_USER_NAME, String MODIFICATION_DATE, int INTERCEPTION_MODE_ID, 
			int HI1_FILE_TYPE_ID, int NETWORK_ID, String FILE_PATH, String FILE_NAME, String COMMENTS_TO_ADMIN, int IS_DELETED, int CSP_STATUS, 
			int MC_STATUS, int WMS_STATUS, String REQUEST_ID, int DELIVERY_AUDIO_TYPE_ID, String CSP_MESSAGE, int SOURCE_SYSTEM_ID, 
			Blob SYSTEM_USERS, String LIID, int CR_ID, int LEA_ID, int FLAG_CLOSER, int AD_H_NODE_ID, int HI1_ROOT_ID, int ROOT_MONITORING_STATE, int ROOT_RECEPTION_STATE, int CO001_PROCESS_ID, String FINAL_LIID, int LI_LIID_FORMAT_ID, String NIV) {
		super(HI1_REQUEST_PK_ID, HI1_REQUEST_ID, START_DATE, END_DATE, USER_NAME, CREATION_DATE, PRIORITY_ID, WARRANT_ID, CSP_ID,
				INPUT_FIELD_ID, CONTACT_INFO, HI_STATE_ID, REJECTION_CAUSE, COD_GRUPO, DILIG_PREV_ID,
				EDDITING_USER_NAME, MODIFICATION_DATE, INTERCEPTION_MODE_ID, HI1_FILE_TYPE_ID, NETWORK_ID, 
				FILE_PATH, FILE_NAME, IS_DELETED, COMMENTS_TO_ADMIN, CSP_STATUS, MC_STATUS, WMS_STATUS, REQUEST_ID, DELIVERY_AUDIO_TYPE_ID, 
				CSP_MESSAGE, SOURCE_SYSTEM_ID, SYSTEM_USERS, LIID, CR_ID, LEA_ID, FLAG_CLOSER, AD_H_NODE_ID, HI1_ROOT_ID, ROOT_MONITORING_STATE, ROOT_RECEPTION_STATE, CO001_PROCESS_ID, FINAL_LIID, LI_LIID_FORMAT_ID, NIV);
	}
	
	public int getWARRANT_PK_ID(){
		return WARRANT_PK_ID;
	}
	
	public void setWARRANT_PK_ID(int wARRANT_PK_ID){
		WARRANT_PK_ID = wARRANT_PK_ID;
	}
	
	public String getCSP_ALIAS(){
		return CSP_ALIAS;
	}
	
	public void setCSP_ALIAS(String cSP_ALIAS){
		CSP_ALIAS = cSP_ALIAS;
	}
	
	public int getCOURT_ID(){
		return COURT_ID;
	}
	
	public void setCOURT_ID(int cOURT_ID){
		COURT_ID = cOURT_ID;
	}
	
	public int getPROCEDURE_TYPE_ID(){
		return PROCEDURE_TYPE_ID;
	}
	
	public void setPROCEDURE_TYPE_ID(int pROCEDURE_TYPE_ID){
		PROCEDURE_TYPE_ID = pROCEDURE_TYPE_ID;
	}
		
	public String getWARRANT_ID_XML(){
		return WARRANT_ID_XML;
	}
	
	public void setWARRANT_ID_XML(String wARRANT_ID_XML){
		WARRANT_ID_XML = wARRANT_ID_XML;
	}
	
	public String getWARRANT_FILENAME(){
		return WARRANT_FILENAME;
	}
	
	public void setWARRANT_FILENAME(String wARRANT_FILENAME){
		WARRANT_FILENAME = wARRANT_FILENAME;
	}
	
	public String getNUM_REF_INTERNA(){
		return NUM_REF_INTERNA;
	}
	
	public void setNUM_REF_INTERNA(String nUM_REF_INTERNA){
		NUM_REF_INTERNA = nUM_REF_INTERNA;
	}
	
	public int getWARRANT_EDITING_ID_TO_FILTER(){
		return WARRANT_EDITING_ID_TO_FILTER;
	}
	
	public void setWARRANT_EDITING_ID_TO_FILTER(int wARRANT_EDITING_ID_TO_FILTER){
		WARRANT_EDITING_ID_TO_FILTER = wARRANT_EDITING_ID_TO_FILTER;
	}
	
	public int getWARRANT_ATTACHMENT_ID() {
		return WARRANT_ATTACHMENT_ID;
	}

	public void setWARRANT_ATTACHMENT_ID(int wARRANT_ATTACHMENT_ID) {
		WARRANT_ATTACHMENT_ID = wARRANT_ATTACHMENT_ID;
	}
	
	public int getCOUNTRY_ID() {
		return COUNTRY_ID;
	}

	public void setCOUNTRY_ID(int cOUNTRY_ID) {
		COUNTRY_ID = cOUNTRY_ID;
	}
	
	public String getCOD_GRUPO(){
		return COD_GRUPO;
	}
	
	public void setCOD_GRUPO(String cOD_GRUPO) {
		COD_GRUPO = cOD_GRUPO;
	}
	
	public String getSelectHi1RequestDataShow(int hi1RequestPkId){
		
		select = "select " +
				"WARRANTS.WARRANT_PK_ID, WARRANTS.WARRANT_ID_XML, WARRANTS.NUM_REF_INTERNA, WARRANT_ATTACHMENTS.WARRANT_ATTACHMENT_ID, " +
				"WARRANT_ATTACHMENTS.WARRANT_FILENAME, WARRANTS.COURT_ID, WARRANTS.PROCEDURE_TYPE_ID, CSPS.CSP_ALIAS, " +
				"HI1_INPUT_FIELD_TELEPHONY.country_id, HI1_REQUESTS.COD_GRUPO, HI1_REQUESTS.HI_STATE_ID, HI1_REQUESTS.CREATION_DATE " +
				"from HI1_REQUESTS " +
				"left outer join WARRANTS on HI1_REQUESTS.WARRANT_ID = WARRANTS.WARRANT_PK_ID " +
				"left outer join WARRANT_ATTACHMENTS on WARRANTS.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENTS.WARRANT_ATTACHMENT_ID " +
				"left outer join CSPS on HI1_REQUESTS.CSP_ID = CSPS.CSP_ID " +
				"left outer join HI1_INPUT_FIELD_TELEPHONY on HI1_REQUESTS.INPUT_FIELD_ID = HI1_INPUT_FIELD_TELEPHONY.hi1_input_field_telephony_id " +
				"where HI1_REQUEST_PK_ID = '" + hi1RequestPkId + "' ";

		return select;
			
	}
	
	public void load(ResultSet r) throws RdhiDAOException {
		
		
		try{
			
			WARRANT_PK_ID = r.getInt("WARRANT_PK_ID");
			CSP_ALIAS = r.getString("CSP_ALIAS");
			COURT_ID = r.getInt("COURT_ID");
			PROCEDURE_TYPE_ID = r.getInt("PROCEDURE_TYPE_ID");
			WARRANT_FILENAME = r.getString("WARRANT_FILENAME");
			WARRANT_ID_XML = r.getString("WARRANT_ID_XML");
			NUM_REF_INTERNA = r.getString("NUM_REF_INTERNA");
			WARRANT_EDITING_ID_TO_FILTER = r.getInt("WARRANT_PK_ID");
			WARRANT_ATTACHMENT_ID = r.getInt("WARRANT_ATTACHMENT_ID");
			COUNTRY_ID = r.getInt("COUNTRY_ID");
			COD_GRUPO = r.getString("COD_GRUPO");
			super.setCREATION_DATE(r.getString("CREATION_DATE"));
			
		}  catch (Exception e) {
			logError.errorLog(this.getClass(), "ERROR EN LOAD :) -->" + e.getMessage(), e);
			throw new RdhiDAOException(e.getMessage());
		}
		
	}
		
	public CustomHi1RequestDataBean toBean() throws RdhiDAOException {
		try {
			CustomHi1RequestDataBean obj = new CustomHi1RequestDataBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), "Error en CustomHi1RequestDataBean" + e.getMessage(), e);
			throw new RdhiDAOException(
					"Error al obtener datos de CustomSentRequestsBean");
		}
	}

}
