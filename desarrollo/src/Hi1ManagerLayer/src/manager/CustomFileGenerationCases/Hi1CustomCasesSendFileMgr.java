package manager.CustomFileGenerationCases;

import exceptions.RdhiCopyFileException;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import files.FileUtilities;
import files.PathItem;
import files.zip.ZipUtilities;
import hibernateBeans.InfoPathBean;
import hibernateBeans.LeasBean;
import hibernateBeans.WarrantsBean;
import hibernateDaos.CspsDAO;
import hibernateDaos.Hi1RequestsDAO;
import hibernateDaos.LeasDAO;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;

import managers.HistoricalFlowStateMgr;
import managers.hi1.Hi1CspsMgr;
import managers.hi1.Hi1RequestsMgr;
import managers.hi1.Hi1WarrantAttachmentsMgr;
import managers.hi1.Hi1WarrantModuleMgr;

import org.apache.commons.io.FilenameUtils;

import utilities.Utiles;
import utilities.constants.AuditConstants;
import utilities.constants.Constants;
import utilities.constants.Hi1Constants;
import utilities.constants.OmvConstants;
import utilities.constants.PathConstants;
import utilities.manager.AbstractMgr;
import customDaos.CustomLeasDAO;

public class Hi1CustomCasesSendFileMgr extends AbstractMgr {


