package managers.hi1;

import hibernateBeans.Hi1InputFieldValuesBean;
import hibernateBeans.Hi1RequestsBean;
import hibernateBeans.LeasBean;
import hibernateBeans.custom.CstLi500RequestFilesBean;
import hibernateDaos.CourtsDAO;
import hibernateDaos.CspsDAO;
import hibernateDaos.DiligenciasPreviasDAO;
import hibernateDaos.Hi1FileTypesDAO;
import hibernateDaos.Hi1InterceptionCriteriaDAO;
import hibernateDaos.Hi1InterceptionModeTypesDAO;
import hibernateDaos.Hi1RequestsDAO;
import hibernateDaos.LeasDAO;
import hibernateDaos.WarrantsDAO;
import hibernateDaos.custom.CstLi500RequestFilesDAO;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.io.FilenameUtils;

import utiles.operations.JasperGeneratorMgr;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.OmvConstants;
import utilities.constants.PathConstants;
import utilities.manager.AbstractMgr;
import beans.ReportHI1Bean;
import customDaos.CustomHi1InputFieldValuesDAO;
import customDaos.CustomLeasDAO;
import customDaos.CustomLi500RequestFilesDAO;
import exceptions.RdhiCopyFileException;
import exceptions.RdhiManagerException;
import files.FileUtilities;
import files.PathItem;
import files.zip.ZipUtilities;

public class Hi1PdfGenerationMgr extends AbstractMgr {

	
	/**
	 * Metodo para generar la peticion hi1 en la carpeta de enviados como PDF para las operadoras virtuales.
	 * @param hi1RequestId
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 * @throws RdhiCopyFileException
	 */
	public String generatePdf(int hi1RequestPkId, HttpServletRequest req, String userSessionName) throws RdhiManagerException, RdhiCopyFileException{
		
		String response = Constants.RDHI_REQUEST_RESPONSE_FAIL;
		
		HashMap<String, Object> mapData = new HashMap<String, Object>();
		HashMap<String,byte[]> fileData = new HashMap<String, byte[]>();
		
		JasperGeneratorMgr jasperGenMgr = new JasperGeneratorMgr();
		FileUtilities fileUtil = new FileUtilities();
		byte[] pdfBytes = null;
		String fileName = "";
		String filePath = "";
		//String liid = "";
		try{			
			/*Cogemos el REQUEST_ID*/
			Hi1RequestsDAO hi1ReqDao = new Hi1RequestsDAO();
			hi1ReqDao.setHI1_REQUEST_PK_ID(hi1RequestPkId);
			hi1ReqDao.select(null, 0);
			
			ReportHI1Bean reportHi1Bean = new ReportHI1Bean();
			int pathConst = PathConstants.PT_HI1_ENV_ENVIADOS;
			mapData = loadHi1Data(hi1RequestPkId);
		
			/**Mapeo de imagenes del jasper*/
			mapData = getJasperImages(mapData);
			mapData = getRemitente(mapData);
			
			//liid = (String)  mapData.get(OmvConstants.MAP_REQ_NUMBER);
			//Mapeamos los datos recuperados de BBDD en el bean a partir del cual generaremos el jasper			
			reportHi1Bean = mapDataToBean(mapData); 
			
			PathItem pathItems = new PathItem();
			/*Formamos la ruta en la que dejaremos el fichero.*/
			pathItems.loadHi1PathItembyPkId(hi1RequestPkId);
			
			/*Recuperamos la ruta en la que estan almacenadas las plantillas jasper*/
			infoLog("-- Recuperamos la ruta de las plantillas jasper para las caratulas de HI1");
			mapData = getRutaPlantillaJasper(mapData);
			//Formamos la ruta de la plantilla jasper
			String jasperPath = (String) mapData.get(OmvConstants.PATH_PLANTILLAS);
			String fileReportPath = jasperPath + OmvConstants.PLANTILLA_HI1;
			reportHi1Bean.setPATH_JASPER(jasperPath);
			//Generamos el contenido del pdf
			infoLog("-- Generamos la caratula de HI1");
			pdfBytes = jasperGenMgr.generatePdfOmv(reportHi1Bean, fileReportPath);
			fileName = hi1ReqDao.getFINAL_LIID()+OmvConstants.PDF_EXTENSION;
			filePath = fileUtil.getPathByPathType(pathConst, pathItems);//>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>> cambio 
			//Guardamos el pdf en la ruta especificada.
			fileData.put(fileName, pdfBytes);
			fileUtil.writeFilesToPathByPathType(pathConst, fileData, pathItems);
			
			response = fileName;	
			//TODO implementar cuando tengamos información acerca de a dónde hemos de enviar las peticiones HI1
			
			/* Obtenemos el objeto LEA */
			LeasDAO leasDao = new LeasDAO();
			leasDao.setLEA_ID(hi1ReqDao.getLEA_ID());
			leasDao.select(null, 0);
			
			// TODO revisar tras merge
			/*Movemos el/los ficheros dependiendo de el tipo y las peticiones confirmadas*/
			moveRelatedRequestPdfs(mapData, filePath, fileName, pathItems, hi1ReqDao.getREQUEST_ID(), leasDao.getLEA_ALIAS());	
			
		}catch (RdhiCopyFileException e) {
			errorLog(e.getMessage(), e);
			//En este caso se muestra un mensaje distinto al usuario y se limpia el formulario
			response = Constants.RDHI_COPY_REQUEST_RESPONSE_FAIL;
			throw new RdhiCopyFileException(e.getMessage());
		}
		catch(RdhiManagerException e){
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
		}
		
		return response;		
		
	}
	
