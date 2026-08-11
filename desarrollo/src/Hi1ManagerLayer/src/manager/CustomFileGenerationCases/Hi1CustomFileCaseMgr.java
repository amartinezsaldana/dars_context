package manager.CustomFileGenerationCases;

import hibernateBeans.CspImplementsCspCasesBean;
import hibernateBeans.Hi1RequestsBean;
import hibernateDaos.Hi1RequestsDAO;
import hibernateDaos.WarrantsDAO;

import java.util.ArrayList;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import customDaos.CustomHi1RequestAbstractDAO;
import customDaos.CustomHi1RequestsDAO;

import managers.UserSessionMgr;
import managers.hi1.Hi1CspsMgr;
import managers.hi1.Hi1OmvsMgr;
import managers.hi1.Hi1PdfGenerationMgr;
import managers.hi1.Hi1RequestsMgr;
import managers.hi1.Hi1WarrantModuleMgr;
import managers.hi1.Hi1XmlRequestMgr;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.Hi1Constants;
import utilities.constants.PathConstants;
import utilities.manager.AbstractMgr;
import exceptions.RdhiCopyFileException;
import exceptions.RdhiManagerException;

/**
 * Manager creado para gestionar la generaciï¿½n y el envio de ficheros tanto XML como PDF para casos especiales definidos por
 * el centro en el que este instalado el sistema y configurado desde BBDD.
 * @author DARS
 *
 */
public class Hi1CustomFileCaseMgr extends AbstractMgr {
	
