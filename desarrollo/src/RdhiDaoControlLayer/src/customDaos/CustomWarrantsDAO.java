package customDaos;

import hibernateDaos.DataHeadersDAO;
import hibernateDaos.DiligenciasPreviasDAO;
import hibernateDaos.Hi1RequestsDAO;
import hibernateDaos.SentRequestsDAO;
import hibernateDaos.UserReqPermissionsDAO;
import hibernateDaos.WarrantsDAO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;

import org.apache.commons.beanutils.BeanUtils;

import utilities.FiltroHI1;
import utilities.FiltroRDHI;
import utilities.constants.Constants;
import customBeans.CustomWarrantsBean;
import exceptions.RdhiDAOException;

/**
 * DAO para obtener toda la informacion de un mandamiento de la base de datos
 * 
 * @author DARS
 *
 */
public class CustomWarrantsDAO extends WarrantsDAO {
	public static final String TABLA = "WARRANTS";
	public static final String ALIAS = "warrants";
	
	//Nombre del fichero del mandamiento
	private String WARRANT_FILENAME;
	//Numero de peticiones realizadas del mandamiento
	private int NUM_REQUESTS_DONE;
	//
	private int hasChilds;

	public CustomWarrantsDAO() {
	}

	public CustomWarrantsDAO(int WARRANT_PK_ID, int WARRANT_ID, int NUM_CONTAINED_REQUESTS, String NUM_REF_INTERNA,
			int DILIG_PREV_ID, int COURT_ID, int WARRANT_ROOT_ID) {
		super(WARRANT_PK_ID, WARRANT_ID, NUM_CONTAINED_REQUESTS, NUM_REF_INTERNA, DILIG_PREV_ID, COURT_ID, WARRANT_ROOT_ID);
	}

	public CustomWarrantsDAO(int WARRANT_PK_ID, int WARRANT_ID, String WARRANT_ID_XML,
			String WARRANT_CREATION_DATE,
			int PROCEDURE_TYPE_ID, String PROCEDURE_NUMBER,
			int NUM_CONTAINED_REQUESTS, String NUM_REF_INTERNA,
			int DILIG_PREV_ID, int COURT_ID, String EDITING_USER_NAME, int CSP_ID, int WARRANT_ATTACHMENT_ID, String ORIGINAL_WARRANT_DATE,
			 int WARRANT_STATE_ID, int WARRANT_REQUEST_TYPE_ID, String WARRANT_DOCUMENT_DATE, int LEA_ID, int IS_DELETED, int WARRANT_ROOT_ID) {
		super(WARRANT_PK_ID, WARRANT_ID, WARRANT_ID_XML, WARRANT_CREATION_DATE,
				PROCEDURE_TYPE_ID, PROCEDURE_NUMBER, NUM_CONTAINED_REQUESTS, NUM_REF_INTERNA, DILIG_PREV_ID, COURT_ID, EDITING_USER_NAME, CSP_ID, WARRANT_ATTACHMENT_ID, 
				ORIGINAL_WARRANT_DATE, WARRANT_STATE_ID, WARRANT_REQUEST_TYPE_ID, WARRANT_DOCUMENT_DATE, LEA_ID, IS_DELETED, WARRANT_ROOT_ID);
	}

	public String getWARRANT_FILENAME() {
		return WARRANT_FILENAME;
	}

	public void setWARRANT_FILENAME(String wARRANT_FILENAME) {
		WARRANT_FILENAME = wARRANT_FILENAME;
	}
	
	public int getNUM_REQUESTS_DONE() {
		return NUM_REQUESTS_DONE;
	}

	public void setNUM_REQUESTS_DONE(int nUM_REQUESTS_DONE) {
		NUM_REQUESTS_DONE = nUM_REQUESTS_DONE;
	}
	
	public int getHasChilds() {
		return hasChilds;
	}

