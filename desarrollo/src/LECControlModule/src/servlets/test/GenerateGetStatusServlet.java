package servlets.test;

import java.io.FileInputStream;
import java.util.Calendar;
import java.util.Date;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.JSONObject;

import generatedClasses.CourtInformation;
import generatedClasses.RDHWarrant;
import generatedClasses.RequestID;
import generatedClasses.RetainedDataHeader;
import generatedClasses.RetainedDataPayload;
import hibernateDaos.CountriesDAO;
import hibernateDaos.CourtTypesDAO;
import hibernateDaos.CourtsDAO;
import hibernateDaos.CspsDAO;
import hibernateDaos.DataCategoriesDAO;
import hibernateDaos.LeasDAO;
import hibernateDaos.PrioritiesDAO;
import hibernateDaos.ProcedureTypesDAO;
import hibernateDaos.ProvincesDAO;
import hibernateDaos.QueryTypesDAO;
import hibernateDaos.RequestFieldTypesDAO;
import hibernateDaos.ServicesDAO;
import hibernateDaos.TownsDAO;
import hibernateLecBeans.Lc022OficioAttachmentBean;
import hibernateLecDaos.Lc002OficiosDAO;
import hibernateLecDaos.Lc003RequestsDAO;
import hibernateLecDaos.Lc009CatalogueDAO;
import hibernateLecDaos.Lc022OficioAttachmentDAO;
import hibernateLecDaos.custom.CustomLc022OficioAttachmentDAO;
import managers.xml.LecXmlGenerationMgr;
import managers.xml.XmlClassMappingMgr;
import utilities.Utiles;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class GenerateXmlServlet
 */
@WebServlet(name = "GenerateGetStatus", urlPatterns = { "/GenerateGetStatus" })
public class GenerateGetStatusServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws Exception {