	/**
	 * Metodo para generar la peticion hi1 en la carpeta de enviados como PDF para las operadoras virtuales.
	 * @param hi1RequestId
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 * @throws RdhiCopyFileException
	 */
	public String generatePdfAPI(int hi1RequestPkId, HttpServletRequest req, String userSessionName) throws RdhiManagerException, RdhiCopyFileException{
		
		String response = Constants.RDHI_REQUEST_RESPONSE_FAIL;
		
		HashMap<String, Object> mapData = new HashMap<String, Object>();
		HashMap<String,byte[]> fileData = new HashMap<String, byte[]>();
		
		JasperGeneratorMgr jasperGenMgr = new JasperGeneratorMgr();
		FileUtilities fileUtil = new FileUtilities();
		byte[] pdfBytes = null;
		String fileName = "";
		String filePath = "";
		//String liid = "";
		try{			
			
			ReportHI1Bean reportHi1Bean = new ReportHI1Bean();
			int pathConst = PathConstants.PT_HI1_ENV_PTE_ENVIO;
			mapData = loadHi1Data(hi1RequestPkId);
		
			/**Mapeo de imagenes del jasper*/
			mapData = getJasperImages(mapData);
			mapData = getRemitente(mapData);
			
			//liid = (String)  mapData.get(OmvConstants.MAP_REQ_NUMBER);
			//Mapeamos los datos recuperados de BBDD en el bean a partir del cual generaremos el jasper			
			reportHi1Bean = mapDataToBean(mapData); 
			
			PathItem pathItems = new PathItem();
			/*Formamos la ruta en la que dejaremos el fichero.*/
			pathItems.loadHi1PathItembyPkId(hi1RequestPkId);
			
			/*Recuperamos la ruta en la que estan almacenadas las plantillas jasper*/
			infoLog("-- Recuperamos la ruta de las plantillas jasper para las caratulas de HI1");
			mapData = getRutaPlantillaJasper(mapData);
			//Formamos la ruta de la plantilla jasper
			String jasperPath = (String) mapData.get(OmvConstants.PATH_PLANTILLAS);
			String fileReportPath = jasperPath + OmvConstants.PLANTILLA_HI1;
			reportHi1Bean.setPATH_JASPER(jasperPath);
			//Generamos el contenido del pdf
			infoLog("-- Generamos la caratula de HI1");
			pdfBytes = jasperGenMgr.generatePdfOmv(reportHi1Bean, fileReportPath);
			
			//String [] splittedLiid = liid.split("_");
			
			/*Cogemos el REQUEST_ID*/
			Hi1RequestsDAO hi1ReqDao = new Hi1RequestsDAO();
			hi1ReqDao.setHI1_REQUEST_PK_ID(hi1RequestPkId);
			hi1ReqDao.select(null, 0);
			
			CspsDAO cspDao = new CspsDAO();
			cspDao.setCSP_ID(hi1ReqDao.getCSP_ID());
			cspDao.select(null, 0);
			
			//splittedLiid[1] = cspDao.getCSP_ALIAS();
			//String liidToFileName = splittedLiid[0] + "_" + splittedLiid[1] + "_" + splittedLiid[2] + "_" + splittedLiid[3];
			
			
			fileName = hi1ReqDao.getFINAL_LIID()+OmvConstants.PDF_EXTENSION;
			filePath = fileUtil.getPathByPathType(pathConst, pathItems);
			
			
			
			filePath = hi1ReqDao.getFILE_PATH();
			
			
			//Guardamos el pdf en la ruta especificada.
			fileData.put(fileName, pdfBytes);
			fileUtil.writeFilesToPathByPathType(pathConst, fileData, pathItems);
			
			response = fileName;	
			//TODO implementar cuando tengamos información acerca de a dónde hemos de enviar las peticiones HI1
			
			/* Obtenemos el objeto LEA */
			LeasDAO leasDao = new LeasDAO();
			leasDao.setLEA_ID(hi1ReqDao.getLEA_ID());
			leasDao.select(null, 0);
			
			/*Movemos el/los ficheros dependiendo de el tipo y las peticiones confirmadas*/
			moveRelatedRequestPdfs(mapData, filePath, fileName, pathItems, hi1ReqDao.getREQUEST_ID(), leasDao.getLEA_ALIAS());	
			
		}catch (RdhiCopyFileException e) {
			errorLog(e.getMessage(), e);
			//En este caso se muestra un mensaje distinto al usuario y se limpia el formulario
			response = Constants.RDHI_COPY_REQUEST_RESPONSE_FAIL;
			throw new RdhiCopyFileException(e.getMessage());
		}
		catch(RdhiManagerException e){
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
		}
		
		return response;		
		
	}
	
