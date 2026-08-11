package customDaos;

import hibernateDaos.Hi1RequestsDAO;

import java.sql.ResultSet;
import java.util.Date;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.Hi1Constants;
import customBeans.CustomHi1PeriodicalCloserBean;
import exceptions.RdhiDAOException;

public class CustomHi1PeriodicalCloserDAO extends Hi1RequestsDAO {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private int HI1_REQUEST_PK_ID;
	private String LIID;
	private int HI1_FILE_TYPE_ID;
	private String END_DATE;
	private String CREATION_DATE;
	
	public int getHI1_REQUEST_PK_ID(){
		return HI1_REQUEST_PK_ID;
	}
	
	public void setHI1_REQUEST_PK_ID(int hI1_REQUEST_PK_ID){
		HI1_REQUEST_PK_ID = hI1_REQUEST_PK_ID;
	}
	
	public String getLIID(){
		return LIID;
	}
	
	public void setLIID(String lIID){
		LIID = lIID;
	}
	
	public int getHI1_FILE_TYPE_ID(){
		return HI1_FILE_TYPE_ID;
	}
	
	public void setHI1_FILE_TYPE_ID(int hI1_FILE_TYPE_ID){
		HI1_FILE_TYPE_ID = hI1_FILE_TYPE_ID;
	}
	
	public String getEND_DATE(){
		return END_DATE;
	}
	
	public void setEND_DATE(String eND_DATE){
		END_DATE = eND_DATE;
	}
	
	public String getCREATION_DATE(){
		return CREATION_DATE;
	}
	
	public void setCREATION_DATE(String cREATION_DATE){
		CREATION_DATE = cREATION_DATE;
	}
	
