package managers.PreAlta;

import hibernateBeans.AdHierarchyNodesBean;
import hibernateBeans.AdUsersBean;
import hibernateBeans.PrealtaRequestsBean;
import hibernateBeans.PrealtasBean;
import hibernateDaos.CspsDAO;
import hibernateDaos.PrealtaRequestsDAO;
import hibernateDaos.PrealtasDAO;

import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import managers.ADDBMgr;
import managers.InputFieldsMgr;
import managers.SentRequestsMgr;
import managers.UserSessionMgr;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.JSONSerializer;

import org.apache.commons.lang.StringUtils;

import adBeans.ADUsersBean;

import utilities.FiltroRDHI;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.UtilesJson;
import utilities.constants.Constants;
import utilities.manager.AbstractMgr;
import customBeans.CustomPrealtasBean;
import customDaos.CustomPrealtaRequestsDAO;
import customDaos.WithControl.CustomPrealtaDAO;
import customDaos.WithControl.CustomPrealtaRequestDAO;
import exceptions.ParamRequestException;
import exceptions.RdhiDAOException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;

public class PreAltaMgr extends AbstractMgr {

	/**
	 * Método que se encargar de cargar las Pre-Altas en el GRID
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public String loadPreAlta(HttpServletRequest req) throws RdhiManagerException {
		
		//Vector beans = new Vector();
		Vector<CustomPrealtasBean> beans = new Vector<CustomPrealtasBean>();
		int numReg = 0;
		String responseMgr = null;
		
		infoLog("Cargamos las Pre-Altas para visualizarlas en el grid");
		
		try {
			int inicio = Utiles.getParameterInt(req, "start");
			int limit = Utiles.getParameterInt(req, "limit");
			String ordenacion = Utiles.getParameter(req, "sort");
			String tabla = Utiles.getParameter(req, "tabla");
			
			//Obtener las propiedades para ordenar
			JSONArray arrayFilters;
			arrayFilters = (JSONArray) JSONSerializer.toJSON(ordenacion);
			JSONObject objFilter = arrayFilters.getJSONObject(0); 
			
			//ordenamos por tabla.columna y se pasa todo en el campor sort
			String sort = tabla+"."+String.valueOf(objFilter.get("property"));
			String dir = String.valueOf(objFilter.get("direction"));
			
			CustomPrealtaDAO customPrealtaDAO = new CustomPrealtaDAO();
			
			//Cargar filtros del grid
			Vector<FiltroRDHI> filtros = cargarFiltrosRDHI(req, customPrealtaDAO.getTabla());
			//Anadimos el filtro por lista de codigos de grupo
			ADUsersBean userBean = UserSessionMgr.getUserBean(req);
			AdUsersBean dbUserBean = new AdUsersBean();
			ADDBMgr addbMgr = new ADDBMgr();
			Utiles.log.debugLog("Recuperamos el id de usuario de la tabla AD_USERS");
			dbUserBean = addbMgr.getUser(userBean.getUSER_NAME());
			
			//Obtener query con los filtros, ordenado y para paginar
			String queryPreAlta = customPrealtaDAO.getSelectPreAltasForGrid(inicio, inicio+limit, sort, dir, filtros, dbUserBean.getAD_USER_PK_ID());
			infoLog("getSelectPreAltasForGrid(): "+queryPreAlta);
			//Cargar los valores desde la base de datos
			beans = customPrealtaDAO.getVectorBeans(queryPreAlta, 0);
			
			//Obtener la query para contar el numero de peticiones en la tabla, teniendo en cuenta los filtros
			customPrealtaDAO.selectAll(filtros, dbUserBean.getAD_USER_PK_ID());
			numReg = customPrealtaDAO.getNumRegistros(0);
			
			responseMgr = ObjectSerializer.getJsonStore("registros", beans,numReg);
		} catch (ParamRequestException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return responseMgr;
	}
	
	/**
	 * Método que obtiene la PREALTA_PK_ID para poder insertar las peticiones que derivan de ella
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public String getPrealtaPkId(HttpServletRequest req) throws RdhiManagerException{
		
		String responseMgr = "";
		
		JSONObject json = new JSONObject();
		
		String[] cspsIds = Utiles.getParameterValues(req, "cspsIds");
		for (String cspId : cspsIds) {	
			
			int prealtaPkId = insertPreAlta(req, cspId);
			json.put(cspId, prealtaPkId);
			
		}
		
		responseMgr = json.toString();
		infoLog(" Las Pre-Altas creadas son las siguientes: " + responseMgr);
		return responseMgr;
	}

	/**
	 * Método que con la prealtaPkId inserta la prealta en la tabla de PREALTAS
	 * @param req
	 * @param cspId
	 * @param prealtaPkId
	 * @throws RdhiManagerException
	 */
	public int insertPreAlta(HttpServletRequest req, String cspId) throws RdhiManagerException {
		
		int prealtaPkId = 0;
		
		infoLog("Insertando Pre-Alta en BBDD");

		try {
			Calendar calendar = Calendar.getInstance();
			Date fecha = calendar.getTime();
			String formatedDate = Utiles.formatDatetoGeneralizedTimeRDHI(fecha);
			int year = calendar.get(Calendar.YEAR);

			CspsDAO cspsDAO = new CspsDAO();
			int cspId1 = Integer.parseInt(cspId);
			cspsDAO.setCSP_ID(cspId1);
			cspsDAO.select(null, 0);

			/* Obtiene el numero de secuencia */
			CustomPrealtaDAO customPrealtaDAO = new CustomPrealtaDAO();
			String query = customPrealtaDAO.getNextPrealtaId();
			String nextIdNum = String.valueOf(customPrealtaDAO.obtainNextValIdNum(query));
			String idNum = String.valueOf(StringUtils.leftPad(nextIdNum, 6, '0'));

			String prealtaId = idNum + "_" + year + "_" + cspsDAO.getCSP_ALIAS();

			PrealtasDAO preAltasDAO = new PrealtasDAO();
			preAltasDAO.setPREALTA_ID(prealtaId);
			preAltasDAO.setCSP_ID(Integer.parseInt(cspId));

			preAltasDAO.setCREATION_DATE(formatedDate);
			preAltasDAO.setPREALTA_STATE_NAME("Pendiente");		// Si ponemos "1" es que estará Pendiente, "2" si está Completa
			
			//Anadimos el codigo de grupo del usuario conectado
			String connectedUserGroup = UserSessionMgr.getCodGrupo(req);
			preAltasDAO.setCOD_GRUPO(connectedUserGroup);
			
			//FIXME Este código quedará pendiente de la confirmación de funcionalidad de la visualización en la aplicación
//			int ADHNodeId = 0;
//			if(Utiles.readConfig("organization", "DwmsConfig").equalsIgnoreCase(Constants.ORG_GC)){
//				ADHNodeId = Utiles.getParameterInt(req, Constants.USER_H_NODE_PK_ID);
//			}else if(Utiles.readConfig("organization", "DwmsConfig").equalsIgnoreCase(Constants.ORG_DGP)
//					|| Utiles.readConfig("organization", "DwmsConfig").equalsIgnoreCase(Constants.ORG_PFN)){
//				ADDBMgr adDbMgr = new ADDBMgr();
//				AdHierarchyNodesBean adHNodeBean = adDbMgr.getUserNodeInfoFromDB(connectedUserGroup);
//				ADHNodeId = adHNodeBean.getAD_H_NODE_PK_ID();
//			}
			ADDBMgr adDbMgr = new ADDBMgr();
			AdHierarchyNodesBean adHNodeBean = adDbMgr.getUserNodeInfoFromDB(connectedUserGroup);
			int ADHNodeId = adHNodeBean.getAD_H_NODE_PK_ID();
			preAltasDAO.setAD_H_NODE_ID(ADHNodeId);	
			prealtaPkId = preAltasDAO.insert(null, 0);
			
		} catch (Exception e) {
			
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
			
		}
		
		return prealtaPkId;
	}

