package periodicClasses;

import hibernateBeans.WarrantsBean;
import managers.SFIAqMgr;
import managers.send.SendRequestFileMgr;
import managers.warrantModule.WarrantsModuleMgr;
import messageTypes.SFIMessage;
import utilities.AbstractRunnableMgr;
import utilities.DBConfigObject;
import utilities.Utiles;
import utilities.constants.AQConstants;
import utilities.constants.SFIConstants;

public class SFISendRunnableOld extends AbstractRunnableMgr{
	
	private String moduleName;
	
	public SFISendRunnableOld(String keyMapExecutor, String moduleName){
		super(keyMapExecutor);
		this.moduleName = moduleName;
	}
	
	
	/**
	 * Tarea periodica encargada de enviar las peticiones en estado Confirmado
	 * y que se encuentren en Pendiente de Enviar 
	 */
	
	@Override
	public void startTask() {
		try {
			SFIAqMgr sfiAqMgr = new SFIAqMgr();
			
			/* Creamos el objeto de conexion a BBDD con los datos recogidos del fichero de propiedades */
			String url = Utiles.readConfig("DB_URL", "DwmsConfig");
			String username = Utiles.readConfig("DB_USERNAME", "DwmsConfig");
			String password = Utiles.readConfig("DB_PASSWORD", "DwmsConfig");
			
			DBConfigObject dbConfigObj = new DBConfigObject(username, password, url);
			
			/* Creamos el consumidor de la cola de envio */
			sfiAqMgr.createConsumerSFI(AQConstants.QN_SFI_SEND, dbConfigObj);
			
			while(!isShutingDown()) {
				WarrantsModuleMgr warrantModuleMgr = new WarrantsModuleMgr();
				SendRequestFileMgr sendReqFileMgr = new SendRequestFileMgr();
				WarrantsBean warrantData = new WarrantsBean();
				
				/* Consumimos el mensaje de la cola de envio para el modulo correspondiente */
				Utiles.log.infoLog("******** Comienza la consumición de mensajes de la cola de envío para el destinatario "+moduleName+" ********");
				SFIMessage sfiMessage = sfiAqMgr.consumeMessageSFI(moduleName);
				
				try {										
					if(sfiMessage != null) {	
						Utiles.log.infoLog("Mensaje "+sfiMessage.getPayloadId()+" consumido con exito en el proceso de envio");
						
						/* Obtenemos el WARRANT_XML_ID del mandamiento */
						warrantData = warrantModuleMgr.getWarrantDataFromWarrantPkId(sfiMessage.getPayloadId());
						
						/* Enviamos el fichero de la peticion a su ruta correspondiente */
						sendReqFileMgr.moveRequestFiles(warrantData.getWARRANT_ID_XML());
					}else {
						Utiles.log.infoLog("-- No hay mensajes disponibles para consumir en la cola de envío para el destinatario: "+moduleName+" --");
					}
					
					Utiles.log.infoLog("******** Fin de la consumición de mensajes de la cola de envío para el destinatario "+moduleName+" ********");
				}
				catch(Exception e) {
					Utiles.log.infoErrorLog("!- Error en el proceso de envío para el destinatario "+moduleName+" -!");	
					
					/* Creamos el publicador para la cola de errores */
					sfiAqMgr.createPublisherSFI(SFIConstants.ERROR_STRING, AQConstants.QN_SFI_ERROR, dbConfigObj);
					
					/* Procedemos a insertar el mensaje en la cola de errores */
					sfiAqMgr.publishMessageSFI(sfiMessage.getPayloadId(), sfiMessage.getModuleId(), SFIConstants.PROCESS_SFI_SEND);
					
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
