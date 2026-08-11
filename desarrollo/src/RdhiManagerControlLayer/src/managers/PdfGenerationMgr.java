package managers;

import hibernateBeans.InputFieldTypesBean;
import hibernateBeans.WarrantsBean;
import hibernateDaos.CatalogueRequestsDAO;
import hibernateDaos.CourtsDAO;
import hibernateDaos.CspsDAO;
import hibernateDaos.DataHeadersDAO;
import hibernateDaos.DiligenciasPreviasDAO;
import hibernateDaos.LeasDAO;
import hibernateDaos.SentRequestsDAO;
import hibernateDaos.WarrantsDAO;

import java.io.IOException;
import java.util.HashMap;

import javax.servlet.http.HttpServletRequest;

import managers.send.SendRequestFileMgr;
import managers.warrantModule.WarrantsModuleMgr;
import utiles.operations.JasperGeneratorMgr;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.OmvConstants;
import utilities.constants.PathConstants;
import utilities.manager.AbstractMgr;
import beans.ReportHIABean;
import exceptions.RdhiCopyFileException;
import exceptions.RdhiManagerException;
import files.FileUtilities;
import files.PathItem;

public class PdfGenerationMgr extends AbstractMgr {

	public String generatePdf(int sentRequestId,HttpServletRequest req) throws RdhiManagerException, RdhiCopyFileException{
		
		String response = Constants.RDHI_REQUEST_RESPONSE_FAIL;
		SendRequestFileMgr sentReqFileMgr = new SendRequestFileMgr();
//		OmvsMgr omvMgr = new OmvsMgr();
		HashMap<String, Object> mapData = new HashMap<String, Object>();
		HashMap<String,byte[]> fileData = new HashMap<String, byte[]>();
		
		JasperGeneratorMgr jasperGenMgr = new JasperGeneratorMgr();
		FileUtilities fileUtil = new FileUtilities();
		byte[] pdfBytes = null;
		String fileName = "";
		String filePath = "";
		String requestNumber = "";
		try{			
			ReportHIABean reportBean = new ReportHIABean();
			int pathConst = PathConstants.PT_HIA_OMV_PTE_ENVIAR;
			mapData = loadHiaData(sentRequestId);
		
			/**Mapeo de imagenes del jasper*/
			mapData = getJasperImages(mapData);
			mapData = getRemitente(mapData);
			
			requestNumber = (String)  mapData.get(OmvConstants.MAP_REQ_NUMBER);
			//Mapeamos los datos recuperados de BBDD en el bean a partir del cual generaremos el jasper			
			reportBean = mapDataToBean(mapData); 
			
			PathItem pathItems = new PathItem();
			//Formamos la ruta en la que dejaremos el fichero.
			pathItems.loadHiAPathItembyReqNum(requestNumber);
			/*if(omvMgr.useFteOmvConf(requestNumber)){
				pathItems.setCsp(omvMgr.replaceOmvAlias(pathItems.getCsp()));
			}*/
			
			/*Recuperamos la ruta en la que tendremos la plantilla jasper*/
			infoLog("-- Recuperamos la ruta en la que almacenamos las plantillas jasper");
			mapData = getRutaPlantillaJasper(mapData);
			//Formamos la ruta de la plantilla jasper
			String jasperPath = (String) mapData.get(OmvConstants.PATH_PLANTILLAS);
			String fileReportPath = jasperPath + OmvConstants.PLANTILLA_HIA;
			reportBean.setPATH_JASPER(jasperPath);
			//Generamos el contenido del pdf
			infoLog("-- Generamos la carátula pdf HIA");	
			pdfBytes = jasperGenMgr.generatePdfOmv(reportBean, fileReportPath);
			fileName = requestNumber+OmvConstants.PDF_EXTENSION;
			filePath = fileUtil.getPathByPathType(pathConst, pathItems);
			//Guardamos el pdf en la ruta especificada.
			fileData.put(fileName, pdfBytes);
			fileUtil.writeFilesToPathByPathType(pathConst, fileData, pathItems);
			
			/*Actualizamos los datos en la BD*/
			SentRequestsMgr.updateSendRequesPathByRequestNumber(requestNumber, filePath, fileName);

			response = fileName;
			/*Movemos el/los ficheros dependiendo de el tipo y las peticiones confirmadas*/
			moveRelatedPdf(mapData, filePath, fileName, pathItems);			
			
		}catch (RdhiCopyFileException e) {
			errorLog(e.getMessage(), e);
			//En este caso se muestra un mensaje distinto al usuario y se limpia el formulario
			response = Constants.RDHI_COPY_REQUEST_RESPONSE_FAIL;
			throw new RdhiCopyFileException(e.getMessage());
		}
		catch (RdhiManagerException e) {
			errorLog(e.getMessage(), e);
			response = Constants.RDHI_REQUEST_RESPONSE_FAIL;
			throw new RdhiManagerException(e.getMessage());
		}
		catch (IOException e) {
			errorLog(e.getMessage(), e);
			response = Constants.RDHI_REQUEST_RESPONSE_FAIL;
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) {
			errorLog(e.getMessage(), e);
			response = Constants.RDHI_REQUEST_RESPONSE_FAIL;
			throw new RdhiManagerException(e.getMessage());
		}finally{
			if (Constants.RDHI_REQUEST_RESPONSE_FAIL.equals(response))
			{
				/*El null se pone debido a que para el rollback necesitamos el objeto RetainedDataMessage que las OMVs no llevan*/
				sentReqFileMgr.onFailRollBack(requestNumber, filePath, fileName, null);
			}
		}
		
		return response;		
		
	}
	
	
	/**
	 * Método para cargar la ruta en la que se encuentran las plantillas jasper.
	 * @return
	 * @throws RdhiManagerException
	 */
	private HashMap<String, Object> getRutaPlantillaJasper(HashMap<String, Object> mapData) throws RdhiManagerException{
		
		String jasperPath ="";
		
		try{
			FileUtilities fileUtilities = new FileUtilities();
			PathItem pathItem = new PathItem();
			  
			fileUtilities.loadPathByPathType(PathConstants.PT_OMV_JASPER, pathItem);
			jasperPath = fileUtilities.getPathAfterLoad();
			
			mapData.put(OmvConstants.PATH_PLANTILLAS, jasperPath);			
			
		}catch(Exception e){
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		return mapData;
	}
	
	/**
	 * Método para recuperar las rutas de las imagenes a usar en la caratula.
	 * @param mapData
	 * @return
	 * @throws RdhiManagerException
	 */
	private HashMap<String, Object> getJasperImages(HashMap<String, Object> mapData)  throws RdhiManagerException{
		
		try{
			String jasperPath ="";
			FileUtilities fileUtilities = new FileUtilities();
			PathItem pathItem = new PathItem();
			  
			fileUtilities.loadPathByPathType(PathConstants.PT_OMV_JASPER_IMAGES, pathItem);
			jasperPath = fileUtilities.getPathAfterLoad();
			
			String lea_id = (String) mapData.get(OmvConstants.MAP_LEA_ALIAS);
			String lea_concat = lea_id.substring(0, 4);
			
			mapData.put(OmvConstants.IMAGE_TOP_LEFT, jasperPath+OmvConstants.IMG_SHIELD+OmvConstants.PNG_EXTENSION);
			mapData.put(OmvConstants.IMAGE_TOP_RIGHT, jasperPath+OmvConstants.IMG_HEAD+"_"+ OmvConstants.IMG_DR +"_"+ lea_concat +OmvConstants.PNG_EXTENSION);
			mapData.put(OmvConstants.IMAGE_FIRMA, jasperPath+OmvConstants.IMG_SIGN+"_"+ OmvConstants.IMG_DR +"_"+ lea_concat +OmvConstants.PNG_EXTENSION);
			mapData.put(OmvConstants.IMAGE_BOTTOM, jasperPath+OmvConstants.IMG_FOOT+"_"+ OmvConstants.IMG_DR +"_"+ lea_concat +OmvConstants.PNG_EXTENSION);
			
			
		}catch(Exception e){
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return mapData;
	}	
	
	/**
	 * Método para recuperar la cadena del remitente del configuration.properties en funcion del LEA_ID
	 * @param mapData
	 * @return
	 * @throws RdhiManagerException
	 */
	private HashMap<String, Object> getRemitente(HashMap<String, Object> mapData)  throws RdhiManagerException{
		
		try{
			String remitente;
			String lea_id = (String) mapData.get(OmvConstants.MAP_LEA_ALIAS);
			String lea_concat = lea_id.substring(0, 4);
					
			//remitente = Utiles.readConfig("remitente"+lea_concat, "DwmsConfig");
			
			if( Utiles.readConfig("organization", "DwmsConfig").equals("GC")){
				remitente = Utiles.readConfig("remitente_GC_HIA", "DwmsConfig");
			}else{
				remitente = Utiles.readConfig("remitente_"+lea_concat, "DwmsConfig");
			}
			mapData.put(OmvConstants.MAP_LEA_SHOW, remitente);
			
		}catch(Exception e){
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return mapData;
	}
	
	/**
	 * Método que mapea los datos en el reportBean a partir del cual se genera el PDF.
	 * @param mapData
	 * @return
	 * @throws RdhiManagerException
	 */
	private ReportHIABean  mapDataToBean(HashMap<String, Object> mapData) throws RdhiManagerException{
		ReportHIABean reportBean = new ReportHIABean();
		try{
			reportBean.setIMAGE_HEADER_LEFT_URL((String) mapData.get(OmvConstants.IMAGE_TOP_LEFT));
			reportBean.setIMAGE_HEADER_RIGHT_URL((String) mapData.get(OmvConstants.IMAGE_TOP_RIGHT));
			reportBean.setIMAGE_FIRMA_URL((String) mapData.get(OmvConstants.IMAGE_FIRMA));
			reportBean.setIMAGE_FOOTER_RIGHT_URL((String) mapData.get(OmvConstants.IMAGE_BOTTOM));
			
			reportBean.setLEA_SHOW((String) mapData.get(OmvConstants.MAP_LEA_SHOW));
			reportBean.setCSP_SHOW((String) mapData.get(OmvConstants.MAP_CSP_SHOW));
			reportBean.setASUNTO((String) mapData.get(OmvConstants.MAP_ASUNTO));
			
			reportBean.setCREATION_DATE((String) mapData.get(OmvConstants.MAP_CREATION_DATE));
			
			reportBean.setCOURT_SHOW((String) mapData.get(OmvConstants.MAP_COURT_SHOW));
			reportBean.setDILIG_PREV_NAME((String) mapData.get(OmvConstants.MAP_DILIG_PREV_NAME));
			reportBean.setLEA_ALIAS((String) mapData.get(OmvConstants.MAP_LEA_ALIAS));
			reportBean.setDELIVERY_MODE((String) mapData.get(OmvConstants.MAP_DELIVERY_MODE));
			
			reportBean.setIN_FIELD_VALUE((String) mapData.get(OmvConstants.MAP_INPUT_VALUE));	
			reportBean.setREQUEST_NUMBER((String) mapData.get(OmvConstants.MAP_REQ_NUMBER));
			reportBean.setREQUEST_TYPE((String) mapData.get(OmvConstants.MAP_REQ_TYPE));
			
			reportBean.setINIT_DATE((String) mapData.get(OmvConstants.MAP_START_DATE));
			reportBean.setFINAL_DATE((String) mapData.get(OmvConstants.MAP_END_DATE));
			
			reportBean.setCATALOGUE_REQUEST_SHOW((String) mapData.get(OmvConstants.MAP_CATALOG_SHOW));
			reportBean.setCOMMENTS_TO_CSP((String) mapData.get(OmvConstants.MAP_CSP_COMMENTS));
			
		}catch(Exception e){
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return reportBean;
	}
	
	/**
	 * Método para cargar los datos necesarios de HIA de BBDD.
	 * @param sentRequestId
	 * @return
	 * @throws RdhiManagerException
	 */
	private HashMap<String, Object> loadHiaData(int sentRequestId) throws RdhiManagerException{
		 
		HashMap<String, Object> mapData = new HashMap<String, Object>();
		
		try{
			SentRequestsDAO sentRequestsDAO = new SentRequestsDAO();
			sentRequestsDAO.setSENT_REQUEST_PK_ID(sentRequestId);
			sentRequestsDAO.select(null, 0);
			
			//Cargamos los datos del dataHeader
			DataHeadersDAO dataHeadersDAO = new DataHeadersDAO();
			dataHeadersDAO.setDATA_HEADER_ID(sentRequestsDAO.getDATA_HEADER_ID());
			dataHeadersDAO.select(null,0);
			
			//Cargamos los datos del mandamiento
			WarrantsDAO warrantsDAO = new WarrantsDAO();
			warrantsDAO.setWARRANT_PK_ID(dataHeadersDAO.getWARRANT_ID());
			warrantsDAO.select(null, 0);
			
			//Cargamos los datos de la petición del catalogo.
			CatalogueRequestsDAO catalogueReqDAO = new CatalogueRequestsDAO();
			catalogueReqDAO.setCR_ID(sentRequestsDAO.getCR_ID());
			catalogueReqDAO.select(null,0);
			
			DiligenciasPreviasDAO diligPrevDao = new DiligenciasPreviasDAO();
			diligPrevDao.setDILIG_PREV_ID(warrantsDAO.getDILIG_PREV_ID());
			diligPrevDao.select(null, 0);			
			
			//String lea = dataHeadersDAO.getREQUEST_NUMBER().split("_")[0];
			
			/*CustomLeasDAO leaDao = new CustomLeasDAO();
			String queryLeas = leaDao.getSelectFromAlias(lea);
			LeasBean leasBean = (LeasBean) leaDao.getBeanObject(queryLeas, 0);*/
			/*Se cambia la forma de obtener los datos del lea, tal como se explica en el ticket -->	0002838*/
			LeasDAO leaDao = new LeasDAO();
			leaDao.setLEA_ID(warrantsDAO.getLEA_ID());
			leaDao.select(null, 0);
			
			CspsDAO cspDao = new CspsDAO();
			cspDao.setCSP_ID(dataHeadersDAO.getCSP_ID());
			cspDao.select(null,0);
			
			CourtsDAO courtDao = new CourtsDAO();
			courtDao.setCOURT_ID(warrantsDAO.getCOURT_ID());
			courtDao.select(null, 0);
			
			int inputFieldId = sentRequestsDAO.getINPUT_FIELD_ID();			
			
			InputFieldTypesMgr inft = new InputFieldTypesMgr();
			InputFieldTypesBean inFieldType = inft.searchInputFieldType(catalogueReqDAO.getCR_ID());
			
			InputFieldsMgr infmgr = new InputFieldsMgr();
			
			String datoAportado = infmgr.obtainInputDataString(inFieldType.getIN_FIELD_TYPE_ID(), inputFieldId);
			
			//mapData.put(OmvConstants.MAP_LEA_SHOW, leasBean.getLEA_SHOW());
			mapData.put(OmvConstants.MAP_CSP_SHOW, cspDao.getCSP_SHOW());
			mapData.put(OmvConstants.MAP_ASUNTO, OmvConstants.HIA_PDF_ASUNTO);
			mapData.put(OmvConstants.MAP_CREATION_DATE, Utiles.formatGeneralizedTimeRDHItoString(sentRequestsDAO.getCREATION_DATE()));
			mapData.put(OmvConstants.MAP_COURT_SHOW, courtDao.getCOURT_SHOW());
			mapData.put(OmvConstants.MAP_DILIG_PREV_NAME, diligPrevDao.getDILIG_PREV_NAME());
			mapData.put(OmvConstants.MAP_LEA_ALIAS, leaDao.getLEA_ALIAS());
			mapData.put(OmvConstants.MAP_DELIVERY_MODE, "N/A");
			mapData.put(OmvConstants.MAP_INPUT_VALUE, datoAportado);
			mapData.put(OmvConstants.MAP_REQ_NUMBER, dataHeadersDAO.getREQUEST_NUMBER());
			mapData.put(OmvConstants.MAP_REQ_TYPE, "ALTA");
			mapData.put(OmvConstants.MAP_START_DATE, Utiles.formatGeneralizedTimeRDHItoString(sentRequestsDAO.getSTART_DATE()));
			mapData.put(OmvConstants.MAP_END_DATE, Utiles.formatGeneralizedTimeRDHItoString(sentRequestsDAO.getEND_DATE()));
			mapData.put(OmvConstants.MAP_CATALOG_SHOW, catalogueReqDAO.getCATALOGUE_REQUEST_SHOW());
			mapData.put(OmvConstants.MAP_CSP_COMMENTS, sentRequestsDAO.getCOMMENTS());	
			
			mapData.put(OmvConstants.MAP_CSP_ALIAS, cspDao.getCSP_ALIAS());
			mapData.put(OmvConstants.MAP_WARRANT_ID_XML, warrantsDAO.getWARRANT_ID_XML());
			
		}catch(RdhiManagerException e){
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());		
		}catch(Exception e){
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}

		return mapData;
		
	}
	
	/**
	 * Método para mover el pdf de la petición y los archivos relacionados.
	 * 
	 * @param mapData
	 * @param filePath
	 * @param fileName
	 * @param pi
	 * @throws RdhiCopyFileException
	 * @throws RdhiManagerException
	 */
	private void moveRelatedPdf(HashMap<String, Object> mapData, String filePath, String fileName,PathItem pi) throws RdhiCopyFileException, RdhiManagerException{
		WarrantsModuleMgr warrantsModuleMgr = new WarrantsModuleMgr();
		WarrantsBean warrantBean = new WarrantsBean();
		SendRequestFileMgr sentReFileMgr = new SendRequestFileMgr();
		String warrantIdXml = null;
		
		try {
			warrantIdXml =(String) mapData.get(OmvConstants.MAP_WARRANT_ID_XML);
			warrantBean = warrantsModuleMgr.getWarrantDataFromWarrantIdXml(warrantIdXml);
			sentReFileMgr.publishRelatedRequests(warrantIdXml, warrantBean.getWARRANT_PK_ID(), (String)mapData.get(OmvConstants.MAP_REQ_NUMBER));	
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}


