package managers;

import java.math.BigDecimal;
import java.util.Date;

import hibernateBeans.AdHierarchyNodesBean;
import hibernateBeans.IncAttachmentsBean;
import hibernateBeans.IncTypesBean;
import hibernateBeans.IncidencesBean;
import hibernateDAOs.IncAttachmentsDAO;
import hibernateDAOs.IncFieldDataCdDAO;
import hibernateDAOs.IncFieldDataHi1DAO;
import hibernateDAOs.IncTypesDAO;
import hibernateDAOs.IncidencesDAO;
import hibernateDaos.AdHierarchyNodesDAO;

import javax.servlet.http.HttpServletRequest;

import customBeans.CustomIncBean;
import customDAOs.CustomIncDAO;
import customDaos.CustomAdHierarchyNodesDAO;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.constants.ADConstants;
import utilities.constants.SgiConstants;
import utilities.manager.AbstractMgr;

/**
 * Clase que contiene los metodos para la gestion de las incidencias (operaciones CRUD en BBDD).
 * @author DARS
 *
 */
public class IncMgr extends AbstractMgr {

	/**
	 * Método para insertar una nueva incidencia en BBDD.
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public int createInc(HttpServletRequest req) throws RdhiManagerException{
		int insertedIncId = 0;
		try{
			IncCommentMgr commentMgr = new IncCommentMgr();
			/**recuperamos los datos del submit del formulario*/
			JSONArray auxJsonArray = new JSONArray();
			auxJsonArray.add(Utiles.getParameter(req, "dataJson"));
			JSONObject jsonData = auxJsonArray.getJSONObject(0);
			CustomAdHierarchyNodesDAO customAdHNodesDao = new CustomAdHierarchyNodesDAO();
			AdHierarchyNodesDAO adHNodesDao = new AdHierarchyNodesDAO();

			//Recuperamos de BBDD el AD_H_NODE_ID del grupo con el que se ha creado la incidencia
			String adHNodeString = Utiles.getParameter(req,SgiConstants.PARAM_INC_H_NODE_STR);
			String select = customAdHNodesDao.getSelectFromNodeStr(adHNodeString);
			AdHierarchyNodesBean adHNodesBean = (AdHierarchyNodesBean)adHNodesDao.getBeanObject(select, 0);
			
			int incFieldDataId = insertIncDataByIncType(jsonData);
			String incDate = Utiles.formatDatetoGeneralizedTimeRDHI(new Date());
			//Añadimos la fecha de creación y el id de los datos del tipo de incidencia al json.
			jsonData.put("inc_creation_date", incDate);
			jsonData.put("inc_field_data_id", incFieldDataId);
			//Grupo del usuario
			jsonData.put(SgiConstants.PARAM_INC_USER_GROUP, Utiles.getParameter(req,"user_group"));
			//Id del grupo del usuario
			jsonData.put(SgiConstants.PARAM_INC_H_NODE_ID, adHNodesBean.getAD_H_NODE_PK_ID());
			//Insertamos la incidencia en BBDD.
			insertedIncId = insertInc(jsonData);

			//Añadimos al json los valores necesarios para insertar el comentario
			jsonData.put("inc_id", insertedIncId);
			//Reemplazamos los \\s por espacios en blanco y hacemos trim de la cadena para eliminar los espacios en blanco sobrantes (inicio y fin).
			String comments = jsonData.getString("INC_COMMENTS").replaceAll("\\s+", " ").trim();
			if(comments != null && !comments.isEmpty()){
				jsonData.put("comment_type_id", SgiConstants.INC_COMMENT_TYPE_GENERIC);
				commentMgr.insertComment(jsonData);
			}

