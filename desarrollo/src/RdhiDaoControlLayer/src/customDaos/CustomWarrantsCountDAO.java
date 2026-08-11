package customDaos;

import hibernateDaos.WarrantsDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.constants.Constants;
import customBeans.CustomWarrantsCountBean;
import exceptions.RdhiDAOException;

public class CustomWarrantsCountDAO extends WarrantsDAO {

	private String WARRANT_ID_XML;
	private int COUNT_HIA;
	private int COUNT_HI1;
	
	public String getWARRANT_ID_XML(){
		return WARRANT_ID_XML;
	}
	
	public void setWARRANT_ID_XML(String wARRANT_ID_XML){
		WARRANT_ID_XML =  wARRANT_ID_XML;
	}
	
	public int getCOUNT_HIA(){
		return COUNT_HIA;
	}
	
	public void setCOUNT_HIA(int cOUNT_HIA){
		COUNT_HIA = cOUNT_HIA;
	}
	
	public int getCOUNT_HI1(){
		return COUNT_HI1;
	}
	
	public void setCOUNT_HI1(int cOUNT_HI1){
		COUNT_HI1 = cOUNT_HI1;
	}
	
	public void load(ResultSet r) throws RdhiDAOException {
		
		try {

			WARRANT_ID_XML = r.getString("WARRANT_ID_XML");
			COUNT_HIA = r.getInt("COUNT_HIA");
			COUNT_HI1 = r.getInt("COUNT_HI1");

		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo load de "
					+ this.getClass().getName());
		}
	}
	
	public CustomWarrantsCountBean toBean() throws RdhiDAOException {
		try {
			CustomWarrantsCountBean obj = new CustomWarrantsCountBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}
	
	/**
	 * Método que devuelve cuantas peticiones HI1 e HIA contiene un Mandamiento Judicial determinado
	 * @param warrantPkId
	 * @return
	 */
	public String getRequestFromWarrantPkId (int warrantPkId) {
		
		select= "select WARRANTS.WARRANT_ID_XML, " +
				" COUNT(DISTINCT SENT_REQUESTS.SENT_REQUEST_PK_ID) AS count_HIA, " +
				" COUNT(DISTINCT HI1_REQUESTS.HI1_REQUEST_ID) AS count_HI1 " +
				" FROM warrants " +
				" LEFT JOIN DATA_HEADERS on WARRANTS.WARRANT_PK_ID = DATA_HEADERS.WARRANT_ID  " +
				" LEFT JOIN SENT_REQUESTS on DATA_HEADERS.DATA_HEADER_ID = SENT_REQUESTS.DATA_HEADER_ID and sent_requests.IS_DELETED = 0" +
				" LEFT JOIN HI1_REQUESTS on WARRANTS.WARRANT_PK_ID = HI1_REQUESTS.WARRANT_ID and HI1_REQUESTS.IS_DELETED = 0  " +
				" where warrants.WARRANT_PK_ID = " + warrantPkId + " " +
				" GROUP BY WARRANTS.WARRANT_ID_XML ";
		
		return select;
	}
	
	/**
	 * Método que devuelve cuantas peticiones HI1 e HIA PENDIENTES contiene un Mandamiento Judicial determinado
	 * @param warrantPkId
	 * @return
	 */
	public String getPendientesFromWarrantPkId (int warrantPkId) {
		
		select= "select WARRANTS.WARRANT_ID_XML, " +
				" COUNT(DISTINCT SENT_REQUESTS.SENT_REQUEST_PK_ID) AS count_HIA, " +
				" COUNT(DISTINCT HI1_REQUESTS.HI1_REQUEST_ID) AS count_HI1 " +
				" FROM warrants " +
				" LEFT JOIN DATA_HEADERS on WARRANTS.WARRANT_PK_ID = DATA_HEADERS.WARRANT_ID  " +
				" LEFT JOIN SENT_REQUESTS on DATA_HEADERS.DATA_HEADER_ID = SENT_REQUESTS.DATA_HEADER_ID and sent_requests.IS_DELETED = 0 and SENT_REQUESTS.RDHI_STATE in (" + Constants.SENT_TO_ADMIN + "," + Constants.SEEN_BY_ADMIN + ")  " +
				" LEFT JOIN HI1_REQUESTS on WARRANTS.WARRANT_PK_ID = HI1_REQUESTS.WARRANT_ID and HI1_REQUESTS.IS_DELETED = 0  and HI1_REQUESTS.HI_STATE_ID in (" + Constants.SENT_TO_ADMIN + "," + Constants.SEEN_BY_ADMIN + "," + Constants.MODIFY_SENT_TO_ADMIN + ") " +
				" where warrants.WARRANT_PK_ID = " + warrantPkId + " " +
				" GROUP BY WARRANTS.WARRANT_ID_XML ";
		
		return select;
		
	}
	
	/**
	 * Método que devuelve cuantas peticiones HI1 e HIA RECHAZADAS contiene un Mandamiento Judicial determinado
	 * @param warrantPkId
	 * @return
	 */
	public String getRechazadasFromWarrantPkId (int warrantPkId) {
		
		select= "select WARRANTS.WARRANT_ID_XML, " +
				" COUNT(DISTINCT SENT_REQUESTS.SENT_REQUEST_PK_ID) AS count_HIA, " +
				" COUNT(DISTINCT HI1_REQUESTS.HI1_REQUEST_ID) AS count_HI1 " +
				" FROM warrants " +
				" LEFT JOIN DATA_HEADERS on WARRANTS.WARRANT_PK_ID = DATA_HEADERS.WARRANT_ID  " +
				" LEFT JOIN SENT_REQUESTS on DATA_HEADERS.DATA_HEADER_ID = SENT_REQUESTS.DATA_HEADER_ID and sent_requests.IS_DELETED = 0 and SENT_REQUESTS.RDHI_STATE = " + Constants.REJECTED + "  " +
				" LEFT JOIN HI1_REQUESTS on WARRANTS.WARRANT_PK_ID = HI1_REQUESTS.WARRANT_ID and HI1_REQUESTS.IS_DELETED = 0  and HI1_REQUESTS.HI_STATE_ID = " + Constants.REJECTED + " "+
				" where warrants.WARRANT_PK_ID = " + warrantPkId + " " +
				" GROUP BY WARRANTS.WARRANT_ID_XML ";
		
		return select;
		
	}
	
	/**
	 * Método que devuelve cuantas peticiones HI1 e HIA estan AUN SIN CONFIRMAR, es decir, que esten como Borrado
	 * @param warrantPkId
	 * @return
	 */
	public String getSinConfirmarFromWarrantPkId (int warrantPkId) {
		
		select= "select WARRANTS.WARRANT_ID_XML, " +
				" COUNT(DISTINCT SENT_REQUESTS.SENT_REQUEST_PK_ID) AS count_HIA, " +
				" COUNT(DISTINCT HI1_REQUESTS.HI1_REQUEST_ID) AS count_HI1 " +
				" FROM warrants " +
				" LEFT JOIN DATA_HEADERS on WARRANTS.WARRANT_PK_ID = DATA_HEADERS.WARRANT_ID  " +
				" LEFT JOIN SENT_REQUESTS on DATA_HEADERS.DATA_HEADER_ID = SENT_REQUESTS.DATA_HEADER_ID and sent_requests.IS_DELETED = 0 and SENT_REQUESTS.RDHI_STATE < " + Constants.CONFIRMED + "  " +
				" LEFT JOIN HI1_REQUESTS on WARRANTS.WARRANT_PK_ID = HI1_REQUESTS.WARRANT_ID and HI1_REQUESTS.IS_DELETED = 0  and HI1_REQUESTS.HI_STATE_ID < " + Constants.CONFIRMED + " "+
				" where warrants.WARRANT_PK_ID = " + warrantPkId + " " +
				" GROUP BY WARRANTS.WARRANT_ID_XML ";
		
		return select;
		
	}
	
	
}