	/**
	 * Método que inserta las peticiones que derivan de la PREALTA_PK_ID que recogemos del metodo anterior
	 * @param req
	 * @throws RdhiManagerException
	 */
	public int insertPreAltaRequest (HttpServletRequest req) throws RdhiManagerException {
		
		int prealtaRequestId = 0;
		infoLog("Insertando PreAltaRequest en la BBDD");

		try {
			SentRequestsMgr sentReqMgr = new SentRequestsMgr();
			int prealtaPkId = Utiles.getParameterInt(req, "prealtaPkId");
			JSONArray auxJsonArray = new JSONArray();
			auxJsonArray.add(Utiles.getParameter(req, "preAltaData"));
			JSONObject jsonPreAltaData = auxJsonArray.getJSONObject(0);
			
			int input_field_type_id = jsonPreAltaData.getInt("INPUT_FIELD_TYPE_ID");
			// Introducimos primero el dato aportado y luego insertamos la PREALTA segun el ID que devuelve el introducir el dato aportado
			int inputFieldId = sentReqMgr.generateInputField(jsonPreAltaData, input_field_type_id);
		
			String csp_id = jsonPreAltaData.getString("CSP_ID");
			String cr_id = jsonPreAltaData.getString("CR_ID");

			String niv = jsonPreAltaData.getString("NIV");
			
			int is_HIA = 0;

			PrealtaRequestsDAO prealtaRequestsDAO = new PrealtaRequestsDAO();

			prealtaRequestsDAO.setINPUT_FIELD_ID(inputFieldId);
			prealtaRequestsDAO.setINPUT_FIELD_TYPE_ID(input_field_type_id);
			prealtaRequestsDAO.setCSP_ID(Integer.parseInt(csp_id));
			prealtaRequestsDAO.setPREALTA_ID(prealtaPkId);
			prealtaRequestsDAO.setCR_ID(Integer.parseInt(cr_id));
			prealtaRequestsDAO.setIS_HIA(is_HIA);
			prealtaRequestsDAO.setNIV(niv);
			//Ponemos el estado a 1 porque siempre estará pendiente
			prealtaRequestsDAO.setPREALTA_REQUEST_STATE_ID(Constants.PREALTA_REQUEST_PENDIENTE);
			if(input_field_type_id!= 21 && input_field_type_id != 22){
				String startDate = Utiles.formatStringtoGeneralizedTimeRDHI(jsonPreAltaData.getString("FECHA_INICIO"), jsonPreAltaData.getString("HORA_INICIO"));
				String endDate = Utiles.formatStringtoGeneralizedTimeRDHI(jsonPreAltaData.getString("FECHA_FIN"),jsonPreAltaData.getString("HORA_FIN"));
				
				prealtaRequestsDAO.setSTART_DATE(startDate);
				prealtaRequestsDAO.setEND_DATE(endDate);
			}			
			
			prealtaRequestId = prealtaRequestsDAO.insert(null, 0);

		} catch (Exception e) {
			
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
			
		}
		
		return prealtaRequestId;
	}
	
