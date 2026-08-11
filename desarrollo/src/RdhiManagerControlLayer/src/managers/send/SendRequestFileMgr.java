package managers.send;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.io.FilenameUtils;

import customDaos.CustomSentRequestsDAO;
import exceptions.JmsAqException;
import exceptions.RdhiCopyFileException;
import exceptions.RdhiDAOException;
import exceptions.RdhiException;
import exceptions.RdhiManagerException;
import files.FileUtilities;
import files.PathItem;
import files.zip.ZipUtilities;
import generatedClasses.RetainedDataMessage;
import hibernateBeans.CspsBean;
import hibernateBeans.LeasBean;
import hibernateBeans.SentRequestsBean;
import hibernateBeans.WarrantsBean;
import hibernateDaos.SentRequestsDAO;
import managers.AdditionalAttachmentsMgr;
import managers.CspsMgr;
import managers.HistoricalFlowStateMgr;
import managers.LeasMgr;
import managers.OmvsMgr;
import managers.PdfGenerationMgr;
import managers.RetainedDataMessageMgr;
import managers.SFIAqMgr;
import managers.SentRequestsMgr;
import managers.WarrantAttachmentsMgr;
import managers.WarrantsMgr;
import managers.XmlGenerationMgr;
import managers.warrantModule.WarrantsModuleMgr;
import managers.warrantModule.WarrantsStateMgr;
import utilities.DBConfigObject;
import utilities.Utiles;
import utilities.constants.AQConstants;
import utilities.constants.AuditConstants;
import utilities.constants.Constants;
import utilities.constants.OmvConstants;
import utilities.constants.PathConstants;
import utilities.constants.SFIConstants;
import utilities.manager.AbstractMgr;

public class SendRequestFileMgr extends AbstractMgr{

