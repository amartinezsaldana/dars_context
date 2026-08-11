package manager.CustomFileGenerationCases;

import hibernateBeans.Hi1InputFieldValuesBean;
import hibernateDaos.CourtsDAO;
import hibernateDaos.CspsDAO;
import hibernateDaos.DiligenciasPreviasDAO;
import hibernateDaos.Hi1FileTypesDAO;
import hibernateDaos.Hi1InterceptionCriteriaDAO;
import hibernateDaos.Hi1InterceptionModeTypesDAO;
import hibernateDaos.Hi1RequestsDAO;
import hibernateDaos.LeasDAO;
import hibernateDaos.WarrantsDAO;

import java.io.IOException;
import java.util.HashMap;

import managers.hi1.Hi1CspsMgr;

import utiles.operations.JasperGeneratorMgr;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.Hi1Constants;
import utilities.constants.OmvConstants;
import utilities.constants.PathConstants;
import utilities.manager.AbstractMgr;
import beans.ReportHI1Bean;
import customDaos.CustomHi1InputFieldValuesDAO;
import exceptions.RdhiCopyFileException;
import exceptions.RdhiManagerException;
import files.FileUtilities;
import files.PathItem;

public class Hi1CustomCasesPdfGenerationMgr extends AbstractMgr {

	/*METODOS PARA GENERACION Y FLUJO DE CASOS ESPECIALES*/
	public String generateCustomCasesPdf(int hi1RequestPkId, int cspId) throws RdhiManagerException, RdhiCopyFileException{

		String response = Hi1Constants.HI1_SPECIAL_REQUEST_RESPONSE_FAIL;

		HashMap<String, Object> mapData = new HashMap<String, Object>();
		HashMap<String,byte[]> fileData = new HashMap<String, byte[]>();

		JasperGeneratorMgr jasperGenMgr = new JasperGeneratorMgr();
		Hi1CspsMgr cspMgr = new Hi1CspsMgr();
		
		FileUtilities fileUtil = new FileUtilities();
		byte[] pdfBytes = null;
		String fileName = "";
		String liid = "";
		
		try{			
				ReportHI1Bean reportHi1Bean = new ReportHI1Bean();
				int pathConst = PathConstants.PT_HI1_ENV_ENVIADOS;
				mapData = loadHi1Data(hi1RequestPkId, cspId);

				/**Mapeo de imagenes del jasper*/
				mapData = getJasperImages(mapData);
				mapData = getRemitente(mapData);

				liid = (String)  mapData.get(OmvConstants.MAP_REQ_NUMBER);
				//Mapeamos los datos recuperados de BBDD en el bean a partir del cual generaremos el jasper			
				reportHi1Bean = mapDataToBean(mapData); 

				PathItem pathItems = new PathItem();
				/*Formamos la ruta en la que dejaremos el fichero.*/
				pathItems.loadHi1PathItembyPkId(hi1RequestPkId);
				//Modificamos el csps de la ruta del pathItems
				pathItems.setCsp(cspMgr.getCspAliasfromCspId(cspId));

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
				Hi1CustomCasesSendFileMgr customFileMgr = new Hi1CustomCasesSendFileMgr();
				fileName = customFileMgr.getFileNameForOmvFile(liid, cspId, OmvConstants.PDF_EXTENSION);
				
				//Guardamos el pdf en la ruta especificada.
				fileData.put(fileName, pdfBytes);
				fileUtil.writeFilesToPathByPathType(pathConst, fileData, pathItems);

				response = fileName;
				
		}catch (RdhiCopyFileException e) {
			errorLog(e.getMessage(), e);
			//En este caso se muestra un mensaje distinto al usuario y se limpia el formulario
			response = Hi1Constants.HI1_SPECIAL_REQUEST_RESPONSE_FAIL;
			throw new RdhiCopyFileException(e.getMessage());
		}
		catch(RdhiManagerException e){
			errorLog(e.getMessage(), e);
			response = Hi1Constants.HI1_SPECIAL_REQUEST_RESPONSE_FAIL;
			throw new RdhiManagerException(e.getMessage());
		}
		catch (IOException e) {
			errorLog(e.getMessage(), e);
			response = Hi1Constants.HI1_SPECIAL_REQUEST_RESPONSE_FAIL;
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) {
			errorLog(e.getMessage(), e);
			response = Hi1Constants.HI1_SPECIAL_REQUEST_RESPONSE_FAIL;
			throw new RdhiManagerException(e.getMessage());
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
	private HashMap<String, Object> loadHi1Data(int hi1RequestId, int cspId) throws RdhiManagerException{
		 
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
			//Cargamos los datos del csp recibido como parametro
			cspDao.setCSP_ID(cspId);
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
			mapData.put(OmvConstants.MAP_REQ_NUMBER, hi1Dao.getLIID());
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
}