	/*********************************************/
	/**			Métodos de envio			******/
	/*********************************************/
	/**
	 * Funcion para mover todos los ficheros relacionados con una petición para casos especiales.
	 * @param fFile
	 * @throws Exception 
	 */
	public void moveRelatedRequestXml(ArrayList<String> generatedFileList, int hi1PkId, WarrantsBean warrant) throws Exception{

		int cPathType_integration = 0;
		int cPathType_default = 0;
		PathItem pi_integration = new PathItem();;
		PathItem pi_default = new PathItem();
		int altaPkId = 0;
		int fileTypeId = 0;

		FileUtilities fuIntegracion = new FileUtilities();
		FileUtilities fuDefecto = new FileUtilities();
		FileUtilities fuEnviado = new FileUtilities();
		LeasDAO leasDAO = new LeasDAO();

		try{
			
			Hi1RequestsMgr hi1ReqMgr = new Hi1RequestsMgr();
			HistoricalFlowStateMgr hFlowMgr = new HistoricalFlowStateMgr();
			Vector<File> vfFiles_loop = new Vector<>();

			/*Recuperamos los datos de la peticion*/
			Hi1RequestsDAO hi1Dao = new Hi1RequestsDAO();
			hi1Dao.setHI1_REQUEST_PK_ID(hi1PkId);
			hi1Dao.select(null, 0);

			fileTypeId = hi1Dao.getHI1_FILE_TYPE_ID();
			
			/***Comprobamos si debemos actualizar el fichero de historico de altas o ceses adicionalmente***/		
			if (fileTypeId == Hi1Constants.HI1_FILE_TYPE_EXTENSION_CODE) {			
				altaPkId = hi1ReqMgr.getHi1PkIdAltaByLiid(hi1Dao.getLIID());
			} else if (fileTypeId == Hi1Constants.HI1_FILE_TYPE_CESSATION_CODE) {
				altaPkId = hi1ReqMgr.getHi1PkIdAltaByLiid(hi1Dao.getLIID());
			}

			/**Cargamos los datos del PathItems mediante el LIID*/
			pi_integration.loadHi1PathItembyLiid(hi1Dao.getREQUEST_ID());
			
			/**Creamos un objeto Path Item diferente para el DEFECTO debido a que el Monitoring Center es diferente*/
			pi_default.loadHi1PathItembyDefault(pi_integration);

			//Recuperamos los datos del LEA
			leasDAO.setLEA_ID(warrant.getLEA_ID());
			leasDAO.select(null, 0);
			
			if (leasDAO != null){
				cPathType_default = leasDAO.getLEA_HI1_ID_PATH_DEFAULT();
				cPathType_integration = leasDAO.getLEA_HI1_ID_PATH_INTEGRATION();
			}

			/**Carga de datos**/
			/*cargamos los datos de integracion*/
			if(cPathType_integration!= 0){
				fuIntegracion.loadPathByInfoPathId(cPathType_integration, pi_integration);
				int cPathType = PathConstants.PT_HI1_ENV_ENVIADOS; 
				fuEnviado.loadPathByInfoPathId(cPathType, pi_integration);	
			} else {
				/*FileUtilities de XmlEnviados se tiene que generar siempre. Si tenemos ruta de integracion (BAE o DARS), 
				 *el fichero ira dirigido a esa ruta, si no, el fichero ira al de por defecto (VERINT). */
				fuEnviado.loadPathByInfoPathId(PathConstants.PT_HI1_ENV_ENVIADOS, pi_default);	
			}

			/**Enviamos el archivo a la ruta por defecto*/
			fuDefecto.loadPathByInfoPathId(cPathType_default, pi_default);

			/*****************MOVEMOS LOS FICHEROS A DMZ****************************/

			for (String newFileName : generatedFileList){
				//Cargamos el fichero 
				File newFile = new File(hi1Dao.getFILE_PATH()+newFileName);
				infoLog("-- Añadiendo el fichero " + newFileName + " a la lista de ficheros a enviar.");
				vfFiles_loop.add(newFile);
			}
			/*Copiamos a Integracion*/
			if(cPathType_integration != 0){
				//El movimiento de los archivos a la ruta de integracion solo se hace si realmente tiene
				//infoLog("-- Enviando fichero " + newFileName + " a la ruta de integracion.");
				infoLog("-- Enviando ficheros a la ruta por defecto.");
				fuIntegracion.copyFilesAfterLoad(vfFiles_loop);		
			}
			/* copiamos a Defecto*/
			infoLog("-- Enviando ficheros a la ruta por defecto.");
			fuDefecto.copyFilesAfterLoad(vfFiles_loop);
			infoLog("-- Enviados satisfactoriamente al Monitoring Center correspondiente.");

			/****************************************************/

			/**Relocalizamos el fichero de historico y actualizamos su localizacion en la BBDD*/
			File currentHistorical = new File(hFlowMgr.getHistoricalFlowStatePath(hi1Dao.getHI1_REQUEST_PK_ID(), AuditConstants.HI1_MODULE));
			//Utilizamos el nombre del fichero de la petición original.
			String newJsonName = FilenameUtils.getBaseName(hi1Dao.getFILE_NAME()) + ".json";
			
			File newHistorical = new File(currentHistorical.getParent() + "/" + newJsonName);
			boolean rename = currentHistorical.renameTo(newHistorical);
			if(!rename) {
				throw new Exception("No se ha podido modificar el nombre del fichero de historico");
			}
			infoLog("-- Cambio de historico de hi1 realizado");

			/*******************MODIFICAMOS EL HISTORICO DEL FICHERO Y MOVEMOS A LA CARPETA DE ENVIADOS**********************************/
			/**Movemos los ficheros y actualizamos el historico*/
			vfFiles_loop.add(newHistorical);
			String currentPath = fuEnviado.moveFilesAfterLoad(vfFiles_loop);
			hFlowMgr.setHistoricalFlowStatePath(hi1Dao.getHI1_REQUEST_PK_ID(), AuditConstants.HI1_MODULE, currentPath, newJsonName);
			infoLog("-- Cambio de estado y ruta de los ficheros realizado");

			/****************************************************/				

			/*Actualizamos el estado de la peticion. 
			 *Al ser HI1, cada vez que generemos el archivo, lo enviamos, por lo que actualizaremos el estado a ENVIADO A LA OPERADORA*/
			PathItem pathItems = new PathItem();
			
			hi1ReqMgr.updateHi1State(hi1Dao.getHI1_REQUEST_PK_ID(), Constants.SENT_TO_CSP);
			//añadido 
			int cPathType = PathConstants.PT_HI1_ENV_ENVIADOS; 
			fuEnviado.loadPathByInfoPathId(cPathType, pi_integration);
			
			/*Actualizamos el estado del Mandamiento Judicial
			 * Se realiza con el warrantIdXml porque la variable de entrada del método en CSP estandars es el WarrantIdXml*/
			Hi1WarrantModuleMgr warrantModuleMgr = new Hi1WarrantModuleMgr();
			warrantModuleMgr.updateWarrantStateFromRequestsConfirmed(warrant.getWARRANT_ID_XML());

			/**Actalizamos el fichero de historico*/
			for (String newFileName : generatedFileList){
				hFlowMgr.updateHistoricalStatusByHiStateForHi1(hi1Dao.getHI1_REQUEST_PK_ID(), Constants.SENT_TO_CSP, "", newFileName, AuditConstants.HI1_MODULE, fileTypeId);
				/*Actualizamos el estado a enviado en el fichero de historico ALTA en caso de que estemos en prorrogas o ceses*/
				if (altaPkId != 0){
					hFlowMgr.updateHistoricalStatusByHiStateForHi1(altaPkId, Constants.SENT_TO_CSP, "", newFileName, AuditConstants.HI1_MODULE, fileTypeId);
				}
			}

		}

		catch (RdhiDAOException e) {
			errorLog("-- Error durante la copia de peticiones del mandamiento",new RdhiCopyFileException("Error durante la copia de peticiones del mandamiento"));
			throw new RdhiCopyFileException("-- Error durante la copia de peticiones del mandamiento");
		}catch (IOException e) {
			errorLog("-- Error durante la copia de peticiones del mandamiento",new RdhiCopyFileException("Error durante la copia de peticiones del mandamiento"));
			throw new RdhiCopyFileException("-- Error durante la copia de peticiones del mandamiento");
		} catch (RdhiManagerException e) {
			errorLog("-- Error durante la copia de peticiones del mandamiento",new RdhiCopyFileException("Error durante la copia de peticiones del mandamiento"));
			throw new RdhiCopyFileException("-- Error durante la copia de peticiones del mandamiento");
		}catch (Exception e) {
			errorLog("-- Error durante la copia de peticiones del mandamiento",new RdhiCopyFileException("Error durante la copia de peticiones del mandamiento"));
			throw new RdhiCopyFileException("-- Error durante la copia de peticiones del mandamiento");
		}
	}
	
	
	/*****************  ENVIO DE LAS CARATULAS PDF A LA OPERADORA  *************************/
	
