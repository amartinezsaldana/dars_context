package managers.hi1;

import hibernateBeans.AdHierarchyNodesBean;
import hibernateDaos.DiligenciasPreviasDAO;
import hibernateDaos.WarrantsDAO;

import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import managers.ADDBMgr;
import managers.ADMgr;

import org.apache.commons.lang.StringUtils;

import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.Hi1Constants;
import utilities.manager.AbstractMgr;
import adBeans.ADUsersBean;
import exceptions.ADException;
import exceptions.ParamRequestException;
import exceptions.RdhiManagerException;


public class Hi1NewRequestMgr extends AbstractMgr{
	
	
	/**
	 * Clase que coge los datos del formulario de HI1 y los mapea en el archivo XML
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	
	public int saveNewRequest(HttpServletRequest req) throws RdhiManagerException {
	
		int hi1RequestPkId = 0;
		int networkId = 0;
		String connectedUserName = "";
		String userRoleName = "";
		String codGrupo = null;
		int inputFieldId = 0;
		ADMgr adMgr = null;
		Hi1RequestsMgr hi1ReqMgr = new Hi1RequestsMgr();
		
		try
		{

			connectedUserName = Utiles.getParameter(req, "CONNECTED_USER_NAME", "");
			userRoleName = Utiles.getParameter(req, "USER_ROLE_NAME", "");
			codGrupo = Utiles.getParameter(req, "CODIGO_GRUPO");
			
			/* Recogida de Parametros del formulario */
			/*En función del valor de la property del fichero de configuración, el valor del CSP_ID lo recuperaremos del formulario simple o el complejo*/
			int cspId = Utiles.getParameterInt(req, "CSP_ID",0);
			
			String startDate = null, endDate = null;
			String startHour = Utiles.getParameter(req, "START_HOUR");
			String endHour = Utiles.getParameter(req, "END_HOUR");
			startDate = Utiles.formatStringtoGeneralizedTimeRDHI(Utiles.getParameter(req,"START_DATE"), startHour);
			endDate = Utiles.formatStringtoGeneralizedTimeRDHI(Utiles.getParameter(req,"END_DATE"),endHour);
			
			/*Incluimos el nuevo warrantAttachmentId*/
			int warrantId = Utiles.getParameterInt(req, "WARRANT_ID_HIDDEN", 0);
			
			int priorityId = Utiles.getParameterInt(req, "HI1_PRIORITY_ID", 0);
			
			String commentsToCsp = Utiles.getParameter(req, "COMMENTS_TO_CSP");
			String commentsToAdmin = Utiles.getParameter(req, "COMMENTS_TO_ADMIN");		
			/*Eliminamos los espacios en blanco de los comentarios y dejamos solo 1 espacio de separación entre palabras.*/
			commentsToCsp = commentsToCsp.trim().replaceAll("\\s+", " ");
			commentsToAdmin = commentsToAdmin.trim().replaceAll("\\s+", " ");
			
			int interceptionModeId = Utiles.getParameterInt(req, "INTERCEPTION_MODE_ID",0);
			int interceptionCriteriaId = Utiles.getParameterInt(req, "INTERCEPTION_CRITERIA_ID",0);
			int deliveryAudioTypeId = Utiles.getParameterInt(req, "HI1_DELIVERY_AUDIO_TYPE_ID",0);
			
			int hi1RequestTypeId = Utiles.getParameterInt(req, "HI1_REQUEST_TYPE_ID");
			
			String inputFieldValue = Utiles.getParameter(req, "INPUT_FIELD_VALUE");
			
			//Las peticiones hijas traerán este parametro relleno
			int hi1RootId = Utiles.getParameterInt(req, "HI1_ROOT_ID",0);
			
			//Obtenemos el valor del formato de liid y tambien del liid manual en caso de que se haya introducido
			int hi1LiidFormat = Utiles.getParameterInt(req, "LIID_FORMAT",0);
			String hi1ManualLiid = Utiles.getParameter(req, "MANUAL_LIID");
			
			String niv = Utiles.getParameter(req, "NIV");
			
			int hi1RequestId = hi1ReqMgr.getHi1RequestId();
			
			WarrantsDAO warrantsDAO = new WarrantsDAO();
			warrantsDAO.setWARRANT_PK_ID(warrantId);
			warrantsDAO.select(null, 0);
			
			/*Comprobamos que el Mandamiento Judicial esté tramitado, si es así lo pasaríamos a pendiente.*/
			if(warrantsDAO.getWARRANT_STATE_ID() == Constants.WARRANT_STATE_TRAMITADO) {
				Hi1WarrantsMgr hi1WarrantsMgr = new Hi1WarrantsMgr();
				hi1WarrantsMgr.updateWarrantState(warrantId, Constants.WARRANT_STATE_PENDIENTE);
			}
			