	/**
	 * Método para generar el XML de la petición tras ser creada o confirmada por un administrador.
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 * @throws RdhiCopyFileException
	 */
	public String generateRequestXml(HttpServletRequest req)throws RdhiManagerException, RdhiCopyFileException {
		
		String generatedFile;
		try{
		
		//Recogemos de la peticion el Id de la Peticion generada y a partir de el recuperamos de BBDD todos los parametros necesarios
		int sentRequestId = Utiles.getParameterInt(req, "sent_request_id",0);
		
		//Llamamos al Manager que gestiona las nuevas peticiones
		XmlGenerationMgr xmlGenerationMgr = new XmlGenerationMgr();
		generatedFile = xmlGenerationMgr.generateXml(sentRequestId,req);
		
			
		}catch (RdhiCopyFileException e)
		{
			errorLog(e.getMessage(), e);
			throw new RdhiCopyFileException(e.getMessage());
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
	
	/**
	 * Método para generar el PDF de una petición tras ser creada o confirmada por un administrador en caso de tratarse de una operadora virtual (OMV)
	 * @param req
	 * @return
	 * @throws RdhiManagerException
	 * @throws RdhiCopyFileException
	 */
	public String generateRequestPdf(HttpServletRequest req) throws RdhiManagerException, RdhiCopyFileException {
		
		String generatedFile;
		
		try{

			int sentRequestId = Utiles.getParameterInt(req, "sent_request_id",0);
			PdfGenerationMgr pdfGenMgr = new PdfGenerationMgr();
			generatedFile = pdfGenMgr.generatePdf(sentRequestId,req);			
			
		}catch (RdhiCopyFileException e)
		{
			errorLog(e.getMessage(), e);
			throw new RdhiCopyFileException(e.getMessage());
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
	
	/* MÉTODO USADO PARA MOVER FICHEROS (DESUSO) */
//	/**
//	 * Método para mover los ficheros en caso de ser la última petición del mandamiento.
//	 * @param warrantIdXml
//	 * @throws RdhiCopyFileException
//	 * @throws RdhiManagerException
//	 */
//	public void moveRelatedRequestMsg(String warrantIdXml, String reqNumber) throws RdhiCopyFileException, RdhiManagerException{
//
//		SentRequestsMgr requestsMgr = new SentRequestsMgr();			
//		WarrantsMgr warrantMgr = new WarrantsMgr();
//		
//		//Copiar solo si es la ultima peticion del mandamiento 
//		infoLog("-- Comprobando si es la ultima peticion del mandamiento");		
//		if(warrantMgr.isLastWarrantPetition(warrantIdXml)){
//
//			//Comprobamos si para la petición generada se han generado todos los ficheros.
//			infoLog("-- Comprobando si estan generados todos los ficheros de la petición.");		
//			if(requestsMgr.checkAllRequestFilesGenerated(reqNumber)){
//				/*Movemos los ficheros de las peticiones del mandamiento.*/				
//				moveRequestFiles(warrantIdXml);
//				
//				// Actualizamos el mandamiento a Tramitado
//				WarrantsStateMgr warrStateMgr = new WarrantsStateMgr();
//				warrStateMgr.updateWarrantStateFromRequestsConfirmed(warrantIdXml);
//				
//			}else{
//				infoLog("-- No se han generado todos los ficheros (xml/pdf) para la petición de FTE");	
//			}
//		}else{
//			infoLog("-- No es la ultima peticion del mandamiento");	
//		}
//	}
	
	/**
	 * Metodo que comprueba si se ha confirmado la ultima peticion del mandamiento y si se ha generado su correspondiente fichero
	 * 
	 * @param warrantIdXml
	 * @param warrantPkId
	 * @param reqNumber
	 * @throws Exception
	 */
	public void publishRelatedRequests(String warrantIdXml, int warrantPkId, String reqNumber) throws Exception{

		SentRequestsMgr requestsMgr = new SentRequestsMgr();			
		WarrantsMgr warrantMgr = new WarrantsMgr();
			
		//Copiar solo si es la ultima peticion del mandamiento 
		infoLog("-- Comprobando si es la ultima peticion del mandamiento");		
		if(warrantMgr.isLastWarrantPetition(warrantIdXml)){

			//Comprobamos si para la petición generada se han generado todos los ficheros.
			infoLog("-- Comprobando si estan generados todos los ficheros de la petición.");		
			if(requestsMgr.checkAllRequestFilesGenerated(reqNumber)){
				//Publicamos el mandamiento en la cola correspondiente			
				publishWarrant(warrantPkId, warrantIdXml);
				
			}else{
				infoLog("-- No se han generado todos los ficheros (xml/pdf) para la petición de FTE");	
			}
		}else{
			infoLog("-- No es la ultima peticion del mandamiento");	
		}	
	}
	
	
	/**
	 * Método que cambia el estado del mandamiento a Tramitado y de sus peticiones a Pendiente de firmar
	 * Tambien se insertara el WARRANT_PK_ID en la cola de firma o de envio segun corresponda
	 * 
	 * @param warrantPkId
	 * @param warrantIdXml
	 * @throws JmsAqException
	 * @throws Exception
	 */
	public void publishWarrant(int warrantPkId, String warrantIdXml) throws Exception{
		SFIAqMgr sfiAqMgr = new SFIAqMgr();
		WarrantsModuleMgr warrantsModuleMgr = new WarrantsModuleMgr();
		WarrantsStateMgr warrStateMgr = new WarrantsStateMgr();
		CspsMgr cspsMgr = new CspsMgr(); // Añadido
		boolean isOmv = false;
		boolean isFteOmv = false; // Añadido
		
		try {
			/** Publicamos un mensaje con el id del mandamiento en la cola de firma (QN_SFI_SIGN) **/
			
			//Obtenemos los datos del mandamiento para sacar su CSP_ID
			WarrantsBean warrantData = warrantsModuleMgr.getWarrantDataFromWarrantPkId(warrantPkId);
			
			/* Comprobamos si el mandamiento es de una operadora virtual
			 * En caso afrimativo insertaremos el mandamiento en la cola de envio y actualizaremos sus peticiones a Pendientes de enviar
			 * En caso negativo insertaremos el mandamiento en la cola de firma y actualizaremos sus peticiones a Pendientes de firmar
			 */
			OmvsMgr omvMgr = new OmvsMgr();
			isOmv = omvMgr.checkCspIsOmvFromCspId(warrantData.getCSP_ID());
			
			//Recogemos los datos de la conexion a BBDD
			String url = Utiles.readConfig("DB_URL", "DwmsConfig");
			String username = Utiles.readConfig("DB_USERNAME", "DwmsConfig");
			String password = Utiles.readConfig("DB_PASSWORD", "DwmsConfig");
			
			//Creamos el objeto de conexion a BBDD
			DBConfigObject dbConfigObj = new DBConfigObject(username, password, url);
			
			/* Obtenemos los datos de la petición hiA */
			CspsBean cspsData = cspsMgr.getCspBeanFromId(warrantData.getCSP_ID());
			
			/* Comprobamos si la omv tiene de host a FTE */
			isFteOmv = cspsData.getCSP_HOST_ALIAS().equals("FTE");
			
			if(isOmv && !isFteOmv) {
				//Actualizamos el campo CO001_PROCESS_ID a Pendiente de envio
				warrantsModuleMgr.updateHiaCO001ProcessIdFromWarrant(warrantPkId, Constants.CONFIRMED, Constants.CO001_INITIAL_STATE, Constants.CO001_PENDING_SEND);
				
				infoLog("Publicando mandamiento en la cola de envío");
				//Creamos el publisher para la cola de envio
				sfiAqMgr.createPublisherSFI(SFIConstants.CD_MODULE_NAME, AQConstants.QN_SFI_SEND, dbConfigObj);
				
				//Publicamos el WARRANT_PK_ID en la cola de envio									
				sfiAqMgr.publishMessageSFI( warrantPkId, SFIConstants.CD_MODULE_ID, SFIConstants.PROCESS_SFI_SEND);
				
			} else if (isOmv && isFteOmv) {
				//Actualizamos el campo CO001_PROCESS_ID a Pendiente de Firma
				warrantsModuleMgr.updateHiaCO001ProcessIdFromWarrant(warrantPkId, Constants.CONFIRMED, Constants.CO001_INITIAL_STATE, Constants.CO001_PENDING_SIGNATURE);
				
				//Creamos el publisher para la cola de firma
				sfiAqMgr.createPublisherSFI(SFIConstants.CD_MODULE_NAME, AQConstants.QN_SFI_SIGN, dbConfigObj);
				
				infoLog("Publicando mandamiento en la cola de firma");
				//Publicamos el WARRANT_PK_ID en la cola de firma									
				sfiAqMgr.publishMessageSFI(warrantPkId, SFIConstants.CD_MODULE_ID, SFIConstants.PROCESS_SFI_SIGN);
				
			} else {
				//Actualizamos el campo CO001_PROCESS_ID a Pendiente de Firma
				warrantsModuleMgr.updateHiaCO001ProcessIdFromWarrant(warrantPkId, Constants.CONFIRMED, Constants.CO001_INITIAL_STATE, Constants.CO001_PENDING_SIGNATURE);
				
				//Creamos el publisher para la cola de firma
				sfiAqMgr.createPublisherSFI(SFIConstants.CD_MODULE_NAME, AQConstants.QN_SFI_SIGN, dbConfigObj);
				
				infoLog("Publicando mandamiento en la cola de firma");
				//Publicamos el WARRANT_PK_ID en la cola de firma									
				sfiAqMgr.publishMessageSFI(warrantPkId, SFIConstants.CD_MODULE_ID, SFIConstants.PROCESS_SFI_SIGN);					
			}
			
			//Actualizamos el mandamiento a Tramitado
			warrStateMgr.updateWarrantStateFromRequestsConfirmed(warrantIdXml);
		}
		catch(JmsAqException e) {
			infoErrorLog("Error al publicar el mensaje desde el módulo "+SFIConstants.CD_MODULE_NAME);
			throw e;
		}
		catch(Exception e) {
			throw e;
		}
	}
	
	
	//PRUEBA
	/**
	 * Método para enviar todos los ficheros de un mandamiento. //Al borrar una peticion -- prueba
	 * @param warrantIdXml
	 * @throws RdhiCopyFileException
	 * @throws RdhiManagerException
	 */
	public void moveRequestFiles(String warrantIdXml) throws RdhiCopyFileException, RdhiManagerException{
		
		Vector<File> vfFiles;
		SentRequestsMgr requestsMgr = new SentRequestsMgr();
		
			try {				
	
				/*Cogemos todos los ficheros que contenga la carpeta*/
				vfFiles = requestsMgr.getSentRequestFilesNamesByWarrantIdXml(warrantIdXml);
	
				/*Para cada fichero*/
				for (File fFile : vfFiles)
				{
					debugLog("Enviando el fichero " + fFile.getName());
					moveRequestMsgFile(fFile);
					debugLog("Se ha enviado el fichero " + fFile.getName());
				}
				
			} catch (RdhiDAOException e) {
				errorLog("-- Error durante la copia de peticiones del mandamiento",new RdhiCopyFileException("Error durante la copia de peticiones del mandamiento"));
				throw new RdhiCopyFileException("-- Error durante la copia de peticiones del mandamiento");
			} catch (RdhiException e) {
				errorLog("-- Error durante la copia de peticiones del mandamiento",new RdhiCopyFileException("Error durante la copia de peticiones del mandamiento"));
				throw new RdhiCopyFileException("-- Error durante la copia de peticiones del mandamiento");
			} catch (IOException e) {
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
	//PRUEBA
	
	
//	/**
//	 * Método para enviar todos los ficheros de un mandamiento. //Al borrar una peticion -- prueba
//	 * @param warrantIdXml
//	 * @throws RdhiCopyFileException
//	 * @throws RdhiManagerException
//	 */
//	public void moveRequestFiles(String warrantIdXml) throws RdhiCopyFileException, RdhiManagerException{
//		
//		Vector<File> vfFiles;
//		SentRequestsMgr requestsMgr = new SentRequestsMgr();
//		
//			try {				
//	
//				/*Cogemos todos los ficheros que contenga la carpeta*/
//				vfFiles = requestsMgr.getSentRequestFilesNamesByWarrantIdXml(warrantIdXml);
//	
//				/*Para cada fichero*/
//				for (File fFile : vfFiles)
//				{
//					moveRequestMsgFile(fFile);
//				}
//				/*Actualizamos el estado del Mandamiento Judicial
//				 * Se realiza con el warrantIdXml porque la variable de entrada del método en CSP estandars es el WarrantIdXml*/
//				WarrantsStateMgr warrStateMgr = new WarrantsStateMgr();
//				warrStateMgr.updateWarrantStateFromRequestsConfirmed(warrantIdXml);
//	
//			} catch (RdhiDAOException e) {
//				errorLog("-- Error durante la copia de peticiones del mandamiento",new RdhiCopyFileException("Error durante la copia de peticiones del mandamiento"));
//				throw new RdhiCopyFileException("-- Error durante la copia de peticiones del mandamiento");
//			} catch (RdhiException e) {
//				errorLog("-- Error durante la copia de peticiones del mandamiento",new RdhiCopyFileException("Error durante la copia de peticiones del mandamiento"));
//				throw new RdhiCopyFileException("-- Error durante la copia de peticiones del mandamiento");
//			} catch (IOException e) {
//				errorLog("-- Error durante la copia de peticiones del mandamiento",new RdhiCopyFileException("Error durante la copia de peticiones del mandamiento"));
//				throw new RdhiCopyFileException("-- Error durante la copia de peticiones del mandamiento");
//			} catch (RdhiManagerException e) {
//				errorLog("-- Error durante la copia de peticiones del mandamiento",new RdhiCopyFileException("Error durante la copia de peticiones del mandamiento"));
//				throw new RdhiCopyFileException("-- Error durante la copia de peticiones del mandamiento");
//			}catch (Exception e) {
//				errorLog("-- Error durante la copia de peticiones del mandamiento",new RdhiCopyFileException("Error durante la copia de peticiones del mandamiento"));
//				throw new RdhiCopyFileException("-- Error durante la copia de peticiones del mandamiento");
//			}
//	}
	
	/**
	 * Funcion para mover uno de los ficheros  asociados a un warrant id.
	 * @param fFile
	 * @throws Exception 
	 */
	public void moveRequestMsgFile(File fFile) throws Exception{
		try{
			Vector<File> vfFiles_loop;
			int cPathType_integration;
			int cPathType_default;
			PathItem pi;
			String lea;
			HashMap<String, byte[]> hMapFiles = new HashMap<String, byte[]>();
			
			String request_number = getRequestNumberByFileName(fFile.getName());
			FileUtilities fuIntegracion = new FileUtilities();
			FileUtilities fuDefecto = new FileUtilities();
			FileUtilities fuEnviado = new FileUtilities();
			//CustomLeasDAO leasDAO = new CustomLeasDAO();
			SentRequestsMgr requestsMgr = new SentRequestsMgr();
			HistoricalFlowStateMgr hFlowMgr = new HistoricalFlowStateMgr();
			OmvsMgr omvMgr = new OmvsMgr();
			//
			LeasMgr leaMgr = new LeasMgr(); 
			pi = new PathItem();
			pi.loadHiAPathItembyReqNum(request_number);
			
			//Comprobamos
			/*En caso de que la petición sea de trafico y además no sea pdf, sustituiremos el csp de pathItems para modificar la ruta en la que será dejado el fichero.*/
			if(omvMgr.checkCatalogReqIsTraficoByReqNumber(request_number) && !FilenameUtils.getExtension(fFile.getName()).equalsIgnoreCase(OmvConstants.PDF_NO_DOT)){
				pi.setCsp(omvMgr.replaceOmvAlias(pi.getCsp()));
			}
			
			lea = fFile.getName().split("_")[0];
			//TODO-los leas deberian ser iguales
			/*Obtenemos los pathType del lea correspondiente*/
			//String queryLeas = leasDAO.getSelectFromAlias(lea);
			//LeasBean leasBean = (LeasBean) leasDAO.getBeanObject(queryLeas, 0);
			/*Se cambia la forma de obtener los datos del lea, tal como se explica en el ticket -->	0002838*/
			LeasBean leasBean = leaMgr.getLeaByRequestInfo(request_number);
			if (leasBean != null){
				cPathType_default = leasBean.getLEA_HIA_ID_PATH_DEFAULT();
				cPathType_integration = leasBean.getLEA_HIA_ID_PATH_INTEGRATION();
			}
			else{
				errorLog("-- Error al obtener el lea "+ lea,new RdhiCopyFileException("Error al obtener el lea"));
				throw new RdhiManagerException("-- Error al obtener el lea");
			}
			/**Carga de datos**/
			/*cargamos los datos de integracion*/
			if(cPathType_integration != 0){
				fuIntegracion.loadPathByInfoPathId(cPathType_integration, pi);
			}
			/*cargamos los datos de defecto*/
			if(cPathType_default != 0){
				fuDefecto.loadPathByInfoPathId(cPathType_default, pi);
			}
			/*cargamos los datos de envio*/
			fuEnviado.loadPathByInfoPathId(PathConstants.PT_HIA_ENV_ENVIADOS, pi);
			
			infoLog("-- Enviando "+fFile.getName());
			
			/****************************************************/
			vfFiles_loop = new Vector<File>();
			
			vfFiles_loop.add(fFile);
			/*Si hemos generado un documento PDF para las OMV adjuntaremos un zip con el pdf + mandamiento + adjuntos.*/
			if(FilenameUtils.getExtension(fFile.getName()).equalsIgnoreCase(OmvConstants.PDF_NO_DOT)){
				infoLog("-- Generamos el zip a enviar a las OMV");	
				hMapFiles = generateOmvZipFile(request_number, fFile);
				fuDefecto.writeFilesAfterLoad(hMapFiles);			
			}else{			
				/* copiamos a defecto*/
				fuDefecto.copyFilesAfterLoad(vfFiles_loop);			
			}
			/****************************************************/
			
			infoLog("-- Enviado "+fFile.getName()+" a la operadora");
			/* TODO - escritura en la integracion */
			
			/*fichero historico*/
			SentRequestsMgr sentRequestsMgr = new SentRequestsMgr();
			int sent_request_pk_id = sentRequestsMgr.getSentRequestIdPKByRequestNumber(request_number);
			File historicalFile = new File(hFlowMgr.getHistoricalFlowStatePath(sent_request_pk_id,AuditConstants.HIA_MODULE));
			String newJsonName = Utiles.getNombrePetitionFromResponseFileName(FilenameUtils.getBaseName(fFile.getName())) + ".json";
			
			File ficheroHistoricoRenombrado = new File(historicalFile.getParent() + "/" + newJsonName);
			boolean renombradoCorrecto = historicalFile.renameTo(ficheroHistoricoRenombrado);
			
			if(!renombradoCorrecto) {
				throw new Exception("No se ha podido modificar el nombre del fichero de historico");
			}
			vfFiles_loop.add(ficheroHistoricoRenombrado);
			
			String currentPath = fuEnviado.moveFilesAfterLoad(vfFiles_loop);
	
			/* movemos todos los archivos a enviado */
			
			String infoLogMsg = "-- Backup "+fFile.getName() + " realizado";
			infoLog(infoLogMsg);
			
			/* Actualizamos estado a enviado, tanto de flujo como de monitorizacion, ademas actualizamos las rutas de sentRequest, este paso se hará siempre que 
			 * nos encontremos ante una petición de operadoras que no sean omv de FTE*/
			if(!(omvMgr.useFteOmvConf(request_number) && FilenameUtils.getExtension(fFile.getName()).equalsIgnoreCase(OmvConstants.PDF_NO_DOT))){
				requestsMgr.updateSendRequestAfterSend(request_number, currentPath);
			}
			
			hFlowMgr.setHistoricalFlowStatePath(sent_request_pk_id,AuditConstants.HIA_MODULE ,currentPath,newJsonName);
			infoLog("-- Cambio de estado y ruta "+fFile.getName()+" realizado");
			
			/*Actualizamos el estado a enviado en el historico*/
			hFlowMgr.updateHistoricalStatusByFlowState(sent_request_pk_id, Constants.SENT_STATE,"", fFile.getName(),AuditConstants.HIA_MODULE);	
		}
		catch (Exception e) {
			errorLog(e.getMessage(), e);
			throw e;
		}
	}
	
	/**
	 * Funcion que devolvera el request number de un fichero HIA tipo request message
	 * @param fileName
	 * @return
	 */
	public static String getRequestNumberByFileName(String fileName){
		String baseName = FilenameUtils.getBaseName(fileName);
		String[] fnParts = baseName.split("_");
		if(fnParts.length < 5 || fnParts.length > 7 ) {
			return "XXXXX_XXX_XXXXX_XXXXXX_XX";
		}
		return fnParts[0] + "_" + /*LEA*/
				fnParts[1] + "_" +/*CSP*/
				fnParts[2] + "_" +/*Peticion*/
				fnParts[3] + "_" +/*Sequencia*/
				fnParts[4];		  /*aNo*/
		
	}
	
	/**
	 * Metodo para recuperar el mandamiento y los adjuntos de una petición para adjuntarlas a un zip
	 * @param requestNumber
	 * @return
	 * @throws RdhiManagerException
	 */
	private HashMap<String, Object> getAttachFilesFromReqNumber(String requestNumber) throws RdhiManagerException{

		HashMap<String, Object> files = new HashMap<String, Object>();
		
		try{
			AdditionalAttachmentsMgr aAttMgr = new AdditionalAttachmentsMgr();
			WarrantAttachmentsMgr wAttMgr = new WarrantAttachmentsMgr();
			
			/*Añadimos el warrant*/
			File warrantFile = wAttMgr.getWarrantAttachmentPathByRequestNumber(requestNumber);
			if(warrantFile != null){
				files.put(Constants.ZIP_FILE_WARRANT_STR, warrantFile);
			}
			/*Añadimos el fichero adjunto*/
			File attFile = aAttMgr.getAdditionalAttachmentPathByRequestNumber(requestNumber);
			if(attFile != null){
				files.put(Constants.ZIP_FILE_ATTACH_STR, attFile);
			}
			
		}catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return files;
		
	}
	/**
	 * Método que genera un fichero zip y lo devuelve dentro de un hashmap para escribirlo posteriormente 
	 * en la carpeta que corresponda
	 * @param reqNumber
	 * @param reqFile
	 * @return
	 * @throws RdhiManagerException
	 */
	private HashMap<String, byte[]> generateOmvZipFile(String reqNumber, File reqFile) throws RdhiManagerException{
		
		HashMap<String, byte[]> hMapFiles = new HashMap<String, byte[]>();
		try {
			/*Recuperamos los adjuntos de la petición*/			
			HashMap<String,Object> files = getAttachFilesFromReqNumber(reqNumber);
			/*Añadimos el fichero pdf de la petición OMV a la lista*/
			files.put(Constants.ZIP_FILE_REQUEST_STR, reqFile);
			
			byte[] zipBytes = ZipUtilities.generateZipFromFiles(files);
			String zipName =reqNumber+OmvConstants.ZIP_EXTENSION;
			hMapFiles.put(zipName, zipBytes);
			
		}catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException("-- Se ha producido un error al generar el fichero zip para la OMV");
		}
		
		return hMapFiles;
	}
	
	/**
	 * Acciones a realizar en caso de que la generacion falle
	 * @throws RdhiManagerException 
	 */
	public void onFailRollBack(String requestNumber, String filePath, String fileName, RetainedDataMessage rdm) throws RdhiManagerException{
		File genFile = new File(filePath.concat(fileName));
		FileUtilities fu = new FileUtilities();
		if(genFile.exists()){
			infoErrorLog("-- Borramos el archivo " + filePath.concat(fileName) + " al producirse un error en la generacion");
			try{
				fu.deleteLocalFile(filePath, fileName);
				infoLog("-- Archivo borrado correctamente");
			}catch(Exception e){
				infoErrorLog("-- ERROR al borrar archivo ");
				errorLog("-- ERROR al borrar archivo ",new RdhiManagerException("Error al borrar el archivo "));
				throw new RdhiManagerException("-- ERROR al borrar archivo ");
			}
		}
		
		//Editamos el estado de monitorizacion a Visto al Administrador para que este revise la peticion que ha fallado.
		try{	
			if (rdm != null && RetainedDataMessageMgr.isRequestMsg(rdm)){
				infoErrorLog("-- Modificando el estado de la  peticion a Enviado al Administrador");
				SentRequestsMgr sentRequestMgr = new SentRequestsMgr();
				int sentRequestId = sentRequestMgr.getSentRequestIdPKByRequestNumber(requestNumber);
				sentRequestMgr.updateRdhiState(sentRequestId, Constants.SEEN_BY_ADMIN, "");
			}
		}
		catch(RdhiManagerException e)
		{
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	}

	
	/**
	 * Metodo que devolvera a su estado anterior todas las peticiones en estado Confirmado 
	 * de un mandamiento que no se hayan podido procesar con exito
	 * 
	 * @param warrantPkId
	 */
	public void onFailRollbackWarrant(int warrantPkId) {
		WarrantsModuleMgr warrantModuleMgr = new WarrantsModuleMgr();
		CustomSentRequestsDAO customSentReqDao = new CustomSentRequestsDAO();
		SentRequestsDAO sentReqDao = new SentRequestsDAO();
		SentRequestsMgr sentRequestMgr = new SentRequestsMgr();
		FileUtilities fu = new FileUtilities();
		
		try {
			String query = customSentReqDao.getRequestsByStateFromWarrantPkId(warrantPkId, Constants.CONFIRMED, Constants.CO001_INITIAL_STATE);
			Vector<SentRequestsBean> requestbeans = sentReqDao.getVectorBeans(query, 0);
			
			for(SentRequestsBean reqBean : requestbeans) {
				String fileName = reqBean.getFILENAME();
				String filePath = reqBean.getFILEPATH();
				
				File genFile = new File(filePath.concat(fileName));
				
				if(genFile.exists()) {
					infoErrorLog("-- Borramos el archivo " + filePath.concat(fileName) + " al producirse un error en la generacion");
					try{
						fu.deleteLocalFile(filePath, fileName);
						infoLog("-- Archivo borrado correctamente");
					}catch(Exception e){
						infoErrorLog("-- ERROR al borrar archivo ");
						throw new Exception("-- ERROR al borrar archivo ");
					}
				}
				
				sentRequestMgr.updateRdhiState(reqBean.getSENT_REQUEST_PK_ID(), Constants.SEEN_BY_ADMIN, "");
			}
		}
		catch(Exception e) {
			errorLog("Error en clase "+this.getClass()+" en el rollback de peticiones del mandamiento -- "+ e.getMessage(),e);
		}
	}
	
	
	/**
	 * Metodo que realizara el rollback de una lista de peticiones de HIA
	 * 
	 * @param requestPkIdArray
	 * @throws Exception
	 */
	public void onFailRollbackRequestPkIdList(ArrayList<Integer> requestPkIdArray) throws Exception{
		SentRequestsDAO sentReqDao = new SentRequestsDAO();
		FileUtilities fu = new FileUtilities();
		
		try {
			for(int reqPkId : requestPkIdArray) {
				sentReqDao.setSENT_REQUEST_PK_ID(reqPkId);
				sentReqDao.select(null, 0);
				
				String fileName = sentReqDao.getFILENAME();
				String filePath = sentReqDao.getFILEPATH();
				
				File reqFile = new File(filePath.concat(fileName));
				
				//Eliminamos el fichero de la peticion si existe
				
				if(reqFile.exists()) {
					infoErrorLog("-- Borramos el archivo " + filePath.concat(fileName) + " al producirse un error en la generacion");
					
					try{
						fu.deleteLocalFile(filePath, fileName);
						infoLog("-- Archivo borrado correctamente");
					}catch(Exception e){
						infoErrorLog("-- ERROR al borrar archivo ");
						throw e;
					}
				}
				
				//Actualizamos la peticion para devolverla a su estado inicial
				
				sentReqDao.setRDHI_STATE(Constants.SENT_TO_ADMIN);
				sentReqDao.setCO001_PROCESS_ID(Constants.CO001_INITIAL_STATE);
				sentReqDao.setFILENAME("");
				sentReqDao.setFILEPATH("");
				
				sentReqDao.update(null, 0);
			}
		}
		catch(Exception e) {
			infoErrorLog("Error en clase "+this.getClass()+" en el rollback de las peticiones de HIA -- "+ e.getMessage());
			throw e;
		}
	}
	
}