	public void moveGeneratedOmvFilestoCsps(ArrayList<String> alOmvFileList, Hi1RequestsDAO hi1Dao) throws RdhiManagerException, RdhiCopyFileException{

		FileUtilities fileUtil = new FileUtilities();
		Hi1CspsMgr cspMgr = new Hi1CspsMgr();
		try{
			for(String fileName : alOmvFileList){
				//Comprobamos si existen casos especiales para el CSP a procesar.
				PathItem pathItems = new PathItem();
				/*Formamos la ruta en la que dejaremos el fichero.*/
				pathItems.loadHi1PathItembyPkId(hi1Dao.getHI1_REQUEST_PK_ID());

				//Obtenemos el alias del nombre del fichero
				String cspAlias = getCspAliasFromFileName(fileName);
				//Modificamos el csps de la ruta del pathItems
				int cspId = cspMgr.getCspIdFromCspAlias(cspAlias);
				cspAlias = cspMgr.getAliasCspCargado(cspAlias);
					
				pathItems.setCsp(cspAlias);
				
				String filePath = fileUtil.getPathByPathType(PathConstants.PT_HI1_ENV_ENVIADOS, pathItems);

				
				moveRelatedRequestPdfs(hi1Dao.getFINAL_LIID(), filePath, fileName, pathItems, hi1Dao.getREQUEST_ID(), cspId);
			}
		}catch (RdhiCopyFileException e) {
			errorLog(e.getMessage(), e);
			throw new RdhiCopyFileException(e.getMessage());
		}
		catch(RdhiManagerException e){
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (IOException e) {
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) {
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Método para recuperar el ALIAS del CSP a partir del nombre de un fichero PDF.
	 * @param fileName
	 * @return
	 * @throws RdhiManagerException
	 */
	public String getCspAliasFromFileName(String fileName) throws RdhiManagerException{
		String cspAlias;
		try{
			String[] parts = fileName.split("_");
			cspAlias = parts[1];
			
			return cspAlias; 
		}catch (Exception e) {
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	/**
	 * Método que mueve los ficheros de OMV a su ruta
	 * @throws Exception
	 */
	public void moveRelatedRequestPdfs(String liid, String filePath, String fileName, PathItem pi, String requestId, int cspId) throws Exception{
		
		FileUtilities fuDefecto = new FileUtilities();
		CustomLeasDAO leasDAO = new CustomLeasDAO();
		HashMap<String, byte[]> hMapFiles = new HashMap<String, byte[]>();
		int cPathType_default;
		String lea;
		
		try{
						
			/**************************************************/
			
			File file = new File(filePath.concat(fileName));
			lea = fileName.split("_")[0];
			/*Obtenemos los pathType del lea correspondiente*/
			String queryLeas = "";
			if(Utiles.readConfig("organization","DwmsConfig").equalsIgnoreCase(Constants.ORG_GC)){
				//Como en GC los LEAS tienen el mismo LEA_ALIAS es necesario cargarlos con otra query.
				queryLeas = leasDAO.getLeaIdFromLeaAliasGC(lea, 4);
			}else{
				queryLeas = leasDAO.getSelectFromAlias(lea);
			}			
			LeasBean leasBean = (LeasBean) leasDAO.getBeanObject(queryLeas, 0);
			if (leasBean != null){
				cPathType_default = leasBean.getLEA_HI1_OMV_ID_PATH_INT();
			}
			else{
				errorLog("-- Error al obtener el lea "+ lea,new RdhiCopyFileException("Error al obtener el lea"));
				throw new RdhiManagerException("-- Error al obtener el lea");
			}

			/*cargamos los datos de defecto. Solo vamos a tener una ruta posible. La de por defecto de los OMVs en HI1*/
			if(cPathType_default != 0){
				fuDefecto.loadPathByInfoPathId(cPathType_default, pi);
			}
			
			/*Si hemos generado un documento PDF para las OMV adjuntaremos un zip con el pdf + mandamiento + adjuntos.*/
			infoLog("-- Generamos el zip a enviar a las OMV");
			hMapFiles = generateOmvZipFile(liid, file, requestId, cspId);
			fuDefecto.writeFilesAfterLoad(hMapFiles);

			infoLog("-- Enviado "+file.getName()+" al Sistema de Ficheros");
		}
		catch (Exception e) {
			errorLog(e.getMessage(), e);
			throw e;
		}
	}
	
	
	/**
	 * Método que genera un fichero zip y lo devuelve dentro de un hashmap para escribirlo posteriormente 
	 * en la carpeta que corresponda
	 * @param reqNumber
	 * @param reqFile
	 * @return
	 * @throws RdhiManagerException
	 */
	private HashMap<String, byte[]> generateOmvZipFile(String liid, File reqFile, String requestId, int cspId) throws RdhiManagerException{
		
		HashMap<String, byte[]> hMapFiles = new HashMap<String, byte[]>();
		try {
			/*Recuperamos los adjuntos de la petición*/
			ArrayList<File> files = getAttachFilesFromLiid(requestId);			
			/*Añadimos el fichero pdf de la petición OMV a la lista*/
			files.add(reqFile);
			
			byte[] zipBytes = ZipUtilities.generateZipFromFiles(files);
			String zipName = getFileNameForOmvFile(liid, cspId,OmvConstants.ZIP_EXTENSION);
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
	
	/**
	 * Metodo para generar el nombre de la caratula PDF y del fichero Zip para enviar a las operadoras.
	 * @param hi1LiId
	 * @param cspId
	 * @param extension
	 * @return
	 * @throws RdhiManagerException
	 */
	public String getFileNameForOmvFile(String hi1LiId, int cspId, String extension) throws RdhiManagerException{
		
		String omvFileName = "";
		
		try {
			CspsDAO cspDao = new CspsDAO();
			cspDao.setCSP_ID(cspId);
			cspDao.select(null, 0);
			
			 String[] parts = hi1LiId.split("_");
			 String newFileNameLIID = parts[0] +"_"+cspDao.getCSP_ALIAS()+"_"+parts[2]+"_"+parts[3];
			
			 omvFileName = newFileNameLIID+extension;
			
		} 
		catch (Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}

		return omvFileName;
	}
	
	/*************************************************************************/
	
	/**
	 * 
	 * @param reqID
	 * @param cPathType
	 * @return
	 * @throws RdhiManagerException
	 */
	public String getFilePathByReqIdPathType(String reqID, int cPathType) throws RdhiManagerException{
		
		FileUtilities fUtilities = new FileUtilities();
		PathItem pi;
		try{
			
			/*Inicializamos los campos que necesitaremos en la ruta*/
			pi = new PathItem();
			pi.loadHi1PathItembyLiid(reqID);
			String filePath = fUtilities.getPathByPathType(cPathType, pi);

			return filePath;
			
		}catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	
	/**
	 * Funcion que nos guardara las rutas donde los ficheros se generaron temporalemente
	 * 
	 * @param rdm
	 * @param filePath
	 * @param fileName
	 * @throws RdhiManagerException
	 */
	public void savePathGeneratedFile(String fileName, String requestId, int cPathType) throws RdhiManagerException{
		
		try{
			/*Cargamos el filePath*/
			String filePath = getFilePathByReqIdPathType(requestId, cPathType);
			//se podria comprobar si el estado de la peticion es confirmado y cambiar el cPathType aqui directamente e enviado. 
			Hi1RequestsMgr.updateHi1RequesPathByRequestId(filePath, fileName, requestId);

		}catch (Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
	
	
	/**
	 * Acciones a realizar en caso de que la generacion de peticiones para los casos especiales de HI1 falle.
	 * @throws RdhiManagerException 
	 */
	public void onFailRollBack(ArrayList<String> fileList, ArrayList<String> pdfFileList, String reqID, int hi1RequestPkId, int cPathType) throws RdhiManagerException{

		String filePath = getFilePathByReqIdPathType(reqID, cPathType);
		FileUtilities fu = new FileUtilities();
		try{
			//Borramos la lista de los XML
			for(String fileName : fileList){
				File genFile = new File(filePath.concat(fileName));
				if(genFile.exists()){
					infoErrorLog("-- Borramos el archivo " + filePath.concat(fileName) + " al producirse un error en la generacion");
					fu.deleteLocalFile(filePath, fileName);
					infoLog("-- Archivo borrado correctamente");
				}
			}
			//Borramos los ficheros de las operadoras virtuales
			for(String omvfileName : pdfFileList){
				File genFile = new File(filePath.concat(omvfileName));
				if(genFile.exists()){
					infoErrorLog("-- Borramos el archivo " + filePath.concat(omvfileName) + " al producirse un error en la generacion");
					fu.deleteLocalFile(filePath, omvfileName);
					infoLog("-- Archivo borrado correctamente");
				}
			}
			infoErrorLog("-- Modificando el estado de la  peticion a Enviado al Administrador");
			Hi1RequestsMgr hi1RequestMgr = new Hi1RequestsMgr();
			hi1RequestMgr.updateHi1State(hi1RequestPkId, Constants.SEEN_BY_ADMIN);

		}
		catch(IOException e){
			infoErrorLog("-- ERROR al borrar archivo al realizar rollback de las peticiones de HI1 ");
			errorLog("-- ERROR al borrar archivo al realizar rollback de las peticiones de HI1 ",
					new RdhiManagerException("ERROR al borrar archivo al realizar rollback de las peticiones de HI1 "));
		}
		catch(Exception e){
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}
}