	public void load(ResultSet r) throws RdhiDAOException {
		
		try {
			
			HI1_REQUEST_PK_ID = r.getInt("HI1_REQUEST_PK_ID");
			LIID = r.getString("LIID");
			HI1_FILE_TYPE_ID = r.getInt("HI1_FILE_TYPE_ID");
			END_DATE = r.getString("END_DATE");
			CREATION_DATE = r.getString("CREATION_DATE");
			
		}  catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException(e.getMessage());
		}
	}
	
	/**
	 * Método que pasa los datos a CustomHi1RequestsBean.
	 */	
	public CustomHi1PeriodicalCloserBean toBean() throws RdhiDAOException {
		try {
			CustomHi1PeriodicalCloserBean obj = new CustomHi1PeriodicalCloserBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException(
					"Error al obtener datos de CustomHi1PeriodicalCloserBean");
		}
	}
	
	
	/**
	 * Método que obtiene todas aquellas peticiones con END_DATE menor al dia de hoy
	 * @param todayDate
	 * @return
	 * @throws Exception
	 */
	public String getSelectDistinctFromCloser(String todayDate)  throws Exception{
		
		select = "SELECT DISTINCT HI1_REQUEST_PK_ID, LIID, HI1_FILE_TYPE_ID, END_DATE, CREATION_DATE " +
				"FROM HI1_REQUESTS " +
				"WHERE END_DATE < '" + todayDate + "' " +
						"AND FLAG_CLOSER = 0 " +
						"AND IS_DELETED = 0 " +
						"AND HI_STATE_ID IN(7,11) " +
						"ORDER BY CREATION_DATE DESC";
		
		return select;
		
	}
	
	/**
	 * Método que obtiene las peticiones CERRADAS POR EXPIRACION de las cuales haya pasado más de una semana
	 * @param date
	 * @return
	 * @throws Exception
	 */
	public String getSelectDistinctAfterWeek (String date) throws Exception { //date = hoy - 1 semana
		
		select = "SELECT DISTINCT HI1_REQUEST_PK_ID, LIID, HI1_FILE_TYPE_ID, END_DATE, CREATION_DATE " +
				" FROM HI1_REQUESTS " +
				" WHERE MODIFICATION_DATE < '" + date + "' " +
				" AND HI_STATE_ID = '" + Constants.CLOSED_EXPIRATION + "'  AND IS_DELETED = 0 ";
		
		return select;
		
	}
	
	
	/**
	 * Método que comprueba si las peticiones contienen peticiones con prorrogas con fecha fin posterior al dia de hoy.
	 * Siempre y que se tenga en cuenta la última prorroga creada como la mas restrictiva
	 * @param liid
	 * @param creationDate
	 * @param todayDate
	 * @return
	 * @throws Exception
	 */
	public String getProrrogasPosteriores(String liid, String creationDate, String todayDate) throws Exception {
		
		select = "SELECT * FROM HI1_REQUESTS " +
				"WHERE LIID = '" + liid + "' AND HI1_FILE_TYPE_ID = '" + Hi1Constants.HI1_FILE_TYPE_EXTENSION_CODE + "' " +
						" AND CREATION_DATE > '" + creationDate + "' " +
						" AND END_DATE > '" + todayDate + "' AND FLAG_CLOSER = 0 " +
						" AND IS_DELETED = 0";
		
		return select;
		
	}
	
	/**
	 * Método que actualiza las peticiones despues de producirse la fecha fin del cese
	 * @param todayDate
	 * @param hi1ReqPkId
	 * @return
	 * @throws Exception
	 */
	public String getUpdateCesesFromCloser(String todayDate, int hi1ReqPkId) throws Exception {
					
		update = "UPDATE HI1_REQUESTS " +
				" SET HI_STATE_ID = '" + Constants.CLOSED + "', FLAG_CLOSER = 1, MODIFICATION_DATE = '" + Utiles.formatDatetoGeneralizedTimeRDHI(new Date()) + "' " +
				" WHERE HI1_REQUEST_PK_ID = '" + hi1ReqPkId + "' ";
		
		return update;
		
	}
	
	
	/**Método que actualiza las peticiones despues de producirse la fecha fin de la ultima prorroga o de la alta
	 * 
	 * @param todayDate
	 * @param hi1ReqPkId
	 * @return
	 * @throws Exception
	 */
	public String getUpdateProrrogasFromCloser(String todayDate, int hi1ReqPkId) throws Exception {
		
		update = "UPDATE HI1_REQUESTS " +
				" SET HI_STATE_ID = '" + Constants.CLOSED_EXPIRATION + "', FLAG_CLOSER = 1, MODIFICATION_DATE = '" + Utiles.formatDatetoGeneralizedTimeRDHI(new Date()) + "' " +
				" WHERE HI1_REQUEST_PK_ID = '" + hi1ReqPkId + "' AND HI_STATE_ID IN (7,11)";
				//+ "' and HI_STATE_ID != " + Constants.MODIFY_SENT_TO_ADMIN;
		
		return update;
		
	}
	
	/**
	 * Método que actualiza el FLAG_CLOSER a 1 para pasar las peticiones a decir que han sido procesadas
	 * @param hi1ReqPkId
	 * @return
	 * @throws Exception
	 */
	public String getUpdateFlagCloser(int hi1ReqPkId) throws Exception {
		
		update = "UPDATE HI1_REQUESTS " +
				" SET FLAG_CLOSER = 1 " +
				" WHERE HI1_REQUEST_PK_ID = '" + hi1ReqPkId + "' and HI_STATE_ID != " + Constants.MODIFY_SENT_TO_ADMIN;
		
		return update;
		
	}

	/**
	 * Método que actualiza el estado de CERRADO POR EXPIRACION a CERRADO
	 * @param hi1ReqPkId
	 * @return
	 * @throws Exception
	 */
	public String getUpdateHiStateAfterWeek(int hi1ReqPkId) throws Exception {
		
		update = "UPDATE HI1_REQUESTS " +
				" SET HI_STATE_ID = '" + Constants.CLOSED + "' " +
				" WHERE HI1_REQUEST_PK_ID = '" + hi1ReqPkId + "' ";
		
		return update;
		
	}
	
}