	/**
	 * Metodo que inserta en BBDD la la peticion de la prealta con los datos correspondientes
	 * 
	 * @param inputFieldId
	 * @param csp_id
	 * @param prealtaPkId
	 * @param fecha
	 * @param hora
	 * @param fechaFin
	 * @param horaFin
	 * @param crID
	 * @return
	 * @throws Exception
	 */
	public int insertPrealtaRequest(int inputFieldId,String csp_id,int prealtaPkId,Date fecha, Date hora, Date fechaFin, Date horaFin, int crID, int inputTypeId, String niv) throws Exception{
		PrealtaRequestsDAO prealtaRequestsDAO = new PrealtaRequestsDAO();

		prealtaRequestsDAO.setINPUT_FIELD_ID(inputFieldId);
		prealtaRequestsDAO.setINPUT_FIELD_TYPE_ID(inputTypeId);
		prealtaRequestsDAO.setCSP_ID(Integer.parseInt(csp_id));
		prealtaRequestsDAO.setPREALTA_ID(prealtaPkId);
		prealtaRequestsDAO.setCR_ID(crID);
		prealtaRequestsDAO.setIS_HIA(0);
		prealtaRequestsDAO.setNIV(niv);
		//Ponemos el estado a 1 porque siempre estará pendiente
		prealtaRequestsDAO.setPREALTA_REQUEST_STATE_ID(Constants.PREALTA_REQUEST_PENDIENTE);

		//Formateamos el dia inicio
		SimpleDateFormat dateFormatDay = new SimpleDateFormat("dd/MM/yyyy");
		dateFormatDay.setTimeZone(TimeZone.getTimeZone("Europe/Madrid"));	
		String diaStr = dateFormatDay.format(fecha);

		//Formateamos la hora de inicio
		SimpleDateFormat dateFormatHour = new SimpleDateFormat("HH:mm:ss");
		dateFormatHour.setTimeZone(TimeZone.getTimeZone("Europe/Madrid"));					
		String horaStr = dateFormatHour.format(hora);


		//Formateamos el dia
		SimpleDateFormat dateFormatDayEnd = new SimpleDateFormat("dd/MM/yyyy");
		dateFormatDay.setTimeZone(TimeZone.getTimeZone("Europe/Madrid"));	
		String diaFinStr = dateFormatDayEnd.format(fechaFin);

		//Formateamos la hora
		SimpleDateFormat dateFormatHourEnd = new SimpleDateFormat("HH:mm:ss");
		dateFormatHour.setTimeZone(TimeZone.getTimeZone("Europe/Madrid"));					
		String horaFinStr = dateFormatHourEnd.format(horaFin);


		String formattedDate = Utiles.formatStringtoGeneralizedTimeRDHI(diaStr, horaStr);
		String formattedEndDate = Utiles.formatStringtoGeneralizedTimeRDHI(diaFinStr, horaFinStr);

		prealtaRequestsDAO.setSTART_DATE(formattedDate);
		prealtaRequestsDAO.setEND_DATE(formattedEndDate);


		int prealtaRequestId = prealtaRequestsDAO.insert(null, 0);

		return prealtaRequestId;
	}

	
	/**
	 * Método que construye el documento ".doc" que conforma cada PREALTA
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public ByteArrayOutputStream buildWordDocument(HttpServletRequest req) throws RdhiManagerException {
		Vector<?> beans = new Vector<Object>();
		
		try {
			infoLog("Recibimos la respuesta, hay que parsear el entero");
			int prealta_id = Integer.parseInt(Utiles.getParameter(req, "prealta_id"));		//Este es el prealtaPkId
			infoLog("El id obtenido de la request es: " + prealta_id);
			
			WordDocumentsMgr documentMgr = new WordDocumentsMgr(req);
			
			PrealtasDAO prealtasDAO = new PrealtasDAO();
			PrealtaRequestsDAO prealtaRequestsDAO = new PrealtaRequestsDAO();
			Vector<FiltroRDHI> prealtasFiltros = cargarFiltrosRDHI(req, prealtasDAO.getTabla());
			Vector<FiltroRDHI> prealtaRequestsFiltros = cargarFiltrosRDHI(req, prealtaRequestsDAO.getTabla());

			prealtasFiltros.add(new FiltroRDHI("PREALTA_PK_ID", prealta_id));
			beans = prealtasDAO.getBeans(0, prealtasFiltros);
			
			if(beans.size() != 1) {
				throw new Exception("Error. Cuando se ha pedido un valor por clave primaria,"+
						" no ha arrojado solo 1 elemento."+
						" Elementos: "+ beans.size());
			}
			
			infoLog("El tipo del bean es: " + beans.get(0).getClass());
			
			PrealtasBean prealtasBean = (PrealtasBean) beans.get(0);
			int rel_prealta_id = prealtasBean.getPREALTA_PK_ID();
			
			infoLog("El ID común de la prealta y su requests es: "+ rel_prealta_id);
			
			prealtaRequestsFiltros.add(new FiltroRDHI("PREALTA_ID", prealtasBean.getPREALTA_PK_ID()));
			beans = prealtaRequestsDAO.getBeans(0, prealtaRequestsFiltros);
			
			Vector<PrealtaRequestsBean> prealtaRequests = new Vector<PrealtaRequestsBean>();
			for(Object o : beans) {
				prealtaRequests.add((PrealtaRequestsBean) o);
			}
			
			infoLog("Delegamos el resto de la accion al Manager de documentos y devolvemos su resultado");
			
			return documentMgr.build(prealtasBean, prealtaRequests);
			
		} catch (ParamRequestException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (RdhiException e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Método para rechazar una Pre-Altas
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 */
	public int rejectPreAltaRequest(HttpServletRequest req) throws RdhiManagerException {
        
	    String prealta_request_id = Utiles.getParameter(req, "prealta_request_id");
	    infoLog("Vamos a rechazar la petición con id: "+prealta_request_id);

	    try 
	    {
	        CustomPrealtaRequestDAO customPrealtaRequestDao = new CustomPrealtaRequestDAO();
	        int count = customPrealtaRequestDao.updateHIA(prealta_request_id);
	        
	        return count;
	        
	    } 
	    catch (Exception e) 
	    {
	        Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
	        throw new RdhiManagerException(e.getMessage());
	    }
	 
	}
	
