package customDaos.WithControl;

import hibernateDaos.CatalogueRequestsDAO;
import hibernateDaos.PrealtaRequestsDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import customBeans.CustomPreAltaRequestDataBean;
import exceptions.RdhiDAOException;

public class CustomPreAltaRequestDataDAO extends PrealtaRequestsDAO {
	public static final String TABLA = "PREALTA_REQUESTS";
	public static final String ALIAS = "prealta_requests";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}
	
	private int SERVICE_ID;
	private String SERVICE_BLOCK_ID;
	private String START_HOUR;
	private String END_HOUR;

	public CustomPreAltaRequestDataDAO() {

	}

	public CustomPreAltaRequestDataDAO(int PREALTA_REQUEST_ID,
			int INPUT_FIELD_ID, int INPUT_FIELD_TYPE_ID, int CSP_ID,
			int IS_HIA, String START_DATE, String END_DATE, int PREALTA_ID,
			int CR_ID, String COMMENTS_TO_CSP, String COMMENTS_TO_ADMIN, int ADDITIONAL_ATTACHMENT_ID, String NIV) {
		super(PREALTA_REQUEST_ID, INPUT_FIELD_ID, INPUT_FIELD_TYPE_ID, CSP_ID, IS_HIA,
				START_DATE, END_DATE, PREALTA_ID, CR_ID, PREALTA_REQUEST_ID, COMMENTS_TO_CSP, COMMENTS_TO_ADMIN, ADDITIONAL_ATTACHMENT_ID, NIV);
	}

	public int getSERVICE_ID() {
		return SERVICE_ID;
	}

	public void setSERVICE_ID(int sERVICE_ID) {
		SERVICE_ID = sERVICE_ID;
	}

	public String getSERVICE_BLOCK_ID() {
		return SERVICE_BLOCK_ID;
	}

	public void setSERVICE_BLOCK_ID(String sEVICE_BLOCK_ID) {
		SERVICE_BLOCK_ID = sEVICE_BLOCK_ID;
	}
	
	public String getSTART_HOUR() {
		return START_HOUR;
	}

	public void setSTART_HOUR(String sTART_HOUR) {
		START_HOUR = sTART_HOUR;
	}

	public String getEND_HOUR() {
		return END_HOUR;
	}

	public void setEND_HOUR(String eND_HOUR) {
		END_HOUR = eND_HOUR;
	}
	
	public String getSelectPreAltaRequestData(int preAltaReqId){
		select = "select "+ALIAS+".*, "+CatalogueRequestsDAO.ALIAS+".SERVICE_ID, "+CatalogueRequestsDAO.ALIAS+".SERVICE_BLOCK_ID from "+TABLA+" "+ALIAS
				+ " INNER JOIN "+CatalogueRequestsDAO.TABLA+" "+CatalogueRequestsDAO.ALIAS+" ON "+CatalogueRequestsDAO.ALIAS+".CR_ID = "+ALIAS+".CR_ID"
				+ " WHERE "+ALIAS+".PREALTA_REQUEST_ID ="+preAltaReqId;
		
		return select;
	}
	
	public void load(ResultSet r) throws RdhiDAOException {
		try {
			super.load(r);
			SERVICE_ID = r.getInt("SERVICE_ID");
			SERVICE_BLOCK_ID = r.getString("SERVICE_BLOCK_ID");
			//Asignamos a los campos de horas el mismo valor que sus respectivas fechas, para luego formatearlos en el dataModely obtener solo el valor de las horas.
			START_HOUR = r.getString("START_DATE");
			END_HOUR = r.getString("END_DATE");
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo load de " + this.getClass().getName());
		}
	}
	
	public CustomPreAltaRequestDataBean toBean() throws RdhiDAOException {
		try {
			CustomPreAltaRequestDataBean obj = new CustomPreAltaRequestDataBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}
}