	public void setHasChilds(int hasChilds) {
		this.hasChilds = hasChilds;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			//Se cargan desde aqui todos los valores del bean para poder comprobar si el campo esta en el ResultSet
			try
			{
				super.setWARRANT_PK_ID(r.getInt("WARRANT_PK_ID"));
			}
			catch(SQLException e)
			{
				//Esta excepci�n se lanza si WARRANT_PK_ID no viene en el ResultSet. 
				//Ocurre en el caso en el que estemos cargando el mandamiento con la query obtenida en getSelectForNumRequestsDone(), 
				//para cargar numero de peticiones hechas del mandamiento 
			}
			
			try
			{
				super.setWARRANT_ID(r.getInt("WARRANT_ID"));
			}
			catch(SQLException e)
			{
				//Esta excepci�n se lanza si WARRANT_ID no viene en el ResultSet. 
				//Ocurre en el caso en el que estemos cargando el mandamiento con la query obtenida en getSelectForNumRequestsDone(), 
				//para cargar numero de peticiones hechas del mandamiento 
			}
			
			try
			{
				super.setWARRANT_ID_XML(r.getString("WARRANT_ID_XML"));
			}
			catch(SQLException e)
			{
				//Esta excepci�n se lanza si WARRANT_ID_XML no viene en el ResultSet. 
				//Ocurre en el caso en el que estemos cargando el mandamiento con la query obtenida en getSelectForNumRequestsDone(), 
				//para cargar numero de peticiones hechas del mandamiento 
			}
			
			try
			{
				super.setWARRANT_CREATION_DATE(r.getString("WARRANT_CREATION_DATE"));
			}
			catch(SQLException e)
			{
				//Esta excepci�n se lanza si WARRANT_CREATION_DATE no viene en el ResultSet. 
				//Ocurre en el caso en el que estemos cargando el mandamiento con la query obtenida en getSelectForNumRequestsDone(), 
				//para cargar numero de peticiones hechas del mandamiento 
			}
			
			try
			{
				super.setPROCEDURE_TYPE_ID(r.getInt("PROCEDURE_TYPE_ID"));
			}
			catch(SQLException e)
			{
				//Esta excepci�n se lanza si PROCEDURE_TYPE_ID no viene en el ResultSet. 
				//Ocurre en el caso en el que estemos cargando el mandamiento con la query obtenida en getSelectForNumRequestsDone(), 
				//para cargar numero de peticiones hechas del mandamiento 
			}
			
			try
			{
				super.setPROCEDURE_NUMBER(r.getString("PROCEDURE_NUMBER"));
			}
			catch(SQLException e)
			{
				//Esta excepci�n se lanza si PROCEDURE_NUMBER no viene en el ResultSet. 
				//Ocurre en el caso en el que estemos cargando el mandamiento con la query obtenida en getSelectForNumRequestsDone(), 
				//para cargar numero de peticiones hechas del mandamiento 
			}
			
			try
			{
				super.setNUM_CONTAINED_REQUESTS(r.getInt("NUM_CONTAINED_REQUESTS"));
			}
			catch(SQLException e)
			{
				//Esta excepci�n se lanza si NUM_CONTAINED_REQUESTS no viene en el ResultSet. 
				//Ocurre en el caso en el que estemos cargando el mandamiento con la query obtenida en getSelectForNumRequestsDone(), 
				//para cargar numero de peticiones hechas del mandamiento 
			}
			
			try
			{
				super.setNUM_REF_INTERNA(r.getString("NUM_REF_INTERNA"));
			}
			catch(SQLException e)
			{
				//Esta excepci�n se lanza si NUM_CONTAINED_REQUESTS no viene en el ResultSet. 
				//Ocurre en el caso en el que estemos cargando el mandamiento con la query obtenida en getSelectForNumRequestsDone(), 
				//para cargar numero de peticiones hechas del mandamiento 
			}
			
			try
			{
				WARRANT_FILENAME = r.getString("WARRANT_FILENAME");
			}
			catch(SQLException e)
			{
				//Esta excepci�n se lanza si WARRANT_FILENAME no viene en el ResultSet. 
				//Ocurre en el caso en el que estemos cargando el mandamiento con la query obtenida en getSelectForNumRequestsDone(), 
				//para cargar numero de peticiones hechas del mandamiento 
			}
			
			try
			{
				NUM_REQUESTS_DONE = r.getInt("NUM_REQUESTS_DONE");
			}
			catch(SQLException e)
			{
				//Esta excepci�n se lanza si NUM_REQUESTS_DONE no viene en el ResultSet. 
				//Ocurre en el caso en el que estemos cargando el mandamiento con la query obtenida en getSelectForWarrants()
			}
			
			try
			{
				super.setDILIG_PREV_ID(r.getInt("DILIG_PREV_ID"));
			}
			catch(SQLException e)
			{
				//Esta excepci�n se lanza si DILIG_PREV_ID no viene en el ResultSet. 
				//Ocurre en el caso en el que estemos cargando el mandamiento con la query obtenida en getSelectForWarrants()
			}
			
			try
			{
				super.setCOURT_ID(r.getInt("COURT_ID"));
			}
			catch(SQLException e)
			{
				//Esta excepci�n se lanza si COURT_ID no viene en el ResultSet. 
				//Ocurre en el caso en el que estemos cargando el mandamiento con la query obtenida en getSelectForWarrants()
			}
			
			try
			{
				hasChilds = r.getInt("hasChilds");
			}
			catch(SQLException e)
			{
				//Esta excepci�n se lanza si NUM_REQUESTS_DONE no viene en el ResultSet. 
				//Ocurre en el caso en el que estemos cargando el mandamiento con la query obtenida en getSelectForWarrants()
			}
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException(e.getMessage());
		}
	}
	
	/**
	 * M�todo para obtener la query para cargar los datos de los mandamientos
	 * 
	 * @return
	 */
	public String getSelectForWarrantsHI1(Vector<FiltroHI1> filtros) {
		
		select = "select "+TABLA+".* from "+TABLA;
		
		if(filtros!=null && !filtros.isEmpty()){
			select+=" where 1=1";
			select+= getFiltroHI1(filtros);
		}
			
		log.infoLog("getSelectForWarrants(): "+select);
		return select;
	}
	
	/**
	 * M�todo para obtener la query para cargar los datos de los mandamientos
	 * 
	 * @return
	 */
	public String getSelectForWarrants(Vector<FiltroRDHI> filtros) {
		
		select = "select "+TABLA+".* from "+TABLA;
		
		if(filtros!=null && !filtros.isEmpty())
			select+= getFiltro(filtros);
			
		log.infoLog("getSelectForWarrants(): "+select);
		return select;
	}
	
	public CustomWarrantsBean toBean() throws RdhiDAOException {
		try {
			CustomWarrantsBean obj = new CustomWarrantsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error al obtener datos de CustomWarrantsBean");
		}
	}
	
	/**
	 * Metodo para obtener la query para cargar un mandamiento por warrantIdXml
	 * 
	 * @param warrantIdXml
	 * @return
	 */
	public String getSelectFromIdXml(String warrantIdXml)
	{
		String query = "SELECT * from "+TABLA+" WHERE "+TABLA+".WARRANT_ID_XML = '"+warrantIdXml+"'";
		
		log.infoLog("getSelectFromIdXml(): "+query);
		return query;
	}
	
	/**
	 * Metodo para obtener la query que consultara el numero de peticiones realizadas y totales de un mandamiento.
	 * No tiene en cuenta las peticiones que han sido afectadas por el borrado logico.
	 * 
	 * @param warrantId Id del mandamiento del que se va a contar el numero de peticiones realizadas
	 * @return
	 */
	public String getSelectForNumRequestsDone(int warrantId)
	{
		String query = "SELECT count(DATA_HEADERS.DATA_HEADER_ID) AS NUM_REQUESTS_DONE FROM DATA_HEADERS INNER JOIN sent_requests ON DATA_HEADERS.DATA_HEADER_ID = SENT_REQUESTS.DATA_HEADER_ID WHERE DATA_HEADERS.WARRANT_ID = '"+warrantId+"' AND SENT_REQUESTS.IS_DELETED = 0";
		
		log.debugLog("getSelectForNumRequestsDone(): " + query);
		return query;
	}
	
	/**
	 * M�todo para obtener la query que devuelve las peticiones realizadas y en estado confirmado o enviado de un mandamiento.
	 * No tiene en cuenta las peticiones que han sido afectadas por el borrado logico. ( que no deber�an de llegar a estar confirmadas pero se introduce la condicion por si fuera necesario)
	 * @param warrantId
	 * @return
	 */
	public String getSelectForNumRequestsConfirmed(int warrantId){
		
		String query = "SELECT count (SENT_REQUESTS.SENT_REQUEST_PK_ID) AS NUM_REQUESTS_DONE FROM SENT_REQUESTS"+
				" JOIN DATA_HEADERS ON SENT_REQUESTS.REQUEST_NUMBER = DATA_HEADERS.REQUEST_NUMBER"+
				" WHERE RDHI_STATE IN ( "+ Constants.CONFIRMED +','+Constants.SENT_TO_CSP+" ) AND DATA_HEADERS.WARRANT_ID = "+ warrantId +" AND SENT_REQUESTS.IS_DELETED = 0";
		log.infoLog("getSelectForNumRequestConfirmed(): "+query);
		
		return query;
	}
	
	/**
	 * M�todo para obtener la query que devuelve los mandamientos filtrados por grupo del usuario conectado.
	 * @param userGroup
	 * @return
	 */
	public String getWarrantByUserGroup(String userGroup, int warrantId){
		
		String query = "SELECT * FROM "+TABLA+" JOIN DILIGENCIAS_PREVIAS ON "+TABLA+".DILIG_PREV_ID = DILIGENCIAS_PREVIAS.DILIG_PREV_ID " +
				"WHERE DILIGENCIAS_PREVIAS.COD_GRUPO ='" + userGroup +"' OR WARRANT_PK_ID="+warrantId;
		log.infoLog("getWarrantByUserGroup(): "+query);
		
		return query;
	}
	
	public String getWarrantByAdminSuperGroup(String groupList, int warrantId){
		
		String query = "SELECT * FROM "+TABLA+" JOIN DILIGENCIAS_PREVIAS ON "+TABLA+".DILIG_PREV_ID = DILIGENCIAS_PREVIAS.DILIG_PREV_ID " +
				"INNER JOIN GRUPOS ON DILIGENCIAS_PREVIAS.COD_GRUPO = GRUPOS.COD_GRUPO AND GRUPOS.SUPERGRUPO_ID IN ("+groupList+")";
		log.infoLog("getWarrantByAdminSuperGroup(): "+query);
		
		return query;
	}
	
	public String getSelectAllWarrant(){
		
		String query = "SELECT * FROM "+TABLA;
		log.infoLog("getSelectAllWarrant(): "+query);
		
		return query;
	}
	
	/**
	 * M�todo que devuelve la query para actualizar el n�mero m�ximo de peticiones de un mandamiento.
	 */
	public String getContainedRequestsUpdateQuery(){

		update = "Update " + TABLA + " " + ALIAS + " set " +
				ALIAS + ".NUM_CONTAINED_REQUESTS='"
				+ this.getNUM_CONTAINED_REQUESTS() + "'" +
				" where " + ALIAS + ".WARRANT_ID='" + this.getWARRANT_ID()
				+ "' ";
		
		return update;
	}
	/**
	 * Metodo que nos devuelve el Dilig Previa Id de un Warrant.
	 */
	public int getWarrantDiligPrevId(int warrantId) throws Exception {
		WarrantsDAO warrantDao = new WarrantsDAO();	
		warrantDao.setWARRANT_PK_ID(warrantId);
		warrantDao.select(null,0);
		return warrantDao.getDILIG_PREV_ID();
	}
	
	/**
	 * Metodo que comprueba el estado de las peticiones de un Mandamiento Judicial en la tabla de HIA, tendr� en cuenta si hay peticiones
	 * Vistas por el Administrador para poder editar el mandamiento.
	 * @param warrantPkId
	 * @return
	 */
	public String checkPetitionsStateHIANotAdmin (int warrantPkId) {
		
		select = "Select * from SENT_REQUESTS " +
				"left outer join DATA_HEADERS on SENT_REQUESTS.DATA_HEADER_ID = DATA_HEADERS.data_header_id " +
				"left outer join WARRANTS on DATA_HEADERS.WARRANT_ID = WARRANTS.WARRANT_PK_ID " +
				//"where WARRANTS.WARRANT_PK_ID = '" + warrantPkId + "' and RDHI_STATE >= 4 and SENT_REQUESTS.IS_DELETED = 0";
				"where WARRANTS.WARRANT_PK_ID = '" + warrantPkId + "' and RDHI_STATE IN( "+Constants.CONFIRMED +"," +Constants.SENT_TO_CSP +","+ 
				Constants.CLOSED +","+Constants.CLOSED_EXPIRATION +","+Constants.MODIFY_SENT_TO_ADMIN +","+Constants.MODIFY_CONFIRMED +","+Constants.MODIFY_REJECTED +") and SENT_REQUESTS.IS_DELETED = 0";
		
		return select;
	}
	/**
	 * Metodo que comprueba el estado de las peticiones de un Mandamiento Judicial en la tabla de HIA.
	 * Para el administrador, que ignorar� que hay peticiones Vistas por el Administrador para poder editar el mandamiento.
	 * @param warrantPkId
	 * @return
	 */
	public String checkPetitionsStateHIAForAdmin (int warrantPkId) {
		
		select = "Select * from SENT_REQUESTS " +
				"left outer join DATA_HEADERS on SENT_REQUESTS.DATA_HEADER_ID = DATA_HEADERS.data_header_id " +
				"left outer join WARRANTS on DATA_HEADERS.WARRANT_ID = WARRANTS.WARRANT_PK_ID " +
				//"where WARRANTS.WARRANT_PK_ID = '" + warrantPkId + "' and RDHI_STATE > 4 and SENT_REQUESTS.IS_DELETED = 0";
				"where WARRANTS.WARRANT_PK_ID = '" + warrantPkId + "' and RDHI_STATE IN( "+Constants.CONFIRMED +"," +Constants.SENT_TO_CSP +","+ 
				Constants.CLOSED +","+Constants.CLOSED_EXPIRATION +","+Constants.MODIFY_SENT_TO_ADMIN +","+Constants.MODIFY_CONFIRMED +","+Constants.MODIFY_REJECTED +") and SENT_REQUESTS.IS_DELETED = 0";
		return select;
	}
	/**
	 * Metodo que comprueba el estado de las peticiones de un Mandamiento Judicial en la tabla de HI1.
	 * Para el administrador, que ignorar� que hay peticiones Vistas por el Administrador para poder editar el mandamiento.
	 * @param warrantPkId
	 * @return
	 */
	public String checkPetitionsStateHi1ForAdmin (int warrantPkId) {
		
		select = "select * from HI1_REQUESTS " +
				//"where HI1_REQUESTS.WARRANT_ID = '" + warrantPkId + "' and HI_STATE_ID > 4 and HI1_REQUESTS.IS_DELETED = 0";
				//"where HI1_REQUESTS.WARRANT_ID = '" + warrantPkId + "' and HI_STATE_ID IN( "+Constants.CONFIRMED +","+Constants.SENT_TO_CSP +","+ Constants.CLOSED +" ) and HI1_REQUESTS.IS_DELETED = 0";
				"where HI1_REQUESTS.WARRANT_ID = '" + warrantPkId + "' and HI_STATE_ID IN( "+Constants.CONFIRMED +"," +Constants.SENT_TO_CSP +","+ 
				Constants.CLOSED +","+Constants.CLOSED_EXPIRATION +","+Constants.MODIFY_SENT_TO_ADMIN +","+Constants.MODIFY_CONFIRMED +","+Constants.MODIFY_REJECTED +") AND  HI1_REQUESTS.IS_DELETED = 0";
		return select;
	}
	
	/**
	 * Metodo que comprueba el estado de las peticiones de un Mandamiento Judicial en la tabla de HI1
	 * @param warrantPkId
	 * @return
	 */
	public String checkPetitionsStateHi1NotAdmin (int warrantPkId) {
		
		select = "select * from HI1_REQUESTS " +
				//"where HI1_REQUESTS.WARRANT_ID = '" + warrantPkId + "' and HI_STATE_ID >= 4 and HI1_REQUESTS.IS_DELETED = 0";
				//"where HI1_REQUESTS.WARRANT_ID = '" + warrantPkId + "' and HI_STATE_ID IN( "+Constants.CONFIRMED +","+Constants.SENT_TO_CSP +","+ Constants.SEEN_BY_ADMIN +","+ Constants.CLOSED +" ) and HI1_REQUESTS.IS_DELETED = 0";
				"where HI1_REQUESTS.WARRANT_ID = '" + warrantPkId + "' and HI_STATE_ID IN( "+Constants.CONFIRMED +"," +Constants.SENT_TO_CSP +","+ 
				Constants.CLOSED +","+Constants.CLOSED_EXPIRATION +","+Constants.MODIFY_SENT_TO_ADMIN +","+Constants.MODIFY_CONFIRMED +","+Constants.MODIFY_REJECTED +") AND  HI1_REQUESTS.IS_DELETED = 0";
		return select;
	}
	
	/**
	 * 
	 * @param filtros
	 * @return
	 */
	public String getSelectFromDiligPrevIdForAvailablesTree(Vector<FiltroRDHI> filtros){
		
		select = "select "+ALIAS+".WARRANT_PK_ID, "+ALIAS+".WARRANT_ID, "+ALIAS+".WARRANT_ID_XML, " +
				ALIAS+".WARRANT_CREATION_DATE, "+ALIAS+".PROCEDURE_TYPE_ID, "+ALIAS+".PROCEDURE_NUMBER, " +
				ALIAS+".NUM_CONTAINED_REQUESTS, "+ALIAS+".NUM_REF_INTERNA, "+ALIAS+".DILIG_PREV_ID, " +
				ALIAS+".COURT_ID, count(distinct "+SentRequestsDAO.ALIAS+".SENT_REQUEST_PK_ID || "+Hi1RequestsDAO.ALIAS+".HI1_REQUEST_PK_ID) as hasChilds from "+TABLA+ " " + ALIAS 
				+ " left join "+DiligenciasPreviasDAO.TABLA+" "+DiligenciasPreviasDAO.ALIAS+" on "+DiligenciasPreviasDAO.ALIAS+".dilig_prev_id = "+ALIAS+".dilig_prev_id"
				+ " left join DATA_HEADERS "+DataHeadersDAO.ALIAS+" on "+DataHeadersDAO.ALIAS+".WARRANT_ID = "+ALIAS+".WARRANT_PK_ID"
				+ " left join sent_requests "+SentRequestsDAO.ALIAS+" on "+SentRequestsDAO.ALIAS+".REQUEST_NUMBER = "+DataHeadersDAO.ALIAS+".REQUEST_NUMBER "
				+ " left join hi1_requests "+Hi1RequestsDAO.ALIAS+" on "+Hi1RequestsDAO.ALIAS+".WARRANT_ID = "+ALIAS+".WARRANT_PK_ID"
				+ " where ("+SentRequestsDAO.ALIAS+".sent_request_pk_id is not null " +
				" or " +Hi1RequestsDAO.ALIAS+".hi1_request_pk_id is not null) ";
		
		if(filtros!=null && !filtros.isEmpty()){
			select+= getFiltro(filtros);
		}
		select += " GROUP BY "+ALIAS+".WARRANT_PK_ID, "+ALIAS+".WARRANT_ID, "+ALIAS+".WARRANT_ID_XML, "+ALIAS+".WARRANT_CREATION_DATE, "+ALIAS+".PROCEDURE_TYPE_ID, "+ALIAS+".PROCEDURE_NUMBER, "+ALIAS+".NUM_CONTAINED_REQUESTS, "+ALIAS+".NUM_REF_INTERNA, "+ALIAS+".DILIG_PREV_ID, "+ALIAS+".COURT_ID";
		return select;
	}
	
	/**
	 * 
	 * @param userName
	 * @param filtros
	 * @return
	 */
	public String getSelectFromDiligPrevIdForAvailablesTreeWithPermissions(String userName, Vector<FiltroRDHI> filtros){

		select = "select "+ALIAS+".WARRANT_PK_ID, "+ALIAS+".WARRANT_ID, "+ALIAS+".WARRANT_ID_XML, " +
				ALIAS+".WARRANT_CREATION_DATE, "+ALIAS+".PROCEDURE_TYPE_ID, "+ALIAS+".PROCEDURE_NUMBER, " +
				ALIAS+".NUM_CONTAINED_REQUESTS, "+ALIAS+".NUM_REF_INTERNA, "+ALIAS+".DILIG_PREV_ID, " +
				ALIAS+".COURT_ID, count(distinct "+SentRequestsDAO.ALIAS+".SENT_REQUEST_PK_ID || "+Hi1RequestsDAO.ALIAS+".HI1_REQUEST_PK_ID) as hasChilds from "+TABLA+ " " + ALIAS 
				+ " left join "+DiligenciasPreviasDAO.TABLA+" "+DiligenciasPreviasDAO.ALIAS+" on "+DiligenciasPreviasDAO.ALIAS+".dilig_prev_id = "+ALIAS+".dilig_prev_id"
				+ " left join DATA_HEADERS "+DataHeadersDAO.ALIAS+" on "+DataHeadersDAO.ALIAS+".WARRANT_ID = "+ALIAS+".WARRANT_PK_ID"
				+ " left join sent_requests "+SentRequestsDAO.ALIAS+" on "+SentRequestsDAO.ALIAS+".REQUEST_NUMBER = "+DataHeadersDAO.ALIAS+".REQUEST_NUMBER "
				+ " left join hi1_requests "+Hi1RequestsDAO.ALIAS+" on "+Hi1RequestsDAO.ALIAS+".WARRANT_ID = "+ALIAS+".WARRANT_PK_ID"
				+ " inner join " + UserReqPermissionsDAO.TABLA + " " +UserReqPermissionsDAO.ALIAS+" on ("+UserReqPermissionsDAO.ALIAS+".hi_request_id = "+SentRequestsDAO.ALIAS+".sent_request_pk_id"
				+ " or "+Hi1RequestsDAO.ALIAS+".hi1_request_pk_id = "+UserReqPermissionsDAO.ALIAS+".hi_request_id)"
				+ " where "+UserReqPermissionsDAO.ALIAS+".user_name = '"+userName+"' and "+UserReqPermissionsDAO.ALIAS+".visibility = "+Constants.VISIBILITY_YES
				+ " and ("+SentRequestsDAO.ALIAS+".sent_request_pk_id is not null " 
				+ " or " +Hi1RequestsDAO.ALIAS+".hi1_request_pk_id is not null) ";
		
		if(filtros!=null && !filtros.isEmpty()){
			select+= getFiltro(filtros);
		}
			
		select += " GROUP BY "+ALIAS+".WARRANT_PK_ID, "+ALIAS+".WARRANT_ID, "+ALIAS+".WARRANT_ID_XML, "+ALIAS+".WARRANT_CREATION_DATE, "+ALIAS+".PROCEDURE_TYPE_ID, "+ALIAS+".PROCEDURE_NUMBER, "+ALIAS+".NUM_CONTAINED_REQUESTS, "+ALIAS+".NUM_REF_INTERNA, "+ALIAS+".DILIG_PREV_ID, "+ALIAS+".COURT_ID";
		return select;
	}

	/**
	 * Query para limpiar el EDITING_USER_ID de las peticiones que tenia el usuario que sale de 
	 * la aplicaci�n.
	 * @param userName
	 * @return
	 */
	public String updateEditUserOnExitQuery(String userName){
		
		String update ="UPDATE WARRANTS set EDITING_USER_NAME = '' WHERE EDITING_USER_NAME = '"+userName+"'";
				
		return update;
	}
	
	/**
	 * M�todo que nos da el Warrant_PK_ID si le pasamos el ID_XML
	 */
	public String getWarrantPkIdfromWarrantIdXml (String warrantIdXml) {
		
		String select = "Select * from WARRANTS where WARRANTS.WARRANT_ID_XML = '" + warrantIdXml + "' ";
		
		return select;
		
	}
	
	public String getIdXmlfromSentReq(int sentRequestId) {
		
		String select = " select * from  WARRANTS " +
				"left join DATA_HEADERS on WARRANTS.WARRANT_PK_ID = DATA_HEADERS.WARRANT_ID " +
				"left join SENT_REQUESTS on DATA_HEADERS.DATA_HEADER_ID = SENT_REQUESTS.DATA_HEADER_ID where SENT_REQUESTS.SENT_REQUEST_PK_ID = '" + sentRequestId + "'";
		
		return select;
	}
	
	/**
	 * M�todo para recuperar el warrant original guardado en la tabla temporal para modificaci�n por rechazo
	 * @param warrantPkId
	 * @return
	 */
	public String getWarrantOriginalTmpItem(int warrantPkId){
		
		String query="select * from WARRANTS_ORIGINAL_BCK where WARRANT_PK_ID= " + warrantPkId + " ";
		
		return query;
		
	}
	/**
	 * M�todo que devuelve un warrant al estado que ten�a antes de la modificacion por rechazo
	 * @param warrantPkId
	 * @return
	 */
	public String getRollbackOriginalTmpItem(int warrantPkId){
		
		String query="update WARRANTS "+
				"set( "+
				"WARRANTS.WARRANT_PK_ID, "+
				"WARRANTS.WARRANT_ID, "+
				"WARRANTS.WARRANT_ID_XML, "+
				"WARRANTS.WARRANT_CREATION_DATE, "+
				"WARRANTS.PROCEDURE_TYPE_ID, "+
				"WARRANTS.PROCEDURE_NUMBER, "+
				"WARRANTS.NUM_CONTAINED_REQUESTS, "+
				"WARRANTS.NUM_REF_INTERNA, "+
				"WARRANTS.DILIG_PREV_ID, "+
				"WARRANTS.COURT_ID, "+
				"WARRANTS.EDITING_USER_NAME, "+
				"WARRANTS.CSP_ID, "+
				"WARRANTS.WARRANT_ATTACHMENT_ID, "+
				"WARRANTS.ORIGINAL_WARRANT_DATE, "+
				"WARRANTS.WARRANT_STATE_ID, "+
				"WARRANTS.WARRANT_REQUEST_TYPE_ID, "+
				"WARRANTS.WARRANT_DOCUMENT_DATE, "+
				"WARRANTS.IS_DELETED, "+
				"WARRANTS.LEA_ID "+
				") = (select "+
				"WARRANTS_ORIGINAL_BCK.WARRANT_PK_ID WARRANT_PK_ID, "+
				"WARRANTS_ORIGINAL_BCK.WARRANT_ID WARRANT_ID, "+
				"WARRANTS_ORIGINAL_BCK.WARRANT_ID_XML WARRANT_ID_XML, "+
				"WARRANTS_ORIGINAL_BCK.WARRANT_CREATION_DATE WARRANT_CREATION_DATE, "+
				"WARRANTS_ORIGINAL_BCK.PROCEDURE_TYPE_ID PROCEDURE_TYPE_ID, "+
				"WARRANTS_ORIGINAL_BCK.PROCEDURE_NUMBER PROCEDURE_NUMBER, "+
				"WARRANTS_ORIGINAL_BCK.NUM_CONTAINED_REQUESTS NUM_CONTAINED_REQUESTS, "+
				"WARRANTS_ORIGINAL_BCK.NUM_REF_INTERNA NUM_REF_INTERNA, "+
				"WARRANTS_ORIGINAL_BCK.DILIG_PREV_ID DILIG_PREV_ID, "+
				"WARRANTS_ORIGINAL_BCK.COURT_ID COURT_ID, "+
				"WARRANTS_ORIGINAL_BCK.EDITING_USER_NAME EDITING_USER_NAME, "+
				"WARRANTS_ORIGINAL_BCK.CSP_ID CSP_ID, "+
				"WARRANTS_ORIGINAL_BCK.WARRANT_ATTACHMENT_ID WARRANT_ATTACHMENT_ID, "+
				"WARRANTS_ORIGINAL_BCK.ORIGINAL_WARRANT_DATE ORIGINAL_WARRANT_DATE, "+
				"WARRANTS_ORIGINAL_BCK.WARRANT_STATE_ID WARRANT_STATE_ID, "+
				"WARRANTS_ORIGINAL_BCK.WARRANT_REQUEST_TYPE_ID WARRANT_REQUEST_TYPE_ID, "+
				"WARRANTS_ORIGINAL_BCK.WARRANT_DOCUMENT_DATE WARRANT_DOCUMENT_DATE, "+
				"WARRANTS_ORIGINAL_BCK.IS_DELETED IS_DELETED, "+
				"WARRANTS_ORIGINAL_BCK.LEA_ID LEA_ID "+
				"from WARRANTS_ORIGINAL_BCK where WARRANTS_ORIGINAL_BCK.WARRANT_PK_ID= " + warrantPkId +
				") "+
				"where WARRANTS.WARRANT_PK_ID=" + warrantPkId;
		
		return query;
	}
	
	/**
	 * metodo que devuelve la query para hacer update de warrant_root_id segun el warrantPkId
	 * @param warrantPkId
	 * @return
	 */
	public String getUpdateWarrantRootIdQuery(int warrantPkId){
		
		String query = "UPDATE WARRANTS SET WARRANT_ROOT_ID=" + warrantPkId + " WHERE WARRANT_PK_ID=" + warrantPkId;
		return query;
	}
	/**
	 * metodo que devuelve la query para comprobar las peticiones de HIA pendientes de enviar
	 * @return
	 */
	public String getWarrantPendingToSendHiaQuery(){
		String query = " select warrants.warrant_pk_id FROM sent_requests JOIN data_headers ON sent_requests.request_number = data_headers.request_number" +
				" JOIN warrants ON data_headers.warrant_id = warrants.warrant_pk_id" +
				" WHERE RDHI_STATE IN (5,7,8,9,10,11,12) AND CO001_PROCESS_ID = 4 AND sent_requests.IS_DELETED = 0 and warrants.warrant_pk_id =  warrants.warrant_pk_id order by warrants.WARRANT_CREATION_DATE asc fetch FIRST ROW ONLY";
		return query;
	}
	/**
	 * metodo que hace el rollback de los mandamientos segun el warrant_root_id
	 * @param warrantPkId
	 * @return
	 */
	public String getRollbackWarrantRootIdQuery(int warrantPkId){
		
		String query = "DELETE WARRANTS WHERE WARRANT_ROOT_ID=" + warrantPkId;
		return query;
	}
	
	/**
	 * Metodo que devuelve la query para obtener los datos de varios mandamientos a la vez
	 * 
	 * @param warrantPkIdList
	 * @return
	 */
	public String getSelectWarrantsData(String warrantPkIdList) {
		String query = "SELECT * FROM "+TABLA+" WHERE WARRANT_PK_ID IN ("+warrantPkIdList+")";
		return query;
	}
	
	
	/**
	 * Metodo que devuelve la query para actualizar el campo EDITING_USER_NAME
	 * 
	 * @param warrantPkIdList
	 * @param userName
	 * @return
	 */
	public String getUpdateWarrantsEditingUser(String warrantPkIdList, String userName) {
		String query = "UPDATE "+TABLA+" SET EDITING_USER_NAME = '"+userName+"' WHERE WARRANT_PK_ID IN ("+warrantPkIdList+")";
		return query;
	}
	
	
	/**
	 * Metodo que devuelve la query para desbloquear los mandamientos de la lista, 
	 * comprobando que estaban bloqueados previamente para el usuario pasado por parametro
	 * 
	 * @param warrantPkIdList
	 * @param userName
	 * @return
	 */
	public String getUnlockWarrantsByUser(String warrantPkIdList, String userName) {
		String query = "UPDATE "+TABLA+" SET EDITING_USER_NAME = '' WHERE WARRANT_PK_ID IN ("+warrantPkIdList+") AND EDITING_USER_NAME = "+userName;
		return query;
	}
}