	/**
	 * Método para borrar los inputFields insertads de las peticiones de Pre-Alta
	 * @param req
	 * @throws RdhiManagerException
	 */
	public void deletePreAltaInputData(HttpServletRequest req)throws RdhiManagerException{
		
		try{
		
			String[] source = Utiles.getParameterValues(req, "jsonArray");
			String inputFieldType = Utiles.getParameter(req, "inFieldType");
			if(null!=source && source.length > 0){
				List<String> listaValoresPreAltas = Arrays.asList(source);
				JSONArray jsArray = new JSONArray();
				jsArray.addAll(listaValoresPreAltas);
				
				ArrayList<String> listaIds = UtilesJson.getKeyValueListFromJson(jsArray, "preAltaInputField");
				InputFieldsMgr inputMgr = new InputFieldsMgr();
				inputMgr.deleteInputFieldData(listaIds, Integer.parseInt(inputFieldType));
			}
			
		}catch(Exception e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
	        throw new RdhiManagerException(e.getMessage());
		}
	}
	
	
	/**
	 * Método para borrar las peticiones de Pre-Alta insertadas
	 * @param req
	 * @throws RdhiManagerException
	 */
	public void deletePreAltaRequest(HttpServletRequest req)throws RdhiManagerException{

		try{

			String[] source = Utiles.getParameterValues(req, "jsonArray");
			if(null!=source && source.length > 0){
				List<String> listaValoresPreAltas = Arrays.asList(source);
				JSONArray jsArray = new JSONArray();
				jsArray.addAll(listaValoresPreAltas);

				ArrayList<String> listaIds = UtilesJson.getKeyValueListFromJson(jsArray, "preAltaRequestId");
				PreAltaRequestMgr preAltaReqMgr = new PreAltaRequestMgr();
				preAltaReqMgr.deletePreAltaRequestsFromList(listaIds);
			}
		}catch(Exception e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}

	/**
	 * Método para borrar las peticiones de Pre-Alta
	 * @param req
	 * @throws RdhiManagerException
	 */
	public void deletePreAlta(HttpServletRequest req) throws RdhiManagerException{
		try{

			String[] source = Utiles.getParameterValues(req, "jsonArray");
			if(null!=source && source.length > 0){
				CustomPrealtaDAO customPreAltaDao = new CustomPrealtaDAO();

				List<String> listaIds = Arrays.asList(source);
				String query = customPreAltaDao.getDeleteQueryFromPreAltas(listaIds);
				customPreAltaDao.executeParamQuery(0, query);
			}
		}catch(Exception e){
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	public void updatePrealtaState(int prealtaPkId, int prealtaState) throws RdhiManagerException{
		
		try 
		{	
			PrealtasDAO prealtaDAO = new PrealtasDAO();
			
			prealtaDAO.setPREALTA_PK_ID(prealtaPkId);
			//Nos permite rellenar el DAO.
			prealtaDAO.select(null,0);
			
			switch(prealtaState) {
				case Constants.PREALTA_PENDIENTE: prealtaDAO.setPREALTA_STATE_NAME("Pendiente"); break;
				case Constants.PREALTA_COMPLETA: prealtaDAO.setPREALTA_STATE_NAME("Completa"); break;
				case Constants.PREALTA_RECHAZADA: prealtaDAO.setPREALTA_STATE_NAME("Rechazada"); break;
				case Constants.PREALTA_GENERANDO_PETICIONES: prealtaDAO.setPREALTA_STATE_NAME("Generando Peticiones"); break;
			}
			
			prealtaDAO.update(null,0);
			
			infoLog(" updatePrealtaState(): " +prealtaDAO.getUpdate());
		} 
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
	}

	/**
	 * Método ideado para comprobar si es la última peticion Rechazada o no
	 * @param prealtaId
	 */
	public void checkPrealtaId(int prealtaId) throws RdhiManagerException {
		// TODO Auto-generated method stub
		
		Vector<PrealtaRequestsBean> beans = new Vector<PrealtaRequestsBean>();
		int numRechazadas = 0;
		int numPendientes = 0;
		int numGeneradas = 0;
		
		try {
			
			PrealtasDAO prealtaDAO = new PrealtasDAO();
			prealtaDAO.setPREALTA_PK_ID(prealtaId);
			prealtaDAO.select(null, 0);
			
			CustomPrealtaRequestDAO customPrealtaRequestDAO = new CustomPrealtaRequestDAO();
			PrealtaRequestsDAO prealtaReqDAO = new PrealtaRequestsDAO();
			String query = customPrealtaRequestDAO.getPrealtaRequestsFromPrealtaPkId(prealtaId);
			beans = prealtaReqDAO.getVectorBeans(query, 0);
			
			if (beans.size() == 1){
			//Si solo hay una peticion en la prealta
				if (beans.get(0).getPREALTA_REQUEST_STATE_ID() == 2){
					prealtaDAO.setPREALTA_STATE_NAME("Completa");
				} else if (beans.get(0).getPREALTA_REQUEST_STATE_ID() == 3) {
					prealtaDAO.setPREALTA_STATE_NAME("Rechazada");
				} else if (beans.get(0).getPREALTA_REQUEST_STATE_ID() == 1) {
					prealtaDAO.setPREALTA_STATE_NAME("Pendiente");
				}	
			} else {
				//Si hay mas de una peticion en la prealta
				//Recorremos el array y apuntamos las que son Pendientes, Rechazadas o Generadas
				for (int i=0; i<beans.size();i++){	
					PrealtaRequestsBean prealtaRequestBean = beans.get(i);
					if (prealtaRequestBean.getPREALTA_REQUEST_STATE_ID() == 1){
						numPendientes++;
					} else if (prealtaRequestBean.getPREALTA_REQUEST_STATE_ID() == 2) {
						numGeneradas++;
					} else if (prealtaRequestBean.getPREALTA_REQUEST_STATE_ID() == 3) {
						numRechazadas++;
					}
				}
				//Dependiendo de lo que tenemos modificamos el estado de la Prealta
				if (numRechazadas == beans.size()){
					prealtaDAO.setPREALTA_STATE_NAME("Rechazada");
				} else if (numGeneradas == beans.size()){
					prealtaDAO.setPREALTA_STATE_NAME("Completa");
				} else if (numRechazadas + numGeneradas == beans.size()){
					prealtaDAO.setPREALTA_STATE_NAME("Completa");
				}
			}
			
			prealtaDAO.update(null, 0);

		} catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
	}
	
	public boolean searchAdditionalInfo(String[] list) throws RdhiManagerException {
	
		boolean additionalInfo = false;
		String idList = "";
		Vector<PrealtaRequestsBean> beans = new Vector<PrealtaRequestsBean>();
		CustomPrealtaRequestsDAO customPrealtaRequestsDAO = new CustomPrealtaRequestsDAO();
		
		try {
			
			PrealtaRequestsDAO prealtaRequestsDAO = new PrealtaRequestsDAO();
			
			for (int i=0;i<list.length;i++){
				idList += list[i];
				if (i != list.length-1){
					idList += ",";
				} 
			}
			
			String query = customPrealtaRequestsDAO.getSelectAdditionalInfo(idList);
			beans = prealtaRequestsDAO.getVectorBeans(query, 0);
			
			if (beans.size() != 0){
				for (int i=0;i<beans.size();i++){
					PrealtaRequestsBean bean1 = new PrealtaRequestsBean();
					bean1 = beans.get(i);
					if (bean1.getADDITIONAL_ATTACHMENT_ID()!= 0 || !"".equals(bean1.getCOMMENTS_TO_ADMIN()) || !"".equals(bean1.getCOMMENTS_TO_CSP())){
						additionalInfo = true;
					}
				}
			} 	
		
		} catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return additionalInfo;
	}
	
	/**
	 * Método que actualiza el editing user de la petición de BBDD
	 * @param preAltaIdent
	 * @throws RdhiManagerException
	 */
	public void releaseEditingUser(String preAltaIdent, String userName) throws RdhiManagerException{
		
		try{
			infoLog("-- eliminamos el editing_user en BBDD");
			
			CustomPrealtaDAO customPreAlta = new CustomPrealtaDAO();
			PrealtasDAO preAltDao = new PrealtasDAO();
			customPreAlta.setPREALTA_ID(preAltaIdent);
			String query = customPreAlta.getUpdateReleaseEditingUserQuery(userName);
			preAltDao.executeParamQuery(0, query);
			
		}catch(RdhiDAOException daoEx){
			errorLog(daoEx.getMessage(), daoEx);
			throw new RdhiManagerException(daoEx.getMessage());
		}catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Método que actualiza el editing user de la petición de BBDD
	 * @param preAltaIdent
	 * @throws RdhiManagerException
	 */
	public void cleanEditingUserData(String userName) throws RdhiManagerException{
		
		try{
			CustomPrealtaDAO customPreAlta = new CustomPrealtaDAO();
			PrealtasDAO preAltDao = new PrealtasDAO();
			String query = customPreAlta.updateEditUserOnExitQuery(userName);
			preAltDao.executeParamQuery(0, query);
			
		}catch(RdhiDAOException daoEx){
			errorLog("Excepcion "+daoEx.getClass().getName()+" en clase "+getManagerName()+": "+daoEx.getMessage(),daoEx);
			throw new RdhiManagerException(daoEx.getMessage());
		}catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	
	/**
	 * Metodo que devuelve los datos de una Prealta a partir de su PK Id
	 * 
	 * @param prealtaId
	 * @return
	 * @throws Exception
	 */
	public PrealtasBean getPrealtaByPkId(int prealtaPkId) throws Exception{
		PrealtasBean prealtaBean = new PrealtasBean();
		PrealtasDAO prealtaDao = new PrealtasDAO();
		
		try {
			prealtaDao.setPREALTA_PK_ID(prealtaPkId);
			prealtaDao.select(null, 0);
			prealtaBean = prealtaDao.toBean();
			
			return prealtaBean;
		}
		catch(Exception e) {
			throw e;
		}
	}

}