			int diligPrevId = warrantsDAO.getDILIG_PREV_ID();
			
			DiligenciasPreviasDAO diligPrevDao = new DiligenciasPreviasDAO();
			diligPrevDao.setDILIG_PREV_ID(diligPrevId);
			diligPrevDao.select(null,0);
			/*Recuperamos el codigo de grupo de la diligencia previa correspondiente.*/
			codGrupo =  diligPrevDao.getCOD_GRUPO();
			
			if (diligPrevId == 0){		// PAra evitar que se genere una peticion sin diligenciaPrevia
				diligPrevId = 1;
			}	
			
			/*Primero, vamos a insertar los datos en HI1_INPUT_FIELD_VALUES o en HI1_INPUT_FIELD_TELEPHONY
			 * Dependiendo del tipo de Dato Aportado (INTERCEPTION_CRITERIA) que hayamos elegido*/
			if (interceptionCriteriaId == Hi1Constants.INT_CRITERIA_FIJO || interceptionCriteriaId == Hi1Constants.INT_CRITERIA_MOVIL){
				int countryId = Utiles.getParameterInt(req, "COUNTRY_ID");
				Hi1InputFieldTelephonyMgr hi1InpFieldTelephonyMgr = new Hi1InputFieldTelephonyMgr();
				inputFieldId = hi1InpFieldTelephonyMgr.insertInputFieldTelephony(countryId, inputFieldValue, interceptionCriteriaId);
				
			} else {
				Hi1InputFieldValuesMgr hi1InputFieldValuesMgr = new Hi1InputFieldValuesMgr();
				inputFieldId = hi1InputFieldValuesMgr.insertInputFieldValues(inputFieldValue, interceptionCriteriaId);
			}	
			
			int hi1FileTypeId = Hi1Constants.HI1_FILE_TYPE_REQUEST_CODE;
			
			/*Cogemos el NETWORK_ID, que siendo Int. Telefonica, lo sacamos directamente del formulario*/
			String networkIdString = Utiles.getParameter(req, "NETWORK_ID");
			networkId = Integer.parseInt(networkIdString);
	
			String blob = getSystemUsersByGroup(connectedUserName, userRoleName, codGrupo);
			
			//String blob = connectedUserName;
			
			/*Obtenemos el CR_ID para insertarlo en la tabla HI1_REQUESTS*/
			Hi1CatalogueRequestsMgr hi1CatReqMgr = new Hi1CatalogueRequestsMgr();
			int crId = hi1CatReqMgr.getCrId(hi1FileTypeId, hi1RequestTypeId, interceptionCriteriaId);
			
			//FIXME Este código quedará pendiente de la confirmación de funcionalidad de la visualización en la aplicación
//			int ADHNodeId = 0;
//			if(Utiles.readConfig("organization", "DwmsConfig").equalsIgnoreCase(Constants.ORG_GC)){
//				ADHNodeId = Utiles.getParameterInt(req, Constants.USER_H_NODE_PK_ID);
//			}else if(Utiles.readConfig("organization", "DwmsConfig").equalsIgnoreCase(Constants.ORG_DGP)
//					|| Utiles.readConfig("organization", "DwmsConfig").equalsIgnoreCase(Constants.ORG_PFN)){
//				ADDBMgr adDbMgr = new ADDBMgr();
//				AdHierarchyNodesBean adHNodeBean = adDbMgr.getUserNodeInfoFromDB(codGrupo);
//				ADHNodeId = adHNodeBean.getAD_H_NODE_PK_ID();
//			}
			ADDBMgr adDbMgr = new ADDBMgr();
			AdHierarchyNodesBean adHNodeBean = adDbMgr.getUserNodeInfoFromDB(codGrupo);
			int ADHNodeId = adHNodeBean.getAD_H_NODE_PK_ID();
			
			Hi1RequestsMgr hi1sentRequestsMgr = new Hi1RequestsMgr();
			hi1RequestPkId = hi1sentRequestsMgr.insertHi1Request(hi1RequestId, startDate, endDate, connectedUserName, priorityId, warrantId, cspId, inputFieldId, userRoleName, commentsToCsp, codGrupo, diligPrevId, interceptionModeId, hi1FileTypeId, networkId, commentsToAdmin, deliveryAudioTypeId, blob, crId, ADHNodeId, hi1RootId, hi1LiidFormat, hi1ManualLiid, niv);
		
