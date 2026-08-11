package servlets.delete;

import hibernateDaos.WarrantsDAO;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.SentRequestsMgr;
import managers.WarrantsMgr;
import managers.warrantModule.WarrantsStateMgr;
import exceptions.RdhiManagerException;

import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class DeleteSentRequestServlet
 */
public class DeleteSentRequestServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		Respuesta ret = new Respuesta();
		
		try
		{						
			String requestNumber = Utiles.getParameter(req, "request_number");  //Obtenemos el RequestNumber de la peticion que queremos eliminar
			infoLog("-- Procedemos a eliminar la peticion "+requestNumber);

			//Comprobamos que la peticion no esté siendo referenciada como Peticion
			SentRequestsMgr sentRequestsMgr = new SentRequestsMgr();
			int nPetitionsBeforeRequestId = sentRequestsMgr.numberOfReferencesByOtherSentRequests(requestNumber);
			
			if(nPetitionsBeforeRequestId == 0){
				/*Recuperamos el mandamiento antes de hacer el borrado lógico de la peticion*/
				WarrantsMgr warrantMgr = new WarrantsMgr();
				WarrantsDAO warrantDao = warrantMgr.getWarrantFromRequestNumber(requestNumber);
				
				//Le modificamos el valor de IS_DELETED para que esté borrada para el usuario.
				int sentRequestId = sentRequestsMgr.updateSendRequestAfterDeletion(requestNumber);
				Utiles.log.debugLog("Borrado logico de la peticion. Request_Number : " + requestNumber + ". SentRequestPkId: " + sentRequestId);
				
				//Actualizamos el mandamiento para reducir el número de peticiones
				warrantMgr.decreaseNumContainedRequests(warrantDao.getWARRANT_PK_ID(), 1);
				
				/*Modificamos WARRANT_REQ_TYPE*/
				WarrantsStateMgr warrStateMgr = new WarrantsStateMgr();
				warrStateMgr.updateWarrantRequestTypeId(warrantDao.getWARRANT_PK_ID());
				
				/*Modificamos WARRANT_STATE*/
				warrStateMgr.updateWarrantStateFromDelete(warrantDao.getWARRANT_PK_ID());
				
				Parametro paramSentRequestId = new Parametro("sentRequestId", sentRequestId);
				ret.addParametro(paramSentRequestId);
				ret.setSuccess(true);
			}else {
				Parametro param;
				if(nPetitionsBeforeRequestId > 1) {
					param = new Parametro("msg", "La petición está referenciada como Peticion Anterior Relacionada por " +nPetitionsBeforeRequestId+  " peticiones");
				}else {
					param = new Parametro("msg", "La petición está referenciada como Peticion Anterior Relacionada por otra petición.");
				}
				ret.addParametro(param);
				ret.setSuccess(false);
			}

		}
		catch (RdhiManagerException e)
		{
			ret.setSuccess(false);
			Parametro param = new Parametro("msg", e.getMessage());
			ret.addParametro(param);
			errorLog("Error en clase "+getServletName()+" al eliminar una peticion -- "+ e.getMessage(),e);
		}
		catch(Exception er){
			errorLog("Error en clase "+getServletName()+" al eliminar una peticion -- "+ er.getMessage(), er);
		}
		finally
		{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}
}
