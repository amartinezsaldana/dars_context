package periodicClasses;

import java.util.Vector;

import customDaos.CustomSentRequestsDAO;
import hibernateBeans.CspsBean;
import hibernateBeans.SentRequestsBean;
import hibernateBeans.WarrantsBean;
import hibernateDaos.SentRequestsDAO;
import managers.CspsMgr;
import managers.OmvsMgr;
import managers.SFIAqMgr;
import managers.XmlGenerationMgr;
import managers.warrantModule.WarrantsModuleMgr;
import messageTypes.SFIMessage;
import utilities.AbstractRunnableMgr;
import utilities.DBConfigObject;
import utilities.Utiles;
import utilities.constants.AQConstants;
import utilities.constants.Constants;
import utilities.constants.SFIConstants;

public class SFISignRunnableOld extends AbstractRunnableMgr{
	
	private String moduleName;
	
	public SFISignRunnableOld(String keyMapExecutor, String moduleName){
		super(keyMapExecutor);	
		this.moduleName = moduleName;
	}
	
	/**
	 * Tarea periodica encargada de firmar las peticiones en estado Confirmado
	 * y que se encuentren en Pendiente de Firma 
	 */
	
	@Override
	public void startTask() {
		try {			
			SFIAqMgr sfiAqMgr = new SFIAqMgr();
			/* Bloque añadido */
			boolean isOmv = false; 
			boolean isTrafico = false;
			boolean isFteOmv = false;
			WarrantsModuleMgr warrantsModuleMgr = new WarrantsModuleMgr();
			CspsMgr cspsMgr = new CspsMgr();
			
			/* Creamos el objeto de conexion a BBDD con los datos recogidos del fichero de propiedades */
			String url = Utiles.readConfig("DB_URL", "DwmsConfig");
			String username = Utiles.readConfig("DB_USERNAME", "DwmsConfig");
			String password = Utiles.readConfig("DB_PASSWORD", "DwmsConfig");
			
			DBConfigObject dbConfigObj = new DBConfigObject(username, password, url);
			
			/* Creamos el consumidor de la cola de firma */
			sfiAqMgr.createConsumerSFI(AQConstants.QN_SFI_SIGN, dbConfigObj);
			
			/* Creamos el publicador para la cola de envio */
			sfiAqMgr.createPublisherSFI(moduleName, AQConstants.QN_SFI_SEND, dbConfigObj);
			
			while(!this.isShutingDown()) {		
				CustomSentRequestsDAO customSentReqDao = new CustomSentRequestsDAO();
				SentRequestsDAO sentReqDao = new SentRequestsDAO();
				XmlGenerationMgr xmlGenMgr = new XmlGenerationMgr();
				
				/* Consumimos el mensaje de la cola de firma para modulo correspondiente */
				Utiles.log.infoLog("******** Comienza la consumición de mensajes de la cola de firma para el destinatario "+moduleName+" ********");
				SFIMessage sfiMessage = sfiAqMgr.consumeMessageSFI(moduleName);
				
				/* Si se produce un error en insertaremos por defecto el mensaje en la cola de error para volver a firmarlo */
				int processError =  SFIConstants.PROCESS_SFI_SIGN;
				
				try {						
					if(sfiMessage != null) {
						Utiles.log.infoLog("Mensaje "+sfiMessage.getPayloadId()+" consumido con exito en el proceso de firma");
						
						/* Obtenemos las peticiones en Pendiente de firmar del Mandamiento */
						String query = customSentReqDao.getRequestsByStateFromWarrantPkId(sfiMessage.getPayloadId(), Constants.CONFIRMED, Constants.CO001_PENDING_SIGNATURE);
						Vector<SentRequestsBean> requestbeans = sentReqDao.getVectorBeans(query, 0);
						
						//Obtenemos los datos del mandamiento para sacar su CSP_ID
						WarrantsBean warrantData = warrantsModuleMgr.getWarrantDataFromWarrantPkId(sfiMessage.getPayloadId());
						
						// Comprobamos si es una OMV
						OmvsMgr omvMgr = new OmvsMgr();
						isOmv = omvMgr.checkCspIsOmvFromCspId(warrantData.getCSP_ID());
						
						/* Obtenemos los datos de la petición hiA */
						CspsBean cspsData = cspsMgr.getCspBeanFromId(warrantData.getCSP_ID());
						
						/* Comprobamos si la omv tiene de host a FTE */
						isFteOmv = cspsData.getCSP_HOST_ALIAS().equals("FTE");
						
						for(SentRequestsBean requestToSign : requestbeans) {
							
							// Comprobamos si, siendo OMV y FTEOMV, también es una petición de tráfico
							if (isOmv && isFteOmv) {
								isTrafico = omvMgr.checkCatalogReqIsTraficoByPkId(requestToSign.getSENT_REQUEST_PK_ID());
							}
							
							// Si es una OMV, FTEOMV y Tráfico, se firma. Si no es OMV, también se firma.
							if (isTrafico || !isOmv) {
								String fileName = requestToSign.getFILENAME();
								String filePath = requestToSign.getFILEPATH();
								
								/* Firmamos el fichero de la peticion recogida */
								xmlGenMgr.signXml(filePath, fileName);
								
								/* Validamos el fichero firmado */
								xmlGenMgr.validateXml(filePath, fileName);
								
							}	
							
							/* Actualizamos el estado de la peticion a Pendiente de enviar */
							String update = customSentReqDao.getUpdateProcessIdFromReqNumberQuery(Constants.CO001_PENDING_SEND, requestToSign.getREQUEST_NUMBER());
							sentReqDao.getBeanObject(update, 0);
						}
						
						/* La firma se ha realizado con exito, cambiamos el valor del processError
						 * Si ocurre un error, se insertara en la cola de errores con el proceso de envio y no de firma
						 */
						processError = SFIConstants.PROCESS_SFI_SEND;
						
						/* Publicamos el mandamiento en la cola de envio */
						sfiAqMgr.publishMessageSFI(sfiMessage.getPayloadId(), sfiMessage.getModuleId(), SFIConstants.PROCESS_SFI_SEND);
					}else {
						Utiles.log.infoLog("-- No hay mensajes disponibles para consumir en la cola de firma para el destinatario: "+moduleName+" --");
					}
					
					Utiles.log.infoLog("******** Fin de la consumición de mensajes de la cola de firma para el destinatario "+moduleName+" ********");
				}
				catch(Exception e) {
					Utiles.log.infoErrorLog("!- Error en el proceso de firma para el destinatario "+moduleName+" -!");	
					
					/* Creamos el publicador para la cola de errores */
					sfiAqMgr.createPublisherSFI(SFIConstants.ERROR_STRING, AQConstants.QN_SFI_ERROR, dbConfigObj);
					
					/* Procedemos a insertar el mensaje en la cola de errores para el proceso que corresponda*/
					sfiAqMgr.publishMessageSFI(sfiMessage.getPayloadId(), sfiMessage.getModuleId(), processError);
					
					throw e;
				}
			}
		}
		catch(Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
		}
		catch(Throwable t) {
			Utiles.logError.errorLog(this.getClass(), t.getMessage(), new Exception(t));
		}
	}
		
}
