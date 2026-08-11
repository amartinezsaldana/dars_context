package periodicClasses.lecrim;

import factories.SFIFactory;
import interfaces.SFIInterface;
import managers.SFIAqMgr;
import messageTypes.SFIMessage;
import utilities.AbstractRunnableMgr;
import utilities.DBConfigObject;
import utilities.Utiles;
import utilities.constants.AQConstants;
import utilities.constants.SFIConstants;

public class SFILecSignRunnableOld extends AbstractRunnableMgr{
	
	private String moduleName;
	
	public SFILecSignRunnableOld(String keyMapExecutor, String moduleName){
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
			SFIFactory sfiFactory = new SFIFactory();
			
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
				/* Consumimos el mensaje de la cola de firma para modulo correspondiente */
				Utiles.log.infoLog("******** Comienza la consumición de mensajes de la cola de firma para el destinatario "+moduleName+" ********");
				SFIMessage sfiMessage = sfiAqMgr.consumeMessageSFI(moduleName);
				
				/* Si se produce un error en insertaremos por defecto el mensaje en la cola de error para volver a firmarlo */
				int processError =  SFIConstants.PROCESS_SFI_SIGN;
				
				try {						
					if(sfiMessage != null) {
						Utiles.log.infoLog("Mensaje "+sfiMessage.getPayloadId()+" consumido con exito en el proceso de firma");

						/* Obtenemos la implementacion de firma correspondiente al modulo y ejecutamos su metodo de firma */
						SFIInterface sfiInterace = sfiFactory.getMgr(moduleName);
						sfiInterace.signRequests(sfiMessage);
						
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
