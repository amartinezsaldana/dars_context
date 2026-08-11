package customDaos.WithControl;

import hibernateRspWithControlDaos.ResponsesDAO;

import java.io.IOException;
import java.net.URISyntaxException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import dao.BDproxyRDHI_RSP;

import utilities.Utiles;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import exceptions.RdhiNoPropertyFoundException;
import exceptions.RdhiSQLConnectionException;

public class CustomResponsesDAO extends ResponsesDAO {

	public CustomResponsesDAO() {
		
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelectFileName() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".RESPONSE_FILENAME='" + this.getRESPONSE_FILENAME()
				+ "'";
		return select;
	}

	/**
	 * Metodo que devuelve la query necesaria para obtener un Responses a partir del nombre del fichero
	 * 
	 * @param fileName
	 * @return
	 */
	public String getSelectFromFileName()
	{
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".RESPONSE_FILENAME='"
				+ this.getRESPONSE_FILENAME() + "'";
		
		return select;
	}
	/**
	 * Obtiene un ResponseDAO a partir de su Filename.
	 */
	public ResponsesDAO getElementByFilename(String filename) throws RdhiManagerException {
		try 
		{
			ResponsesDAO responseDao = new ResponsesDAO();
			responseDao.setRESPONSE_FILENAME(filename);
			this.setRESPONSE_FILENAME(filename);
			//Obtenemos la query ordenada por PK descendente para solo quedarnos con el primero en el metodo getBean
			String queryDH = this.getSelectFileName();
			
			responseDao.getBean(null, queryDH, 0);
			
			return responseDao;
		} 
		catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	public ResponsesDAO getElementByReqNumber(String reqNumber) throws RdhiManagerException {
		try 
		{
			ResponsesDAO responseDao = new ResponsesDAO();
			responseDao.setRESPONSE_FILENAME(reqNumber);
			this.setRESPONSE_FILENAME(reqNumber);
			//Obtenemos la query ordenada por PK descendente para solo quedarnos con el primero en el metodo getBean
			String queryDH = this.getSelectResponseReqNumber(reqNumber);
			
			responseDao.getBean(null, queryDH, 0);
			
			return responseDao;
		} 
		catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	public String getSelectResponseReqNumber(String reqNumber){
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".RESPONSE_FILENAME LIKE ('%"+reqNumber+"%')";
		return select;
	}
	
	/**
	 * Obtiene la query que recupera las respuesta de una peticion en funcion de su PKId
	 * @return
	 */
	public String getResponseIdFromRequestPKId(){
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".SENT_REQUEST_PK_ID='" + this.getSENT_REQUEST_PK_ID()
				+ "'";
		return select;
	}
	
	/**
	 * Obtiene la query que recupera las respuestas de tipo rpmsg de una peticion en funcion de su PKId
	 * @return
	 * @throws RdhiManagerException 
	 */
	public String getResponseMsgFromRequestPKId() throws RdhiManagerException{
		try{
			String formatString = Utiles.readConfigWithException("ReceptionFileFormats","DwmsConfig");
			String[] formats = formatString.split(",");
			select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
					+ " where " + ALIAS + ".SENT_REQUEST_PK_ID='" + this.getSENT_REQUEST_PK_ID()
					+ "' AND "+ ALIAS + ".RESPONSE_FILENAME LIKE '%_rpmsg%'" 
					+ " OR "+ ALIAS + ".SENT_REQUEST_PK_ID='" + this.getSENT_REQUEST_PK_ID() 
					+ "' AND (";
			if(formats.length > 0){
				for(int i = 0 ; i < formats.length-2 ; i++){
					select = select.concat( ALIAS + ".RESPONSE_FILENAME LIKE '%." + formats[i] +"%' OR " );
				}
				select = select.concat( ALIAS + ".RESPONSE_FILENAME LIKE '%." + formats[formats.length-1] +"%' ) " );
			}
		}catch(IOException e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (URISyntaxException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (RdhiNoPropertyFoundException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		return select;
	}
	
	/**
	 * Query para actualizar el response process state id
	 */
	public String updateResponseProcessStateQuery(int id, int status) {
		String query = "UPDATE " + TABLA + " SET RESPONSE_PROCESS_STATE_ID = " + status + " WHERE " + TABLA+ ".RESPONSE_ID = " + id;
		log.infoLog("updateResponseProcessStateQuery(): "+select);
		return query;
	}
	/**
	 * Query para actualizar el SENT_REQUEST_PK_ID
	 */
	public String updateResponseSentRequestPkId(int id, int sentRequest) {
		String query = "UPDATE " + TABLA + " SET SENT_REQUEST_PK_ID = " + sentRequest + " WHERE " + TABLA+ ".RESPONSE_ID = " + id;
		log.infoLog("updateResponseSentRequestPkId(): "+select);
		return query;
	}
	/**
	 * Query para actualizar el FILEPATH
	 */
	public String updateResponseFilePath(int id, String filePath) {
		String query = "UPDATE " + TABLA + " SET FILEPATH = '" + filePath + "' WHERE " + TABLA+ ".RESPONSE_ID = " + id;
		log.infoLog("updateResponseFilePath(): "+select);
		return query;
	}
	
	/**
	 * PreparedStatement que interactua con la tabla de respuestas en base a la query pasada por argumento.
	 */
	public int updateResponse(String query) throws RdhiSQLConnectionException, RdhiDAOException {
		int count = 0;
		Connection con = null;
		BDproxyRDHI_RSP BDP = new BDproxyRDHI_RSP();
		PreparedStatement pst = null;
		try {
			con = BDP.getConnection(0);
			pst = con.prepareStatement(query);
			synchronized (this) {
				count = pst.executeUpdate();
			}
		} catch(RdhiSQLConnectionException e) {
			logError.errorLog(CustomResponsesDAO.class,
					"Excepcion " + e.getClass().getName() + " en clase  CustomPrealtaRequestDAO: " + e.getMessage(), e);
			throw e;
		} catch (SQLException e) {
			logError.errorLog(CustomResponsesDAO.class,
					"Excepcion " + e.getClass().getName() + " en clase  CustomPrealtaRequestDAO: " + e.getMessage(), e);
			throw new RdhiDAOException(e.getMessage());
		} catch (Exception e) {
			logError.errorLog(CustomResponsesDAO.class,
					"Excepcion " + e.getClass().getName() + " en clase  CustomPrealtaRequestDAO:: " + e.getMessage(), e);
			throw new RdhiDAOException(e.getMessage());
		}finally {
			String exMsg = "";
			
            try { if (pst != null) pst.close(); } catch (Exception e) {
            	logError.errorLog(CustomResponsesDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomPrealtaRequestDAO: "+e.getMessage(),e);
            	exMsg=e.getMessage();
            }
            try { if (con != null) con.close(); } catch (Exception e) {
            	logError.errorLog(CustomResponsesDAO.class, "Excepcion "+e.getClass().getName()+" en clase  CustomPrealtaRequestDAO: "+e.getMessage(),e);
            	exMsg= exMsg.isEmpty() ? e.getMessage() : exMsg;
            }
            
            if(!exMsg.isEmpty()){
            	throw new RdhiDAOException(exMsg);
            }
		}
		return count;
	}
}