		JSONObject jso = new JSONObject();
		String fileName = "ERROR";
		try {
			//////////////////////////////
			String outFilePath = Utiles.readConfig("xml_generate_file_path_fromDB");
			String lecIdStr = Utiles.getParameter(req, "LEC_REQ_ID");
			long lecId = Integer.valueOf(lecIdStr);
			LecXmlGenerationMgr lecMgr = new LecXmlGenerationMgr();
			/****************************/
			/** Obtenemos los datos de la BBDD **/
			infoLog("Obtenemos los datos de la BBDD");
			/*--Datos de la petición--*/
			infoLog("Obtenemos los datos de la petición");
			Lc003RequestsDAO lecReqDao = new Lc003RequestsDAO();
			lecReqDao.setLC003_ID(lecId);
			lecReqDao = (Lc003RequestsDAO) lecReqDao.SelectData(lecReqDao);

			PrioritiesDAO priorityDao = new PrioritiesDAO();
			priorityDao.setPRIORITY_ID((int) lecReqDao.getLC003_PRIORITY_ID());
			priorityDao.select(null, 0);

			Lc009CatalogueDAO lecCatalogDao = new Lc009CatalogueDAO();
			lecCatalogDao.setLC009_ID(lecReqDao.getLC003_LC009_ID());
			lecCatalogDao = (Lc009CatalogueDAO) lecCatalogDao.SelectData(lecCatalogDao);

			/* Datos del catalogo */
			infoLog("Obtenemos los datos del catálogo");
			ServicesDAO serviceDao = new ServicesDAO();
			int serviceId = (int) lecCatalogDao.getLC009_SERVICE_ID();
			serviceDao.setSERVICE_ID(serviceId);
			serviceDao.select(null, 0);

			DataCategoriesDAO dataCatDao = new DataCategoriesDAO();
			int dataCatId = (int) lecCatalogDao.getLC009_DATA_CATEGORY_ID();
			dataCatDao.setDATA_CATEGORY_ID(dataCatId);
			dataCatDao.select(null, 0);

			QueryTypesDAO qTypeDao = new QueryTypesDAO();
			int qTypeId = (int) lecCatalogDao.getLC009_QUERY_TYPE_ID();
			qTypeDao.setQUERY_TYPE_ID(qTypeId);
			qTypeDao.select(null, 0);

			RequestFieldTypesDAO reqTypeDao = new RequestFieldTypesDAO();
			int reqFTypeId = (int) lecCatalogDao.getLC009_QUERY_TYPE_ID();
			reqTypeDao.setREQ_FIELD_TYPE_ID(reqFTypeId);
			reqTypeDao.select(null, 0);

			/*--DATOS DEL OFICIO --*/
			infoLog("Obtenemos los datos del oficio");
			Lc002OficiosDAO lecOficio = new Lc002OficiosDAO();
			lecOficio.setLC002_ID(lecReqDao.getLC003_LC002_ID());
			lecOficio = (Lc002OficiosDAO) lecOficio.SelectData(lecOficio);

			CspsDAO cspDao = new CspsDAO();
			cspDao.setCSP_ID((int) lecOficio.getLC002_CSP_ID());
			cspDao.select(null, 0);

			CustomLc022OficioAttachmentDAO customOfiAttDao = new CustomLc022OficioAttachmentDAO();
			String query = customOfiAttDao.getSelectOficioAttachmentByOficioId();
			customOfiAttDao.setHashMapValue("P_OFICIO_ID", lecOficio.getLC002_ID());		
			Lc022OficioAttachmentBean ofiAttBean  = (Lc022OficioAttachmentBean)customOfiAttDao.selectObjectWithHash(query, new Lc022OficioAttachmentBean());
			
			String oficioFileName = ofiAttBean.getLC022_ATT_FILENAME();
			String oficioFilePath = ofiAttBean.getLC022_ATT_FILEPATH();

			ProcedureTypesDAO procTypeDao = new ProcedureTypesDAO();
			int procTypeId = (int) lecOficio.getLC002_PROC_TYPE_PK_ID();
			procTypeDao.setPROCEDURE_TYPE_ID(procTypeId);
			procTypeDao.select(null, 0);

			LeasDAO leaDao = new LeasDAO();
			int leaId = (int) lecOficio.getLC002_LEA_ID();
			leaDao.setLEA_ID(leaId);
			leaDao.select(null, 0);

			/* DATOS DEL JUZGADO */
			infoLog("Obtenemos los datos del juzgado");
			CourtsDAO courtDao = new CourtsDAO();
			int courtId = (int) lecOficio.getLC002_COURT_ID();
			courtDao.setCOURT_ID(courtId);
			courtDao.select(null, 0);

			CourtTypesDAO courtTypeDao = new CourtTypesDAO();
			courtTypeDao.setCOURT_TYPE_ID(courtDao.getCOURT_TYPE_ID());
			courtTypeDao.select(null, 0);

			ProvincesDAO provinceDao = new ProvincesDAO();
			provinceDao.setPROVINCE_ID(courtDao.getPROVINCE_ID());
			provinceDao.select(null, 0);

			CountriesDAO countryDao = new CountriesDAO();
			countryDao.setCOUNTRY_ID(provinceDao.getCOUNTRY_ID());
			countryDao.select(null, 0);

			TownsDAO townDao = new TownsDAO();
			townDao.setTOWN_ID(courtDao.getTOWN_ID());
			townDao.select(null, 0);

			/****************************/
			//generateXmlByRetainedDataMessage(retainedDataMsg);
			//String requestNumber = leaOrg+"_"+cspAlias+"_"+"L"+catalogReqCode+"_"+reqNumberSeq+"_"+year;
			//String beforeNumber = leaOrg+"_"+cspAlias+"_"+catalogReqCode+"_"+beforeNumberSeq+"_"+year;
			//Ejemplo  <rdhWarrantID> -> GCAI1_18_0000181
			//String warrantIdXml = leaOrg+"_"+year+"_"+"0000001";
			/**Formateo de las fechas necesarias al formato del XML**/
			String oficioDocDate = Utiles.formatDatetoGeneralizedTimeRDHI(lecOficio.getLC002_DOCUMENT_DATE());
			String lecStartDate = Utiles.formatDatetoGeneralizedTimeRDHI(lecReqDao.getLC003_START_DATE());
			String lecEndDate = Utiles.formatDatetoGeneralizedTimeRDHI(lecReqDao.getLC003_END_DATE());
			String xmlDate = Utiles.formatDatetoGeneralizedTimeRDHI(new Date());
			/**********/

			/****** OTROS *****/
			String deliveryPointHIA = null;
			String deliveryPointHIB = null;
			String otherInfo = null;

			//////////////////////////////
			LecXmlGenerationMgr lecXmlMgr = new LecXmlGenerationMgr();
			XmlClassMappingMgr xmlMapper = new XmlClassMappingMgr();
			byte[]warrantAttFileContent = lecXmlMgr.readFileByInputStream(new FileInputStream(oficioFilePath+oficioFileName));
			//PREPARAMOS LOS DATOS DEL DATAHEADER
			RequestID request = xmlMapper.mapRequestIDParams(countryDao.getCOUNTRY_CODE(), leaDao.getLEA_ALIAS(), lecReqDao.getLC003_LEC_NUMBER());
			RDHWarrant rdhWarr = xmlMapper.mapRDHWarrantParams(warrantAttFileContent, oficioFileName, oficioDocDate, lecOficio.getLC002_OFICIO_XML_ID());
			CourtInformation courtInf = xmlMapper.mapCourtInformationParams(courtDao.getCOURT_CODE(), courtDao.getCOURT_NUMBER(), courtTypeDao.getCOURT_TYPE_NAME(), provinceDao.getPROVINCE_CODE(), townDao.getTOWN_CODE_XML(), procTypeDao.getPROCEDURE_TYPE_DESC(), lecOficio.getLC002_PROC_NUMBER());
			//RetainedDataHeader retainedDataHeader = lecXmlMgr.mapRetainedDataHeader(reqId, cspAlias, todayDate, rdhWarr, courtInf, null);
			RetainedDataHeader retDataHead = xmlMapper.mapRetainedDataHeader(request, cspDao.getCSP_ALIAS(), xmlDate, rdhWarr, courtInf, otherInfo);

			RetainedDataPayload retainedDataPayload = new RetainedDataPayload();

			// retainedDataPayload = xmlMapper.mapRetainedDataPayLoadCancel();
			retainedDataPayload = xmlMapper.mapRetainedDataPayLoadGetStatus();

			Calendar todayCalendar = Calendar.getInstance();
			Date date = todayCalendar.getTime();
			String dateToSec = Utiles.formatDateToSecLec(date);

			fileName = retDataHead.getRequestID().getRequestNumber() + "_" + dateToSec + "_" + "gstmsg" + ".xml";

			lecXmlMgr.generateCancelXml(retDataHead, retainedDataPayload, fileName, outFilePath);
			jso.put("fichero generado", fileName);
			//System.out.println("Generado correctamente el errorMsg "+ filePath+ fileName);
			
		}catch(Exception e){
			e.printStackTrace();
			jso.put("Se ha producido un error", e.getMessage());
		} finally {
			returnUTF(res, jso.toString());
		}

	}

}
