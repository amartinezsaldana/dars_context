package customDaos;

import hibernateDaos.DataHeadersDAO;
import hibernateDaos.DiligenciasPreviasDAO;
import hibernateDaos.Hi1RequestsDAO;
import hibernateDaos.SentRequestsDAO;
import hibernateDaos.UserReqPermissionsDAO;
import hibernateDaos.WarrantsDAO;

import java.sql.ResultSet;
import java.util.Vector;

import org.apache.commons.beanutils.BeanUtils;

import utilities.FiltroRDHI;
import utilities.constants.AuditConstants;
import utilities.constants.Constants;
import customBeans.CustomDiligenciasPreviasBean;
import exceptions.RdhiDAOException;

public class CustomDiligenciasPreviasDAO extends DiligenciasPreviasDAO {
	public static final String TABLA = "DILIGENCIAS_PREVIAS";
	public static final String ALIAS = "diligencias_previas";
	
	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}
	
	private int hasChilds;
	
	/**
	 * Método que devuelve las dps para el arbol de disponibles
	 * @param filtros
	 * @param connectedUserId
	 * @return
	 */
	public String getSelectFromCodGrupoForAvailablesTree(Vector<FiltroRDHI> filtros, String connectedUserName, int userPkId)
	{
		select = "select "+ALIAS+".*, count(unique("+WarrantsDAO.ALIAS+".WARRANT_PK_ID)) as hasChilds from " + TABLA + " " + ALIAS
				+ " left join warrants "+WarrantsDAO.ALIAS+" on "+WarrantsDAO.ALIAS+".dilig_prev_id = "+ALIAS+".dilig_prev_id"
				+ " left join DATA_HEADERS "+DataHeadersDAO.ALIAS+" on "+DataHeadersDAO.ALIAS+".WARRANT_ID = "+WarrantsDAO.ALIAS+".WARRANT_PK_ID"
				+ " left join sent_requests "+SentRequestsDAO.ALIAS+" on "+SentRequestsDAO.ALIAS+".REQUEST_NUMBER = "+DataHeadersDAO.ALIAS+".REQUEST_NUMBER "
				+ " left join hi1_requests "+Hi1RequestsDAO.ALIAS+" on "+Hi1RequestsDAO.ALIAS+".WARRANT_ID = "+WarrantsDAO.ALIAS+".WARRANT_PK_ID"
				
				//Hacemos el join con la tabla de diligencias previas para el filtrado de visualizacion por "grupos"				
				+" INNER JOIN AD_USER_HIERARCHY_RELS ON " +
				" DILIGENCIAS_PREVIAS.AD_H_NODE_ID = AD_USER_HIERARCHY_RELS.H_NODE_ID " +
				" AND AD_USER_HIERARCHY_RELS.USER_ID =  "+ userPkId
				
				+ " where " 
				+ " ("+SentRequestsDAO.ALIAS+".sent_request_pk_id is not null " +
				" or " +Hi1RequestsDAO.ALIAS+".hi1_request_pk_id is not null) ";
 
	  	if(filtros!=null && !filtros.isEmpty())
		{
			select+= getFiltro(filtros);
		}
		
	  	select += " GROUP BY "+ALIAS+".DILIG_PREV_ID, "+ALIAS+".DILIG_PREV_NAME, "+ALIAS+".COD_GRUPO, "+ALIAS+".YEAR, "+ALIAS+".AD_H_NODE_ID";
		return select;

	}
	
	/**
	 * 
	 * @param filtros
	 * @param connectedUserName
	 * @return
	 */
	public String getSelectWithPermissionsForAvailablesTree(Vector<FiltroRDHI> filtros, String connectedUserName, int userPkId)
	{
		select = "select "+ALIAS+".*, count(unique("+WarrantsDAO.ALIAS+".WARRANT_PK_ID)) as hasChilds from " + TABLA + " " + ALIAS
				+ " left join warrants "+WarrantsDAO.ALIAS+" on "+WarrantsDAO.ALIAS+".dilig_prev_id = "+ALIAS+".dilig_prev_id"
				+ " left join DATA_HEADERS "+DataHeadersDAO.ALIAS+" on "+DataHeadersDAO.ALIAS+".WARRANT_ID = "+WarrantsDAO.ALIAS+".WARRANT_PK_ID"
				+ " left join sent_requests "+SentRequestsDAO.ALIAS+" on "+SentRequestsDAO.ALIAS+".REQUEST_NUMBER = "+DataHeadersDAO.ALIAS+".REQUEST_NUMBER "
				+ " left join hi1_requests "+Hi1RequestsDAO.ALIAS+" on "+Hi1RequestsDAO.ALIAS+".WARRANT_ID = "+WarrantsDAO.ALIAS+".WARRANT_PK_ID"
				
		
				
				+ " inner join user_req_permissions "+UserReqPermissionsDAO.ALIAS+" on "+UserReqPermissionsDAO.ALIAS+".user_name = '"+connectedUserName+"'" 
				+ " and ("+SentRequestsDAO.ALIAS+".sent_request_pk_id = "+UserReqPermissionsDAO.ALIAS+".hi_request_id "
				+ " or "+Hi1RequestsDAO.ALIAS+".hi1_request_pk_id = "+UserReqPermissionsDAO.ALIAS+".hi_request_id)"
				+ " where "
				+"( "+UserReqPermissionsDAO.ALIAS+".user_name = '"+connectedUserName+"' and "+UserReqPermissionsDAO.ALIAS+".visibility ="+ Constants.VISIBILITY_YES +") "
				+ " and ("+SentRequestsDAO.ALIAS+".sent_request_pk_id is not null " +
				" or " +Hi1RequestsDAO.ALIAS+".hi1_request_pk_id is not null) ";
 
	  	if(filtros!=null && !filtros.isEmpty())
		{
			select+= getFiltro(filtros);
		}
		
	  	select += " GROUP BY "+ALIAS+".DILIG_PREV_ID, "+ALIAS+".DILIG_PREV_NAME, "+ALIAS+".COD_GRUPO, "+ALIAS+".YEAR, "+ALIAS+".AD_H_NODE_ID";
		return select;

	}
	
	public int getHasChilds() {
		return hasChilds;
	}

	public void setHasChilds(int hasChilds) {
		this.hasChilds = hasChilds;
	}
	
	public void load(ResultSet r) throws RdhiDAOException {
		try {
			super.load(r);
			hasChilds = r.getInt("hasChilds");
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException(e.getMessage());
		}
	}
	
	public CustomDiligenciasPreviasBean toBean() throws RdhiDAOException {
		try {
			CustomDiligenciasPreviasBean obj = new CustomDiligenciasPreviasBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException(
					"Error al obtener datos de CustomSentRequestsBean");
		}
	}
	
	public String getSelectByNameWithYear(String userGroup, int year, String procedureTypeInitials, String procedureNumber,String  townCodeXml, String courtNumber , String courtInitials){
		
		String cadenaLike;
			cadenaLike = "'"+userGroup+"_"+year+"_"+courtInitials+"_"+courtNumber+"_"+townCodeXml+"_"+procedureTypeInitials+"_"+procedureNumber+"'";
		String select = "SELECT * FROM "+ TABLA +" WHERE DILIG_PREV_NAME LIKE "+cadenaLike ;
	
		return select;
	}
	
	public String getSelectByNameNoYear(String userGroup, String procedureTypeInitials, String procedureNumber,String  townCodeXml, String courtNumber , String courtInitials){
		String cadenaLike = "'"+userGroup+"_%%_"+courtInitials+"_"+courtNumber+"_"+townCodeXml+"_"+procedureTypeInitials+"_"+procedureNumber+"'";
		
		String select = "SELECT * FROM "+ TABLA +" WHERE DILIG_PREV_NAME LIKE "+cadenaLike ;
		
		return select;
	}
	
	/**
	 * Metodo que selecciona una diligencia previa por su Dilig Previa Id.
	 * @param diligPreviaId
	 * @return
	 * @throws Exception
	 */
	public DiligenciasPreviasDAO getDiligenciaPreviaByDiligPreviaId(int diligPreviaId) throws Exception {
		DiligenciasPreviasDAO diligenciasPreviasDAO = new DiligenciasPreviasDAO();
		diligenciasPreviasDAO.setDILIG_PREV_ID(diligPreviaId);
		diligenciasPreviasDAO.select(null,0);
		return diligenciasPreviasDAO;
	}
	/**
	 * Metodo que devuelve el nombre de una diligencia previa a partir de su identificador.
	 * @param diligPreviaId
	 * @return
	 * @throws RdhiDAOException
	 */
	public String getDiligPreviaNameById(int diligPreviaId) throws RdhiDAOException {
		try {
			DiligenciasPreviasDAO diligenciasPreviasDAO = getDiligenciaPreviaByDiligPreviaId(diligPreviaId);
			return diligenciasPreviasDAO.getDILIG_PREV_NAME();
		}catch(RdhiDAOException e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException(e.getMessage());
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException(e.getMessage());
		}
	}
	
	/**
	 * Metodo que devuelve el codigo de grupo de una Diligencia Previa.
	 * @param diligPreviaId
	 * @return
	 * @throws Exception
	 */
	public String getDiligPreviaCodGrupo(int diligPreviaId) throws Exception {
		DiligenciasPreviasDAO diligenciasPreviasDAO = getDiligenciaPreviaByDiligPreviaId(diligPreviaId);
		return diligenciasPreviasDAO.getCOD_GRUPO();
	}
}
