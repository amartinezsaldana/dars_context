package customDaos.WithControl;

import exceptions.RdhiDAOException;
import hibernateRspWithControlDaos.DataHeadersDAO;

public class CustomDataHeadersDAO extends DataHeadersDAO {
	
	public CustomDataHeadersDAO() {
		
	}
	public CustomDataHeadersDAO(int dataHeaderPKid) throws RdhiDAOException {
		try {
			super.setDATA_HEADER_ID(dataHeaderPKid);
			getByPk(0);
		} catch (RdhiDAOException e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
            throw new RdhiDAOException(e.getMessage());
		}
	}
	/**
	 * Metodo que devuelve la query necesaria para obtener un objeto de esta clase a partir del REQUEST_NUMBER.
	 * La condicion WARRANT_ID != 0 se aNade para obtener peticiones que no sean de cancel ni getStatus, de las que puede haber varias 
	 * 
	 * @param reqNumber
	 * @return
	 */
	public String getSelectFromReqNumber(String reqNumber)
	{
		select = "select * from "+TABLA+" where REQUEST_NUMBER='"+reqNumber+"'";			
		return select;
	}
}