			return insertedIncId;

		}catch(RdhiManagerException e){
			throw new RdhiManagerException(e.getMessage());
		}catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}

	/**
	 * Método para insertar los datos en BBDD en funcion del tipo de incidencia.
	 * @param req
	 * @param incTypeId
	 * @return
	 */
	private int insertIncDataByIncType(JSONObject jsonData) throws RdhiManagerException{
		int incFieldDataId = 0;
		try{
			int incTypeId = jsonData.getInt(SgiConstants.PARAM_INC_TYPE);
			switch(incTypeId){
			case SgiConstants.INC_TYPE_ILC:
				IncFieldDataHi1DAO incFieldDataHi1DAO = new IncFieldDataHi1DAO();
				incFieldDataHi1DAO.setHI1_REQUEST_ID(jsonData.getInt(SgiConstants.PARAM_INC_ILC_ID));
				incFieldDataHi1DAO.setHI1_REQUEST_NUMBER(jsonData.getString(SgiConstants.PARAM_INC_ILC_NUMBER));
				incFieldDataHi1DAO.setCOURT_ID(jsonData.getInt(SgiConstants.PARAM_INC_COURT_ID));
				incFieldDataHi1DAO.setCSP_ID(jsonData.getInt(SgiConstants.PARAM_INC_CSP_ID));
				incFieldDataHi1DAO.setLEA_ID(jsonData.getInt(SgiConstants.PARAM_INC_LEA_ID));
				incFieldDataHi1DAO.setPROCEDURE_TYPE_ID(jsonData.getInt(SgiConstants.PARAM_INC_PROCEDURE_TYPE));
				incFieldDataHi1DAO.setPROCEDURE_NUMBER(jsonData.getString(SgiConstants.PARAM_INC_PROCEDURE_NUMBER));
				
				incFieldDataId = incFieldDataHi1DAO.InsertData();
				break;

			case SgiConstants.INC_TYPE_CD:
				IncFieldDataCdDAO incDataCdDao = new IncFieldDataCdDAO();
				incDataCdDao.setCD_IN_FIELD_DATA_PK_ID(0);
				incDataCdDao.setCD_REQUEST_ID(jsonData.getInt(SgiConstants.PARAM_INC_REQ_ID));
				incDataCdDao.setCD_REQUEST_NUMBER(jsonData.getString(SgiConstants.PARAM_INC_REQ_NUMBER));
				incDataCdDao.setCOURT_ID(jsonData.getInt(SgiConstants.PARAM_INC_COURT_ID));
				incDataCdDao.setCSP_ID(jsonData.getInt(SgiConstants.PARAM_INC_CSP_ID));
				incDataCdDao.setLEA_ID(jsonData.getInt(SgiConstants.PARAM_INC_LEA_ID));
				incDataCdDao.setPROCEDURE_TYPE_ID(jsonData.getInt(SgiConstants.PARAM_INC_PROCEDURE_TYPE));
				incDataCdDao.setPROCEDURE_NUMBER(jsonData.getString(SgiConstants.PARAM_INC_PROCEDURE_NUMBER));

				incFieldDataId = incDataCdDao.InsertData();
				break;

			case SgiConstants.INC_TYPE_HW:
				//TODO Implementación futura
				break;
			case SgiConstants.INC_TYPE_SW:
				//TODO Implementación futura
				break;
			case SgiConstants.INC_TYPE_DARS:
				//TODO Implementación futura
				break;
			case SgiConstants.INC_TYPE_RET_ILC:
				//TODO Implementación futura
				break;
			case SgiConstants.INC_TYPE_RET_CD:
				//TODO Implementación futura
				break;
			case SgiConstants.INC_TYPE_BBR:
				//TODO Implementación futura
				break;
			case SgiConstants.INC_TYPE_OTHER:
				//TODO Implementación futura
				break;
			default:
				throw new RdhiManagerException("El id: "+ incTypeId+" no se corresponde con ningún tipo de incidencia");
			}

			return incFieldDataId;

		}catch(RdhiDAOException daoE){
			throw new RdhiManagerException(daoE.getMessage());
		}catch(Exception e){
			throw new RdhiManagerException(e.getMessage());
		}
	}

	/**
	 * Metodo para obtener el identificador de la incidencia.
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	private int insertInc(JSONObject jsonData) throws RdhiManagerException{
		try{
			int incId = 0;
			CustomIncDAO custIncDao = new CustomIncDAO();
			IncTypesDAO incTypeDao = new IncTypesDAO();
			IncTypesBean incTypeBean = new IncTypesBean();
			String creationDate = jsonData.getString("inc_creation_date");
			int incTypeId = jsonData.getInt(SgiConstants.PARAM_INC_TYPE);

			/**Seteamos los daos en el Dao para realizar la insercion en BBDD*/
			//custIncDao.setINC_PK_ID(0);
			custIncDao.setCREATION_COD_GRUPO(jsonData.getString(SgiConstants.PARAM_INC_COD_GRUPO));
			//custIncDao.setCREATION_COD_GRUPO();
			custIncDao.setCREATION_DATE(creationDate);
			custIncDao.setCREATION_USER_CODE(jsonData.getString(SgiConstants.PARAM_INC_COD_USER));
			custIncDao.setEMAIL(jsonData.getString(SgiConstants.PARAM_INC_CONTACT_MAIL));
			custIncDao.setINC_FIEL_DATA_ID(jsonData.getInt("inc_field_data_id"));
			/*Si el usuario es administrador, la petición creada pasará a estado visto directamente.*/
			if(UsersHiMgr.canUserRoleDoAction(ADConstants.ACC_ROL_SGI_TRAMITAR, jsonData.getString(SgiConstants.PARAM_INC_USER_GROUP))){
				custIncDao.setSTATE_ID(SgiConstants.INC_STATUS_SEEN);
			}else{
				custIncDao.setSTATE_ID(SgiConstants.INC_STATUS_OPEN);
			}
			custIncDao.setINC_TYPE_ID(incTypeId);
			custIncDao.setPHONE_NUMBER(jsonData.getString(SgiConstants.PARAM_INC_CONTACT_PHONE));
			/*Seteamos el atributo custom que usaremos como referencia para generar el número de referencia de la incidencia.*/
			incTypeDao.setINC_TYPE_PK_ID(incTypeId);
			incTypeBean = (IncTypesBean) incTypeDao.SelectData(incTypeBean);
			custIncDao.setSHORT_DESC(jsonData.getString(SgiConstants.PARAM_INC_SHORT_DESC));

			custIncDao.setP_INC_REF_NUMBER_STR(incTypeBean.getINC_TYPE_ALIAS(), creationDate.substring(0, 4));

			custIncDao.setAD_H_NODE_ID(jsonData.getInt(SgiConstants.PARAM_INC_H_NODE_ID));
			/*El procedure de BBDD nos devolvera un bigDecimal ya que la columna INC_PK_ID está definida en la tabla
			 * como un dato de tipo NUMBER de ORACLE*/
			incId = ((BigDecimal) custIncDao.executeProcedure(SgiConstants.PROCEDURE_INSERT_INC, incId)).intValueExact();

			return incId;

		}catch(RdhiDAOException daoE){
			throw new RdhiManagerException(daoE.getMessage());
		}catch(Exception e){
			throw new RdhiManagerException(e.getMessage());
		}
	}

	/***************/
	/****UPDATE*****/
	/***************/

	/**
	 * Método para actualizar los datos de una incidencia.
	 * @throws RdhiManagerException
	 */
	public void updateIncidence(HttpServletRequest req) throws RdhiManagerException{

		//FIXME pendiente rollback
		//int commentPkId = 0;
		try{
			IncCommentMgr commentMgr = new IncCommentMgr();
			/**recuperamos los datos del submit del formulario*/
			JSONArray auxJsonArray = new JSONArray();
			auxJsonArray.add(Utiles.getParameter(req, "dataJson"));
			JSONObject jsonData = auxJsonArray.getJSONObject(0);
			//Inicializacion de los datos necesarios para la actualizacion de la incidencia
			IncidencesDAO incDao = new IncidencesDAO();
			int incId = jsonData.getInt("INC_PK_ID");
			String incUpdateDate = Utiles.formatDatetoGeneralizedTimeRDHI(new Date());

			incDao.setINC_PK_ID(incId);
			/*Cargamos los datos de la incidencia que se van a editar*/
			incDao = (IncidencesDAO) incDao.SelectData(incDao);
			incDao.setLAST_UPDATED_DATE(incUpdateDate);
			incDao.setPHONE_NUMBER(jsonData.getString(SgiConstants.PARAM_INC_CONTACT_PHONE));
			incDao.setEMAIL(jsonData.getString(SgiConstants.PARAM_INC_CONTACT_MAIL));
			incDao.setSHORT_DESC(jsonData.getString(SgiConstants.PARAM_INC_SHORT_DESC));
			incDao.setSTATE_ID(SgiConstants.INC_STATUS_OPEN);

			/*Insertamos un nuevo comentario en BBDD en lugar de editar el existente, de forma que en un futuro
			 *pueda generarse un log/registro de comentarios de la incidencia*/
			String userCode = Utiles.getParameter(req, "user_code");
			String codGrupo = Utiles.getParameter(req, "user_group");
			
			//Comprobamos si hay un comentario nuevo que no este compuesto por espacios vacios.
			String comments = jsonData.getString(SgiConstants.PARAM_INC_COMMENTS);			
			if(comments != null){
				comments = comments.trim();
				if(!comments.isEmpty()){
					commentMgr.insertComment(comments, incUpdateDate, incId, SgiConstants.INC_COMMENT_TYPE_GENERIC, userCode, codGrupo);
				}
			}

			//
			/*Tras cargar los datos de la incidencia y actualizar el campo comentarios, actualizaremos los datos del tipo de incidencia.*/
			/*FIXME Actualmente no usaremos este método, ya que para las incidencias de HIA y HI1 estos
			 * datos no van a poder modificarse.*/
			/*updateIncDataByIncType(jsonData, incDao.getINC_FIEL_DATA_ID());*/
			/*TODO  FIXME Rollback en caso de error*/

			/*Si todo ha ido correctamente actualizamos los datos de la incidencia*/
			incDao.updateData();

		}catch(Exception e){
			//TODO hacer rollback en caso de error
			//rollback(idList-> commentPkId(delete) | dataTypeDao . reupdate);
			throw new RdhiManagerException(e.getMessage(), e);
		}
	}


	/**
	 * Método para insertar los datos en BBDD en funcion del tipo de incidencia.
	 * @param req
	 * @param incTypeId
	 * @return
	 */
	private void updateIncDataByIncType(JSONObject jsonData, int itemId) throws RdhiManagerException{

		try{
			int incTypeId = jsonData.getInt(SgiConstants.PARAM_INC_TYPE);
			switch(incTypeId){
			case SgiConstants.INC_TYPE_ILC:		
				break;

			case SgiConstants.INC_TYPE_CD:
				//FIXME ACTUALMENTE NO SERA NECESARIO EJECUTAR
				//				IncFieldDataCdDAO incDataCdDao = new IncFieldDataCdDAO();
				//				incDataCdDao.setCD_IN_FIELD_DATA_PK_ID(itemId);
				//				incDataCdDao = (IncFieldDataCdDAO) incDataCdDao.SelectData(incDataCdDao);
				// TODO A CONTINUACION SE MUESTRA UN EJEMPLO DE UPDATE 
				break;
			case SgiConstants.INC_TYPE_HW:
				//TODO Implementación futura
				break;
			case SgiConstants.INC_TYPE_SW:
				//TODO Implementación futura
				break;
			case SgiConstants.INC_TYPE_DARS:
				//TODO Implementación futura
				break;
			case SgiConstants.INC_TYPE_RET_ILC:
				//TODO Implementación futura
				break;
			case SgiConstants.INC_TYPE_RET_CD:
				//TODO Implementación futura
				break;
			case SgiConstants.INC_TYPE_BBR:
				//TODO Implementación futura
				break;
			case SgiConstants.INC_TYPE_OTHER:
				//TODO Implementación futura
				break;
			default:
				throw new RdhiManagerException("El id: "+ incTypeId+" no se corresponde con ningún tipo de incidencia");
			}			
			//		}catch(RdhiDAOException daoE){
			//			throw new RdhiManagerException(daoE.getMessage());
			//		}
		}catch(Exception e){
			throw new RdhiManagerException(e.getMessage());
		}
	}

	/**********************/
	/**GESTION DE ESTADOS**/
	/**********************/

	//public
	/**
	 * Método para rechazar una incidencia.
	 * @param req
	 * @throws RdhiManagerException
	 */
	public void rejectInc(HttpServletRequest req) throws RdhiManagerException{

		try{
			//CustomIncDAO incDao = new CustomIncDAO();
			CustomIncDAO incDao = new CustomIncDAO();
			IncCommentMgr commentMgr = new IncCommentMgr();
			SgiAttachmentMgr attachMgr = new SgiAttachmentMgr();
			IncAttachmentsDAO incAttachDao = new IncAttachmentsDAO();
			IncAttachmentsBean incAttachBean = new IncAttachmentsBean();

			String rejectDate = Utiles.formatDatetoGeneralizedTimeRDHI(new Date());
			int incPkId = Utiles.getParameterInt(req,"inc_pk_id", 0);

			if(incPkId != 0){
				//Recuperamos los datos de la incidencia.
				incDao.setINC_PK_ID(incPkId);
				incDao = (CustomIncDAO) incDao.SelectData(incDao);
				
				String userCode = Utiles.getParameter(req, "user_code");
				String codGrupo = Utiles.getParameter(req, "user_group");
				String rejectComment = Utiles.getParameter(req, SgiConstants.PARAM_INC_REJECT_COMMENT, "").trim().replaceAll("\\s+", " ");
				if(rejectComment!=null && !rejectComment.isEmpty()){
				//Insertamos los comentarios de la indencia.
					commentMgr.insertComment(rejectComment, rejectDate, incPkId, SgiConstants.INC_COMMENT_TYPE_REJECT, userCode, codGrupo);
				}
				//Movemos el adjunto

				//Modificamos los datos del adjunto --
				//Actualizamos el adjunto
				int rejectAttachId = Utiles.getParameterInt(req, SgiConstants.PARAM_INC_REJECT_ATTACH_ID, 0);
				if(rejectAttachId!=0){
					
					incAttachBean = attachMgr.getAttachmentData(rejectAttachId);
					incAttachDao.beanToODB(incAttachBean);
					
					String rejectPath = attachMgr.moveAttach(SgiConstants.INC_ATTACH_TYPE_REJECT, incDao.getREFERENCE_NUMBER(), rejectAttachId, rejectDate);
					
					incAttachDao.setINC_ID(incPkId);
					incAttachDao.setATTACH_TYPE_ID(SgiConstants.INC_ATTACH_TYPE_REJECT);
					incAttachDao.setATTACH_USER_CODE(userCode);
					incAttachDao.setATTACH_COD_GRUPO(codGrupo);
					incAttachDao.setATTACH_PATH(rejectPath);
					
					incAttachDao.updateData();
				}
				
				incDao.setINC_PK_ID(incPkId);
				incDao.setSTATE_ID(SgiConstants.INC_STATUS_REJECT);
				incDao.setREJECT_DATE(rejectDate);
				
				incDao.executeUpdateDDBB(incDao.getRejectIncQuery());
			}
		}catch(RdhiDAOException daoE){
			throw new RdhiManagerException(daoE.getMessage());
		}catch(Exception e){
			throw new RdhiManagerException(e.getMessage());
		}

	}

	/**
	 * Método para cerrar una incidencia.
	 * @param req
	 * @throws RdhiManagerException
	 */
	public void closeInc(HttpServletRequest req) throws RdhiManagerException{

		try{
			CustomIncDAO incDao = new CustomIncDAO();
			SgiAttachmentMgr attachMgr = new SgiAttachmentMgr();
			IncAttachmentsDAO incAttachDao = new IncAttachmentsDAO();
			IncAttachmentsBean incAttachBean = new IncAttachmentsBean();
			IncCommentMgr commentMgr = new IncCommentMgr();

			String closeDate = Utiles.formatDatetoGeneralizedTimeRDHI(new Date());
			int incPkId = Utiles.getParameterInt(req,"inc_pk_id", 0);

			if(incPkId != 0){
				//Recuperamos los datos de la incidencia.
				incDao.setINC_PK_ID(incPkId);
				incDao = (CustomIncDAO) incDao.SelectData(incDao);
				
				String userCode = Utiles.getParameter(req, "user_code");
				String codGrupo = Utiles.getParameter(req, "user_group");
				String closeComment = Utiles.getParameter(req, SgiConstants.PARAM_INC_CLOSE_COMMENT, "").trim().replaceAll("\\s+", " ");
				if(closeComment!=null && !closeComment.isEmpty()){
					//Insertamos los comentarios de la indencia.
					commentMgr.insertComment(closeComment, closeDate, incPkId, SgiConstants.INC_COMMENT_TYPE_CLOSE, userCode, codGrupo);
				}
				//Movemos el adjunto

				//Modificamos los datos del adjunto --
				//Actualizamos el adjunto
				int closeAttachId = Utiles.getParameterInt(req, SgiConstants.PARAM_INC_CLOSE_ATTACH_ID, 0);
				if(closeAttachId!=0){
					incAttachBean = attachMgr.getAttachmentData(closeAttachId);
					incAttachDao.beanToODB(incAttachBean);
					
					String closePath = attachMgr.moveAttach(SgiConstants.INC_ATTACH_TYPE_CLOSE, incDao.getREFERENCE_NUMBER(), closeAttachId, closeDate);
					
					incAttachDao.setINC_ID(incPkId);
					incAttachDao.setATTACH_TYPE_ID(SgiConstants.INC_ATTACH_TYPE_CLOSE);
					incAttachDao.setATTACH_USER_CODE(userCode);
					incAttachDao.setATTACH_COD_GRUPO(codGrupo);
					incAttachDao.setATTACH_PATH(closePath);

					incAttachDao.updateData();
				}
				
				incDao.setINC_PK_ID(incPkId);
				incDao.setSTATE_ID(SgiConstants.INC_STATUS_CLOSE);
				incDao.setCLOSE_DATE(closeDate);
				incDao.setCLOSE_USER_CODE(userCode);
				incDao.setCLOSE_COD_GRUPO(codGrupo);
				
				//Se puede sustituir para hacer un update generico sobre el select realizado
				incDao.executeUpdateDDBB(incDao.getCloseIncQuery());
			}
		}catch(RdhiDAOException daoE){
			throw new RdhiManagerException(daoE.getMessage());
		}catch(Exception e){
			throw new RdhiManagerException(e.getMessage());
		}

	}

	/**
	 * Metodo para modificar el estado de una incidencia a otro pasado como parámetro
	 * @param incPkId
	 * @param incStatus
	 * @throws RdhiManagerException
	 */
	public void updateIncState(int incPkId, int incStatus) throws RdhiManagerException {

		try{
			CustomIncDAO incDao = new CustomIncDAO();
			incDao.setINC_PK_ID(incPkId);
			incDao.setSTATE_ID(incStatus);

			incDao.executeUpdateDDBB(incDao.getUpdateIncStateQuery());

		}catch(RdhiDAOException daoE){
			throw new RdhiManagerException(daoE.getMessage());
		}catch(Exception e){
			throw new RdhiManagerException(e.getMessage());
		}

	}

	/***************/
	/*****LOAD******/
	/***************/
	/**
	 * Método para cargar los datos almacenados en BBDD de una incidencia a partir de su PK_ID
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public String loadIncDataFromDB(HttpServletRequest req) throws RdhiManagerException {
		String beanJson="";
		try{
			IncCommentMgr sgiCommentMgr = new IncCommentMgr();
			SgiAttachmentMgr attachMgr = new SgiAttachmentMgr();
			//Esto debe ser un custom para almacenar los datos de los joins con las diferentes tablas.
			CustomIncBean custIncBean = new CustomIncBean();
			CustomIncDAO custIncDao = new CustomIncDAO();

			int incPkId = Utiles.getParameterInt(req,"inc_pk_id", 0);
			int incTypeId = Utiles.getParameterInt(req,"inc_type_id", 0);
			custIncDao.setHashMapValue("INC_ID", incPkId);
			//custIncBean = (CustomIncBean) custIncDao.selectObjectFromDDBB(custIncDao.getQueryLoadIncData(), custIncBean, custIncDao.getHashMap());
			custIncBean = (CustomIncBean) custIncDao.selectObjectWithHash(custIncDao.getQueryLoadIncData(incTypeId), custIncBean);
			//En el caso de que sea una incidencia de ILC tendremos que rellenar el campo de INC_ILC_NUMBER
			if(incTypeId == 1) {
				custIncBean.setINC_ILC_NUMBER(custIncBean.getINC_REQ_NUMBER());
			}
			/*Recuperamos los distintos tipos de comentarios de una incidencia y los añadimos al bean de datos*/
			custIncBean = sgiCommentMgr.loadIncComments(custIncBean);
			/*Cargamos los datos de los adjuntos del formulario*/
			custIncBean = attachMgr.loadIncAttachIds(custIncBean);

			beanJson = ObjectSerializer.BeanToJSON(custIncBean);
			return beanJson;
		}catch(RdhiDAOException daoE){
			throw new RdhiManagerException(daoE.getMessage());
		}catch (Exception e) {
			throw new RdhiManagerException(e.getMessage(), e);
		}
	}
	
	/**
	 * Metodo para cargar los datos necesarios para insertar el registro de auditoria relacionado con la incidencia.
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public IncidencesBean loadIncDataForAudit(HttpServletRequest req) throws RdhiManagerException {
		
		try{
			IncidencesDAO incDao = new IncidencesDAO();
			IncidencesBean incBean = new IncidencesBean();

			int incPkId = Utiles.getParameterInt(req,"inc_pk_id", 0);
			
			incDao.setINC_PK_ID(incPkId);
			incBean = (IncidencesBean) incDao.SelectData(incBean);	
			
			return incBean;
			
		}catch(RdhiDAOException daoE){
			throw new RdhiManagerException(daoE.getMessage());
		}catch (Exception e) {
			throw new RdhiManagerException(e.getMessage(), e);
		}
	}
	
	
}
