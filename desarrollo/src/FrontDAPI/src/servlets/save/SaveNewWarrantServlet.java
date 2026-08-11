 package servlets.save;

import hibernateBeans.AdHierarchyNodesBean;
import hibernateBeans.LeasBean;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.ADDBMgr;
import managers.DiligenciasPreviasMgr;
import managers.WarrantsMgr;

import org.apache.commons.lang.StringUtils;

import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.constants.AuditConstants;
import utilities.constants.Constants;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;
import customDaos.CustomLeasDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

/** 
 * Servlet implementation class SaveNewWarrantServlet
 */
public class SaveNewWarrantServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	public void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		WarrantsMgr warrantsMgr = new WarrantsMgr();
		DiligenciasPreviasMgr diligPrevMgr = new DiligenciasPreviasMgr();
		int leaId = 0;
		
		try
		{
			
			int procedureTypeId = Utiles.getParameterInt(req, "PROCEDURE_TYPE_ID",0);
			String procedureNumber = Utiles.getParameter(req,"PROCEDURE_NUMBER");
			int numContainedRequests = Utiles.getParameterInt(req, "NUM_CONTAINED_REQUESTS",0);
			int courtId = Utiles.getParameterInt(req,"COURT_ID",0);
			int cspId = Utiles.getParameterInt(req,"CSP_ID",0);
			String sistema = Utiles.getParameter(req,"SYSTEM");
			String numRefInterna = Utiles.getParameter(req,"NUM_REF_INTERNA");
			int warrantAttachmentId = Utiles.getParameterInt(req, "WARRANT_ATTACHMENT_ID");
			String warrantDocumentDate = Utiles.getParameter(req,"WARRANT_DOCUMENT_DATE");
			String userCodGrupo = Utiles.getParameter(req, "USER_COD_GRUPO");
			
			//Los mandamientos hijos traerán este campo relleno
			int warrantRootId = Utiles.getParameterInt(req,"WARRANT_ROOT_ID",0);

			String year = "";
			int warrantRequestTypeId = 0;
			int warrantStateId = 0;
			String dilPrevYear = null;
			
			
			//FIXME Este código quedará pendiente de la confirmación de funcionalidad de la visualización en la aplicación
			/*Aqui utilizaremos el COD_GRUPO, para generar la diligencia previa, que será el seleccionado en el combo de grupos
			 del mandamiento.*/
			//String userHNode = Utiles.getParameter(req, Constants.USER_H_NODE_CODE);

			if(warrantDocumentDate != null && !warrantDocumentDate.isEmpty()) {
				dilPrevYear = warrantDocumentDate.split("/")[2].substring(0, 4);
				//Extraemos el ano del procedureNumber para posteriormente utilizarlo en el WARRANT_ID_XML. 
				//--- El año del procedimiento normalmente es el año de la fecha del pdf del mandamiento por lo que puede ser un bug y que nadie se haya dado cuenta
				//FIXME del procedure number ???
//				year = warrantDocumentDate.split("/")[2].substring(2, 4);
				warrantDocumentDate = Utiles.formatStringtoGeneralizedTimeRDHI(warrantDocumentDate);

			}
			
			String warrantCreationDate = Utiles.getFechaConHora();
			year = warrantCreationDate.split("/")[2].substring(2, 4);
			//Formato final para BBDD.
			warrantCreationDate = Utiles.formatStringtoGeneralizedTimeDWMS(warrantCreationDate);
			
//			SemaphoreAdmin smfrAdmin = SemaphoreAdmin.getInstance();
//			smfrAdmin.useSmfr(utilities.constants.SemaphoreConstants.SMFRKEY_WARRANTS_SEQ);
			
			//Extraemos el valor máximo en la BBDD del WARRANT_ID.
			String number = StringUtils.leftPad(String.valueOf(warrantsMgr.getNextWarrantsSeq()), 7,"0");
			//Construccion del WARRANT_ID_XML.
			String warrantIdXml = sistema+"_"+year+"_"+number;
			/*Comprobamos si el campo de referencia interna esta habilitado o deshabilitado, en caso de que esté deshabilitado usaremos 
			 el valor warrantIdXml como valor de referencia interna*/
			if(!Utiles.isPFN()){
				numRefInterna = warrantIdXml;
			}
			
			//Cargamos el ID del grupo del AD de la BBDD
			ADDBMgr adDbMgr = new ADDBMgr();
			AdHierarchyNodesBean adHNodeBean = adDbMgr.getUserNodeInfoFromDB(userCodGrupo);
			int ADHNodeId = adHNodeBean.getAD_H_NODE_PK_ID();
			
			//Recuperamos el grupo del usuario en sesion.			
			//int diligPreviaId = diligPrevMgr.generarDiligenciaPrevia(userCodGrupo, Integer.parseInt(dilPrevYear), procedureTypeId, procedureNumber, courtId);
			int diligPreviaId = diligPrevMgr.generarDiligenciaPrevia(userCodGrupo, Integer.parseInt(dilPrevYear), procedureTypeId, procedureNumber, courtId, ADHNodeId);
			
			/*Añadimos variables para WARRANT_STATE_ID y WARRANT_REQUEST_TYPE_ID*/
			if (Utiles.getParameterInt(req, "MODULE_ID") == AuditConstants.HIA_MODULE || Utiles.getParameterInt(req, "MODULE_ID") == AuditConstants.PREALTA_MODULE){
				warrantRequestTypeId = Constants.WARRANT_REQUEST_TYPE_CD;
			} else if (Utiles.getParameterInt(req, "MODULE_ID") == AuditConstants.HI1_MODULE){
				warrantRequestTypeId = Constants.WARRANT_REQUEST_TYPE_ILC;
			}
			
			warrantStateId = Constants.WARRANT_STATE_PENDIENTE;
			
			if( Utiles.readConfig("organization", "DwmsConfig").equals("GC")){
				//En caso de que estemos en entorno GC, el LEA ID varia segun el id del modulo en el que estemos trabajando
				CustomLeasDAO customLeasDao = new CustomLeasDAO();
				String query = customLeasDao.getLeaIdFromLeaAliasGC(sistema, Utiles.getParameterInt(req, "MODULE_ID"));
				LeasBean bean = (LeasBean) customLeasDao.getBeanObject(query, 0);
				leaId = bean.getLEA_ID();
				
			} else  {
				//En caso de que estemos en entorno DGP o PFN01
				CustomLeasDAO customLeasDao = new CustomLeasDAO();
				String query = customLeasDao.getSelectFromAlias(sistema);
				LeasBean bean = (LeasBean) customLeasDao.getBeanObject(query, 0);
				leaId = bean.getLEA_ID();
				
			}
			
			//Llamamos al Manager que gestiona las nuevas peticiones.
			int warrantIDinserted = warrantsMgr.insertWarrant(Integer.parseInt(number),warrantIdXml, warrantCreationDate, procedureTypeId, procedureNumber, numContainedRequests, numRefInterna, diligPreviaId ,courtId, cspId, warrantAttachmentId,"", warrantStateId, warrantRequestTypeId, leaId, warrantDocumentDate, warrantRootId);
//			smfrAdmin.releaseSmfr(utilities.constants.SemaphoreConstants.SMFRKEY_WARRANTS_SEQ);
			
			//Parametro creado para recoger el ultimo mandamiento creado.
			Parametro param = new Parametro("warrantIdInserted", warrantIDinserted);
			ret.addParametro(param);
			
			ret.setSuccess(true);
		}
		catch (RdhiDAOException e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", "Error al guardar un nuevo mandamiento."+ e.getMessage());
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al guardar un nuevo mandamiento en la BD de RDHI -- "+ e.getMessage(),e);
		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", "Error al guardar un nuevo mandamiento");
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al guardar un nuevo mandamiento en la BD de RDHI -- "+ e.getMessage(),e);
		}
		catch (Exception e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", "Error al guardar un nuevo mandamiento");
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al guardar un nuevo mandamiento en la BD de RDHI -- "+ e.getMessage(),e);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}
}