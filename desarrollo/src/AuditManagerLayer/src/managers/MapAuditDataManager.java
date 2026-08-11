package managers;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.lang.StringUtils;

import utilities.Utiles;
import utilities.manager.AbstractMgr;

import customDAOs.CustomSeqDAO;
import dao.AbstractAuditDAO;
import hibernateDAOs.AuditDrDAO;
import hibernateDAOs.AuditLeDAO;
import hibernateDAOs.AuditLiDAO;
import hibernateDAOs.AuditPrealtaDAO;
import hibernateDAOs.AuditSgiDAO;
import hibernateDAOs.AuditSystemDAO;
import hibernateDAOs.AuditUsersManagementDAO;
import hibernateDAOs.AuditUsersPermissionsDAO;
import hibernateDAOs.AuditWarrantDAO;
import net.sf.json.JSONObject;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class MapAuditDataManager extends AbstractMgr{

	/**
	 * Método que mapea los datos del objeto json en el DAO de audit_system
	 * @param jsonAuditData
	 * @return
	 * @throws RdhiManagerException
	 */
	public AuditSystemDAO mapAuditSystemParams(JSONObject jsonAuditData) throws RdhiManagerException{

		AuditSystemDAO auditSysDao = new AuditSystemDAO();
		try{
			
			// String fecha = jsonAuditData.getString("audit_date");
			
			Date fechaSinFormato = new Date();
			SimpleDateFormat dateFormatGmt = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			String fecha =  dateFormatGmt.format(fechaSinFormato);
			
			String nextSeqIdCode = getNextIdStringCode(fecha, auditSysDao);			
			String formatDate = Utiles.formatStringtoGeneralizedTimeDWMS(fecha);
			
			if(null!=nextSeqIdCode && !nextSeqIdCode.isEmpty()){
				auditSysDao.setAU_SYSTEM_ID(nextSeqIdCode);
				auditSysDao.setAU_SYSTEM_DATE(formatDate);
				auditSysDao.setAUDIT_ACTION_ID((jsonAuditData.getInt("audit_action")));
				auditSysDao.setUSER_NAME(jsonAuditData.getString("user_code"));
				auditSysDao.setCOD_GRUPO(jsonAuditData.getString("group_code"));
			}else{
				throw new RdhiManagerException("Se ha producido un error al obtener el id para el insert del registro");
			}

		}catch(RdhiManagerException e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}

		return auditSysDao;	
	}
	
	/**
	 * Método que mapea los datos del objeto json en el DAO de audit_preAlta
	 * @param jsonAuditData
	 * @return
	 * @throws RdhiManagerException
	 */
	public AuditPrealtaDAO mapAuditPreAltaParams(JSONObject jsonAuditData) throws RdhiManagerException{

		AuditPrealtaDAO auditPreAltaDao = new AuditPrealtaDAO();
		try{
			//String fecha = jsonAuditData.getString("audit_date");
			
			Date fechaSinFormato = new Date();
			SimpleDateFormat dateFormatGmt = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			String fecha =  dateFormatGmt.format(fechaSinFormato);
			
			String nextSeqIdCode = getNextIdStringCode(fecha, auditPreAltaDao);			
			String formatDate = Utiles.formatStringtoGeneralizedTimeDWMS(fecha);
			
			if(null!=nextSeqIdCode && !nextSeqIdCode.isEmpty()){
				
				auditPreAltaDao.setAU_PREALTA_ID(nextSeqIdCode);
				auditPreAltaDao.setAU_PREALTA_DATE(formatDate);
				auditPreAltaDao.setAUDIT_ACTION_ID(jsonAuditData.getInt("audit_action"));
				auditPreAltaDao.setUSER_NAME(jsonAuditData.getString("user_code"));
				auditPreAltaDao.setPREALTA_ID(jsonAuditData.getString("pre_alta_code"));
				auditPreAltaDao.setCOD_GRUPO(jsonAuditData.getString("group_code"));
				
			}else{
				throw new RdhiManagerException("Se ha producido un error al obtener el id para el insert del registro");
			}
			
		}catch(RdhiManagerException e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}

		return auditPreAltaDao;	
	}
	
	/**
	 * Método que mapea los datos del objeto json en el DAO de audit_dr
	 * @param jsonAuditData
	 * @return
	 * @throws RdhiManagerException
	 */
	public AuditDrDAO mapAuditDataRetParams(JSONObject jsonAuditData) throws RdhiManagerException{

		AuditDrDAO auditDrDao = new AuditDrDAO();
		try{
			//String fecha = jsonAuditData.getString("audit_date");
			
			Date fechaSinFormato = new Date();
			SimpleDateFormat dateFormatGmt = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			String fecha =  dateFormatGmt.format(fechaSinFormato);
			
			String nextSeqIdCode = getNextIdStringCode(fecha, auditDrDao);			
			String formatDate = Utiles.formatStringtoGeneralizedTimeDWMS(fecha);
			
			if(null!=nextSeqIdCode && !nextSeqIdCode.isEmpty()){

				auditDrDao.setAU_DR_ID(nextSeqIdCode);
				auditDrDao.setAU_DR_DATE(formatDate);
				auditDrDao.setAUDIT_ACTION_ID(jsonAuditData.getInt("audit_action"));
				auditDrDao.setUSER_NAME(jsonAuditData.getString("user_code"));
				auditDrDao.setDR_REQUEST_ID(jsonAuditData.getString("HIA_request_number"));
				auditDrDao.setCOD_GRUPO(jsonAuditData.getString("group_code"));
				
			}else{
				throw new RdhiManagerException("Se ha producido un error al obtener el id para el registro");
			}
		}catch(RdhiManagerException e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}

		return auditDrDao;	
	}
	
	/**
	 * Método que mapea los datos del objeto json en el DAO de audit_li
	 * @param jsonAuditData
	 * @return
	 * @throws RdhiManagerException
	 */
	public AuditLiDAO mapAuditLIntervParams(JSONObject jsonAuditData) throws RdhiManagerException{

		AuditLiDAO auditLiDao = new AuditLiDAO();
		try{
			//String fecha = jsonAuditData.getString("audit_date");
			
			Date fechaSinFormato = new Date();
			SimpleDateFormat dateFormatGmt = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			String audit_date =  dateFormatGmt.format(fechaSinFormato);
			
			String nextSeqIdCode = getNextIdStringCode(audit_date, auditLiDao);
			String formatDate = Utiles.formatStringtoGeneralizedTimeDWMS(audit_date);
			
			if(null!=nextSeqIdCode && !nextSeqIdCode.isEmpty()){
				
				auditLiDao.setAU_LI_ID(nextSeqIdCode);
				auditLiDao.setAU_LI_DATE(formatDate);
				auditLiDao.setAUDIT_ACTION_ID(jsonAuditData.getInt("audit_action"));
				auditLiDao.setUSER_NAME(jsonAuditData.getString("user_code"));
				auditLiDao.setLI_REQUEST_ID(jsonAuditData.getString("HI1_request_number"));
				auditLiDao.setCOD_GRUPO(jsonAuditData.getString("group_code"));
				if(jsonAuditData.containsKey("original_li_request_id")){
					auditLiDao.setORIGINAL_LI_REQUEST_ID(jsonAuditData.getString("original_li_request_id"));
				}
				
			}else{
				throw new RdhiManagerException("Se ha producido un error al obtener el id para el registro");
			}

		}catch(RdhiManagerException e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}

		return auditLiDao;	
	}
	
	/**
	 * Método que mapea los datos del objeto json en el DAO de audit_warrant
	 * @param jsonAuditData
	 * @return
	 * @throws RdhiManagerException
	 */
	public AuditWarrantDAO mapAuditWarrantsParams(JSONObject jsonAuditData) throws RdhiManagerException{

		AuditWarrantDAO auditWarrantDao = new AuditWarrantDAO();
		try{
			//String fecha = jsonAuditData.getString("audit_date");
			
			Date fechaSinFormato = new Date();
			SimpleDateFormat dateFormatGmt = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			String fecha =  dateFormatGmt.format(fechaSinFormato);
			
			String nextSeqIdCode = getNextIdStringCode(fecha, auditWarrantDao);			
			String formatDate = Utiles.formatStringtoGeneralizedTimeDWMS(fecha);
			
			if(null!=nextSeqIdCode && !nextSeqIdCode.isEmpty()){
				
				auditWarrantDao.setAU_WARRANT_ID(nextSeqIdCode);
				auditWarrantDao.setAU_WARRANT_DATE(formatDate);
				auditWarrantDao.setAUDIT_ACTION_ID(jsonAuditData.getInt("audit_action"));
				auditWarrantDao.setUSER_NAME(jsonAuditData.getString("user_code"));
				auditWarrantDao.setWARRANT_ID_XML(jsonAuditData.getString("warrant_code"));
				auditWarrantDao.setCOD_GRUPO(jsonAuditData.getString("group_code"));
				if(jsonAuditData.containsKey("original_warrant_id_xml")){
					auditWarrantDao.setORIGINAL_WARRAN_ID_XML(jsonAuditData.getString("original_warrant_id_xml"));
				}
				
				
			}else{
				throw new RdhiManagerException("Se ha producido un error al obtener el id para el registro");
			}

		}catch(RdhiManagerException e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}

		return auditWarrantDao;	
	}
	
	/**
	 * Método que mapea los datos del objeto json en el DAO de audit_LE
	 * @param jsonAuditData
	 * @return
	 * @throws RdhiManagerException
	 */
	public AuditLeDAO mapAuditLegalEvidenceParams(JSONObject jsonAuditData) throws RdhiManagerException{

		AuditLeDAO auditLEDao = new AuditLeDAO();
		try{			
			//String fecha = jsonAuditData.getString("audit_date");
			
			Date fechaSinFormato = new Date();
			SimpleDateFormat dateFormatGmt = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			String fecha =  dateFormatGmt.format(fechaSinFormato);
			
			String nextSeqIdCode = getNextIdStringCode(fecha, auditLEDao);			
			String formatDate = Utiles.formatStringtoGeneralizedTimeDWMS(fecha);
			
			if(null!=nextSeqIdCode && !nextSeqIdCode.isEmpty()){
				
				auditLEDao.setAU_LE_ID(nextSeqIdCode);
				auditLEDao.setAU_LE_DATE(formatDate);
				auditLEDao.setAUDIT_ACTION_ID(jsonAuditData.getInt("audit_action"));
				auditLEDao.setUSER_NAME(jsonAuditData.getString("user_code"));
				auditLEDao.setLE_REFERENCE_NUMBER(jsonAuditData.getString("LE_ref_number"));
				auditLEDao.setCOD_GRUPO(jsonAuditData.getString("group_code"));
				
			}else{
				throw new RdhiManagerException("Se ha producido un error al obtener el id para el registro");
			}

		}catch(RdhiManagerException e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}

		return auditLEDao;	
	}
	
	/**
	 * Método que mapea los datos del objeto json en el DAO de audit_user_permissions
	 * @param jsonAuditData
	 * @return
	 * @throws RdhiManagerException
	 */
	public AuditUsersPermissionsDAO mapAuditUserPermissionParams(JSONObject jsonAuditData) throws RdhiManagerException{

		AuditUsersPermissionsDAO auditUserPermissionDao = new AuditUsersPermissionsDAO();
		try{
			//String fecha = jsonAuditData.getString("audit_date");
			
			Date fechaSinFormato = new Date();
			SimpleDateFormat dateFormatGmt = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			String fecha =  dateFormatGmt.format(fechaSinFormato);
			
			String nextSeqIdCode = getNextIdStringCode(fecha, auditUserPermissionDao);			
			String formatDate = Utiles.formatStringtoGeneralizedTimeDWMS(fecha);
			
			if(null!=nextSeqIdCode && !nextSeqIdCode.isEmpty()){
				
				auditUserPermissionDao.setAU_USER_PERMISSION_ID(nextSeqIdCode);
				auditUserPermissionDao.setAU_USER_PERMISSION_DATE(formatDate);
				auditUserPermissionDao.setAUDIT_ACTION_ID(jsonAuditData.getInt("audit_action"));
				auditUserPermissionDao.setUSER_NAME(jsonAuditData.getString("user_code"));
				auditUserPermissionDao.setUSER_GIVEN_PERMISSIONS_NAME(jsonAuditData.getString("user_related_code"));
				auditUserPermissionDao.setENTITY_PERMISSIONS_NAME(jsonAuditData.getString("entity_code"));
				auditUserPermissionDao.setCOD_GRUPO(jsonAuditData.getString("group_code"));
				
			}else{
				throw new RdhiManagerException("Se ha producido un error al obtener el id para el registro");
			}

		}catch(RdhiManagerException e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		return auditUserPermissionDao;	
	}

	/**
	 * Método que mapea los datos del objeto json en el DAO de audit_sgi
	 * @param jsonAuditData
	 * @return
	 * @throws RdhiManagerException
	 */
	public AuditSgiDAO mapAuditSGIParams(JSONObject jsonAuditData) throws RdhiManagerException{

		AuditSgiDAO auditSGIDao = new AuditSgiDAO();
		try{
			//String fecha = jsonAuditData.getString("audit_date");
			
			Date fechaSinFormato = new Date();
			SimpleDateFormat dateFormatGmt = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			String fecha =  dateFormatGmt.format(fechaSinFormato);
			
			String nextSeqIdCode = getNextIdStringCode(fecha, auditSGIDao);			
			String formatDate = Utiles.formatStringtoGeneralizedTimeDWMS(fecha);
			
			if(null!=nextSeqIdCode && !nextSeqIdCode.isEmpty()){
				
				auditSGIDao.setAU_SGI_ID(nextSeqIdCode);
				auditSGIDao.setAU_SGI_DATE(formatDate);
				auditSGIDao.setAUDIT_ACION_ID(jsonAuditData.getInt("audit_action"));
				auditSGIDao.setUSER_NAME(jsonAuditData.getString("user_code"));
				auditSGIDao.setSGI_REFERENCE_NUMBER(jsonAuditData.getString("SGI_ref_code"));
				auditSGIDao.setCOD_GRUPO(jsonAuditData.getString("group_code"));
				
			}else{
				throw new RdhiManagerException("Se ha producido un error al obtener el id para el registro");
			}

		}catch(RdhiManagerException e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}

		return auditSGIDao;	
	}
	
	/**
	 * Método que mapea los datos del objeto json en el DAO de audit_sgi
	 * @param jsonAuditData
	 * @return
	 * @throws RdhiManagerException
	 */
	public AuditUsersManagementDAO mapAuditUserManagementParams(JSONObject jsonAuditData) throws RdhiManagerException{

		AuditUsersManagementDAO auditUsersMgmtDao = new AuditUsersManagementDAO();
		try{
			//String fecha = jsonAuditData.getString("audit_date");
			
			Date fechaSinFormato = new Date();
			SimpleDateFormat dateFormatGmt = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			String fecha =  dateFormatGmt.format(fechaSinFormato);
			
			String nextSeqIdCode = getNextIdStringCode(fecha, auditUsersMgmtDao);			
			String formatDate = Utiles.formatStringtoGeneralizedTimeDWMS(fecha);
			
			if(null!=nextSeqIdCode && !nextSeqIdCode.isEmpty()){
				
				auditUsersMgmtDao.setAU_USER_MANAGEMENT_ID(nextSeqIdCode);
				auditUsersMgmtDao.setAU_USER_MANAGEMENT_DATE(formatDate);
				auditUsersMgmtDao.setAUDIT_ACTION_ID(jsonAuditData.getInt("audit_action"));
				auditUsersMgmtDao.setUSERNAME(jsonAuditData.getString("user_code"));
				auditUsersMgmtDao.setACTION_GIVEN_USER_NAME(jsonAuditData.getString("user_related_code"));
				auditUsersMgmtDao.setDESCRIPTION(jsonAuditData.getString("description"));
				auditUsersMgmtDao.setCOD_GRUPO(jsonAuditData.getString("group_code"));
				
			}else{
				throw new RdhiManagerException("Se ha producido un error al obtener el id para el registro");
			}

		}catch(RdhiManagerException e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}

		return auditUsersMgmtDao;	
	}


	/**
	 * Método que devuelve el siguiente código de la columna Pk de la tabla del DAO pasado como parámetro.
	 * dicho código se forma con el siguiente número la secuencia más el año.
	 * formato de la cadena devuelta: XXXXXXXXXXXXXX_yyyy;
	 * @param date
	 * @param auditDAO
	 * @return
	 * @throws RdhiManagerException
	 */
	public String getNextIdStringCode(String date, AbstractAuditDAO auditDAO) throws RdhiManagerException{

		String nextIdCode = "";
		try{
			String idNumCode;
			//Recuperamos la cadena del año.
			String dateYear = date.split("/")[2].substring(0, 4);
			idNumCode = getNextSecIdNum(auditDAO);
			
			//Rellenamos con 0 a la izquierda.
			nextIdCode = StringUtils.leftPad(idNumCode, 16, "0");
			nextIdCode = nextIdCode +"_"+dateYear;
			
		}catch(RdhiManagerException e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		return nextIdCode;		
	}

	/**
	 * Método para recuperar el secuencial correspondiente de la BBDD según el 
	 * DAO pasado como parámetro.
	 * @throws RdhiManagerException 
	 */
	public String getNextSecIdNum(AbstractAuditDAO auditDAO) throws RdhiManagerException{

		String nextIdSeq;
		try{

			CustomSeqDAO custSeqDao = new CustomSeqDAO();
			nextIdSeq = custSeqDao.getNextSeqProcedure(auditDAO.getTabla());

		}catch(RdhiDAOException e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		return nextIdSeq;
	}

}