	/**
	 * Método que mueve los ficheros de OMV a su ruta
	 * @throws Exception
	 */
	public void moveRelatedRequestPdfs(HashMap<String, Object> mapData, String filePath, String fileName, PathItem pi, String requestId, String leaAlias) throws Exception{
		
		FileUtilities fuDefecto = new FileUtilities();
		CustomLeasDAO leasDAO = new CustomLeasDAO();
		HashMap<String, byte[]> hMapFiles = new HashMap<String, byte[]>();
		int cPathType_default;
		
		Hi1CspsMgr cspMgr = new Hi1CspsMgr();
		
		try{
			
			String liid = (String)  mapData.get(OmvConstants.MAP_REQ_NUMBER);
				
			File file = new File(filePath.concat(fileName));

			//lea = fileName.split("_")[0];
			//TODO-los leas deberian ser iguales
			/*Obtenemos los pathType del lea correspondiente*/
			String queryLeas = "";
			if(Utiles.readConfig("organization","DwmsConfig").equalsIgnoreCase(Constants.ORG_GC)){
				//Como en GC los LEAS tienen el mismo LEA_ALIAS es necesario cargarlos con otra query.
				queryLeas = leasDAO.getLeaIdFromLeaAliasGC(leaAlias, 4);
			}else{
				queryLeas = leasDAO.getSelectFromAlias(leaAlias);
			}			
			LeasBean leasBean = (LeasBean) leasDAO.getBeanObject(queryLeas, 0);
			if (leasBean != null){
				cPathType_default = leasBean.getLEA_HI1_OMV_ID_PATH_INT();
			}
			else{
				errorLog("-- Error al obtener el lea "+ leaAlias,new RdhiCopyFileException("Error al obtener el lea"));
				throw new RdhiManagerException("-- Error al obtener el lea");
			}

			/*cargamos los datos de defecto. Solo vamos a tener una ruta posible. La de por defecto de los OMVs en HI1*/
			String cspAlias = cspMgr.getAliasCspCargado(pi.getCsp());
			
			
			pi.setCsp(cspAlias);
			if(cPathType_default != 0){
				fuDefecto.loadPathByInfoPathId(cPathType_default, pi);
			}
			
//			/*Si hemos generado un documento PDF para las OMV adjuntaremos un zip con el pdf + mandamiento + adjuntos.*/
			infoLog("-- Generamos el zip a enviar a las OMV");
			hMapFiles = generateOmvZipFile(liid, file, requestId);
			fuDefecto.writeFilesAfterLoad(hMapFiles);			

			/****************************************************/

			infoLog("-- Enviado "+file.getName()+" al Sistema de Ficheros");
			/* TODO - escritura en la integracion */
		
		}
		catch (Exception e) {
			errorLog(e.getMessage(), e);
			throw e;
		}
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
			mapData.put(OmvConstants.IMAGE_TOP_RIGHT, jasperPath+OmvConstants.IMG_HEAD+ "_"+OmvConstants.IMG_ILC +"_"+ lea_concat +OmvConstants.PNG_EXTENSION);
			mapData.put(OmvConstants.IMAGE_FIRMA, jasperPath+OmvConstants.IMG_SIGN+"_"+ OmvConstants.IMG_ILC +"_"+ lea_concat +OmvConstants.PNG_EXTENSION);
			mapData.put(OmvConstants.IMAGE_BOTTOM, jasperPath+OmvConstants.IMG_FOOT+"_"+ OmvConstants.IMG_ILC +"_"+ lea_concat +OmvConstants.PNG_EXTENSION);
			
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
			
			if( Utiles.readConfig("organization", "DwmsConfig").equals(Constants.ORG_GC)){
				remitente = Utiles.readConfig("remitente_GC_HI1", "DwmsConfig");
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
	 * Método para cargar los datos necesarios de HI1 de BBDD.
	 * @param hi1RequestId
	 * @return
	 * @throws RdhiManagerException
	 */
	private HashMap<String, Object> loadHi1Data(int hi1RequestId) throws RdhiManagerException{
		 
		HashMap<String, Object> mapData = new HashMap<String, Object>();
		
		try{
			
			Hi1RequestsDAO hi1Dao = new Hi1RequestsDAO();
			hi1Dao.setHI1_REQUEST_PK_ID(hi1RequestId);
			hi1Dao.select(null, 0);			
			
			//Cargamos los datos del mandamiento
			WarrantsDAO warrantsDAO = new WarrantsDAO();
			warrantsDAO.setWARRANT_PK_ID(hi1Dao.getWARRANT_ID());
			warrantsDAO.select(null, 0);
			
			DiligenciasPreviasDAO diligPrevDao = new DiligenciasPreviasDAO();
			diligPrevDao.setDILIG_PREV_ID(warrantsDAO.getDILIG_PREV_ID());
			diligPrevDao.select(null, 0);			
			
			LeasDAO leasDao = new LeasDAO();
			leasDao.setLEA_ID(hi1Dao.getLEA_ID());
			leasDao.select(null, 0);
			
			String lea = leasDao.getLEA_ALIAS();
			
			CspsDAO cspDao = new CspsDAO();
			cspDao.setCSP_ID(hi1Dao.getCSP_ID());
			cspDao.select(null,0);
			
			CourtsDAO courtDao = new CourtsDAO();
			courtDao.setCOURT_ID(warrantsDAO.getCOURT_ID());
			courtDao.select(null, 0);
			
			CustomHi1InputFieldValuesDAO customHi1InFieldValDao = new CustomHi1InputFieldValuesDAO();
			String query = customHi1InFieldValDao.getInputFieldValue(hi1Dao.getINPUT_FIELD_ID());
			Hi1InputFieldValuesBean bean = (Hi1InputFieldValuesBean) customHi1InFieldValDao.getBeanObject(query, 0);
			
			String datoAportado = bean.getINPUT_FIELD_VALUE();
			
			Hi1FileTypesDAO hi1TypeDao = new Hi1FileTypesDAO();
			hi1TypeDao.setHI1_FILE_TYPE_ID(hi1Dao.getHI1_FILE_TYPE_ID());
			hi1TypeDao.select(null,0);
			
			Hi1InterceptionModeTypesDAO interModeTypeDao = new Hi1InterceptionModeTypesDAO();
			interModeTypeDao.setINTERCEPTION_MODE_ID(hi1Dao.getINTERCEPTION_MODE_ID());
			interModeTypeDao.select(null, 0);
			
			Hi1InterceptionCriteriaDAO hi1IntCritDao = new Hi1InterceptionCriteriaDAO();
			hi1IntCritDao.setINTERCEPTION_CRITERIA_ID(bean.getINTERCEPTION_CRITERIA_ID());
			hi1IntCritDao.select(null, 0);
			
			//mapData.put(OmvConstants.MAP_LEA_SHOW, leasBean.getLEA_SHOW());
			mapData.put(OmvConstants.MAP_CSP_SHOW, cspDao.getCSP_SHOW());
			mapData.put(OmvConstants.MAP_ASUNTO, OmvConstants.HI1_PDF_ASUNTO);
			mapData.put(OmvConstants.MAP_CREATION_DATE, Utiles.formatGeneralizedTimeRDHItoString(hi1Dao.getCREATION_DATE()));
			mapData.put(OmvConstants.MAP_REQ_TEXT, hi1TypeDao.getHI1_FILE_TYPE_DESC().toLowerCase());
			mapData.put(OmvConstants.MAP_COURT_SHOW, courtDao.getCOURT_SHOW());
			mapData.put(OmvConstants.MAP_DILIG_PREV_NAME, diligPrevDao.getDILIG_PREV_NAME());
			mapData.put(OmvConstants.MAP_LEA_ALIAS, lea);
			mapData.put(OmvConstants.MAP_DELIVERY_MODE, interModeTypeDao.getINTERCEPTION_MODE_DESC());
			
			mapData.put(OmvConstants.MAP_INPUT_VALUE, datoAportado);
			mapData.put(OmvConstants.MAP_REQ_NUMBER, hi1Dao.getFINAL_LIID());
			mapData.put(OmvConstants.MAP_REQ_TYPE, hi1TypeDao.getHI1_FILE_TYPE_DESC().toUpperCase());
			mapData.put(OmvConstants.MAP_START_DATE, Utiles.formatGeneralizedTimeRDHItoString(hi1Dao.getSTART_DATE()));
			mapData.put(OmvConstants.MAP_END_DATE, Utiles.formatGeneralizedTimeRDHItoString(hi1Dao.getEND_DATE()));
			mapData.put(OmvConstants.MAP_CATALOG_SHOW, hi1IntCritDao.getINPUT_FIELD_TYPE_VALUE());
			mapData.put(OmvConstants.MAP_CSP_COMMENTS, hi1Dao.getCSP_MESSAGE());	
			
			mapData.put(OmvConstants.MAP_CSP_ALIAS, cspDao.getCSP_ALIAS());
			mapData.put(OmvConstants.MAP_WARRANT_ID_XML, warrantsDAO.getWARRANT_ID_XML());
			
			mapData.put("HI1_TYPE_ID", hi1TypeDao.getHI1_FILE_TYPE_ID());
			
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
	 * Método que mapea los datos en el reportBean a partir del cual se genera el PDF.
	 * @param mapData
	 * @return
	 * @throws RdhiManagerException
	 */
	private ReportHI1Bean  mapDataToBean(HashMap<String, Object> mapData) throws RdhiManagerException{
		ReportHI1Bean reportHi1Bean = new ReportHI1Bean();
		try{
			reportHi1Bean.setIMAGE_HEADER_LEFT_URL((String) mapData.get(OmvConstants.IMAGE_TOP_LEFT));
			reportHi1Bean.setIMAGE_HEADER_RIGHT_URL((String) mapData.get(OmvConstants.IMAGE_TOP_RIGHT));
			reportHi1Bean.setIMAGE_FIRMA_URL((String) mapData.get(OmvConstants.IMAGE_FIRMA));
			reportHi1Bean.setIMAGE_FOOTER_RIGHT_URL((String) mapData.get(OmvConstants.IMAGE_BOTTOM));
			
			reportHi1Bean.setLEA_SHOW((String) mapData.get(OmvConstants.MAP_LEA_SHOW));
			reportHi1Bean.setCSP_SHOW((String) mapData.get(OmvConstants.MAP_CSP_SHOW));
			reportHi1Bean.setASUNTO((String) mapData.get(OmvConstants.MAP_ASUNTO));
			
			reportHi1Bean.setCREATION_DATE((String) mapData.get(OmvConstants.MAP_CREATION_DATE));
			reportHi1Bean.setREQUEST_TEXT((String) mapData.get(OmvConstants.MAP_REQ_TEXT));
			
			reportHi1Bean.setCOURT_SHOW((String) mapData.get(OmvConstants.MAP_COURT_SHOW));
			reportHi1Bean.setDILIG_PREV_NAME((String) mapData.get(OmvConstants.MAP_DILIG_PREV_NAME));
			reportHi1Bean.setLEA_ALIAS((String) mapData.get(OmvConstants.MAP_LEA_ALIAS));
			reportHi1Bean.setDELIVERY_MODE((String) mapData.get(OmvConstants.MAP_DELIVERY_MODE));
			
			reportHi1Bean.setIN_FIELD_VALUE((String) mapData.get(OmvConstants.MAP_INPUT_VALUE));	
			reportHi1Bean.setREQUEST_NUMBER((String) mapData.get(OmvConstants.MAP_REQ_NUMBER));
			reportHi1Bean.setREQUEST_TYPE((String) mapData.get(OmvConstants.MAP_REQ_TYPE));
			
			reportHi1Bean.setINIT_DATE((String) mapData.get(OmvConstants.MAP_START_DATE));
			reportHi1Bean.setFINAL_DATE((String) mapData.get(OmvConstants.MAP_END_DATE));
			
			reportHi1Bean.setCATALOGUE_REQUEST_SHOW((String) mapData.get(OmvConstants.MAP_CATALOG_SHOW));
			reportHi1Bean.setCOMMENTS_TO_CSP((String) mapData.get(OmvConstants.MAP_CSP_COMMENTS));
			
		}catch(Exception e){
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return reportHi1Bean;
	}
	
	/**
	 * Método que genera un fichero zip y lo devuelve dentro de un hashmap para escribirlo posteriormente 
	 * en la carpeta que corresponda
	 * @param reqNumber
	 * @param reqFile
	 * @return
	 * @throws RdhiManagerException
	 */
	private HashMap<String, byte[]> generateOmvZipFile(String liid, File reqFile, String requestId) throws RdhiManagerException{
		
		HashMap<String, byte[]> hMapFiles = new HashMap<String, byte[]>();
		try {
			/*Recuperamos los adjuntos de la petición*/
			ArrayList<File> files = getAttachFilesFromLiid(requestId);			
			/*Añadimos el fichero pdf de la petición OMV a la lista*/
			files.add(reqFile);
			
			byte[] zipBytes = ZipUtilities.generateZipFromFiles(files);
			String zipName =liid+OmvConstants.ZIP_EXTENSION;
			hMapFiles.put(zipName, zipBytes);
			
		}catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException("-- Se ha producido un error al generar el fichero zip para la OMV");
		}
		
		return hMapFiles;
	}
	
	/**
	 * Metodo para recuperar el mandamiento y los adjuntos de una petición para adjuntarlas a un zip
	 * @param requestNumber
	 * @return
	 * @throws RdhiManagerException
	 */
	private ArrayList<File> getAttachFilesFromLiid(String requestId) throws RdhiManagerException{

		ArrayList<File> files = new ArrayList<File>();
		
		try{
			Hi1WarrantAttachmentsMgr wAttMgr = new Hi1WarrantAttachmentsMgr();
			
			/*Añadimos el warrant*/
			File warrantFile = wAttMgr.getWarrantAttachmentPathByLiid(requestId);
			if(warrantFile != null){
				files.add(warrantFile);
			}
			
		}catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return files;
		
	}
	
	
	
	public String generatePdfApiRequestFile(int hi1ReqPkId, long cspInfoValue, int infoPathId, long fc002Id, long fc001Id) throws Exception{
		
		JasperGeneratorMgr jasperGenMgr = new JasperGeneratorMgr();
		Hi1RequestsMgr hi1ReqMgr = new Hi1RequestsMgr();
		
		Hi1RequestsDAO hi1ReqDao = new Hi1RequestsDAO();
		ReportHI1Bean reportHi1Bean = new ReportHI1Bean();
		
		HashMap<String, Object> mapData = new HashMap<String, Object>();
		HashMap<String,byte[]> fileData = new HashMap<String, byte[]>();
		FileUtilities fUtilities = new FileUtilities();
		PathItem pi = new PathItem();
		
		byte[] pdfBytes = null;
		String fileName = "";
		String filePath = "";

		try{				
			mapData = loadHi1Data(hi1ReqPkId);
		
			/* Mapeo de imagenes del jasper */
			mapData = getJasperImages(mapData);
			mapData = getRemitente(mapData);
						
			/* Mapeamos los datos recuperados de BBDD en el bean a partir del cual generaremos el jasper */			
			reportHi1Bean = mapDataToBean(mapData); 
			
			/*Formamos la ruta en la que dejaremos el fichero.*/
			pi.loadHi1PathItembyPkId(hi1ReqPkId);
			filePath = fUtilities.getPathByPathType(infoPathId, pi);
			
			/* Recuperamos la ruta en la que estan almacenadas las plantillas jasper */
			infoLog("-- Recuperamos la ruta de las plantillas jasper para las caratulas de HI1");
			
			/* Formamos la ruta de la plantilla jasper */
			mapData = getRutaPlantillaJasper(mapData);		
			String jasperPath = (String) mapData.get(OmvConstants.PATH_PLANTILLAS);
			String fileReportPath = jasperPath + OmvConstants.PLANTILLA_HI1;
			reportHi1Bean.setPATH_JASPER(jasperPath);
			
			/* Generamos el contenido del pdf */
			infoLog("-- Generamos la caratula de HI1");
			pdfBytes = jasperGenMgr.generatePdfOmv(reportHi1Bean, fileReportPath);			
			
			/* Cogemos el FINAL_LIID para formar el nombre del fichero */
			hi1ReqDao.setHI1_REQUEST_PK_ID(hi1ReqPkId);
			hi1ReqDao.select(null, 0);					
			fileName = hi1ReqDao.getFINAL_LIID()+OmvConstants.PDF_EXTENSION;		
			
			/* Guardamos el pdf en la ruta especificada */
			fileData.put(fileName, pdfBytes);
			fUtilities.loadPathByInfoPathId(infoPathId, pi);
			fUtilities.writeFilesAfterLoad(fileData);
			
			/* Actualizamos los datos en la BBDD */
			hi1ReqMgr.insertLi500RequestFiles(hi1ReqPkId, fc002Id, fileName, filePath, fc001Id, Constants.CO001_PENDING_SIGNATURE);
			
			return fileName;	
		}
		catch (Exception e) {
			throw e;
		}
	}
	
	
	/**
	 * Metodo genera un fichero zip a partir de un fichero
	 * 
	 * @param reqFile
	 * @return
	 * @throws RdhiManagerException
	 */
	public HashMap<String, byte[]> generateApiOmvZipFile(File reqFile) throws Exception{
		Hi1RequestsMgr hi1ReqMgr = new Hi1RequestsMgr();
		CstLi500RequestFilesDAO cstLi500RequestFilesDao = new CstLi500RequestFilesDAO();
		CstLi500RequestFilesBean cstLi500RequestFilesBean = new CstLi500RequestFilesBean();
		CustomLi500RequestFilesDAO customLi500RequestFilesDao = new CustomLi500RequestFilesDAO();
		Hi1RequestsBean hi1ReqBean = new Hi1RequestsBean();
		FilenameUtils fu = new FilenameUtils();
		HashMap<String, byte[]> hMapFiles = new HashMap<String, byte[]>();
		
		try {
			/* Obtenemos los datos del fichero para sacar la peticion de HI1 a la que pertenece */
			cstLi500RequestFilesDao.setHashMapValue("P_LI500_FILE_NAME", fu.getName(reqFile.getName()));
			cstLi500RequestFilesBean = (CstLi500RequestFilesBean)cstLi500RequestFilesDao.selectObjectWithHash(customLi500RequestFilesDao.getSelectHi1RequestFilesByFileName(), cstLi500RequestFilesBean);
			hi1ReqBean = hi1ReqMgr.getHi1RequestByPkId((int)cstLi500RequestFilesBean.getLI500_HI1_REQUEST_PK_ID());
			
			/* Recuperamos los adjuntos de la petición */
			ArrayList<File> files = getAttachFilesFromLiid(hi1ReqBean.getREQUEST_ID());			
			/*Añadimos el fichero pdf de la petición OMV a la lista*/
			files.add(reqFile);
			
			/* Sacamos el timestamp de la fecha para el nombre */
			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
			String date = sdf.format(new Date());
			
			byte[] zipBytes = ZipUtilities.generateZipFromFiles(files);
			String zipName =hi1ReqBean.getFINAL_LIID()+"_"+date+OmvConstants.ZIP_EXTENSION;
			hMapFiles.put(zipName, zipBytes);
			
		}catch(Exception e){
			throw e;
		}
		
		return hMapFiles;
	}
}
