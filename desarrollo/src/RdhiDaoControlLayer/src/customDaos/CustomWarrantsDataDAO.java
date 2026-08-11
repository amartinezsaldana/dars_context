package customDaos;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import customBeans.CustomWarrantsDataBean;
import exceptions.RdhiDAOException;
import hibernateDaos.WarrantsDAO;

public class CustomWarrantsDataDAO extends WarrantsDAO {
	
	private int PROVINCE_ID;
	private int TOWN_ID;
	private String WARRANT_FILENAME;
	private String COD_GRUPO;
	private String LEA_ALIAS;
	
	public String getCOD_GRUPO() {
		return COD_GRUPO;
	}

	public void setCOD_GRUPO(String cOD_GRUPO) {
		COD_GRUPO = cOD_GRUPO;
	}

	public int getPROVINCE_ID(){
		return PROVINCE_ID;
	}
	
	public void setPROVINCE_ID(int pROVINCE_ID){
		PROVINCE_ID = pROVINCE_ID;
	}
	
	public int getTOWN_ID(){
		return TOWN_ID;
	}
	
	public void setTOWN_ID(int tOWN_ID){
		TOWN_ID = tOWN_ID;
	}
	
	public String getWARRANT_FILENAME(){
		return WARRANT_FILENAME;
	}
	
	public void setWARRANT_FILENAME(String wARRANT_FILENAME){
		WARRANT_FILENAME = wARRANT_FILENAME;
	}
	
	public String getLEA_ALIAS() {
		return LEA_ALIAS;
	}

	public void setLEA_ALIAS(String lEA_ALIAS) {
		LEA_ALIAS = lEA_ALIAS;
	}

	public String getSelectWarrantData(int warrantPkId){
		select = "SELECT WARRANTS.*, WARRANT_ATTACHMENTS.WARRANT_FILENAME, COURTS.PROVINCE_ID, COURTS.TOWN_ID, DILIGENCIAS_PREVIAS.COD_GRUPO, LEAS.LEA_ALIAS " +
				"FROM "+ TABLA + " " + 
				"LEFT OUTER JOIN COURTS " + 
				"ON WARRANTS.COURT_ID = COURTS.COURT_ID "+ 
				"LEFT OUTER JOIN WARRANT_ATTACHMENTS " + 
				"ON WARRANTS.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENTS.WARRANT_ATTACHMENT_ID " + 
				"LEFT OUTER JOIN DATA_HEADERS " + 
				"ON WARRANTS.WARRANT_PK_ID = DATA_HEADERS.WARRANT_ID " + 
				"LEFT OUTER JOIN SENT_REQUESTS " + 
				"ON SENT_REQUESTS.DATA_HEADER_ID = DATA_HEADERS.data_header_id " + 
				"LEFT OUTER JOIN DILIGENCIAS_PREVIAS ON WARRANTS.DILIG_PREV_ID = DILIGENCIAS_PREVIAS.DILIG_PREV_ID " +
				"LEFT OUTER JOIN LEAS ON LEAS.LEA_ID = WARRANTS.LEA_ID " +
				"where WARRANTS.WARRANT_PK_ID = '" + warrantPkId + "'";
		
		return select;
	}
	
	public String getSelectWarrantDataForHi1(int warrantPkId){
		
		select = "select WARRANTS.*, WARRANT_ATTACHMENTS.WARRANT_FILENAME, COURTS.PROVINCE_ID, COURTS.TOWN_ID from " + TABLA + " " +
				"left outer join COURTS on WARRANTS.COURT_ID = COURTS.COURT_ID " +
				"left outer join WARRANT_ATTACHMENTS on WARRANTS.WARRANT_ATTACHMENT_ID = WARRANT_ATTACHMENTS.WARRANT_ATTACHMENT_ID " +
				"where WARRANTS.WARRANT_PK_ID = ' " + warrantPkId + " '";
		
		return select;
	}
	
	public CustomWarrantsDataBean toBean() throws RdhiDAOException {
		try {
			CustomWarrantsDataBean obj = new CustomWarrantsDataBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error al obtener datos de CustomWarrantsDataBean");
		}
	}
	
	public void load(ResultSet r) throws RdhiDAOException {
		try {
			
			super.load(r);
			
			PROVINCE_ID = r.getInt("PROVINCE_ID");
			TOWN_ID = r.getInt("TOWN_ID");
			WARRANT_FILENAME = r.getString("WARRANT_FILENAME");
			COD_GRUPO = r.getString("COD_GRUPO");
			LEA_ALIAS = r.getString("LEA_ALIAS");
			
		} catch (Exception e){
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException(e.getMessage());
		}
	}

}