			/*Vamos a actualizar la columna WARRANT_REQUEST_TYPE_ID*/
			Hi1WarrantModuleMgr warrStateMgr = new Hi1WarrantModuleMgr();
			warrStateMgr.updateWarrantRequestTypeId(warrantId);
		
		}
		catch (ParamRequestException e)
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		} finally {
			//Cerramos la conexion con el AD
			if(adMgr != null) {
				try {
					adMgr.close();
				} catch (ADException e) {
					Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
					throw new RdhiManagerException(e.getMessage());
				}
			}
		}

		return hi1RequestPkId;		
	}
	
	
	//************ COMENTADO POR QUE NO DEVUELVE LOS USUARIOS DEL GRUPO SELECCIONADO, USAR EL SIGUIENTE, TICKET 0002954
//	/**
//	 * Metodo que obtiene la lista de usuarios que pertenecen a la OU del usuario del directorio activo
//	 * 
//	 * @param connectedUserName Nombre del usuario conectado
//	 * @param userRoleName Nombre del rol del usuario
//	 * @return
//	 * @throws Exception
//	 */
//	public String getSystemUsers(String connectedUserName, String userRoleName) throws Exception{
//		//Recuperamos los datos de conexion para el AD
//		Utiles.log.debugLog("Leyendo properties de DwmsConfig");
//		Vector<String> usuarios = new Vector<String>();
//		String[] ldapServer = Utiles.obtenerArrayProperty("ldap_server_ip", "DwmsConfig");
//		String ldapUserName = Utiles.readConfig("ldap_user", "DwmsConfig");
//		String ldapUserPwd = Utiles.readConfig("ldap_pwd", "DwmsConfig");
//		String ldapSearchBase = Utiles.readConfig("ldap_search_base", "DwmsConfig");
//		
//		Utiles.log.infoLog("Conectando al directorio activo");
//		ADMgr adMgr = new ADMgr(ldapUserName, ldapUserPwd, ldapServer, ldapSearchBase);
//		ADUsersBean connectedUser = adMgr.getUserData(connectedUserName, userRoleName);
//
//		//Obtenemos la OU del usuario
//		String userOU = connectedUser.getDN();
//		userOU = userOU.substring(userOU.indexOf(",")+1, userOU.length());
//		
//		Utiles.log.infoLog("Cargando usuarios para la OU: "+userOU);
//		usuarios = adMgr.loadUsersNamesFromOU(userOU, connectedUser.getUSER_NAME(), "");
//		
//		return StringUtils.join(usuarios, ",");
//	}
	
	/**
	 * Metodo que obtiene la lista de usuarios que pertenecen a la OU del usuario del directorio activo
	 * 
	 * @param connectedUserName Nombre del usuario conectado
	 * @param userRoleName Nombre del rol del usuario
	 * @return
	 * @throws Exception
	 */
	public String getSystemUsersByGroup(String connectedUserName, String userRoleName, String groupOU) throws Exception{
		//Recuperamos los datos de conexion para el AD
		Utiles.log.debugLog("Leyendo properties de DwmsConfig");
		Vector<String> usuarios = new Vector<String>();
		String[] ldapServer = Utiles.obtenerArrayProperty("ldap_server_ip", "DwmsConfig");
		String ldapUserName = Utiles.readConfig("ldap_user", "DwmsConfig");
		String ldapUserPwd = Utiles.readConfig("ldap_pwd", "DwmsConfig");
		String ldapSearchBase = Utiles.readConfig("ldap_search_base", "DwmsConfig");
		
		Utiles.log.infoLog("Conectando al directorio activo");
		ADMgr adMgr = new ADMgr(ldapUserName, ldapUserPwd, ldapServer, ldapSearchBase);
		ADUsersBean connectedUser = adMgr.getUserData(connectedUserName, userRoleName);
		
		Utiles.log.infoLog("Cargando usuarios para la OU: "+groupOU);
		usuarios = adMgr.loadUsersNamesFromOU(groupOU, connectedUser.getUSER_NAME(), "");
		
		/**Montamos una cadena a partir del vector de usuarios, separados por coma*/
		String cadUsuarios = StringUtils.join(usuarios, ",");
		if(!cadUsuarios.contains(connectedUserName)){
			//En caso de que para el grupo recuperado, no exista el usuario que creo la petición, debemos añadirlo a la lista
			if(usuarios.size()>0){
				cadUsuarios += "," + connectedUserName;
			}else{
				//Si no hay usuarios, no debemos poner la coma en el String
				cadUsuarios += connectedUserName;
			}
		}
		return cadUsuarios;
	}
}