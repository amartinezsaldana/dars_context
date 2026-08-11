package customDaos;


import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import customBeans.CustomRequestDataBean;

import exceptions.RdhiDAOException;
import hibernateDaos.SentRequestsDAO;

public class CustomRequestDataDAO extends SentRequestsDAO {
	public static final String TABLA = "SENT_REQUESTS";
	public static final String ALIAS = "sent_requests";
	
	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}
	
	private int WARRANT_ID;
	private String WARRANT_FILENAME;
	private int SERVICE_ID;
	private String SERVICE_BLOCK_ID;
	private String ADDITIONAL_ATTACHMENT_FILENAME;
	private int WARRANT_EDITING_ID_TO_FILTER;
	private int COURT_ID;
	private int TOWN_ID;
	private int PROVINCE_ID;
	private int PROCEDURE_TYPE_ID;
	
	public CustomRequestDataDAO(){	
	}
	
	public CustomRequestDataDAO(int SENT_REQUEST_PK_ID, int SENT_REQUEST_ID,
			int CR_ID, int INPUT_FIELD_ID, String START_DATE, String END_DATE,
			String USER_NAME, String CREATION_DATE, String MODIFICATION_DATE,
			int RDHI_STATE, int FLOW_STATE_ID, int DATA_HEADER_ID,
			int PRIORITY_ID, int ADDITIONAL_ATTACHMENT_ID,
			String BEFORE_REQUEST_ID, String DELIVERY_POINT_HIA,
			String DELIVERY_POINT_HIB, String RD_HEADER_ID, String COMMENTS,
			String REQUEST_NUMBER, String COD_GRUPO, int DILIG_PREV_ID,
			String REJECTION_CAUSE, String EDITING_USER_NAME, int WARRANT_ATTACHMENT_ID, String COMMENT_TO_ADMIN,
			String FILEPATH, String FILENAME, int IS_DELETED, int AD_H_NODE_ID, int CO001_PROCESS_ID, String NIV) {
		super(SENT_REQUEST_PK_ID, SENT_REQUEST_ID, CR_ID, INPUT_FIELD_ID, START_DATE, END_DATE, USER_NAME,
				CREATION_DATE, MODIFICATION_DATE, RDHI_STATE, FLOW_STATE_ID,
				DATA_HEADER_ID, PRIORITY_ID, ADDITIONAL_ATTACHMENT_ID,
				BEFORE_REQUEST_ID, DELIVERY_POINT_HIA, DELIVERY_POINT_HIB,
				RD_HEADER_ID, COMMENTS, REQUEST_NUMBER, COD_GRUPO, DILIG_PREV_ID, REJECTION_CAUSE, EDITING_USER_NAME, WARRANT_ATTACHMENT_ID, COMMENT_TO_ADMIN,
				FILEPATH, FILENAME, IS_DELETED, AD_H_NODE_ID,CO001_PROCESS_ID, NIV);
	}
	
	//Ahora vamos a definir los getters y los setters	
	public int getPROCEDURE_TYPE_ID(){
		return PROCEDURE_TYPE_ID;
	}
	
	public void setPROCEDURE_TYPE_ID(int pROCEDURE_TYPE_ID){
		PROCEDURE_TYPE_ID = pROCEDURE_TYPE_ID;
	}
	
	public int getCOURT_ID(){
		return COURT_ID;
	}
	
	public void setCOURT_ID(int cOURT_ID){
		COURT_ID = cOURT_ID;
	}
	
	public int getTOWN_ID(){
		return TOWN_ID;
	}
	
	public void setTOWN_ID(int tOWN_ID){
		TOWN_ID = tOWN_ID;
	}
	
	public int getPROVINCE_ID(){
		return PROVINCE_ID;
	}
	
	public void setPROVINCE_ID(int pROVINCE_ID){
		PROVINCE_ID = pROVINCE_ID;
	}
	
	public int getWARRANT_ID(){
		return WARRANT_ID;
	}
	
	public void setWARRANT_ID(int wARRANT_ID){
		WARRANT_ID = wARRANT_ID;
	}
	
	public String getWARRANT_FILENAME(){
		return WARRANT_FILENAME;
	}
	
	public void setWARRANT_FILENAME(String wARRANT_FILENAME){
		WARRANT_FILENAME = wARRANT_FILENAME;
	}
	
	public int getSERVICE_ID(){
		return SERVICE_ID;
	}
	
	public void setSERVICE_ID(int sERVICE_ID){
		SERVICE_ID = sERVICE_ID;
	}
	
	public String getSERVICE_BLOCK_ID(){
		return SERVICE_BLOCK_ID;
	}
	
	public void setSERVICE_BLOCK_ID(String sERVICE_BLOCK_ID){
		SERVICE_BLOCK_ID = sERVICE_BLOCK_ID;
	}
	
	public String getADDITIONAL_ATTACHMENT_FILENAME(){
		return ADDITIONAL_ATTACHMENT_FILENAME;
	}
	
	public void setADDITIONAL_ATTACHMENT_FILENAME(String aDDITIONAL_ATTACHMENT_FILENAME){
		ADDITIONAL_ATTACHMENT_FILENAME = aDDITIONAL_ATTACHMENT_FILENAME;
	}
	
	public int getWARRANT_EDITING_ID_TO_FILTER(){
		return WARRANT_EDITING_ID_TO_FILTER;
	}
	
	public void setWARRANT_EDITING_ID_TO_FILTER(int wARRANT_EDITING_ID_TO_FILTER){
		WARRANT_EDITING_ID_TO_FILTER = wARRANT_EDITING_ID_TO_FILTER;
	}

	
	public String getSelectRequestDataShow(String reqNumber){
		
		select = "select DATA_HEADERS.WARRANT_ID, CATALOGUE_REQUESTS.SERVICE_ID, WARRANTS.PROCEDURE_TYPE_ID, " +
				"SERVICE_BLOCKS.SERVICE_BLOCK_ID, WARRANT_ATTACHMENTS.WARRANT_FILENAME, WARRANTS.COURT_ID, COURTS.PROVINCE_ID, COURTS.TOWN_ID, " +
				"ADDITIONAL_ATTACHMENTS.ADDITIONAL_ATTACHMENT_FILENAME, WARRANTS.ORIGINAL_WARRANT_DATE,SENT_REQUESTS.COD_GRUPO " +
				"from SENT_REQUESTS " +
				"inner join CATALOGUE_REQUESTS on SENT_REQUESTS.CR_ID = CATALOGUE_REQUESTS.CR_ID " +
				"inner join DATA_HEADERS on SENT_REQUESTS.REQUEST_NUMBER = DATA_HEADERS.REQUEST_NUMBER " +
				"left outer join ADDITIONAL_ATTACHMENTS on SENT_REQUESTS.ADDITIONAL_ATTACHMENT_ID = ADDITIONAL_ATTACHMENTS.ADDITIONAL_ATTACHMENT_ID " +
				"left outer join WARRANTS on DATA_HEADERS.WARRANT_ID = WARRANTS.WARRANT_PK_ID " +
				"left outer join WARRANT_ATTACHMENTS on SENT_REQUESTS.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENTS.WARRANT_ATTACHMENT_ID " +
				"left outer join COURTS on WARRANTS.COURT_ID = COURTS.COURT_ID " +
				"left outer join SERVICE_BLOCKS on CATALOGUE_REQUESTS.SERVICE_ID = SERVICE_BLOCKS.SERVICE_ID " +
				"and CATALOGUE_REQUESTS.SERVICE_BLOCK_ID = SERVICE_BLOCKS.SERVICE_BLOCK_ID " +
				"where SENT_REQUESTS.REQUEST_NUMBER ='" + reqNumber + "' AND SENT_REQUESTS.IS_DELETED = 0";

		return select;
			
	}
	
	public void load(ResultSet r) throws RdhiDAOException {
		
		try{
			
			WARRANT_ID = r.getInt("WARRANT_ID");
			WARRANT_FILENAME = r.getString("WARRANT_FILENAME");
			SERVICE_ID = r.getInt("SERVICE_ID");
			SERVICE_BLOCK_ID = r.getString("SERVICE_BLOCK_ID");
			ADDITIONAL_ATTACHMENT_FILENAME = r.getString("ADDITIONAL_ATTACHMENT_FILENAME");
			WARRANT_EDITING_ID_TO_FILTER = r.getInt("WARRANT_ID");
			COURT_ID = r.getInt("COURT_ID");
			TOWN_ID = r.getInt("TOWN_ID");
			PROVINCE_ID = r.getInt("PROVINCE_ID");
			PROCEDURE_TYPE_ID = r.getInt("PROCEDURE_TYPE_ID");
//			COD_GRUPO = r.getString("COD_GRUPO");
		}  catch (Exception e) {
			logError.errorLog(this.getClass(), "ERROR EN LOAD :) -->" + e.getMessage(), e);
			throw new RdhiDAOException(e.getMessage());
		}
		
		
	}
		
	public CustomRequestDataBean toBean() throws RdhiDAOException {
		try {
			CustomRequestDataBean obj = new CustomRequestDataBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), "Error en CustomRequestDataBean" + e.getMessage(), e);
			throw new RdhiDAOException(
					"Error al obtener datos de CustomDataRequestsBean");
		}
	}
		
	
}