	/**
	 * Mï¿½todo para generar los ficheros de Intervenciï¿½n de datos en funciï¿½n de la configuraciï¿½n del sistema.
	 * Teniendo en cuenta la existencia de casos especiales.
	 * @return
	 */
	public String generateILCFiles(int hi1RequestPkId, HttpServletRequest req) throws RdhiManagerException, RdhiCopyFileException{
		
		String response =  Constants.RDHI_REQUEST_RESPONSE_FAIL;
		try{			
			
			String sessionUser = UserSessionMgr.getUserName(req);
			
			/*Para el API de HI1, generamos SIEMPRE el XML. Ya que el envï¿½o se hace a Verint*/
			response = generateXmlFile(hi1RequestPkId, sessionUser);
			
			return response;
			
		}catch (RdhiManagerException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Mï¿½todo para generar los ficheros de Intervenciï¿½n de datos en funciï¿½n de la configuraciï¿½n del sistema.
	 * Teniendo en cuenta la existencia de casos especiales. (SOLO API)
	 * @return
	 */
	public String generateILCFilesAPI(int hi1RequestPkId, HttpServletRequest req) throws RdhiManagerException, RdhiCopyFileException{
		
		String response =  Constants.RDHI_REQUEST_RESPONSE_FAIL;
		try{			
			
			String sessionUser = UserSessionMgr.getUserName(req);
			
			/*Para el API de HI1, generamos SIEMPRE el XML. Ya que el envï¿½o se hace a Verint*/
			response = generateXmlFileAPI(hi1RequestPkId);
			
			
			return response;
			
		}catch (RdhiManagerException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * 
	 * @param hi1RequestPkId
	 * @return
	 * @throws RdhiManagerException
	 * @throws RdhiCopyFileException
	 */
	private String generateXmlFile(int hi1RequestPkId, String userName) throws RdhiManagerException, RdhiCopyFileException{
		
		String response =  Constants.RDHI_REQUEST_RESPONSE_FAIL;
		Hi1CustomCasesSendFileMgr hi1CustomSendFileMgr = new Hi1CustomCasesSendFileMgr();
		Hi1WarrantModuleMgr warrantMgr = new Hi1WarrantModuleMgr();
		//Lista con el nombre de los ficheros generados para su posterior procesamiento.
		ArrayList<String> generatedFileList = new ArrayList<>();
		ArrayList<String> alOmvFileList = new ArrayList<>();
		
		Hi1OmvsMgr omvMgr = new Hi1OmvsMgr();
		String fileName= "";
		String parentFileName = "";
		String pdfFileName = "";		
		String reqHi1Id= "";
		
		try
		{
			Vector<CspImplementsCspCasesBean> beans = new Vector<CspImplementsCspCasesBean>();
			Hi1XmlRequestMgr hi1XmlRequestMgr = new Hi1XmlRequestMgr();
			Hi1PdfGenerationMgr hi1PdfMgr = new Hi1PdfGenerationMgr();
			Hi1RequestsMgr hi1RequestMgr = new Hi1RequestsMgr();
			Hi1CspsMgr cspMgr = new Hi1CspsMgr();
			
			//Recuperamos los datos de la peticiï¿½n
			Hi1RequestsDAO hi1Dao = new Hi1RequestsDAO();
			hi1Dao.setHI1_REQUEST_PK_ID(hi1RequestPkId);
			hi1Dao.select(null, 0);
			WarrantsDAO warrantDao = warrantMgr.getWarrantData(hi1Dao.getWARRANT_ID());
			reqHi1Id = hi1Dao.getREQUEST_ID();
			//Comprobamos si existen casos especiales para el CSP a procesar.
			beans = cspMgr.getCspsSpecialCases(warrantDao.getCSP_ID(), hi1Dao.getCR_ID());
			
			String config = Utiles.readConfig(Constants.API_CONFIGURATION_HI1, "DWMSConfig");
			if(beans.size()>0 && !Boolean.valueOf(config)){
//			if(beans.size()>0){
				//Actualizamos el valor de la response para detectar si debemos hacer un rollback o no.
				response = Hi1Constants.HI1_SPECIAL_REQUEST_RESPONSE_FAIL;
				
				/*Creamos el primer XML, que contendrï¿½ los datos de la peticiï¿½n padre*/
				Hi1CustomCasesXmlGenerationMgr hi1CustomXmlMgr = new Hi1CustomCasesXmlGenerationMgr();
				parentFileName = hi1CustomXmlMgr.generateNewRequest(hi1RequestPkId, warrantDao.getCSP_ID());
				
				//Aï¿½adimos el nombre del fichero XML padre a la lista
				generatedFileList.add(parentFileName);
				//Actualizamos la ruta en BBDD unicamente para el fichero padre
				//Usaremos la ruta de PTE de envio
				hi1CustomSendFileMgr.savePathGeneratedFile(parentFileName,hi1Dao.getREQUEST_ID(), PathConstants.PT_HI1_ENV_PTE_ENVIO);
				
				/*Por cada caso especial, generamos el XML, pero usando los datos del csp configurado en el caso especial*/
				for(CspImplementsCspCasesBean cspImpCaseBean : beans){
					
					fileName = hi1CustomXmlMgr.generateNewRequest(hi1RequestPkId, cspImpCaseBean.getCSP_RELATED_ID());
					//Aï¿½adimos el nombre del fichero XML relacionado a la lista
					generatedFileList.add(fileName);
					
					/*En caso de que tengamos una OMV, adicionalmente tenemos que generar la caratula y junto con el archivo del Mandamiento
					 * dejarlo en sistema de ficheros. */
					if (omvMgr.checkCspIsOmvHi1(cspImpCaseBean.getCSP_RELATED_ID()) ){
						pdfFileName = generatePdfFile(hi1RequestPkId, cspImpCaseBean.getCSP_RELATED_ID());
						alOmvFileList.add(pdfFileName);
					}
				}
				
				//Si la operadora es una OMV, generamos el PDF adicionalmente:
				/*En caso de que tengamos una OMV, adicionalmente tenemos que generar la caratula y junto con el archivo del Mandamiento
				 * dejarlo en sistema de ficheros. */
				if (omvMgr.checkCspIsOmvHi1(warrantDao.getCSP_ID())){
					pdfFileName = generatePdfFile(hi1RequestPkId, warrantDao.getCSP_ID());
					alOmvFileList.add(pdfFileName);
				}
				
				
				//Actualizamos el estado de la peticiï¿½n a confirmada tras la generaciï¿½n del XML
				hi1RequestMgr.updateHi1StateHistoricalFile(hi1RequestPkId, userName);
				
				//Actualizamos el valor para a partir de este punto, en caso de error no se produzca el rollback del estado y el borrado de ficheros.
				response = Hi1Constants.HI1_REQUEST_RESPONSE_OK;
				
				/**Enviamos los XML al sistema que corresponde.**/
				
				hi1CustomSendFileMgr.moveRelatedRequestXml(generatedFileList, hi1Dao.getHI1_REQUEST_PK_ID(), warrantDao.toBean());
				
				/**Enviamos los ficheros PDF a la operadora que corresponde*/
				hi1CustomSendFileMgr.moveGeneratedOmvFilestoCsps(alOmvFileList, hi1Dao);
				
				//Actualizamos la ruta del fichero en BBDD
				hi1CustomSendFileMgr.savePathGeneratedFile(parentFileName,hi1Dao.getREQUEST_ID(), PathConstants.PT_HI1_ENV_ENVIADOS);
				
			}else{
				//En el caso de que no existan casos especiales generamos la request del modo estandar
				
				fileName = hi1XmlRequestMgr.generateNewRequest(hi1RequestPkId);
				
				if (omvMgr.checkCspIsOmvHi1(warrantDao.getCSP_ID())){
					//Generamos el pdf ademï¿½s del XML si la operadora es virtual
					hi1PdfMgr.generatePdf(hi1RequestPkId, null, null);
				}
				
				//Actualizamos la ruta en BBDD de la peticion
				hi1CustomSendFileMgr.savePathGeneratedFile(fileName,hi1Dao.getREQUEST_ID(), PathConstants.PT_HI1_ENV_ENVIADOS);
				response = fileName;
			}
			
		}
		catch (RdhiManagerException e) 
		{
			//response = Hi1Constants.HI1_SPECIAL_REQUEST_RESPONSE_FAIL;
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}catch (RdhiCopyFileException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{			
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		finally{
			if (Hi1Constants.HI1_SPECIAL_REQUEST_RESPONSE_FAIL.equals(response))
			{
				//RollBack en caso de que no se hayan podido generar todas las peticiones para el caso especial.
				hi1CustomSendFileMgr.onFailRollBack(generatedFileList, alOmvFileList, reqHi1Id, hi1RequestPkId, PathConstants.PT_HI1_ENV_PTE_ENVIO);
			}
		}		
		
		return response;
		
	}
	
	/**
	 * Metodo que genera los XML para API con envï¿½o multiple
	 * 
	 * @param hi1RequestPkId
	 * @return
	 * @throws RdhiManagerException
	 * @throws RdhiCopyFileException
	 */
	private String generateXmlFileAPI(int hi1RequestPkId) throws RdhiManagerException, RdhiCopyFileException{
		
		String response =  Constants.RDHI_REQUEST_RESPONSE_FAIL;
		Hi1WarrantModuleMgr warrantMgr = new Hi1WarrantModuleMgr();
		//Lista con el nombre de los ficheros generados para su posterior procesamiento.
		
		Hi1OmvsMgr omvMgr = new Hi1OmvsMgr();
		
		try
		{
			Hi1XmlRequestMgr hi1XmlRequestMgr = new Hi1XmlRequestMgr();
			Hi1PdfGenerationMgr hi1PdfMgr = new Hi1PdfGenerationMgr();
			
			//Recuperamos los datos de la peticiï¿½n
			Hi1RequestsDAO hi1Dao = new Hi1RequestsDAO();
			hi1Dao.setHI1_REQUEST_PK_ID(hi1RequestPkId);
			hi1Dao.select(null, 0);
			WarrantsDAO warrantDao = warrantMgr.getWarrantData(hi1Dao.getWARRANT_ID());
			
			// GENERACIÓN DE FICHEROS
			response = hi1XmlRequestMgr.generateNewRequestAPI(hi1Dao, warrantDao);
			
			//comprobamos si es operadora virtual
			if (omvMgr.checkCspIsOmvHi1(warrantDao.getCSP_ID())){
				//Generamos el pdf ademï¿½s del XML si la operadora es virtual
				hi1PdfMgr.generatePdfAPI(hi1RequestPkId, null, null);
			}
			
			CustomHi1RequestAbstractDAO customHi1Dao = new CustomHi1RequestAbstractDAO();
			
			customHi1Dao.setHI1_ROOT_ID(hi1Dao.getHI1_ROOT_ID());
			customHi1Dao.setHI1_REQUEST_PK_ID(hi1Dao.getHI1_REQUEST_PK_ID());
			
			//Ponemos el estado como confirmado de la peticion
			customHi1Dao.setHI_STATE_ID(Constants.CONFIRMED);
			String updateHiState = customHi1Dao.getUpdateHiaStateByPkId();
			customHi1Dao.executeUpdateDDBB(updateHiState);
			
			int numHijasNoGeneradas = 0;
			//comprobamos si es una peticion padre
			if(hi1Dao.getHI1_ROOT_ID()!=0){
				
				String queryHijasNoGeneradas = customHi1Dao.getCountHijasNoGeneradas();
				//contamos el numero de peticiones con este rootId que no tienen el archivo generado
				numHijasNoGeneradas = customHi1Dao.executeSelectCount(queryHijasNoGeneradas);
			}
			
			//comprobamos que se han generado todas las peticiones con ese rootId
			if(numHijasNoGeneradas<1){
				//ponemos el processId en pendiente de envio para que lo pueda coger la tarea periodica
				customHi1Dao.setCO001_PROCESS_ID(Constants.CO001_PENDING_SEND);
				String updateProcessStatus;
				//si no tiene hijas, actualizamos el estado por pkId en vez de por root id
				if(hi1Dao.getHI1_ROOT_ID()!=0){
					updateProcessStatus = customHi1Dao.getUpdateCO001ProcessIdByRootId();
				}else{
					updateProcessStatus = customHi1Dao.getUpdateCO001ProcessIdByPkId();
				}				
				
				customHi1Dao.executeUpdateDDBB(updateProcessStatus);
			}			
			
			Hi1WarrantModuleMgr warrantModuleMgr = new Hi1WarrantModuleMgr();
			warrantModuleMgr.updateWarrantStateFromRequestsConfirmed(warrantDao.getWARRANT_ID_XML());
		}
		catch (RdhiManagerException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}catch (RdhiCopyFileException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{			
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		return response;
		
	}
	
	
	/**
	 * Mï¿½todo en el que se comprueba si para la peticiï¿½n a generar hay casos especiales configurados o sigue el flujo estandar del sistema.
	 * @param hi1RequestPkId
	 * @param req
	 * @param editingUser
	 * @return
	 * @throws RdhiManagerException
	 * @throws RdhiCopyFileException
	 */
	private String generatePdfFile(int hi1RequestPkId, int cspId) throws RdhiManagerException, RdhiCopyFileException{
		
		String generatedFile =  Hi1Constants.HI1_SPECIAL_REQUEST_RESPONSE_FAIL;
		try
		{
			Hi1CustomCasesPdfGenerationMgr pdfGenerator = new Hi1CustomCasesPdfGenerationMgr();		
			generatedFile = pdfGenerator.generateCustomCasesPdf(hi1RequestPkId, cspId);
		}
		catch (RdhiManagerException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}		
		return generatedFile;
		
	}	
}
